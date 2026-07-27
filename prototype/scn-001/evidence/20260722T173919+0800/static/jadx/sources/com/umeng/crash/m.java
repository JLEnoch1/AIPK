package com.umeng.crash;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Debug;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.system.Os;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.umcrash.UMCrash;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f18883a = {"/data/local/su", "/data/local/bin/su", "/data/local/xbin/su", "/system/xbin/su", "/system/bin/su", "/system/bin/.ext/su", "/system/bin/failsafe/su", "/system/sd/xbin/su", "/system/usr/we-need-root/su", "/sbin/su", "/su/bin/su"};

    static String a(Context context) {
        return UMFrUtils.getCurrentProcessName(context);
    }

    static String b(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            Field declaredField = ApplicationInfo.class.getDeclaredField("primaryCpuAbi");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(applicationInfo);
            return obj instanceof String ? (String) obj : "";
        } catch (Throwable th) {
            UCrash.a().a("UCrash.Utils", "get primary cpu abi failed", th);
            return "";
        }
    }

    static String c(Context context) {
        return UMUtils.getAppkey(context);
    }

    static String d(Context context) {
        return DeviceConfig.getAppVersionName(context);
    }

    static String e(Context context) {
        return DeviceConfig.getAppVersionCode(context);
    }

    static String f() {
        BufferedReader bufferedReader;
        StringBuilder sb = new StringBuilder();
        sb.append("meminfo:\n");
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 1024);
            int i = 0;
            do {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line.trim());
                    sb.append("\n");
                    i++;
                } catch (Throwable unused) {
                }
            } while (i < 500);
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        k.a(bufferedReader);
        sb.append("\n");
        return sb.toString();
    }

    static String g() {
        BufferedReader bufferedReader;
        StringBuilder sb = new StringBuilder();
        sb.append("limits:\n");
        try {
            int i = 0;
            bufferedReader = new BufferedReader(new FileReader(String.format(Locale.US, "/proc/%d/limits", Integer.valueOf(Process.myPid()))), 1024);
            do {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line.trim());
                    sb.append("\n");
                    i++;
                } catch (Throwable unused) {
                }
            } while (i < 100);
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        k.a(bufferedReader);
        sb.append("\n");
        return sb.toString();
    }

    static String h() {
        BufferedReader bufferedReader;
        StringBuilder sb = new StringBuilder();
        sb.append("status:\n");
        try {
            int i = 0;
            bufferedReader = new BufferedReader(new FileReader(String.format(Locale.US, "/proc/%d/status", Integer.valueOf(Process.myPid()))), 1024);
            do {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line.trim());
                    sb.append("\n");
                    i++;
                } catch (Throwable unused) {
                }
            } while (i < 200);
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        k.a(bufferedReader);
        sb.append("\n");
        return sb.toString();
    }

    static String i() {
        StringBuilder sb = new StringBuilder();
        Map<String, String> mapB = c.a().b();
        String strRemove = mapB.remove(UMCrash.KEY_HEADER_APPKEY);
        if (TextUtils.isEmpty(strRemove)) {
            strRemove = UMUtils.getAppkey(UMGlobalContext.getAppContext());
        }
        sb.append("um_app_key: ");
        sb.append(strRemove);
        sb.append("\n");
        for (Map.Entry<String, String> entry : mapB.entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                String value = entry.getValue();
                if (value == null) {
                    value = "";
                }
                sb.append(key);
                sb.append(": ");
                sb.append(value);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    static String j() {
        try {
            Intent intentRegisterReceiver = UMGlobalContext.getAppContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver == null) {
                return "null\n";
            }
            int intExtra = intentRegisterReceiver.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, -1);
            int intExtra2 = intentRegisterReceiver.getIntExtra("voltage", -1);
            int intExtra3 = intentRegisterReceiver.getIntExtra("temperature", -1);
            int intExtra4 = intentRegisterReceiver.getIntExtra("status", -1);
            int i = 0;
            int i2 = intExtra4 == 1 ? -1 : intExtra4 == 2 ? 1 : intExtra4 == 5 ? 2 : 0;
            int intExtra5 = intentRegisterReceiver.getIntExtra("plugged", -1);
            if (intExtra5 == 1) {
                i = 1;
            } else if (intExtra5 == 2) {
                i = 2;
            }
            return "battery info:\nlevel: " + intExtra + "\nscale: " + intentRegisterReceiver.getIntExtra("scale", -1) + "\nhealth: " + intentRegisterReceiver.getIntExtra("health", -1) + "\npluged: " + i + "\nstatus: " + i2 + "\nvoltage: " + intExtra2 + "\ntemperature: " + intExtra3 + "\ntechnology: " + intentRegisterReceiver.getStringExtra("technology") + "\n";
        } catch (Throwable th) {
            UCrash.a().a("UCrash.Utils", "getBatteryInfo", th);
            return "null\n";
        }
    }

    static String k() {
        try {
            return c(UMGlobalContext.getAppContext().getFilesDir().getParent());
        } catch (Throwable th) {
            UCrash.a().a("UCrash.Utils", "getDiskInfo", th);
            return "\n";
        }
    }

    public static String l() {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return mainLooper.getThread().getName();
        }
        return null;
    }

    public static String m() {
        return String.format(Locale.US, "device status:\nhas root: %s\nbuild tags: %s\n", Boolean.valueOf(n()), Build.TAGS);
    }

    private static boolean n() {
        try {
            for (String str : f18883a) {
                if (new File(str).exists()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    private static String o() {
        String strA;
        if (!TextUtils.isEmpty(a("ro.miui.ui.version.name", ""))) {
            try {
                strA = a("ro.product.marketname", "");
                try {
                    if (TextUtils.isEmpty(strA)) {
                        strA = a("ro.product.model", "");
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                strA = "";
            }
        } else {
            strA = null;
        }
        if (TextUtils.isEmpty(strA)) {
            strA = Build.MODEL;
        }
        return strA == null ? "" : strA;
    }

    private static String p() {
        String str;
        String str2;
        BufferedReader bufferedReader = null;
        String str3 = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/proc/cpuinfo"), 512);
            str2 = null;
            int i = 0;
            do {
                try {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        break;
                    }
                    String strTrim = line.substring(line.indexOf(Constants.COLON_SEPARATOR) + 1).trim();
                    if (line.startsWith("Hardware")) {
                        i++;
                        str3 = strTrim;
                    } else if (line.startsWith("Processor")) {
                        i++;
                        str2 = strTrim;
                    }
                } catch (Throwable unused) {
                    str = str3;
                    bufferedReader = bufferedReader2;
                    k.a(bufferedReader);
                    str3 = str;
                }
            } while (i < 2);
            k.a(bufferedReader2);
        } catch (Throwable unused2) {
            str = null;
            str2 = null;
        }
        if (TextUtils.isEmpty(str3)) {
            try {
                str3 = Build.HARDWARE;
            } catch (Throwable unused3) {
            }
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        return "processor: " + str2 + "/hardware: " + str3;
    }

    private static String q() {
        FileInputStream fileInputStream;
        String str;
        String str2 = null;
        FileOutputStream fileOutputStream = null;
        try {
            File file = new File(UMGlobalContext.getAppContext().getFilesDir().getParent(), "crashsdk/tags");
            if (file.exists() && !file.isDirectory()) {
                file.delete();
            }
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "unique");
            if (file2.exists()) {
                try {
                    fileInputStream = new FileInputStream(file2);
                } catch (Throwable unused) {
                    fileInputStream = null;
                }
                try {
                    byte[] bArr = new byte[48];
                    int i = fileInputStream.read(bArr);
                    if (i <= 0) {
                        k.a(fileInputStream);
                        return null;
                    }
                    str = new String(bArr, 0, i);
                    try {
                        k.a(fileInputStream);
                    } catch (Throwable unused2) {
                        str2 = str;
                        return str2;
                    }
                } catch (Throwable unused3) {
                    k.a(fileInputStream);
                    str = null;
                }
            } else {
                str = null;
            }
            if (str != null) {
                str = str.length() != 36 ? null : str.replaceAll("[^0-9a-zA-Z-]", Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            }
            if (str != null && !str.trim().isEmpty()) {
                return str;
            }
            String string = UUID.randomUUID().toString();
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                try {
                    fileOutputStream2.write(string.getBytes());
                    fileOutputStream2.flush();
                    k.a((Closeable) fileOutputStream2);
                    return string;
                } catch (Throwable unused4) {
                    fileOutputStream = fileOutputStream2;
                    k.a((Closeable) fileOutputStream);
                    return string;
                }
            } catch (Throwable unused5) {
            }
        } catch (Throwable unused6) {
        }
    }

    static ActivityManager.ProcessErrorStateInfo a() {
        ActivityManager activityManager = (ActivityManager) UMGlobalContext.getAppContext().getSystemService("activity");
        if (activityManager == null) {
            return null;
        }
        int iMyPid = Process.myPid();
        for (int i = 0; i < 50; i++) {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState != null) {
                if (i % 2 == 0) {
                    UCrash.a().a("UCrash.Utils", "state not null. times:" + (i / 2));
                }
                for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                    if (processErrorStateInfo.pid == iMyPid && processErrorStateInfo.condition == 2) {
                        UCrash.a().b("UCrash.Utils", "anr info.pid:" + processErrorStateInfo.pid + ", info.condition:" + processErrorStateInfo.condition);
                        return processErrorStateInfo;
                    }
                }
            } else if (i % 2 == 0) {
                UCrash.a().a("UCrash.Utils", "state empty. total:25, times:" + (i / 2));
            }
            try {
                Thread.sleep(500L);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    static String c() throws Throwable {
        int iMyPid = Process.myPid();
        StringBuilder sb = new StringBuilder();
        sb.append("logcat:\n");
        c cVarA = c.a();
        int i = cVarA.l;
        if (i > 0) {
            a(iMyPid, sb, "main", i, 'D');
        }
        int i2 = cVarA.m;
        if (i2 > 0) {
            a(iMyPid, sb, "system", i2, 'W');
        }
        int i3 = cVarA.n;
        if (i3 > 0) {
            a(iMyPid, sb, com.umeng.analytics.pro.f.ax, i3, 'I');
        }
        return sb.toString();
    }

    public static boolean d() {
        return "1".equals(a("debug.umeng.apm", "0"));
    }

    public static String e() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("memory info:\n");
            sb.append("JavaMax:    ");
            sb.append(Runtime.getRuntime().maxMemory() / 1024);
            sb.append(" kB\n");
            sb.append("JavaTotal:  ");
            sb.append(Runtime.getRuntime().totalMemory() / 1024);
            sb.append(" kB\n");
            sb.append("JavaFree:   ");
            sb.append(Runtime.getRuntime().freeMemory() / 1024);
            sb.append(" kB\n");
            sb.append("NativeHeap: ");
            sb.append(Debug.getNativeHeapSize() / 1024);
            sb.append(" kB\n");
            sb.append("NativeAllocated: ");
            sb.append(Debug.getNativeHeapAllocatedSize() / 1024);
            sb.append(" kB\n");
            sb.append("NativeFree: ");
            sb.append(Debug.getNativeHeapFreeSize() / 1024);
            sb.append(" kB\n");
            try {
                ActivityManager activityManager = (ActivityManager) UMGlobalContext.getAppContext().getSystemService("activity");
                if (activityManager != null) {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    sb.append("availMem:   ");
                    sb.append(memoryInfo.availMem / 1024);
                    sb.append(" kB\n");
                    sb.append("threshold:  ");
                    sb.append(memoryInfo.threshold / 1024);
                    sb.append(" kB\n");
                    sb.append("lowMemory:  ");
                    sb.append(memoryInfo.lowMemory);
                }
            } catch (Throwable unused) {
            }
            sb.append("\n");
            return sb.toString();
        } catch (Throwable unused2) {
            return "";
        }
    }

    static String b() {
        String canonicalPath;
        StringBuilder sb = new StringBuilder();
        try {
            File[] fileArrListFiles = new File("/proc/self/fd").listFiles(new FilenameFilter() { // from class: com.umeng.crash.m.1
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String str) {
                    return TextUtils.isDigitsOnly(str);
                }
            });
            if (fileArrListFiles != null) {
                sb.append("opened file count: ");
                sb.append(fileArrListFiles.length);
                sb.append(", write limit: 0\n");
                sb.append("opened files:\n");
                for (File file : fileArrListFiles) {
                    try {
                        canonicalPath = Os.readlink(file.getAbsolutePath());
                    } catch (Throwable unused) {
                        canonicalPath = null;
                    }
                    try {
                        if (TextUtils.isEmpty(canonicalPath)) {
                            canonicalPath = file.getCanonicalPath();
                        }
                    } catch (Exception unused2) {
                    }
                    sb.append(file.getName());
                    sb.append(" -> ");
                    sb.append(TextUtils.isEmpty(canonicalPath) ? "" : canonicalPath.trim());
                    sb.append('\n');
                }
            }
        } catch (Throwable unused3) {
        }
        sb.append('\n');
        return sb.toString();
    }

    static String a(String str, long j, String str2) {
        c cVarA = c.a();
        e eVarA = e.a();
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss", locale);
        StringBuilder sb = new StringBuilder();
        sb.append("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***\n");
        sb.append(String.format(locale, "Basic Information: 'pid: %d/tid: %d/time: %s'\n", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()), simpleDateFormat.format(Long.valueOf(j))));
        int i = Build.VERSION.SDK_INT;
        sb.append(String.format(locale, "Cpu Information: 'abi: %s/%s'\n", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, Build.SUPPORTED_ABIS), p()));
        sb.append(String.format(locale, "Mobile Information: 'model: %s/version: %s/sdk: %d'\n", o(), Build.VERSION.RELEASE, Integer.valueOf(i)));
        sb.append(String.format(locale, "Build fingerprint: '%s'\n", Build.FINGERPRINT));
        Object[] objArr = new Object[4];
        objArr[0] = simpleDateFormat.format(Long.valueOf(cVarA.k));
        objArr[1] = Long.valueOf(Runtime.getRuntime().maxMemory());
        objArr[2] = cVarA.i;
        objArr[3] = eVarA.f18872a ? "fg" : "bg";
        sb.append(String.format(locale, "Runtime Information: 'start: %s/maxheap: %d/primaryabi: %s/ground: %s'\n", objArr));
        sb.append(String.format(locale, "Application Information: 'version: %s/versioncode: %s'\n", cVarA.g, cVarA.h));
        sb.append(String.format(locale, "CrashSDK Information: 'version: %s'\n", "1.1.0"));
        sb.append(String.format(locale, "Report Name: %s\n", str2));
        sb.append(String.format(locale, "UUID: %s\n", q()));
        sb.append(String.format(locale, "Log Type: %s\n", str));
        if ("anr".equals(str) || "jni".equals(str)) {
            sb.append(String.format(locale, "Build time: %s\n", Long.valueOf(Build.TIME)));
            sb.append(String.format(locale, "Build version incremental: %s\n", Build.VERSION.INCREMENTAL));
        }
        Object[] objArr2 = new Object[1];
        objArr2[0] = TextUtils.isEmpty(eVarA.f18873b) ? "null" : eVarA.f18873b;
        sb.append(String.format(locale, "Activity: %s\n", objArr2));
        return sb.toString();
    }

    private static String c(String str) {
        try {
            StatFs statFs = new StatFs(str);
            long blockSizeLong = statFs.getBlockSizeLong();
            return "disk info:\n" + str + ":\n  total:      " + ((statFs.getBlockCountLong() * blockSizeLong) / 1024) + " kB\n  available:  " + ((statFs.getAvailableBlocksLong() * blockSizeLong) / 1024) + " kB\n  free:       " + ((statFs.getFreeBlocksLong() * blockSizeLong) / 1024) + " kB\n  block size: " + blockSizeLong + " B\n";
        } catch (Throwable th) {
            UCrash.a().a("UCrash.Utils", "getDiskInfoImpl", th);
            return "\n";
        }
    }

    public static String b(String str) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
            Thread key = entry.getKey();
            StackTraceElement[] value = entry.getValue();
            if (!TextUtils.equals(str, key.getName()) && value != null && value.length != 0) {
                sb.append("--- --- --- ---\n");
                sb.append("tid: ");
                sb.append(key.getId());
                sb.append(", name: ");
                sb.append(key.getName());
                sb.append("\n");
                sb.append("java stacktrace:\n");
                for (StackTraceElement stackTraceElement : value) {
                    sb.append("\tat ");
                    sb.append(stackTraceElement.toString());
                    sb.append("\n");
                }
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v9 */
    private static void a(int i, StringBuilder sb, String str, int i2, char c2) throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        Exception e;
        boolean z = Build.VERSION.SDK_INT >= 24;
        String string = Integer.toString(i);
        String str2 = " " + string + " ";
        ArrayList arrayList = new ArrayList();
        arrayList.add("/system/bin/logcat");
        arrayList.add("-b");
        arrayList.add(str);
        arrayList.add("-d");
        arrayList.add("-v");
        arrayList.add("threadtime");
        arrayList.add("-t");
        ?? r9 = i2;
        if (!z) {
            r9 = (int) (((double) i2) * 1.2d);
        }
        arrayList.add(Integer.toString(r9));
        if (z) {
            arrayList.add("--pid");
            arrayList.add(string);
        }
        arrayList.add("*:".concat(String.valueOf(c2)));
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new ProcessBuilder(new String[0]).command(arrayList).start().getInputStream()));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            if (z || line.contains(str2)) {
                                sb.append(line);
                                sb.append("\n");
                            }
                        } else {
                            k.a(bufferedReader);
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        UCrash.a().a("UCrash.Utils", "get logcat failed", e);
                        k.a(bufferedReader);
                        return;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                k.a((Closeable) r9);
                throw th;
            }
        } catch (Exception e3) {
            bufferedReader = null;
            e = e3;
        } catch (Throwable th3) {
            r9 = 0;
            th = th3;
            k.a((Closeable) r9);
            throw th;
        }
    }

    private static String a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static String a(boolean z) {
        return String.format(Locale.US, "recent status:\nlast version: '%s'\ndumping all threads: %s\n", c.a().d, Boolean.valueOf(z));
    }

    public static String a(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("java stacktrace:\n");
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it = Thread.getAllStackTraces().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<Thread, StackTraceElement[]> next = it.next();
            if (TextUtils.equals(str, next.getKey().getName())) {
                StackTraceElement[] value = next.getValue();
                for (StackTraceElement stackTraceElement : value) {
                    sb.append("\tat ");
                    sb.append(stackTraceElement.toString());
                    sb.append("\n");
                }
            }
        }
        return sb.toString();
    }
}
