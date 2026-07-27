package l1;

import com.google.android.exoplayer2.s0;
import l1.i0;

/* JADX INFO: loaded from: classes.dex */
public final class v implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s0 f11961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.exoplayer2.util.k0 f11962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c1.a0 f11963c;

    public v(String str) {
        this.f11961a = new s0.b().e0(str).E();
    }

    private void a() {
        com.google.android.exoplayer2.util.a.i(this.f11962b);
        com.google.android.exoplayer2.util.s0.j(this.f11963c);
    }

    @Override // l1.b0
    public void b(com.google.android.exoplayer2.util.k0 k0Var, c1.k kVar, i0.d dVar) {
        this.f11962b = k0Var;
        dVar.a();
        c1.a0 a0VarE = kVar.e(dVar.c(), 4);
        this.f11963c = a0VarE;
        a0VarE.e(this.f11961a);
    }

    @Override // l1.b0
    public void c(com.google.android.exoplayer2.util.y yVar) {
        a();
        long jE = this.f11962b.e();
        if (jE == -9223372036854775807L) {
            return;
        }
        s0 s0Var = this.f11961a;
        if (jE != s0Var.f4188r) {
            s0 s0VarE = s0Var.e().i0(jE).E();
            this.f11961a = s0VarE;
            this.f11963c.e(s0VarE);
        }
        int iA = yVar.a();
        this.f11963c.a(yVar, iA);
        this.f11963c.d(this.f11962b.d(), 1, iA, 0, null);
    }
}
