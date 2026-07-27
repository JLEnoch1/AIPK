package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.h;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: loaded from: classes.dex */
public final class h1 implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f3534c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f3535d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h.a f3536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h.a f3537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h.a f3538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private h.a f3539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3540i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private g1 f3541j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ByteBuffer f3542k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ShortBuffer f3543l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ByteBuffer f3544m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f3545n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f3546o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f3547p;

    public h1() {
        h.a aVar = h.a.f3528e;
        this.f3536e = aVar;
        this.f3537f = aVar;
        this.f3538g = aVar;
        this.f3539h = aVar;
        ByteBuffer byteBuffer = h.f3527a;
        this.f3542k = byteBuffer;
        this.f3543l = byteBuffer.asShortBuffer();
        this.f3544m = byteBuffer;
        this.f3533b = -1;
    }

    @Override // com.google.android.exoplayer2.audio.h
    public ByteBuffer a() {
        ByteBuffer byteBuffer = this.f3544m;
        this.f3544m = h.f3527a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.h
    public void b() {
        g1 g1Var = this.f3541j;
        if (g1Var != null) {
            g1Var.r();
        }
        this.f3547p = true;
    }

    @Override // com.google.android.exoplayer2.audio.h
    public void c() {
        this.f3534c = 1.0f;
        this.f3535d = 1.0f;
        h.a aVar = h.a.f3528e;
        this.f3536e = aVar;
        this.f3537f = aVar;
        this.f3538g = aVar;
        this.f3539h = aVar;
        ByteBuffer byteBuffer = h.f3527a;
        this.f3542k = byteBuffer;
        this.f3543l = byteBuffer.asShortBuffer();
        this.f3544m = byteBuffer;
        this.f3533b = -1;
        this.f3540i = false;
        this.f3541j = null;
        this.f3545n = 0L;
        this.f3546o = 0L;
        this.f3547p = false;
    }

    @Override // com.google.android.exoplayer2.audio.h
    public boolean d() {
        g1 g1Var;
        return this.f3547p && ((g1Var = this.f3541j) == null || g1Var.k() == 0);
    }

    @Override // com.google.android.exoplayer2.audio.h
    public boolean e() {
        return this.f3537f.f3529a != -1 && (Math.abs(this.f3534c - 1.0f) >= 0.01f || Math.abs(this.f3535d - 1.0f) >= 0.01f || this.f3537f.f3529a != this.f3536e.f3529a);
    }

    @Override // com.google.android.exoplayer2.audio.h
    public void f(ByteBuffer byteBuffer) {
        g1 g1Var = (g1) com.google.android.exoplayer2.util.a.e(this.f3541j);
        if (byteBuffer.hasRemaining()) {
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f3545n += (long) iRemaining;
            g1Var.s(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
        int iK = g1Var.k();
        if (iK > 0) {
            if (this.f3542k.capacity() < iK) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iK).order(ByteOrder.nativeOrder());
                this.f3542k = byteBufferOrder;
                this.f3543l = byteBufferOrder.asShortBuffer();
            } else {
                this.f3542k.clear();
                this.f3543l.clear();
            }
            g1Var.j(this.f3543l);
            this.f3546o += (long) iK;
            this.f3542k.limit(iK);
            this.f3544m = this.f3542k;
        }
    }

    @Override // com.google.android.exoplayer2.audio.h
    public void flush() {
        if (e()) {
            h.a aVar = this.f3536e;
            this.f3538g = aVar;
            h.a aVar2 = this.f3537f;
            this.f3539h = aVar2;
            if (this.f3540i) {
                this.f3541j = new g1(aVar.f3529a, aVar.f3530b, this.f3534c, this.f3535d, aVar2.f3529a);
            } else {
                g1 g1Var = this.f3541j;
                if (g1Var != null) {
                    g1Var.i();
                }
            }
        }
        this.f3544m = h.f3527a;
        this.f3545n = 0L;
        this.f3546o = 0L;
        this.f3547p = false;
    }

    @Override // com.google.android.exoplayer2.audio.h
    public h.a g(h.a aVar) throws h.b {
        if (aVar.f3531c != 2) {
            throw new h.b(aVar);
        }
        int i6 = this.f3533b;
        if (i6 == -1) {
            i6 = aVar.f3529a;
        }
        this.f3536e = aVar;
        h.a aVar2 = new h.a(i6, aVar.f3530b, 2);
        this.f3537f = aVar2;
        this.f3540i = true;
        return aVar2;
    }

    public long h(long j6) {
        long j7 = this.f3546o;
        if (j7 < RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            return (long) (((double) this.f3534c) * j6);
        }
        int i6 = this.f3539h.f3529a;
        int i7 = this.f3538g.f3529a;
        long j8 = this.f3545n;
        return i6 == i7 ? com.google.android.exoplayer2.util.s0.F0(j6, j8, j7) : com.google.android.exoplayer2.util.s0.F0(j6, j8 * ((long) i6), j7 * ((long) i7));
    }

    public float i(float f6) {
        if (this.f3535d != f6) {
            this.f3535d = f6;
            this.f3540i = true;
        }
        return f6;
    }

    public float j(float f6) {
        if (this.f3534c != f6) {
            this.f3534c = f6;
            this.f3540i = true;
        }
        return f6;
    }
}
