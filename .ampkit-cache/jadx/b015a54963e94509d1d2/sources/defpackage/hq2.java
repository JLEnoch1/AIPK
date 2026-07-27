package defpackage;

import com.google.android.exoplayer2.v0;
import defpackage.c14;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class hq2 implements od3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private v0 f21970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private wx3 f21971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private cz3 f21972c;

    public hq2(String str) {
        this.f21970a = new v0.b().g0(str).G();
    }

    @EnsuresNonNull({"timestampAdjuster", "output"})
    private void c() {
        mf.i(this.f21971b);
        p54.j(this.f21972c);
    }

    @Override // defpackage.od3
    public void a(cq2 cq2Var) {
        c();
        long jD = this.f21971b.d();
        long jE = this.f21971b.e();
        if (jD == -9223372036854775807L || jE == -9223372036854775807L) {
            return;
        }
        v0 v0Var = this.f21970a;
        if (jE != v0Var.p) {
            v0 v0VarG = v0Var.b().k0(jE).G();
            this.f21970a = v0VarG;
            this.f21972c.d(v0VarG);
        }
        int iA = cq2Var.a();
        this.f21972c.a(cq2Var, iA);
        this.f21972c.b(jD, 1, iA, 0, null);
    }

    @Override // defpackage.od3
    public void b(wx3 wx3Var, ps0 ps0Var, c14.d dVar) {
        this.f21971b = wx3Var;
        dVar.a();
        cz3 cz3VarF = ps0Var.f(dVar.c(), 5);
        this.f21972c = cz3VarF;
        cz3VarF.d(this.f21970a);
    }
}
