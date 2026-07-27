package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Environment;
import android.text.format.Formatter;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes.dex */
public class ai0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ActivityManager f1284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static a f1285b = new a();

    static class a {
        a() {
        }
    }

    public static synchronized ActivityManager a(Context context) {
        if (f1284a == null) {
            f1284a = (ActivityManager) context.getSystemService("activity");
        }
        return f1284a;
    }

    public static String b(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return Formatter.formatFileSize(context, memoryInfo.availMem / 1024);
    }

    public static long c(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        a(context).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    public static long d(File file) throws Exception {
        long jD = 0;
        try {
            File[] fileArrListFiles = file.listFiles();
            for (int i = 0; i < fileArrListFiles.length; i++) {
                jD += fileArrListFiles[i].isDirectory() ? d(fileArrListFiles[i]) : fileArrListFiles[i].length();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jD;
    }

    public static String e(double d) {
        double d2 = d / 1024.0d;
        if (d2 < 1.0d) {
            return "0K";
        }
        double d3 = d2 / 1024.0d;
        if (d3 < 1.0d) {
            return new BigDecimal(Double.toString(d2)).setScale(2, 4).toPlainString() + "K";
        }
        double d4 = d3 / 1024.0d;
        if (d4 < 1.0d) {
            return new BigDecimal(Double.toString(d3)).setScale(2, 4).toPlainString() + "M";
        }
        double d5 = d4 / 1024.0d;
        if (d5 < 1.0d) {
            return new BigDecimal(Double.toString(d4)).setScale(2, 4).toPlainString() + "GB";
        }
        return new BigDecimal(d5).setScale(2, 4).toPlainString() + "TB";
    }

    public static String f(Context context) throws Exception {
        long jD = d(context.getCacheDir());
        if (Environment.getExternalStorageState().equals("mounted")) {
            jD += d(context.getExternalCacheDir());
        }
        return e(jD);
    }

    public static long g() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 2048);
            String line = bufferedReader.readLine();
            String strSubstring = line.substring(line.indexOf("MemTotal:"));
            bufferedReader.close();
            return Integer.parseInt(strSubstring.replaceAll("\\D+", ""));
        } catch (IOException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public static String h(Context context) {
        long jLongValue = 0;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
            String line = bufferedReader.readLine();
            String[] strArrSplit = line.split("\\s+");
            for (String str : strArrSplit) {
                Log.i(line, str + "\t");
            }
            jLongValue = new Long(((long) Integer.valueOf(strArrSplit[1]).intValue()) * 1024).longValue();
            bufferedReader.close();
        } catch (IOException unused) {
        }
        return Formatter.formatFileSize(context, new BigDecimal(jLongValue / 1024).setScale(1, 4).longValue());
    }

    public static String i(Context context) {
        return Formatter.formatFileSize(context, (g() - (c(context) / 1024)) * 1024);
    }
}
