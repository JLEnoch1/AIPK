package defpackage;

import android.os.Process;
import android.util.Log;
import com.umeng.analytics.pro.bt;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.util.HashSet;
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
    */
    public static boolean a() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String line;
        if (c() || b()) {
            z = true;
        } else {
            String[] strArr = {"/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"};
            Process processExec = null;
            File file = null;
            int i = 0;
            while (true) {
                if (i >= 8) {
                    break;
                }
                File file2 = new File(strArr[i]);
                if (file2.exists()) {
                    StringBuilder sbA = ko4.a("checkRootFile = ");
                    sbA.append(file2.getPath());
                    Log.i(bt.aA, sbA.toString());
                    file = file2;
                    break;
                }
                i++;
                file = file2;
            }
            try {
                processExec = Runtime.getRuntime().exec("ls -l " + file.getPath());
                line = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine();
            } catch (IOException unused) {
                if (processExec != null) {
                }
                z5 = false;
                if (!z5) {
                }
                if (!z) {
                }
            } catch (Throwable th) {
                if (processExec != null) {
                    processExec.destroy();
                }
                throw th;
            }
            if (line != null && line.length() >= 4) {
                char cCharAt = line.charAt(3);
                Log.i(bt.aA, "flag = " + cCharAt);
                if (cCharAt == 's' || cCharAt == 'x') {
                    Runtime.getRuntime().exec("su ");
                    Log.i(bt.aA, "isCanExecute = " + cCharAt);
                    processExec.destroy();
                    z5 = true;
                    if (!z5 && !e()) {
                        z = false;
                    }
                }
            }
            processExec.destroy();
            z5 = false;
            if (!z5) {
                z = true;
            }
        }
        if (!z) {
            return false;
        }
        try {
            HashSet<String> hashSet = new HashSet();
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/maps"));
            while (true) {
                String line2 = bufferedReader.readLine();
                if (line2 == null) {
                    break;
                }
                if (line2.endsWith(".so") || line2.endsWith(".jar")) {
                    hashSet.add(line2.substring(line2.lastIndexOf(" ") + 1));
                }
            }
            bufferedReader.close();
            for (String str : hashSet) {
                if (str.contains("com.saurik.substrate")) {
                    Log.i(bt.aA, "Substrate shared object found: " + str);
                } else if (str.contains("XposedBridge.jar")) {
                    Log.i(bt.aA, "Xposed JAR found: " + str);
                }
                z2 = true;
            }
        } catch (Exception e) {
            Log.e(bt.aA, e.toString());
        }
        z2 = false;
        if (z2) {
            z4 = true;
        } else {
            try {
                throw new Exception("findhook");
            } catch (Exception e2) {
                int i2 = 0;
                for (StackTraceElement stackTraceElement : e2.getStackTrace()) {
                    if (stackTraceElement.getClassName().equals("com.android.internal.os.ZygoteInit") && (i2 = i2 + 1) == 2) {
                        Log.i(bt.aA, "Substrate is active on the device.");
                    } else if (stackTraceElement.getClassName().equals("com.saurik.substrate.MS$2") && stackTraceElement.getMethodName().equals("invoked")) {
                        Log.i(bt.aA, "A method on the stack trace has been hooked using Substrate.");
                    } else if (stackTraceElement.getClassName().equals("de.robv.android.xposed.XposedBridge") && stackTraceElement.getMethodName().equals("main")) {
                        Log.i(bt.aA, "Xposed is active on the device.");
                    } else if (stackTraceElement.getClassName().equals("de.robv.android.xposed.XposedBridge") && stackTraceElement.getMethodName().equals("handleHookedMethod")) {
                        Log.i(bt.aA, "A method on the stack trace has been hooked using Xposed.");
                    }
                    z3 = true;
                    break;
                }
                z3 = false;
                if (!z3 && !d()) {
                    z4 = false;
                }
            }
        }
        return !z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean b() throws Throwable {
        DataOutputStream dataOutputStream;
        Process process;
        DataOutputStream dataOutputStream2;
        Process process2 = null;
        dataOutputStream = null;
        DataOutputStream dataOutputStream3 = null;
        try {
            Process processExec = Runtime.getRuntime().exec("su");
            try {
                dataOutputStream2 = new DataOutputStream(processExec.getOutputStream());
            } catch (Exception e) {
                process = processExec;
                e = e;
            } catch (Throwable th) {
                th = th;
                dataOutputStream = null;
                process2 = processExec;
                dataOutputStream2 = dataOutputStream;
                processExec = process2;
                if (dataOutputStream2 != null) {
                }
                processExec.destroy();
                throw th;
            }
            try {
                dataOutputStream2.writeBytes("exit\n");
                dataOutputStream2.flush();
                if (processExec.waitFor() != 0) {
                    try {
                        dataOutputStream2.close();
                        processExec.destroy();
                    } catch (Exception unused) {
                    }
                    return false;
                }
                Log.i(bt.aA, "checkRootExecutable is true");
                try {
                    dataOutputStream2.close();
                    processExec.destroy();
                    return true;
                } catch (Exception unused2) {
                    return true;
                }
            } catch (Exception e2) {
                e = e2;
                dataOutputStream3 = dataOutputStream2;
                process = processExec;
                try {
                    Log.d("*** DEBUG ***", "Unexpected error - Here is what I know: " + e.getMessage());
                    if (dataOutputStream3 != null) {
                        try {
                            dataOutputStream3.close();
                        } catch (Exception unused3) {
                            return false;
                        }
                    }
                    process.destroy();
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    dataOutputStream = dataOutputStream3;
                    process2 = process;
                    dataOutputStream2 = dataOutputStream;
                    processExec = process2;
                    if (dataOutputStream2 != null) {
                        try {
                            dataOutputStream2.close();
                        } catch (Exception unused4) {
                            throw th;
                        }
                    }
                    processExec.destroy();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                if (dataOutputStream2 != null) {
                }
                processExec.destroy();
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            process = null;
        } catch (Throwable th4) {
            th = th4;
            dataOutputStream = null;
        }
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
