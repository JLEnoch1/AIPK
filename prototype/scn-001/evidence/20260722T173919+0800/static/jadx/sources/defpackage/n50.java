package defpackage;

import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class n50 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static RandomAccessFile f24498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static RandomAccessFile f24499c;
    private static Long d;
    private static Long e;
    private static long g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n50 f24497a = new n50();
    private static int f = 100;
    private static long h = SystemClock.uptimeMillis();
    private static final File i = new File("/proc/" + Process.myPid() + "/stat");
    private static final String[] j = {"sh", "-c", "getconf CLK_TCK"};

    private n50() {
    }

    private final float b() {
        Throwable th;
        Throwable th2;
        Throwable th3;
        long j2;
        long j3;
        long jUptimeMillis;
        float f2;
        try {
            FileInputStream fileInputStream = new FileInputStream(i);
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
                try {
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        String line = bufferedReader.readLine();
                        pn1.e(line, "bufferedReader.readLine()");
                        Object[] array = StringsKt__StringsKt.i0(line, new String[]{" "}, false, 0, 6, null).toArray(new String[0]);
                        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                        String[] strArr = (String[]) array;
                        j2 = Long.parseLong(strArr[13]) + Long.parseLong(strArr[14]);
                        j3 = j2 - g;
                        jUptimeMillis = SystemClock.uptimeMillis();
                        f2 = ((jUptimeMillis - h) / 1000.0f) * f;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    if (!(((double) j3) == 0.0d)) {
                        if (!(((double) f2) == 0.0d)) {
                            try {
                                g = j2;
                                h = jUptimeMillis;
                                float f3 = (j3 / f2) * 100;
                                if (!(((double) f3) == 0.0d)) {
                                    fileInputStream = fileInputStream;
                                    float fAvailableProcessors = f3 / Runtime.getRuntime().availableProcessors();
                                    if (fAvailableProcessors >= 100.0f) {
                                        fAvailableProcessors = f24497a.b();
                                    }
                                    wx.a(bufferedReader, null);
                                    wx.a(inputStreamReader, null);
                                    wx.a(fileInputStream, null);
                                    return fAvailableProcessors;
                                }
                                try {
                                    wx.a(bufferedReader, null);
                                    try {
                                        wx.a(inputStreamReader, null);
                                        wx.a(fileInputStream, null);
                                        return 0.0f;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        fileInputStream = fileInputStream;
                                        th = th;
                                        try {
                                            throw th;
                                        } catch (Throwable th6) {
                                            wx.a(fileInputStream, th);
                                            throw th6;
                                        }
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    fileInputStream = fileInputStream;
                                    th2 = th;
                                    try {
                                        throw th2;
                                    } catch (Throwable th8) {
                                        wx.a(inputStreamReader, th2);
                                        throw th8;
                                    }
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                fileInputStream = fileInputStream;
                                th3 = th;
                                throw th3;
                            }
                        }
                        fileInputStream = fileInputStream;
                        th3 = th;
                        try {
                            throw th3;
                        } catch (Throwable th10) {
                            wx.a(bufferedReader, th3);
                            throw th10;
                        }
                    }
                    wx.a(bufferedReader, null);
                    wx.a(inputStreamReader, null);
                    wx.a(fileInputStream, null);
                    return 0.0f;
                } catch (Throwable th11) {
                    th = th11;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th12) {
                th = th12;
                th = th;
                throw th;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0.0f;
        }
    }

    private final float c() {
        try {
            RandomAccessFile randomAccessFile = f24498b;
            if (randomAccessFile == null || f24499c == null) {
                f24498b = new RandomAccessFile("/proc/stat", "r");
                f24499c = new RandomAccessFile("/proc/" + Process.myPid() + "/stat", "r");
            } else {
                pn1.c(randomAccessFile);
                randomAccessFile.seek(0L);
                RandomAccessFile randomAccessFile2 = f24499c;
                pn1.c(randomAccessFile2);
                randomAccessFile2.seek(0L);
            }
            RandomAccessFile randomAccessFile3 = f24498b;
            pn1.c(randomAccessFile3);
            String line = randomAccessFile3.readLine();
            RandomAccessFile randomAccessFile4 = f24499c;
            pn1.c(randomAccessFile4);
            String line2 = randomAccessFile4.readLine();
            pn1.e(line, "procStatString");
            Object[] array = new Regex(" ").split(line, 0).toArray(new String[0]);
            pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            String[] strArr = (String[]) array;
            pn1.e(line2, "appStatString");
            Object[] array2 = new Regex(" ").split(line2, 0).toArray(new String[0]);
            pn1.d(array2, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            String[] strArr2 = (String[]) array2;
            long j2 = Long.parseLong(strArr[2]) + Long.parseLong(strArr[3]) + Long.parseLong(strArr[4]) + Long.parseLong(strArr[5]) + Long.parseLong(strArr[6]) + Long.parseLong(strArr[7]) + Long.parseLong(strArr[8]);
            long j3 = Long.parseLong(strArr2[13]) + Long.parseLong(strArr2[14]);
            if (d == null && e == null) {
                d = Long.valueOf(j2);
                e = Long.valueOf(j3);
                return 0.0f;
            }
            Long l = e;
            pn1.c(l);
            float fLongValue = j3 - l.longValue();
            pn1.c(d);
            float fLongValue2 = (fLongValue / (j2 - r1.longValue())) * 100.0f;
            d = Long.valueOf(j2);
            e = Long.valueOf(j3);
            return fLongValue2;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0.0f;
        }
    }

    public final float a() {
        return Build.VERSION.SDK_INT >= 26 ? b() : c();
    }
}
