package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes.dex */
final class r implements com.google.android.exoplayer2.util.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.g0 f4154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f4155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private n1 f4156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.exoplayer2.util.p f4157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4158e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f4159f;

    public interface a {
        void d(h1 h1Var);
    }

    public r(a aVar, com.google.android.exoplayer2.util.c cVar) {
        this.f4155b = aVar;
        this.f4154a = new com.google.android.exoplayer2.util.g0(cVar);
    }

    private boolean e(boolean z5) {
        n1 n1Var = this.f4156c;
        return n1Var == null || n1Var.d() || (!this.f4156c.g() && (z5 || this.f4156c.l()));
    }

    private void j(boolean z5) {
        if (e(z5)) {
            this.f4158e = true;
            if (this.f4159f) {
                this.f4154a.c();
                return;
            }
            return;
        }
        com.google.android.exoplayer2.util.p pVar = (com.google.android.exoplayer2.util.p) com.google.android.exoplayer2.util.a.e(this.f4157d);
        long jZ = pVar.z();
        if (this.f4158e) {
            if (jZ < this.f4154a.z()) {
                this.f4154a.d();
                return;
            } else {
                this.f4158e = false;
                if (this.f4159f) {
                    this.f4154a.c();
                }
            }
        }
        this.f4154a.a(jZ);
        h1 h1VarB = pVar.b();
        if (h1VarB.equals(this.f4154a.b())) {
            return;
        }
        this.f4154a.h(h1VarB);
        this.f4155b.d(h1VarB);
    }

    public void a(n1 n1Var) {
        if (n1Var == this.f4156c) {
            this.f4157d = null;
            this.f4156c = null;
            this.f4158e = true;
        }
    }

    @Override // com.google.android.exoplayer2.util.p
    public h1 b() {
        com.google.android.exoplayer2.util.p pVar = this.f4157d;
        return pVar != null ? pVar.b() : this.f4154a.b();
    }

    public void c(n1 n1Var) throws t {
        com.google.android.exoplayer2.util.p pVar;
        com.google.android.exoplayer2.util.p pVarX = n1Var.x();
        if (pVarX == null || pVarX == (pVar = this.f4157d)) {
            return;
        }
        if (pVar != null) {
            throw t.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
        this.f4157d = pVarX;
        this.f4156c = n1Var;
        pVarX.h(this.f4154a.b());
    }

    public void d(long j6) {
        this.f4154a.a(j6);
    }

    public void f() {
        this.f4159f = true;
        this.f4154a.c();
    }

    public void g() {
        this.f4159f = false;
        this.f4154a.d();
    }

    @Override // com.google.android.exoplayer2.util.p
    public void h(h1 h1Var) {
        com.google.android.exoplayer2.util.p pVar = this.f4157d;
        if (pVar != null) {
            pVar.h(h1Var);
            h1Var = this.f4157d.b();
        }
        this.f4154a.h(h1Var);
    }

    public long i(boolean z5) {
        j(z5);
        return z();
    }

    @Override // com.google.android.exoplayer2.util.p
    public long z() {
        return this.f4158e ? this.f4154a.z() : ((com.google.android.exoplayer2.util.p) com.google.android.exoplayer2.util.a.e(this.f4157d)).z();
    }
}
