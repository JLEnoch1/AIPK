package defpackage;

import com.google.android.exoplayer2.v0;
import defpackage.c14;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class de3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<v0> f20125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cz3[] f20126b;

    public de3(List<v0> list) {
        this.f20125a = list;
        this.f20126b = new cz3[list.size()];
    }

    public void a(long j, cq2 cq2Var) {
        rv.a(j, cq2Var, this.f20126b);
    }

    public void b(ps0 ps0Var, c14.d dVar) {
        for (int i = 0; i < this.f20126b.length; i++) {
            dVar.a();
            cz3 cz3VarF = ps0Var.f(dVar.c(), 3);
            v0 v0Var = this.f20125a.get(i);
            String str = v0Var.l;
            mf.b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption mime type provided: " + str);
            String strB = v0Var.f10199a;
            if (strB == null) {
                strB = dVar.b();
            }
            cz3VarF.d(new v0.b().U(strB).g0(str).i0(v0Var.d).X(v0Var.f10201c).H(v0Var.D).V(v0Var.n).G());
            this.f20126b[i] = cz3VarF;
        }
    }
}
