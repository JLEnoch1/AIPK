package defpackage;

import com.google.android.exoplayer2.v0;
import defpackage.c14;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class z44 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<v0> f28618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cz3[] f28619b;

    public z44(List<v0> list) {
        this.f28618a = list;
        this.f28619b = new cz3[list.size()];
    }

    public void a(long j, cq2 cq2Var) {
        if (cq2Var.a() < 9) {
            return;
        }
        int iO = cq2Var.o();
        int iO2 = cq2Var.o();
        int iF = cq2Var.F();
        if (iO == 434 && iO2 == 1195456820 && iF == 3) {
            rv.b(j, cq2Var, this.f28619b);
        }
    }

    public void b(ps0 ps0Var, c14.d dVar) {
        for (int i = 0; i < this.f28619b.length; i++) {
            dVar.a();
            cz3 cz3VarF = ps0Var.f(dVar.c(), 3);
            v0 v0Var = this.f28618a.get(i);
            String str = v0Var.l;
            mf.b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption mime type provided: " + str);
            cz3VarF.d(new v0.b().U(dVar.b()).g0(str).i0(v0Var.d).X(v0Var.f10201c).H(v0Var.D).V(v0Var.n).G());
            this.f28619b[i] = cz3VarF;
        }
    }
}
