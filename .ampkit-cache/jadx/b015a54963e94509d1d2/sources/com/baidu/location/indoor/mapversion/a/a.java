package com.baidu.location.indoor.mapversion.a;

import com.baidu.location.BDLocation;
import com.baidu.location.indoor.d;
import com.baidu.location.indoor.g;
import com.baidu.location.indoor.mapversion.IndoorJni;
import com.baidu.location.indoor.mapversion.b.a;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Lock f4535b = new ReentrantLock();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f4534a = false;

    public static boolean a() {
        return IndoorJni.loadJniSuccess;
    }

    public static synchronized boolean a(String str) throws Throwable {
        Object obj;
        try {
            if (!a()) {
                return false;
            }
            a.d dVarB = com.baidu.location.indoor.mapversion.b.a.a().b(str);
            double[][] dArrC = com.baidu.location.indoor.mapversion.b.a.a().c(str);
            if (dVarB == null) {
                return false;
            }
            dVarB.a("gcj02");
            short[][] sArr = dVarB.h;
            double d = dVarB.a().f4541a;
            double d2 = dVarB.a().f4542b;
            a.d dVarC = com.baidu.location.indoor.mapversion.b.a.a().c();
            if (dVarC == null) {
                return false;
            }
            try {
                double dA = dVarC.a(-dVarB.a().d);
                double dB = dVarC.b(-dVarB.a().f);
                Lock lock = f4535b;
                lock.lock();
                try {
                    a.C0080a c0080a = dVarB.g;
                    obj = a.class;
                    try {
                        IndoorJni.setPfRdnt(str, sArr, d, d2, (int) c0080a.g, (int) c0080a.h, dA, dB, dVarB.f4549c);
                        a.C0080a c0080a2 = dVarB.g;
                        IndoorJni.setPfGeoMap(dArrC, str, (int) c0080a2.g, (int) c0080a2.h);
                        lock.unlock();
                    } catch (Throwable th) {
                        th = th;
                        try {
                            th.printStackTrace();
                            f4535b.unlock();
                        } catch (Throwable th2) {
                            f4535b.unlock();
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    obj = a.class;
                }
                return true;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            obj = a.class;
        }
        throw th;
    }

    private static double[] a(double d, double d2, double d3, double d4, String str, String str2, long j, int i, String str3) {
        String str4 = str;
        double[] pfBle = {-1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d};
        if (a()) {
            if (str4 == null || "".equals(str4)) {
                str4 = "unknow";
            }
            String str5 = str4;
            Lock lock = f4535b;
            lock.lock();
            try {
                pfBle = IndoorJni.setPfBle(d, d2, d3, d4, str5, str2, j, i, str3);
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                    lock = f4535b;
                } catch (Throwable th2) {
                    f4535b.unlock();
                    throw th2;
                }
            }
            lock.unlock();
        }
        return pfBle;
    }

    public static synchronized double[] a(String str, double d, double d2, double d3, String str2) {
        if (!a()) {
            return null;
        }
        a.d dVarC = com.baidu.location.indoor.mapversion.b.a.a().c();
        double[] pfDr = {-1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d};
        if (dVarC != null) {
            Lock lock = f4535b;
            lock.lock();
            try {
                pfDr = IndoorJni.setPfDr(d2, d3, str2, System.currentTimeMillis());
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                    lock = f4535b;
                } catch (Throwable th2) {
                    f4535b.unlock();
                    throw th2;
                }
            }
            lock.unlock();
            if (pfDr[0] == 0.0d) {
                double dC = dVarC.c(pfDr[1]);
                double d4 = dVarC.d(pfDr[2]);
                pfDr[1] = dC;
                pfDr[2] = d4;
            }
        }
        return pfDr;
    }

    public static synchronized double[] a(boolean z, BDLocation bDLocation) {
        if (!a()) {
            return null;
        }
        a.d dVarC = com.baidu.location.indoor.mapversion.b.a.a().c();
        double[] pfWf = {-1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d};
        if (dVarC != null) {
            double dA = dVarC.a(bDLocation.getLongitude());
            double dB = dVarC.b(bDLocation.getLatitude());
            if (z) {
                String strB = g.b(2);
                if (strB != null || !"".equals(strB)) {
                    strB = strB.split(HXBridgeUtil.UNDERLINE_STR)[0];
                }
                if (strB == null || "".equals(strB)) {
                    strB = "unknow";
                }
                String str = strB;
                String strE = d.a().e();
                if (strE == null || "".equals(strE)) {
                    strE = "unknow";
                }
                String str2 = strE;
                str.toUpperCase();
                int iA = g.a(2);
                String buildingName = bDLocation.getBuildingName();
                if (buildingName == null || "".equals(buildingName)) {
                    buildingName = "unknown";
                }
                pfWf = a(dA, dB, bDLocation.getRadius(), bDLocation.getAcc(), str, str2, System.currentTimeMillis(), iA, buildingName);
            } else {
                Lock lock = f4535b;
                lock.lock();
                try {
                    pfWf = IndoorJni.setPfWf(dA, dB, 8.0d, System.currentTimeMillis());
                } catch (Throwable th) {
                    try {
                        th.printStackTrace();
                        lock = f4535b;
                    } catch (Throwable th2) {
                        f4535b.unlock();
                        throw th2;
                    }
                }
                lock.unlock();
            }
            if (pfWf[0] == 0.0d) {
                double dC = dVarC.c(pfWf[1]);
                double d = dVarC.d(pfWf[2]);
                pfWf[1] = dC;
                pfWf[2] = d;
            }
        }
        return pfWf;
    }

    public static void b() {
        if (a()) {
            Lock lock = f4535b;
            lock.lock();
            try {
                IndoorJni.initPf();
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                    lock = f4535b;
                } catch (Throwable th2) {
                    f4535b.unlock();
                    throw th2;
                }
            }
            lock.unlock();
        }
    }

    public static void c() {
        if (a()) {
            Lock lock = f4535b;
            lock.lock();
            try {
                IndoorJni.resetPf();
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                    lock = f4535b;
                } catch (Throwable th2) {
                    f4535b.unlock();
                    throw th2;
                }
            }
            lock.unlock();
        }
    }
}
