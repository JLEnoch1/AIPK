package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import defpackage.i22;
import defpackage.mf;
import defpackage.nb3;
import defpackage.qx2;
import defpackage.v53;
import defpackage.w11;
import defpackage.w53;
import defpackage.x53;
import defpackage.y53;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f implements c2, x53 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9435a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private y53 f9437c;
    private int d;
    private qx2 e;
    private int f;

    @Nullable
    private nb3 g;

    @Nullable
    private v0[] h;
    private long i;
    private long j;
    private boolean l;
    private boolean m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w11 f9436b = new w11();
    private long k = Long.MIN_VALUE;

    public f(int i) {
        this.f9435a = i;
    }

    private void N(long j, boolean z) throws ExoPlaybackException {
        this.l = false;
        this.j = j;
        this.k = j;
        H(j, z);
    }

    protected final w11 A() {
        this.f9436b.a();
        return this.f9436b;
    }

    protected final int B() {
        return this.d;
    }

    protected final qx2 C() {
        return (qx2) mf.e(this.e);
    }

    protected final v0[] D() {
        return (v0[]) mf.e(this.h);
    }

    protected final boolean E() {
        return g() ? this.l : ((nb3) mf.e(this.g)).isReady();
    }

    protected abstract void F();

    protected void G(boolean z, boolean z2) throws ExoPlaybackException {
    }

    protected abstract void H(long j, boolean z) throws ExoPlaybackException;

    protected void I() {
    }

    protected void J() throws ExoPlaybackException {
    }

    protected void K() {
    }

    protected abstract void L(v0[] v0VarArr, long j, long j2) throws ExoPlaybackException;

    protected final int M(w11 w11Var, DecoderInputBuffer decoderInputBuffer, int i) {
        int iF = ((nb3) mf.e(this.g)).f(w11Var, decoderInputBuffer, i);
        if (iF == -4) {
            if (decoderInputBuffer.l()) {
                this.k = Long.MIN_VALUE;
                return this.l ? -4 : -3;
            }
            long j = decoderInputBuffer.e + this.i;
            decoderInputBuffer.e = j;
            this.k = Math.max(this.k, j);
        } else if (iF == -5) {
            v0 v0Var = (v0) mf.e(w11Var.f27270b);
            if (v0Var.p != LocationRequestCompat.PASSIVE_INTERVAL) {
                w11Var.f27270b = v0Var.b().k0(v0Var.p + this.i).G();
            }
        }
        return iF;
    }

    protected int O(long j) {
        return ((nb3) mf.e(this.g)).p(j - this.i);
    }

    @Override // com.google.android.exoplayer2.c2
    public final void e() {
        mf.g(this.f == 1);
        this.f9436b.a();
        this.f = 0;
        this.g = null;
        this.h = null;
        this.l = false;
        F();
    }

    @Override // com.google.android.exoplayer2.c2, defpackage.x53
    public final int f() {
        return this.f9435a;
    }

    @Override // com.google.android.exoplayer2.c2
    public final boolean g() {
        return this.k == Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.c2
    public final int getState() {
        return this.f;
    }

    @Override // com.google.android.exoplayer2.c2
    public final void h() {
        this.l = true;
    }

    @Override // com.google.android.exoplayer2.c2
    public final void i(y53 y53Var, v0[] v0VarArr, nb3 nb3Var, long j, boolean z, boolean z2, long j2, long j3) throws ExoPlaybackException {
        mf.g(this.f == 0);
        this.f9437c = y53Var;
        this.f = 1;
        G(z, z2);
        k(v0VarArr, nb3Var, j2, j3);
        N(j, z);
    }

    @Override // com.google.android.exoplayer2.z1.b
    public void j(int i, @Nullable Object obj) throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer2.c2
    public final void k(v0[] v0VarArr, nb3 nb3Var, long j, long j2) throws ExoPlaybackException {
        mf.g(!this.l);
        this.g = nb3Var;
        if (this.k == Long.MIN_VALUE) {
            this.k = j;
        }
        this.h = v0VarArr;
        this.i = j2;
        L(v0VarArr, j, j2);
    }

    @Override // com.google.android.exoplayer2.c2
    public final void l() throws IOException {
        ((nb3) mf.e(this.g)).a();
    }

    @Override // com.google.android.exoplayer2.c2
    public final boolean m() {
        return this.l;
    }

    @Override // com.google.android.exoplayer2.c2
    public final x53 n() {
        return this;
    }

    @Override // com.google.android.exoplayer2.c2
    public /* synthetic */ void p(float f, float f2) throws ExoPlaybackException {
        v53.a(this, f, f2);
    }

    @Override // com.google.android.exoplayer2.c2
    public final void q(int i, qx2 qx2Var) {
        this.d = i;
        this.e = qx2Var;
    }

    @Override // defpackage.x53
    public int r() throws ExoPlaybackException {
        return 0;
    }

    @Override // com.google.android.exoplayer2.c2
    public final void reset() {
        mf.g(this.f == 0);
        this.f9436b.a();
        I();
    }

    @Override // com.google.android.exoplayer2.c2
    public final void start() throws ExoPlaybackException {
        mf.g(this.f == 1);
        this.f = 2;
        J();
    }

    @Override // com.google.android.exoplayer2.c2
    public final void stop() {
        mf.g(this.f == 2);
        this.f = 1;
        K();
    }

    @Override // com.google.android.exoplayer2.c2
    @Nullable
    public final nb3 t() {
        return this.g;
    }

    @Override // com.google.android.exoplayer2.c2
    public final long u() {
        return this.k;
    }

    @Override // com.google.android.exoplayer2.c2
    public final void v(long j) throws ExoPlaybackException {
        N(j, false);
    }

    @Override // com.google.android.exoplayer2.c2
    @Nullable
    public i22 w() {
        return null;
    }

    protected final ExoPlaybackException x(Throwable th, @Nullable v0 v0Var, int i) {
        return y(th, v0Var, false, i);
    }

    protected final ExoPlaybackException y(Throwable th, @Nullable v0 v0Var, boolean z, int i) {
        int i2;
        if (v0Var == null || this.m) {
            i2 = 4;
        } else {
            this.m = true;
            try {
                int iF = w53.f(a(v0Var));
                this.m = false;
                i2 = iF;
            } catch (ExoPlaybackException unused) {
                this.m = false;
                i2 = 4;
            } catch (Throwable th2) {
                this.m = false;
                throw th2;
            }
        }
        return ExoPlaybackException.createForRenderer(th, getName(), B(), v0Var, i2, z, i);
    }

    protected final y53 z() {
        return (y53) mf.e(this.f9437c);
    }
}
