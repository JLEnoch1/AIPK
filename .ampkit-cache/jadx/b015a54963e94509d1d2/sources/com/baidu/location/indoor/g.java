package com.baidu.location.indoor;

import com.baidu.location.indoor.mapversion.IndoorJni;
import com.facebook.stetho.dumpapp.Framer;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Lock f4470a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f4471b = {100, 101, 102, 103, 104, 105, 112, 113, 114, 115, 116, 117, 118, 119, Framer.EXIT_FRAME_PREFIX, 121};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f4472c = false;

    public static int a(int i) {
        if (a()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            f4470a.lock();
            try {
                return IndoorJni.getInout(jCurrentTimeMillis, i);
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                } finally {
                    f4470a.unlock();
                }
            }
        }
        return -1;
    }

    public static void a(double d, double d2, float f, float f2, float f3, double d3, int i, long j) {
        if (a()) {
            f4470a.lock();
            try {
                IndoorJni.setGps(d, d2, f, f2, f3, d3, i, j);
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    public static void a(double d, double d2, String str, int i, long j, int i2) {
        String str2 = str;
        if (a()) {
            if (str2 == null || "".equals(str)) {
                str2 = "unknow";
            }
            String str3 = str2;
            f4470a.lock();
            try {
                IndoorJni.setBleLoc4Scenario(d, d2, str3, i, j, i2);
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    public static void a(float f, long j) {
        if (a()) {
            f4470a.lock();
            try {
                IndoorJni.setBarometers(f, j);
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    public static boolean a() {
        return IndoorJni.loadJniSuccess;
    }

    public static String[] a(int i, int i2, String str) {
        String[] strArr = new String[0];
        byte[] bArrD = com.baidu.location.h.i.d(str);
        if (!a()) {
            return strArr;
        }
        try {
            return IndoorJni.decrypt(i, i2, bArrD, f4471b).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        } catch (Throwable unused) {
            return strArr;
        }
    }

    public static String b() {
        if (a()) {
            f4470a.lock();
            try {
                String buildingId = IndoorJni.getBuildingId(System.currentTimeMillis());
                f4470a.unlock();
                return buildingId;
            } catch (Throwable unused) {
                f4470a.unlock();
            }
        }
        return "";
    }

    public static String b(int i) {
        if (a()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            f4470a.lock();
            try {
                return IndoorJni.getFloor(jCurrentTimeMillis, i);
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                } finally {
                    f4470a.unlock();
                }
            }
        }
        return "";
    }
}
