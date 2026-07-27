package defpackage;

import android.util.Log;
import com.umeng.analytics.pro.bt;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class i25 {
    /* JADX WARN: Removed duplicated region for block: B:100:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a() {
        /*
            Method dump skipped, instruction units count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i25.a():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean b() throws java.lang.Throwable {
        /*
            r0 = 0
            r1 = 0
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            java.lang.String r3 = "su"
            java.lang.Process r2 = r2.exec(r3)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            java.io.DataOutputStream r3 = new java.io.DataOutputStream     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L46
            java.io.OutputStream r4 = r2.getOutputStream()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L46
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L46
            java.lang.String r1 = "exit\n"
            r3.writeBytes(r1)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L3b
            r3.flush()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L3b
            int r1 = r2.waitFor()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L3b
            if (r1 != 0) goto L34
            java.lang.String r1 = "i"
            java.lang.String r4 = "checkRootExecutable is true"
            android.util.Log.i(r1, r4)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L3b
            r3.close()     // Catch: java.lang.Exception -> L30
            r2.destroy()     // Catch: java.lang.Exception -> L30
        L30:
            r0 = 1
            return r0
        L32:
            r0 = move-exception
            goto L78
        L34:
            r3.close()     // Catch: java.lang.Exception -> L3a
            r2.destroy()     // Catch: java.lang.Exception -> L3a
        L3a:
            return r0
        L3b:
            r1 = move-exception
            r7 = r2
            r2 = r1
            r1 = r3
            r3 = r7
            goto L50
        L41:
            r0 = move-exception
            r7 = r2
            r2 = r1
            r1 = r7
            goto L76
        L46:
            r3 = move-exception
            r7 = r3
            r3 = r2
            r2 = r7
            goto L50
        L4b:
            r0 = move-exception
            r2 = r1
            goto L76
        L4e:
            r2 = move-exception
            r3 = r1
        L50:
            java.lang.String r4 = "*** DEBUG ***"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L73
            r5.<init>()     // Catch: java.lang.Throwable -> L73
            java.lang.String r6 = "Unexpected error - Here is what I know: "
            r5.append(r6)     // Catch: java.lang.Throwable -> L73
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> L73
            r5.append(r2)     // Catch: java.lang.Throwable -> L73
            java.lang.String r2 = r5.toString()     // Catch: java.lang.Throwable -> L73
            android.util.Log.d(r4, r2)     // Catch: java.lang.Throwable -> L73
            if (r1 == 0) goto L6f
            r1.close()     // Catch: java.lang.Exception -> L72
        L6f:
            r3.destroy()     // Catch: java.lang.Exception -> L72
        L72:
            return r0
        L73:
            r0 = move-exception
            r2 = r1
            r1 = r3
        L76:
            r3 = r2
            r2 = r1
        L78:
            if (r3 == 0) goto L7d
            r3.close()     // Catch: java.lang.Exception -> L80
        L7d:
            r2.destroy()     // Catch: java.lang.Exception -> L80
        L80:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i25.b():boolean");
    }

    public static boolean c() {
        try {
            z = new File("/system/bin/su").exists() || new File("/system/xbin/su").exists();
            Log.i(bt.aA, "_isRoot = " + new File("/system/bin/su").exists() + ", " + new File("/system/xbin/su").exists());
        } catch (Exception unused) {
        }
        return z;
    }

    public static boolean d() {
        try {
            Class<?> cls = Class.forName("de.robv.android.xposed.XposedHelpers");
            Field declaredField = cls.getClass().getDeclaredField("methodCache");
            declaredField.setAccessible(true);
            Set setKeySet = ((Map) declaredField.get(cls)).keySet();
            if (setKeySet.isEmpty()) {
                return false;
            }
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                String lowerCase = it.next().toString().toLowerCase();
                if (lowerCase.contains("camera") || lowerCase.contains("onPreviewFrame") || lowerCase.contains("setPreviewCallback")) {
                    Log.i(bt.aA, "checkHook camera api method found");
                    return true;
                }
            }
            return false;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return false;
        }
    }

    public static boolean e() {
        Process processExec;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"which", "su"});
        } catch (Throwable unused) {
            processExec = null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            if (bufferedReader.readLine() == null) {
                processExec.destroy();
                return false;
            }
            Log.i(bt.aA, "checkSuFile = " + bufferedReader.readLine());
            processExec.destroy();
            return true;
        } catch (Throwable unused2) {
            if (processExec != null) {
                processExec.destroy();
            }
            return false;
        }
    }
}
