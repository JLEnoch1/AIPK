package com.baidu.liantian.g;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final n f3962c = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HandlerThread f3963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f3964b;

    private n() {
        HandlerThread handlerThread = new HandlerThread("rp_th", 10);
        this.f3963a = handlerThread;
        handlerThread.start();
        this.f3964b = new Handler(this.f3963a.getLooper());
    }

    public static Looper a() {
        return f3962c.f3964b.getLooper();
    }
}
