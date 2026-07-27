package l1;

import com.google.android.exoplayer2.s0;
import java.util.List;
import l1.i0;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f11666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c1.a0[] f11667b;

    public d0(List list) {
        this.f11666a = list;
        this.f11667b = new c1.a0[list.size()];
    }

    public void a(long j6, com.google.android.exoplayer2.util.y yVar) {
        c1.c.a(j6, yVar, this.f11667b);
    }

    public void b(c1.k kVar, i0.d dVar) {
        for (int i6 = 0; i6 < this.f11667b.length; i6++) {
            dVar.a();
            c1.a0 a0VarE = kVar.e(dVar.c(), 3);
            s0 s0Var = (s0) this.f11666a.get(i6);
            String str = s0Var.f4184n;
            boolean z5 = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String strValueOf = String.valueOf(str);
            com.google.android.exoplayer2.util.a.b(z5, strValueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(strValueOf) : new String("Invalid closed caption mime type provided: "));
            String strB = s0Var.f4173a;
            if (strB == null) {
                strB = dVar.b();
            }
            a0VarE.e(new s0.b().S(strB).e0(str).g0(s0Var.f4176d).V(s0Var.f4175c).F(s0Var.F).T(s0Var.f4186p).E());
            this.f11667b[i6] = a0VarE;
        }
    }
}
