package l1;

import com.google.android.exoplayer2.s0;
import java.util.List;
import l1.i0;

/* JADX INFO: loaded from: classes.dex */
final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f11785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c1.a0[] f11786b;

    public k0(List list) {
        this.f11785a = list;
        this.f11786b = new c1.a0[list.size()];
    }

    public void a(long j6, com.google.android.exoplayer2.util.y yVar) {
        if (yVar.a() < 9) {
            return;
        }
        int iK = yVar.k();
        int iK2 = yVar.k();
        int iA = yVar.A();
        if (iK == 434 && iK2 == 1195456820 && iA == 3) {
            c1.c.b(j6, yVar, this.f11786b);
        }
    }

    public void b(c1.k kVar, i0.d dVar) {
        for (int i6 = 0; i6 < this.f11786b.length; i6++) {
            dVar.a();
            c1.a0 a0VarE = kVar.e(dVar.c(), 3);
            s0 s0Var = (s0) this.f11785a.get(i6);
            String str = s0Var.f4184n;
            boolean z5 = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String strValueOf = String.valueOf(str);
            com.google.android.exoplayer2.util.a.b(z5, strValueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(strValueOf) : new String("Invalid closed caption mime type provided: "));
            a0VarE.e(new s0.b().S(dVar.b()).e0(str).g0(s0Var.f4176d).V(s0Var.f4175c).F(s0Var.F).T(s0Var.f4186p).E());
            this.f11786b[i6] = a0VarE;
        }
    }
}
