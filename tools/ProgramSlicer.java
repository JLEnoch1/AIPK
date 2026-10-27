/**
 * ProgramSlicer — Forward∩Backward callgraph slicing for FlowDroid.
 *
 * Given an APK and source/sink method signatures, builds the callgraph
 * and computes the set of methods that are on any path from a source
 * to a sink (forward-from-source ∩ backward-from-sink).
 *
 * This reduced method set can be used to configure Soot's class exclusion
 * list, potentially reducing the IFDS solver's search space enough to
 * avoid AIOOBE/OOM crashes on large APKs.
 *
 * Algorithm:
 *   1. Build CHA callgraph using FlowDroid's SetupApplication API
 *   2. Forward BFS from all source methods → forward-reachable set (F)
 *   3. Backward BFS from all sink methods → backward-reachable set (B)
 *   4. Retained = F ∩ B (methods on some source→sink path)
 *   5. Closure: add callback methods, ICC targets, field-access methods
 *   6. Output: JSON with retained/excluded classes + statistics
 *
 * Usage:
 *   java -cp <flowdroid-jar> ProgramSlicer <apk> <platforms> <output-json> [source-sink-file]
 *
 * Exit codes:
 *   0 = success
 *   1 = error
 */

import soot.*;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.android.InfoflowAndroidConfiguration;
import soot.jimple.infoflow.android.SetupApplication;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.callgraph.Edge;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;


public class ProgramSlicer {

    private final String apkPath;
    private final String platformsDir;
    private final String outputJsonPath;
    private final String sourceSinkFile;

    /** Source/sink method signatures for reachability analysis. */
    private final Set<String> sourceSigs = new HashSet<>();
    private final Set<String> sinkSigs = new HashSet<>();

    /** BFS depth limit. Android apps typically have 2-8 hop paths. */
    private static final int BFS_DEPTH_LIMIT = 20;


    public static void main(String[] args) {
        if (args.length < 3) {
            System.err.println("Usage: ProgramSlicer <apk> <platforms> <output-json> [source-sink-file]");
            System.exit(1);
        }

        String apkPath = args[0];
        String platformsDir = args[1];
        String outputJsonPath = args[2];
        String sourceSinkFile = args.length > 3 ? args[3] : null;

        if (!Files.isReadable(Paths.get(apkPath))) {
            System.err.println("Error: APK not found: " + apkPath);
            System.exit(1);
        }

        ProgramSlicer slicer = new ProgramSlicer(apkPath, platformsDir, outputJsonPath, sourceSinkFile);
        try {
            slicer.run();
        } catch (Exception e) {
            System.err.println("ProgramSlicer FAILED: " + e.getMessage());
            e.printStackTrace(System.err);
            System.exit(1);
        }
    }


    public ProgramSlicer(String apkPath, String platformsDir, String outputJsonPath, String sourceSinkFile) {
        this.apkPath = apkPath;
        this.platformsDir = platformsDir;
        this.outputJsonPath = outputJsonPath;
        this.sourceSinkFile = sourceSinkFile;
    }


    public void run() throws Exception {
        loadSourceSinkSignatures();
        System.out.println("ProgramSlicer: loaded " + sourceSigs.size() + " sources, " + sinkSigs.size() + " sinks");

        // Configure and build callgraph
        InfoflowAndroidConfiguration config = createConfiguration();
        SetupApplication app = new SetupApplication(config);

        System.out.println("ProgramSlicer: building callgraph for " + apkPath);
        try {
            app.constructCallgraph();
        } catch (Exception e) {
            System.err.println("ProgramSlicer: callgraph construction failed: " + e.getMessage());
            // Try to proceed with whatever callgraph was built
        }

        CallGraph cg = Scene.v().getCallGraph();
        if (cg == null || cg.size() == 0) {
            System.err.println("ProgramSlicer: no callgraph available");
            writeEmptyOutput("no callgraph available");
            return;
        }

        System.out.println("ProgramSlicer: callgraph has " + cg.size() + " edges");

        // Build adjacency lists
        Map<String, Set<String>> forwardAdj = new HashMap<>();  // caller → callees
        Map<String, Set<String>> backwardAdj = new HashMap<>(); // callee → callers
        Set<String> allMethods = new HashSet<>();

        Iterator<Edge> edgeIter = cg.iterator();
        while (edgeIter.hasNext()) {
            Edge e = edgeIter.next();
            SootMethod src = e.src();
            SootMethod tgt = e.tgt();
            if (src == null || tgt == null) continue;

            String srcSig = src.getSignature();
            String tgtSig = tgt.getSignature();
            allMethods.add(srcSig);
            allMethods.add(tgtSig);

            forwardAdj.computeIfAbsent(srcSig, k -> new HashSet<>()).add(tgtSig);
            backwardAdj.computeIfAbsent(tgtSig, k -> new HashSet<>()).add(srcSig);
        }

        System.out.println("ProgramSlicer: " + allMethods.size() + " methods in callgraph");

        // Forward BFS from sources
        Set<String> forwardReachable = bfs(sourceSigs, forwardAdj, allMethods);
        System.out.println("ProgramSlicer: forward-reachable from sources: " + forwardReachable.size());

        // Backward BFS from sinks
        Set<String> backwardReachable = bfs(sinkSigs, backwardAdj, allMethods);
        System.out.println("ProgramSlicer: backward-reachable from sinks: " + backwardReachable.size());

        // F ∩ B = methods on some source→sink path
        Set<String> retained = new HashSet<>(forwardReachable);
        retained.retainAll(backwardReachable);
        System.out.println("ProgramSlicer: F∩B retained methods: " + retained.size());

        // Add closure: callback methods, ICC targets, field access methods
        addCallbackClosure(retained, cg);
        System.out.println("ProgramSlicer: after callback closure: " + retained.size());

        // Compute excluded classes (classes with NO retained methods)
        Set<String> retainedClasses = extractClasses(retained);
        Set<String> allAppClasses = new HashSet<>();
        for (SootClass sc : Scene.v().getApplicationClasses()) {
            allAppClasses.add(sc.getName());
        }
        Set<String> excludedClasses = new HashSet<>(allAppClasses);
        excludedClasses.removeAll(retainedClasses);
        System.out.println("ProgramSlicer: retained classes: " + retainedClasses.size()
            + ", excluded classes: " + excludedClasses.size());

        // Write output
        writeOutput(retained, excludedClasses, allMethods.size(), forwardReachable.size(),
            backwardReachable.size(), retained.size());
    }


    /** BFS from a set of starting method signatures. */
    private Set<String> bfs(Set<String> starts, Map<String, Set<String>> adj, Set<String> allMethods) {
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        // Find matching methods in the callgraph (fuzzy match for virtual dispatch)
        for (String startSig : starts) {
            if (allMethods.contains(startSig)) {
                visited.add(startSig);
                queue.add(startSig);
            } else {
                // Fuzzy match: match by method descriptor (methodName(ParamTypes))
                for (String method : allMethods) {
                    if (methodDescriptorsMatch(startSig, method)) {
                        if (visited.add(method)) {
                            queue.add(method);
                        }
                    }
                }
            }
        }

        int depth = 0;
        while (!queue.isEmpty() && depth < BFS_DEPTH_LIMIT) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                String current = queue.poll();
                Set<String> neighbors = adj.getOrDefault(current, Collections.emptySet());
                for (String neighbor : neighbors) {
                    if (visited.add(neighbor)) {
                        queue.add(neighbor);
                    }
                }
            }
            depth++;
        }

        return visited;
    }


    /** Fuzzy match: compare method descriptors (methodName(ParamTypes)). */
    private boolean methodDescriptorsMatch(String sig1, String sig2) {
        String desc1 = extractDescriptor(sig1);
        String desc2 = extractDescriptor(sig2);
        return desc1 != null && desc1.equals(desc2);
    }


    /** Extract "methodName(ParamTypes)" from a Soot method signature. */
    private String extractDescriptor(String sig) {
        if (sig == null) return null;
        int parenOpen = sig.indexOf('(');
        int parenClose = sig.indexOf(')');
        if (parenOpen < 0 || parenClose < 0) return null;
        // Extract method name: look for the word before '('
        int spaceBefore = sig.lastIndexOf(' ', parenOpen);
        if (spaceBefore < 0) return null;
        String methodName = sig.substring(spaceBefore + 1, parenOpen);
        String params = sig.substring(parenOpen, parenClose + 1);
        return methodName + params;
    }


    /** Add callback/ICC/field closure methods to retained set. */
    private void addCallbackClosure(Set<String> retained, CallGraph cg) {
        // Add entry point methods (Android lifecycle callbacks)
        for (SootClass sc : Scene.v().getApplicationClasses()) {
            for (SootMethod sm : sc.getMethods()) {
                String sig = sm.getSignature();
                // Keep Android lifecycle methods (onCreate, onResume, etc.)
                if (isLifecycleMethod(sm)) {
                    retained.add(sig);
                }
                // Keep methods that call retained methods (one hop backward)
                for (Edge e : iteratorToIterable(cg.edgesOutOf(sm))) {
                    SootMethod tgt = e.tgt();
                    if (tgt != null && retained.contains(tgt.getSignature())) {
                        retained.add(sig);
                        break;
                    }
                }
            }
        }

        // Add ICC targets (startActivity, startService, etc.)
        Set<String> iccSigs = Set.of(
            "startActivity", "startService", "bindService",
            "sendBroadcast", "startActivityForResult"
        );
        for (String retainedSig : new HashSet<>(retained)) {
            for (String iccName : iccSigs) {
                if (retainedSig.contains(iccName)) {
                    // Add all methods called by this ICC method
                    Set<String> callees = new HashSet<>();
                    for (SootClass sc : Scene.v().getApplicationClasses()) {
                        for (SootMethod sm : sc.getMethods()) {
                            if (sm.getName().equals(iccName) || sm.getSignature().contains(iccName)) {
                                retained.add(sm.getSignature());
                            }
                        }
                    }
                }
            }
        }
    }


    private boolean isLifecycleMethod(SootMethod sm) {
        String name = sm.getName();
        return name.equals("onCreate") || name.equals("onStart") || name.equals("onResume")
            || name.equals("onPause") || name.equals("onStop") || name.equals("onDestroy")
            || name.equals("onReceive") || name.equals("onNewIntent")
            || name.equals("shouldOverrideUrlLoading");
    }


    private Set<String> extractClasses(Set<String> methodSigs) {
        Set<String> classes = new HashSet<>();
        for (String sig : methodSigs) {
            int colonIdx = sig.indexOf(":");
            if (colonIdx > 1) {
                classes.add(sig.substring(1, colonIdx).trim());
            }
        }
        return classes;
    }


    private InfoflowAndroidConfiguration createConfiguration() {
        InfoflowAndroidConfiguration config = new InfoflowAndroidConfiguration();
        config.getAnalysisFileConfig().setTargetAPKFile(new File(apkPath));
        config.getAnalysisFileConfig().setAndroidPlatformDir(new File(platformsDir));
        if (sourceSinkFile != null) {
            config.getAnalysisFileConfig().setSourceSinkFile(new File(sourceSinkFile));
        }
        config.setCallgraphAlgorithm(InfoflowConfiguration.CallgraphAlgorithm.CHA);
        config.setCodeEliminationMode(InfoflowConfiguration.CodeEliminationMode.NoCodeElimination);
        config.setEnableArrayTracking(false);
        config.setEnableExceptionTracking(false);
        config.setEnableTypeChecking(false);
        config.setExcludeSootLibraryClasses(true);
        config.setIgnoreFlowsInSystemPackages(true);
        config.setDataFlowTimeout(300);
        return config;
    }


    private void loadSourceSinkSignatures() {
        if (sourceSinkFile == null) return;
        try {
            List<String> lines = Files.readAllLines(Paths.get(sourceSinkFile), StandardCharsets.UTF_8);
            for (String line : lines) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("%")) continue;
                int arrowIdx = line.indexOf(" -> ");
                if (arrowIdx > 0) {
                    String sig = line.substring(0, arrowIdx).trim();
                    String type = line.substring(arrowIdx + 4).trim();
                    if (sig.startsWith("<") && sig.endsWith(">")) {
                        if (type.equals("_SOURCE_")) sourceSigs.add(sig);
                        else if (type.equals("_SINK_")) sinkSigs.add(sig);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("ProgramSlicer: warning: could not read source/sink file: " + e.getMessage());
        }
    }


    private void writeOutput(Set<String> retained, Set<String> excludedClasses,
                             int totalMethods, int forwardCount, int backwardCount,
                             int retainedCount) throws IOException {
        Path outputPath = Paths.get(outputJsonPath);
        if (outputPath.getParent() != null) {
            Files.createDirectories(outputPath.getParent());
        }

        // Sort for deterministic output
        List<String> retainedList = new ArrayList<>(retained);
        Collections.sort(retainedList);
        List<String> excludedList = new ArrayList<>(excludedClasses);
        Collections.sort(excludedList);

        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        sb.append("  \"total_methods\": ").append(totalMethods).append(",\n");
        sb.append("  \"forward_reachable\": ").append(forwardCount).append(",\n");
        sb.append("  \"backward_reachable\": ").append(backwardCount).append(",\n");
        sb.append("  \"retained_methods\": ").append(retainedCount).append(",\n");
        sb.append("  \"retained_classes\": ").append(extractClasses(retained).size()).append(",\n");
        sb.append("  \"excluded_classes_count\": ").append(excludedClasses.size()).append(",\n");
        sb.append("  \"excluded_classes\": ");
        appendJsonArray(sb, excludedList, 50);  // limit to 50 for readability
        sb.append(",\n");
        sb.append("  \"retained_methods_list\": ");
        appendJsonArray(sb, retainedList, 100);  // limit to 100
        sb.append("\n}\n");

        Files.write(outputPath, sb.toString().getBytes(StandardCharsets.UTF_8));
        System.out.println("ProgramSlicer: wrote output to " + outputJsonPath);
    }


    private void writeEmptyOutput(String reason) throws IOException {
        Path outputPath = Paths.get(outputJsonPath);
        if (outputPath.getParent() != null) {
            Files.createDirectories(outputPath.getParent());
        }
        String json = "{\n  \"error\": \"" + jsonEscape(reason) + "\",\n"
            + "  \"total_methods\": 0,\n  \"retained_methods\": 0,\n"
            + "  \"excluded_classes\": []\n}\n";
        Files.write(outputPath, json.getBytes(StandardCharsets.UTF_8));
    }


    private void appendJsonArray(StringBuilder sb, List<String> items, int limit) {
        sb.append("[");
        int count = Math.min(items.size(), limit);
        for (int i = 0; i < count; i++) {
            sb.append(jsonEscape(items.get(i)));
            if (i < count - 1) sb.append(", ");
        }
        if (items.size() > limit) {
            sb.append(", ... (").append(items.size() - limit).append(" more)");
        }
        sb.append("]");
    }


    private static String jsonEscape(String s) {
        if (s == null) return "null";
        StringBuilder sb = new StringBuilder("\"");
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"':  sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                default:
                    if (c < 0x20) sb.append(String.format("\\u%04x", (int) c));
                    else sb.append(c);
            }
        }
        sb.append("\"");
        return sb.toString();
    }


    /** Helper: convert Iterator to Iterable for enhanced for-loop. */
    private static <T> Iterable<T> iteratorToIterable(Iterator<T> iter) {
        return () -> iter;
    }
}
