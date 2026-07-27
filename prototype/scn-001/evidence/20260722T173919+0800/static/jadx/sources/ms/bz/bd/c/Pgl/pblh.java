package ms.bz.bd.c.Pgl;

import android.text.TextUtils;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileReader;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class pblh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24355a = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "d5091b", new byte[]{69, 37, 76, 78, 11, 102, 116, 27, 115});

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f24356b = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "7b0627", new byte[]{ei.l, 97, 81, 70, 26, Framer.ENTER_FRAME_PREFIX, 38, 70});

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f24357c = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "7a875a", new byte[]{0, 102, 74, 87, 31, 100, Framer.STDOUT_FRAME_PREFIX, 83});
    private static final String d = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "4248f2", new byte[]{53, 51});
    private static final String e = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "b3baeb", new byte[]{123, 38});
    private static final String f = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "da47ac", new byte[]{115, 119});
    private static final String g = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "136059", new byte[]{Framer.STDIN_FRAME_PREFIX, 48, 93});
    private static final String h = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "53231e", new byte[]{41, 56, 79});
    private static final String i = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "9091ce", new byte[]{43, 61, 88, 64});
    private static final FileFilter j = new pgla();

    final class pgla implements FileFilter {
        pgla() {
        }

        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            return Pattern.matches((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "60064c", new byte[]{36, 34, 86, 121, 91, 57, 108, 44}), file.getName());
        }
    }

    private static int a() {
        try {
            return new File((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "53512a", new byte[]{107, 34, Framer.STDIN_REQUEST_FRAME_PREFIX, 86, 66, 114, 51, 4, 109, 98, Framer.ENTER_FRAME_PREFIX, 34, 9, 86, 20, 101, 34, 23, 105, 46, 39, Framer.ENTER_FRAME_PREFIX, 83, 10})).listFiles(j).length;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static String b() {
        String str;
        String str2;
        JSONObject jSONObject = new JSONObject();
        try {
            HashMap<String, String> mapD = d();
            jSONObject.put(i, a());
            String str3 = null;
            try {
                str = mapD.get(f24355a);
            } catch (Throwable unused) {
                str = null;
            }
            jSONObject.put(d, str == null ? "" : str.trim());
            try {
                str2 = mapD.get(f24356b);
            } catch (Throwable unused2) {
                str2 = null;
            }
            jSONObject.put(e, str2 == null ? "" : str2.trim());
            jSONObject.put(g, c((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "932a51", new byte[]{103, 34, 88, 6, 69, 34, 63, 4, 106, Framer.STDERR_FRAME_PREFIX, Framer.STDIN_FRAME_PREFIX, 34, ei.l, 6, 19, 53, 46, 23, 110, 126, 43, Framer.ENTER_FRAME_PREFIX, 84, 90, 9, 54, 47, 66, 44, Framer.STDERR_FRAME_PREFIX, 56, 36, 71, 7, ei.m, 55, 117, 17, 115, 36, Framer.ENTER_FRAME_PREFIX, 63, 71, 26, 53, 43, 59, 10, 92, 55, 58, 52, 80})));
            jSONObject.put(h, c((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "81a9e0", new byte[]{102, 32, 11, 94, 21, 35, 62, 6, 57, 106, 44, 32, 93, 94, 67, 52, 47, 21, 61, 38, 42, 35, 7, 2, 89, 55, 46, 64, 127, 106, 57, 38, 20, Framer.STDIN_REQUEST_FRAME_PREFIX, Framer.STDIN_REQUEST_FRAME_PREFIX, 54, 116, 19, 32, 124, 32, 61, 20, 66, 101, 42, Framer.STDERR_FRAME_PREFIX, 30, ei.m, 111, 59, 54, 3})));
            try {
                str3 = mapD.get(f24357c);
            } catch (Throwable unused3) {
            }
            jSONObject.put(f, str3 == null ? "" : str3.trim());
        } catch (Throwable unused4) {
        }
        String string = jSONObject.toString();
        return TextUtils.isEmpty(string) ? (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "672691", new byte[]{60, 40}) : string.trim();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String c(java.lang.String r10) {
        /*
            r0 = 0
            r1 = 1
            r2 = 0
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L3a
            r3.<init>(r10)     // Catch: java.lang.Throwable -> L3a
            boolean r10 = r3.exists()     // Catch: java.lang.Throwable -> L3a
            if (r10 != 0) goto L23
            r4 = 16777217(0x1000001, float:2.350989E-38)
            r5 = 0
            r6 = 0
            java.lang.String r8 = "7d202f"
            byte[] r9 = new byte[r1]     // Catch: java.lang.Throwable -> L3a
            r10 = 118(0x76, float:1.65E-43)
            r9[r0] = r10     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r10 = com.volcengine.mobsecBiz.matrix.pgla.a(r4, r5, r6, r8, r9)     // Catch: java.lang.Throwable -> L3a
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Throwable -> L3a
            return r10
        L23:
            java.io.FileReader r10 = new java.io.FileReader     // Catch: java.lang.Throwable -> L3a
            r10.<init>(r3)     // Catch: java.lang.Throwable -> L3a
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L37
            r3.<init>(r10)     // Catch: java.lang.Throwable -> L37
            java.lang.String r2 = r3.readLine()     // Catch: java.lang.Throwable -> L35
            r3.close()     // Catch: java.lang.Throwable -> L46
            goto L46
        L35:
            goto L3d
        L37:
            r3 = r2
            goto L3d
        L3a:
            r10 = r2
            r3 = r10
        L3d:
            if (r3 == 0) goto L44
            r3.close()     // Catch: java.lang.Throwable -> L43
            goto L44
        L43:
        L44:
            if (r10 == 0) goto L4b
        L46:
            r10.close()     // Catch: java.lang.Throwable -> L4a
            goto L4b
        L4a:
        L4b:
            if (r2 != 0) goto L62
            byte[] r8 = new byte[r1]
            r10 = 112(0x70, float:1.57E-43)
            r8[r0] = r10
            r3 = 16777217(0x1000001, float:2.350989E-38)
            r4 = 0
            r5 = 0
            java.lang.String r7 = "17fbff"
            java.lang.Object r10 = com.volcengine.mobsecBiz.matrix.pgla.a(r3, r4, r5, r7, r8)
            java.lang.String r10 = (java.lang.String) r10
            return r10
        L62:
            java.lang.String r10 = r2.trim()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bz.bd.c.Pgl.pblh.c(java.lang.String):java.lang.String");
    }

    private static HashMap<String, String> d() {
        FileReader fileReader;
        HashMap<String, String> map = new HashMap<>();
        BufferedReader bufferedReader = null;
        try {
            fileReader = new FileReader((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "97b2d1", new byte[]{103, 37, 3, 73, 88, 105, 57, 6, 38, 107, 38, 51, 30}));
            try {
                BufferedReader bufferedReader2 = new BufferedReader(fileReader);
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            try {
                                break;
                            } catch (Throwable unused) {
                            }
                        } else {
                            String[] strArrSplit = line.split((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "69fbe5", new byte[]{125}), 2);
                            if (strArrSplit.length >= 2) {
                                String strTrim = strArrSplit[0].trim();
                                String strTrim2 = strArrSplit[1].trim();
                                if (map.get(strTrim) == null) {
                                    map.put(strTrim, strTrim2);
                                }
                            }
                        }
                    } catch (Throwable unused2) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused3) {
                            }
                        }
                        if (fileReader != null) {
                        }
                        return map;
                    }
                }
                bufferedReader2.close();
            } catch (Throwable unused4) {
            }
        } catch (Throwable unused5) {
            fileReader = null;
        }
        try {
            fileReader.close();
        } catch (Throwable unused6) {
        }
        return map;
    }
}
