package com.google.android.exoplayer2;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f3912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y1 f3914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f3916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Handler f3917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3918g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f3919h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3920i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f3921j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f3922k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f3923l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f3924m;

    public interface a {
        void a(k1 k1Var);
    }

    public interface b {
        void p(int i6, Object obj);
    }

    public k1(a aVar, b bVar, y1 y1Var, int i6, Handler handler) {
        this.f3913b = aVar;
        this.f3912a = bVar;
        this.f3914c = y1Var;
        this.f3917f = handler;
        this.f3918g = i6;
    }

    public synchronized boolean a() {
        com.google.android.exoplayer2.util.a.g(this.f3921j);
        com.google.android.exoplayer2.util.a.g(this.f3917f.getLooper().getThread() != Thread.currentThread());
        while (!this.f3923l) {
            wait();
        }
        return this.f3922k;
    }

    public boolean b() {
        return this.f3920i;
    }

    public Handler c() {
        return this.f3917f;
    }

    public Object d() {
        return this.f3916e;
    }

    public long e() {
        return this.f3919h;
    }

    public b f() {
        return this.f3912a;
    }

    public y1 g() {
        return this.f3914c;
    }

    public int h() {
        return this.f3915d;
    }

    public int i() {
        return this.f3918g;
    }

    public synchronized boolean j() {
        return this.f3924m;
    }

    public synchronized void k(boolean z5) {
        this.f3922k = z5 | this.f3922k;
        this.f3923l = true;
        notifyAll();
    }

    public k1 l() {
        com.google.android.exoplayer2.util.a.g(!this.f3921j);
        if (this.f3919h == -9223372036854775807L) {
            com.google.android.exoplayer2.util.a.a(this.f3920i);
        }
        this.f3921j = true;
        this.f3913b.a(this);
        return this;
    }

    public k1 m(Object obj) {
        com.google.android.exoplayer2.util.a.g(!this.f3921j);
        this.f3916e = obj;
        return this;
    }

    public k1 n(int i6) {
        com.google.android.exoplayer2.util.a.g(!this.f3921j);
        this.f3915d = i6;
        return this;
    }
}
