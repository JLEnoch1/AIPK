package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import defpackage.i22;
import defpackage.mf;
import defpackage.px;
import defpackage.xo3;

/* JADX INFO: loaded from: classes3.dex */
final class i implements i22 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final xo3 f9464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f9465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private c2 f9466c;

    @Nullable
    private i22 d;
    private boolean e = true;
    private boolean f;

    public interface a {
        void onPlaybackParametersChanged(x1 x1Var);
    }

    public i(a aVar, px pxVar) {
        this.f9465b = aVar;
        this.f9464a = new xo3(pxVar);
    }

    private boolean f(boolean z) {
        c2 c2Var = this.f9466c;
        return c2Var == null || c2Var.c() || (!this.f9466c.isReady() && (z || this.f9466c.g()));
    }

    private void j(boolean z) {
        if (f(z)) {
            this.e = true;
            if (this.f) {
                this.f9464a.c();
                return;
            }
            return;
        }
        i22 i22Var = (i22) mf.e(this.d);
        long jO = i22Var.o();
        if (this.e) {
            if (jO < this.f9464a.o()) {
                this.f9464a.e();
                return;
            } else {
                this.e = false;
                if (this.f) {
                    this.f9464a.c();
                }
            }
        }
        this.f9464a.a(jO);
        x1 x1VarB = i22Var.b();
        if (x1VarB.equals(this.f9464a.b())) {
            return;
        }
        this.f9464a.d(x1VarB);
        this.f9465b.onPlaybackParametersChanged(x1VarB);
    }

    public void a(c2 c2Var) {
        if (c2Var == this.f9466c) {
            this.d = null;
            this.f9466c = null;
            this.e = true;
        }
    }

    @Override // defpackage.i22
    public x1 b() {
        i22 i22Var = this.d;
        return i22Var != null ? i22Var.b() : this.f9464a.b();
    }

    public void c(c2 c2Var) throws ExoPlaybackException {
        i22 i22Var;
        i22 i22VarW = c2Var.w();
        if (i22VarW == null || i22VarW == (i22Var = this.d)) {
            return;
        }
        if (i22Var != null) {
            throw ExoPlaybackException.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
        this.d = i22VarW;
        this.f9466c = c2Var;
        i22VarW.d(this.f9464a.b());
    }

    @Override // defpackage.i22
    public void d(x1 x1Var) {
        i22 i22Var = this.d;
        if (i22Var != null) {
            i22Var.d(x1Var);
            x1Var = this.d.b();
        }
        this.f9464a.d(x1Var);
    }

    public void e(long j) {
        this.f9464a.a(j);
    }

    public void g() {
        this.f = true;
        this.f9464a.c();
    }

    public void h() {
        this.f = false;
        this.f9464a.e();
    }

    public long i(boolean z) {
        j(z);
        return o();
    }

    @Override // defpackage.i22
    public long o() {
        return this.e ? this.f9464a.o() : ((i22) mf.e(this.d)).o();
    }
}
