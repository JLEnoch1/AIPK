package com.alibaba.sdk.android.man.crashreporter.a.a.a.b;

import android.os.Process;
import com.alibaba.sdk.android.man.crashreporter.MotuCrashReporter;
import com.alibaba.sdk.android.man.crashreporter.ReporterConfigure;
import com.alibaba.sdk.android.man.crashreporter.e.f;
import com.alibaba.sdk.android.man.crashreporter.e.i;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static final int o = 8192;
    public static int p = 100;
    public static int q = 100;
    public static final int r = 10000;

    public static String a(String... strArr) throws Throwable {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(strArr).getInputStream()), 8192);
            while (true) {
                try {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    sb.append("\n");
                } catch (IOException unused) {
                    bufferedReader = bufferedReader2;
                    f.a(bufferedReader);
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    f.a(bufferedReader);
                    throw th;
                }
            }
            f.a(bufferedReader2);
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
        return sb.toString();
    }

    public static String f() {
        try {
            FileReader fileReader = new FileReader("/proc/cpuinfo");
            BufferedReader bufferedReader = new BufferedReader(fileReader, 8192);
            f.a(fileReader);
            f.a(bufferedReader);
            return "";
        } catch (Exception e) {
            com.alibaba.sdk.android.man.crashreporter.b.a.d("read /proc/cpuinfo error.", e);
            return "";
        }
    }

    public static String g() {
        return a("dumpsys", "meminfo", Integer.toString(Process.myPid()));
    }

    public static String a(String str, boolean z) throws Throwable {
        String str2;
        BufferedReader bufferedReader;
        ReporterConfigure configure = MotuCrashReporter.getInstance().getConfigure();
        if (configure != null) {
            int i = configure.enableSysLogcatMaxCount;
            q = i;
            int i2 = configure.enableSysLogcatLinkMaxCount;
            p = i2;
            if (i == 0 || i2 == 0) {
                return "";
            }
        }
        int iMyPid = Process.myPid();
        BufferedReader bufferedReader2 = null;
        if (!z || iMyPid <= 0) {
            str2 = null;
        } else {
            str2 = Integer.toString(iMyPid) + "):";
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("logcat");
        if (i.b((CharSequence) str)) {
            arrayList.add("-b");
            arrayList.add(str);
        }
        int i3 = 0;
        List listAsList = Arrays.asList("-t", Integer.toString(q), "-v", "time");
        int iIndexOf = listAsList.indexOf("-t");
        int i4 = -1;
        if (iIndexOf > -1 && iIndexOf < listAsList.size()) {
            i4 = Integer.parseInt((String) listAsList.get(iIndexOf + 1));
        }
        if (i4 <= 0) {
            i4 = p;
        }
        com.alibaba.sdk.android.man.crashreporter.a.a.a.b.a.a aVar = new com.alibaba.sdk.android.man.crashreporter.a.a.a.b.a.a(i4);
        arrayList.addAll(listAsList);
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec((String[]) arrayList.toArray(new String[arrayList.size()])).getInputStream()), 8192);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            com.alibaba.sdk.android.man.crashreporter.b.a.e("collectLogCat Retrieving logcat output...");
            if (i.b((CharSequence) str)) {
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null || i3 >= p) {
                        break;
                    }
                    if (str2 == null || line.contains(str2)) {
                        aVar.add(line + "\n");
                    }
                    i3++;
                }
            } else {
                while (true) {
                    String line2 = bufferedReader.readLine();
                    if (line2 == null || i3 >= p) {
                        break;
                    }
                    if ((str2 == null || line2.contains(str2)) && ((line2.contains("W/") || line2.contains("E/")) && !line2.contains("com.alibaba.motu.crashreporter"))) {
                        aVar.add(line2 + "\n");
                    }
                    i3++;
                }
            }
            f.a(bufferedReader);
        } catch (IOException e2) {
            e = e2;
            bufferedReader2 = bufferedReader;
            com.alibaba.sdk.android.man.crashreporter.b.a.d("MotuLogProber could not retrieve data", e);
            f.a(bufferedReader2);
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            f.a(bufferedReader2);
            throw th;
        }
        return aVar.toString();
    }
}
