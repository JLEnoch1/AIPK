package com.baidu.mshield.utility;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f5582a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HandlerThread f5583b = new HandlerThread("rp_th", 10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f5584c;

    public e() {
        b();
        this.f5584c = new Handler(this.f5583b.getLooper());
    }

    public static Looper a() {
        return f5582a.f5584c.getLooper();
    }

    public final void b() {
        this.f5583b.start();
    }
}
