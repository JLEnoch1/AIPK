package com.google.android.exoplayer2;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.mf;
import defpackage.px;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f10310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f10311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final px f10312c;
    private final h2 d;
    private int e;

    @Nullable
    private Object f;
    private Looper g;
    private int h;
    private long i = -9223372036854775807L;
    private boolean j = true;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;

    public interface a {
        void c(z1 z1Var);
    }

    public interface b {
        void j(int i, @Nullable Object obj) throws ExoPlaybackException;
    }

    public z1(a aVar, b bVar, h2 h2Var, int i, px pxVar, Looper looper) {
        this.f10311b = aVar;
        this.f10310a = bVar;
        this.d = h2Var;
        this.g = looper;
        this.f10312c = pxVar;
        this.h = i;
    }

    public synchronized boolean a(long j) throws InterruptedException, TimeoutException {
        boolean z;
        mf.g(this.k);
        mf.g(this.g.getThread() != Thread.currentThread());
        long jC = this.f10312c.c() + j;
        while (true) {
            z = this.m;
            if (z || j <= 0) {
                break;
            }
            this.f10312c.d();
            wait(j);
            j = jC - this.f10312c.c();
        }
        if (!z) {
            throw new TimeoutException("Message delivery timed out.");
        }
        return this.l;
    }

    public boolean b() {
        return this.j;
    }

    public Looper c() {
        return this.g;
    }

    public int d() {
        return this.h;
    }

    @Nullable
    public Object e() {
        return this.f;
    }

    public long f() {
        return this.i;
    }

    public b g() {
        return this.f10310a;
    }

    public int getType() {
        return this.e;
    }

    public h2 h() {
        return this.d;
    }

    public synchronized boolean i() {
        return this.n;
    }

    public synchronized void j(boolean z) {
        this.l = z | this.l;
        this.m = true;
        notifyAll();
    }

    @CanIgnoreReturnValue
    public z1 k() {
        mf.g(!this.k);
        if (this.i == -9223372036854775807L) {
            mf.a(this.j);
        }
        this.k = true;
        this.f10311b.c(this);
        return this;
    }

    @CanIgnoreReturnValue
    public z1 l(@Nullable Object obj) {
        mf.g(!this.k);
        this.f = obj;
        return this;
    }

    @CanIgnoreReturnValue
    public z1 m(int i) {
        mf.g(!this.k);
        this.e = i;
        return this;
    }
}
