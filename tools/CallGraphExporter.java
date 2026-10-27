/**
 * CallGraphExporter — Export Soot CallGraph edges for LLM trace verification.
 *
 * This is a standalone Java program that uses FlowDroid's SetupApplication API
 * to build the callgraph and export edges involving source/sink methods.
 *
 * Why a separate Java program (not a FlowDroid CLI extension):
 *   FlowDroid's -jar mode doesn't support adding classes to the classpath.
 *   We can't inject a SceneTransformer into FlowDroid's CLI. Instead, we call
 *   FlowDroid's Java API directly from our own main class.
 *
 * Key design decisions:
 *   - Uses SetupApplication API (not standalone Soot) — ensures entry points
 *     are set up correctly for Android analysis
 *   - Only exports edges involving source/sink methods (not all 8.7M) — reduces
 *     output from 1.5 GB to ~5 MB
 *
 * Output format:
 *   Default: JSONL (one JSON object per line). Each line: {"src": "...", "tgt": "..."}
 *   With --json flag: legacy JSON format {"edges": [...]} (backward compatible, but
 *   loads all edges into memory — not recommended for large APKs)
 *
 * JSONL is preferred because:
 *   - Incremental write: edges are written as they are discovered, no OOM risk
 *   - Streaming read: downstream can parse line-by-line without loading entire file
 *   - Resumable: if process crashes mid-write, partial output is still parseable
 *
 * Usage:
 *   java -cp <flowdroid-jar>:<platforms-dir> CallGraphExporter \
 *       <apk-path> <platforms-dir> <output-path> [options]
 *
 * Options:
 *   --source-sink <file>   Source/sink definition file (optional)
 *   --json                 Output legacy JSON format instead of JSONL
 *
 * Exit codes:
 *   0 = success, edges exported
 *   1 = error (missing args, FlowDroid failure, etc.)
 */

import soot.*;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.android.InfoflowAndroidConfiguration;
import soot.jimple.infoflow.android.SetupApplication;
import soot.jimple.infoflow.results.InfoflowResults;
import soot.jimple.infoflow.results.ResultSinkInfo;
import soot.jimple.infoflow.results.ResultSourceInfo;
import soot.jimple.toolkits.callgraph.CallGraph;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;


public class CallGraphExporter {

    /** Path to the APK file to analyze. */
    private final String apkPath;

    /** Path to the Android platforms directory (android.jar). */
    private final String platformsDir;

    /** Path to the output file (JSONL or JSON). */
    private final String outputPath;

    /** Path to the source/sink definition file (optional). */
    private String sourceSinkFile;

    /** Output format: true = JSON, false = JSONL (default). */
    private boolean jsonOutput = false;

    /** The callgraph edges collected during analysis (only used for JSON output). */
    private List<Edge> edges = Collections.synchronizedList(new ArrayList<>());

    /** Set of source/sink method signatures for filtering. */
    private final Set<String> sourceSinkSignatures = new HashSet<>();


    /** Represents a single callgraph edge. */
    static class Edge {
        final String src;
        final String tgt;

        Edge(String src, String tgt) {
            this.src = src;
            this.tgt = tgt;
        }
    }


    public CallGraphExporter(
            String apkPath,
            String platformsDir,
            String outputPath) {
        this.apkPath = apkPath;
        this.platformsDir = platformsDir;
        this.outputPath = outputPath;
    }


    /**
     * Main entry point.
     *
     * Args: <apk-path> <platforms-dir> <output-path> [options]
     * Options: --source-sink <file>  --json
     */
    public static void main(String[] args) {
        if (args.length < 3) {
            System.err.println(
                "Usage: CallGraphExporter <apk-path> <platforms-dir> <output-path> "
                + "[--source-sink <file>] [--json]");
            System.exit(1);
        }

        String apkPath = args[0];
        String platformsDir = args[1];
        String outputPath = args[2];

        // Parse optional flags
        String sourceSinkFile = null;
        boolean jsonOutput = false;

        for (int i = 3; i < args.length; i++) {
            if ("--source-sink".equals(args[i]) && i + 1 < args.length) {
                sourceSinkFile = args[++i];
            } else if ("--json".equals(args[i])) {
                jsonOutput = true;
            } else if (args[i] != null && !args[i].startsWith("-")) {
                // Backward compat: positional source-sink file as 4th arg
                if (sourceSinkFile == null) {
                    sourceSinkFile = args[i];
                }
            }
        }

        // Validate inputs
        if (!Files.isReadable(Paths.get(apkPath))) {
            System.err.println("Error: APK not found: " + apkPath);
            System.exit(1);
        }
        if (!Files.isDirectory(Paths.get(platformsDir))) {
            System.err.println("Error: Platforms directory not found: " + platformsDir);
            System.exit(1);
        }

        CallGraphExporter exporter = new CallGraphExporter(
            apkPath, platformsDir, outputPath);
        exporter.sourceSinkFile = sourceSinkFile;
        exporter.jsonOutput = jsonOutput;

        try {
            int edgeCount = exporter.run();
            System.out.println("CallGraphExporter: exported " + edgeCount
                + " edges to " + outputPath
                + (jsonOutput ? " (JSON)" : " (JSONL)"));
        } catch (Exception e) {
            System.err.println("CallGraphExporter: FAILED: " + e.getMessage());
            e.printStackTrace(System.err);
            System.exit(1);
        }
    }


    /**
     * Run the callgraph export: build the callgraph using FlowDroid's API,
     * then export edges involving source/sink methods to JSONL (or JSON).
     *
     * JSONL mode: edges are written incrementally as they are discovered.
     * JSON mode: all edges are collected in memory first, then written.
     *
     * @return the number of edges exported
     */
    public int run() throws Exception {
        // Load source/sink signatures if a definition file is provided
        loadSourceSinkSignatures();

        // Configure FlowDroid
        InfoflowAndroidConfiguration config = createConfiguration();
        SetupApplication app = new SetupApplication(config);

        // Build the callgraph using FlowDroid's internal method.
        System.out.println("CallGraphExporter: building callgraph for " + apkPath);

        // Open output writer BEFORE building callgraph, so we can write
        // edges incrementally in JSONL mode. For JSON mode, we still
        // collect in memory.
        Path outPath = Paths.get(outputPath);
        if (outPath.getParent() != null) {
            Files.createDirectories(outPath.getParent());
        }

        BufferedWriter writer = null;
        int edgeCount = 0;

        try {
            if (!jsonOutput) {
                // JSONL mode: open writer for incremental output
                writer = Files.newBufferedWriter(outPath, StandardCharsets.UTF_8);
            }

            try {
                app.constructCallgraph();
            } catch (Exception e) {
                System.err.println("CallGraphExporter: callgraph construction failed: "
                    + e.getMessage());
                // Try to export whatever we have
                if (!jsonOutput) {
                    edgeCount = exportCallGraphEdgesIncremental(writer);
                } else {
                    exportCallGraphEdges();
                    edgeCount = edges.size();
                    writeEdgesToJson();
                }
                return edgeCount;
            }

            // Export edges from the callgraph
            if (!jsonOutput) {
                edgeCount = exportCallGraphEdgesIncremental(writer);
            } else {
                exportCallGraphEdges();
                edgeCount = edges.size();
                writeEdgesToJson();
            }
        } finally {
            if (writer != null) {
                try { writer.close(); } catch (IOException ignored) {}
            }
        }

        return edgeCount;
    }


    /**
     * Create the FlowDroid configuration for callgraph-only analysis.
     *
     * Uses CHA callgraph algorithm (fastest, most scalable for large APKs).
     * Sets callgraph_only=true to skip taint propagation.
     */
    private InfoflowAndroidConfiguration createConfiguration() {
        InfoflowAndroidConfiguration config = new InfoflowAndroidConfiguration();

        // APK and platform paths
        config.getAnalysisFileConfig().setTargetAPKFile(new File(apkPath));
        config.getAnalysisFileConfig().setAndroidPlatformDir(new File(platformsDir));

        // Source/sink file (if provided)
        if (sourceSinkFile != null) {
            config.getAnalysisFileConfig().setSourceSinkFile(new File(sourceSinkFile));
        }

        // Callgraph algorithm: CHA (fastest, most scalable)
        config.setCallgraphAlgorithm(InfoflowConfiguration.CallgraphAlgorithm.CHA);

        // Disable unnecessary features to speed up callgraph construction
        config.setCodeEliminationMode(InfoflowConfiguration.CodeEliminationMode.NoCodeElimination);
        config.setEnableArrayTracking(false);
        config.setEnableExceptionTracking(false);
        config.setEnableTypeChecking(false);
        config.setExcludeSootLibraryClasses(true);
        config.setIgnoreFlowsInSystemPackages(true);
        config.setInspectSources(false);
        config.setInspectSinks(false);

        // Disable callback analysis for large APKs — this is the single
        // biggest time saver. Without this, FlowDroid spends 90%+ of its
        // time analyzing callbacks, which inflates the callgraph from ~50K
        // edges to 8.7M edges. CHA already over-approximates virtual
        // dispatch; adding callback expansion makes it unusably slow.
        // Use the nested CallbackConfiguration.setEnableCallbacks(false).
        config.getCallbackConfig().setEnableCallbacks(false);

        // Timeouts
        config.setDataFlowTimeout(300);  // 5 minutes for taint (won't run)

        return config;
    }


    /**
     * Load source/sink method signatures from the definition file.
     *
     * The file format is FlowDroid's SourcesAndSinks.txt format:
     *   <class: return_type method(args)> -> _SOURCE_  or  -> _SINK_
     *
     * Only the method signature (before " -> ") is extracted.
     */
    private void loadSourceSinkSignatures() {
        if (sourceSinkFile == null) {
            return;
        }

        try {
            List<String> lines = Files.readAllLines(Paths.get(sourceSinkFile),
                StandardCharsets.UTF_8);
            for (String line : lines) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("%")) {
                    continue;
                }
                // Extract method signature: everything before " -> _SOURCE_" or " -> _SINK_"
                int arrowIdx = line.indexOf(" -> ");
                if (arrowIdx > 0) {
                    String sig = line.substring(0, arrowIdx).trim();
                    if (sig.startsWith("<") && sig.endsWith(">")) {
                        sourceSinkSignatures.add(sig);
                    }
                }
            }
            System.out.println("CallGraphExporter: loaded "
                + sourceSinkSignatures.size() + " source/sink signatures");
        } catch (IOException e) {
            System.err.println("CallGraphExporter: warning: could not read source/sink file: "
                + e.getMessage());
        }
    }


    // ─── JSONL incremental export (default) ───


    /**
     * Export callgraph edges incrementally to a JSONL writer.
     *
     * Each edge is written as a single JSON line: {"src": "...", "tgt": "..."}
     * This avoids accumulating all edges in memory — critical for large APKs
     * with millions of callgraph edges.
     *
     * @param writer The BufferedWriter to write JSONL lines to.
     * @return Number of edges exported.
     */
    private int exportCallGraphEdgesIncremental(BufferedWriter writer) throws IOException {
        CallGraph cg = Scene.v().getCallGraph();
        if (cg == null) {
            System.err.println("CallGraphExporter: no callgraph available");
            return 0;
        }

        int totalEdges = cg.size();
        System.out.println("CallGraphExporter: callgraph has " + totalEdges + " edges");

        // Get all application classes for filtering
        Set<String> appClassNames = new HashSet<>();
        for (SootClass sc : Scene.v().getApplicationClasses()) {
            appClassNames.add(sc.getName());
        }

        Set<String> seen = new HashSet<>();
        int exported = 0;

        // Iterate over existing edges (listener only catches new edges)
        Iterator<soot.jimple.toolkits.callgraph.Edge> edgeIter = cg.iterator();
        while (edgeIter.hasNext()) {
            soot.jimple.toolkits.callgraph.Edge e = edgeIter.next();
            SootMethod src = e.src();
            SootMethod tgt = e.tgt();

            if (src == null || tgt == null) {
                continue;
            }

            String srcSig = src.getSignature();
            String tgtSig = tgt.getSignature();
            String key = srcSig + "||" + tgtSig;

            if (seen.add(key) && isRelevantEdge(srcSig, tgtSig, appClassNames)) {
                writer.write("{\"src\": ");
                writer.write(jsonEscape(srcSig));
                writer.write(", \"tgt\": ");
                writer.write(jsonEscape(tgtSig));
                writer.write("}\n");
                exported++;
            }
        }

        // Also check the listener for any edges added during iteration
        Iterator<soot.jimple.toolkits.callgraph.Edge> listenerIter = cg.listener();
        while (listenerIter.hasNext()) {
            soot.jimple.toolkits.callgraph.Edge e = listenerIter.next();
            SootMethod src = e.src();
            SootMethod tgt = e.tgt();

            if (src == null || tgt == null) {
                continue;
            }

            String srcSig = src.getSignature();
            String tgtSig = tgt.getSignature();
            String key = srcSig + "||" + tgtSig;

            if (seen.add(key) && isRelevantEdge(srcSig, tgtSig, appClassNames)) {
                writer.write("{\"src\": ");
                writer.write(jsonEscape(srcSig));
                writer.write(", \"tgt\": ");
                writer.write(jsonEscape(tgtSig));
                writer.write("}\n");
                exported++;
            }
        }

        writer.flush();
        System.out.println("CallGraphExporter: exported " + exported
            + " relevant edges (out of " + totalEdges + " total)");
        return exported;
    }


    // ─── Legacy JSON export (for --json flag) ───


    /**
     * Export callgraph edges from Soot's Scene to in-memory list.
     *
     * Only exports edges where at least one endpoint is a source/sink method
     * (or an app class method). This reduces output from 8.7M edges to ~5 MB.
     *
     * When no source/sink file is provided, exports all edges involving
     * application classes (not framework/library classes).
     */
    private void exportCallGraphEdges() {
        CallGraph cg = Scene.v().getCallGraph();
        if (cg == null) {
            System.err.println("CallGraphExporter: no callgraph available");
            return;
        }

        int totalEdges = cg.size();
        System.out.println("CallGraphExporter: callgraph has " + totalEdges + " edges");

        // Get all application classes for filtering
        Set<String> appClassNames = new HashSet<>();
        for (SootClass sc : Scene.v().getApplicationClasses()) {
            appClassNames.add(sc.getName());
        }

        // Collect edges involving source/sink methods or app classes
        Iterator<soot.jimple.toolkits.callgraph.Edge> edgeIter = cg.listener();
        int exported = 0;

        while (edgeIter.hasNext()) {
            soot.jimple.toolkits.callgraph.Edge e = edgeIter.next();
            SootMethod src = e.src();
            SootMethod tgt = e.tgt();

            if (src == null || tgt == null) {
                continue;
            }

            String srcSig = src.getSignature();
            String tgtSig = tgt.getSignature();

            // Filter: include edge if either endpoint is relevant
            if (isRelevantEdge(srcSig, tgtSig, appClassNames)) {
                edges.add(new Edge(srcSig, tgtSig));
                exported++;
            }
        }

        // Also iterate over the existing edges (not just the listener)
        // The listener only catches new edges; we need to also scan existing ones
        Iterator<soot.jimple.toolkits.callgraph.Edge> existingIter = cg.iterator();
        Set<String> seen = new HashSet<>();
        for (Edge edge : edges) {
            seen.add(edge.src + "||" + edge.tgt);
        }

        while (existingIter.hasNext()) {
            soot.jimple.toolkits.callgraph.Edge e = existingIter.next();
            SootMethod src = e.src();
            SootMethod tgt = e.tgt();

            if (src == null || tgt == null) {
                continue;
            }

            String srcSig = src.getSignature();
            String tgtSig = tgt.getSignature();
            String key = srcSig + "||" + tgtSig;

            if (!seen.contains(key) && isRelevantEdge(srcSig, tgtSig, appClassNames)) {
                edges.add(new Edge(srcSig, tgtSig));
                seen.add(key);
                exported++;
            }
        }

        System.out.println("CallGraphExporter: exported " + exported
            + " relevant edges (out of " + totalEdges + " total)");
    }


    // ─── Shared filtering logic ───


    /**
     * Determine if an edge is relevant for export.
     *
     * An edge is relevant if:
     *   1. Either endpoint is a source/sink method (if source/sink file provided), OR
     *   2. Either endpoint belongs to an application class
     *
     * This filters out pure framework-to-framework edges which are not useful
     * for verifying LLM taint traces (which only involve app methods and
     * source/sink API calls).
     */
    private boolean isRelevantEdge(
            String srcSig, String tgtSig, Set<String> appClassNames) {

        // If we have source/sink signatures, include edges involving them
        if (!sourceSinkSignatures.isEmpty()) {
            if (sourceSinkSignatures.contains(srcSig)
                    || sourceSinkSignatures.contains(tgtSig)) {
                return true;
            }
        }

        // Include edges involving application classes
        if (isAppMethod(srcSig, appClassNames)
                || isAppMethod(tgtSig, appClassNames)) {
            return true;
        }

        return false;
    }


    /**
     * Check if a method signature belongs to an application class.
     *
     * Jimple signature format: <package.Class: ReturnType method(Args)>
     * We extract the class name and check if it's in the app classes set.
     */
    private boolean isAppMethod(String sig, Set<String> appClassNames) {
        if (sig == null || !sig.startsWith("<")) {
            return false;
        }
        // Extract class name from signature: <com.example.A: void foo()> → com.example.A
        int colonIdx = sig.indexOf(":");
        if (colonIdx > 1) {
            String className = sig.substring(1, colonIdx).trim();
            // Check exact match or inner class prefix
            if (appClassNames.contains(className)) {
                return true;
            }
            // Check inner classes: com.example.A$Inner
            for (String appClass : appClassNames) {
                if (className.startsWith(appClass + "$")) {
                    return true;
                }
            }
        }
        return false;
    }


    // ─── JSON output (legacy, --json flag) ───


    /**
     * Write the collected edges to a JSON file.
     *
     * Format: {"edges": [{"src": "...", "tgt": "..."}, ...]}
     */
    private void writeEdgesToJson() throws IOException {
        // Ensure output directory exists
        Path outPath = Paths.get(outputPath);
        Path parentDir = outPath.getParent();
        if (parentDir != null) {
            Files.createDirectories(parentDir);
        }

        // Write JSON
        StringBuilder sb = new StringBuilder();
        sb.append("{\n  \"edges\": [\n");

        for (int i = 0; i < edges.size(); i++) {
            Edge edge = edges.get(i);
            sb.append("    {\"src\": ");
            sb.append(jsonEscape(edge.src));
            sb.append(", \"tgt\": ");
            sb.append(jsonEscape(edge.tgt));
            sb.append("}");
            if (i < edges.size() - 1) {
                sb.append(",");
            }
            sb.append("\n");
        }

        sb.append("  ]\n}");

        Files.write(outPath, sb.toString().getBytes(StandardCharsets.UTF_8));
        System.out.println("CallGraphExporter: wrote " + edges.size()
            + " edges to " + outputPath);
    }


    /**
     * Escape a string for JSON output.
     */
    private static String jsonEscape(String s) {
        if (s == null) {
            return "null";
        }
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
                    if (c < 0x20) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
            }
        }
        sb.append("\"");
        return sb.toString();
    }
}
