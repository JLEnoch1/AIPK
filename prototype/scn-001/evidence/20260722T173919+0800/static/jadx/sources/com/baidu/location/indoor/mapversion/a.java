package com.baidu.location.indoor.mapversion;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Lock f4533a = new ReentrantLock();

    public static synchronized String a(int i, float[] fArr, long j) {
        String strPhs;
        Lock lock;
        f4533a.lock();
        strPhs = null;
        try {
            if (c() && fArr != null && fArr.length >= 3) {
                strPhs = IndoorJni.phs(i, fArr[0], fArr[1], fArr[2], j);
            }
            lock = f4533a;
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                lock = f4533a;
            } catch (Throwable th2) {
                f4533a.unlock();
                throw th2;
            }
        }
        lock.unlock();
        return strPhs;
    }

    public static void a() {
        f4533a.lock();
        try {
            IndoorJni.startPdr();
        } finally {
            try {
            } finally {
            }
        }
    }

    public static void b() {
        f4533a.lock();
        try {
            IndoorJni.stopPdr();
        } finally {
            try {
            } finally {
            }
        }
    }

    public static boolean c() {
        return IndoorJni.loadJniSuccess;
    }

    public static float d() {
        f4533a.lock();
        try {
            return IndoorJni.pgo();
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                f4533a.unlock();
                return -1.0f;
            } finally {
                f4533a.unlock();
            }
        }
    }
}
