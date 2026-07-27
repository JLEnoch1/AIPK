package com.mob.tools;

import com.mob.commons.C0759r;
import java.lang.Thread;

/* JADX INFO: loaded from: classes4.dex */
public class b implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Thread.UncaughtExceptionHandler f13781a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f13782b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f13783c = false;

    private b() {
    }

    public static synchronized void a() {
        if (!f13782b && C0759r.h && !f13783c) {
            f13783c = true;
            f13781a = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new b());
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            MobLog.getInstance().d("UE handled, processing...", new Object[0]);
            MobLog.getInstance().crash(th);
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = f13781a;
            if (uncaughtExceptionHandler == null || (uncaughtExceptionHandler instanceof b)) {
            }
        } catch (Throwable th2) {
            try {
                MobLog.getInstance().d(th2);
            } finally {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = f13781a;
                if (uncaughtExceptionHandler2 != null && !(uncaughtExceptionHandler2 instanceof b)) {
                    uncaughtExceptionHandler2.uncaughtException(thread, th);
                }
            }
        }
    }
}
