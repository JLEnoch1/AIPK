package com.huawei.hms.hatool;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class n0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static n0 f12372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static n0 f12373c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ThreadPoolExecutor f12374a = new ThreadPoolExecutor(0, 1, 60000, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(5000));

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Runnable f12375a;

        public a(Runnable runnable) {
            this.f12375a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = this.f12375a;
            if (runnable != null) {
                try {
                    runnable.run();
                } catch (Exception unused) {
                    y.e("hmsSdk", "InnerTask : Exception has happened,From internal operations!");
                }
            }
        }
    }

    static {
        new n0();
        new n0();
        f12372b = new n0();
        f12373c = new n0();
    }

    public static n0 a() {
        return f12373c;
    }

    public static n0 b() {
        return f12372b;
    }

    public void a(m0 m0Var) {
        try {
            this.f12374a.execute(new a(m0Var));
        } catch (RejectedExecutionException unused) {
            y.e("hmsSdk", "addToQueue() Exception has happened!Form rejected execution");
        }
    }
}
