package defpackage;

import com.google.android.exoplayer2.v0;
import defpackage.c14;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ym0 implements sn0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<c14.a> f28457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cz3[] f28458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f28459c;
    private int d;
    private int e;
    private long f = -9223372036854775807L;

    public ym0(List<c14.a> list) {
        this.f28457a = list;
        this.f28458b = new cz3[list.size()];
    }

    private boolean b(cq2 cq2Var, int i) {
        if (cq2Var.a() == 0) {
            return false;
        }
        if (cq2Var.F() != i) {
            this.f28459c = false;
        }
        this.d--;
        return this.f28459c;
    }

    @Override // defpackage.sn0
    public void a(cq2 cq2Var) {
        if (this.f28459c) {
            if (this.d != 2 || b(cq2Var, 32)) {
                if (this.d != 1 || b(cq2Var, 0)) {
                    int iF = cq2Var.f();
                    int iA = cq2Var.a();
                    for (cz3 cz3Var : this.f28458b) {
                        cq2Var.S(iF);
                        cz3Var.a(cq2Var, iA);
                    }
                    this.e += iA;
                }
            }
        }
    }

    @Override // defpackage.sn0
    public void c() {
        this.f28459c = false;
        this.f = -9223372036854775807L;
    }

    @Override // defpackage.sn0
    public void d(ps0 ps0Var, c14.d dVar) {
        for (int i = 0; i < this.f28458b.length; i++) {
            c14.a aVar = this.f28457a.get(i);
            dVar.a();
            cz3 cz3VarF = ps0Var.f(dVar.c(), 3);
            cz3VarF.d(new v0.b().U(dVar.b()).g0("application/dvbsubs").V(Collections.singletonList(aVar.f2368c)).X(aVar.f2366a).G());
            this.f28458b[i] = cz3VarF;
        }
    }

    @Override // defpackage.sn0
    public void e() {
        if (this.f28459c) {
            if (this.f != -9223372036854775807L) {
                for (cz3 cz3Var : this.f28458b) {
                    cz3Var.b(this.f, 1, this.e, 0, null);
                }
            }
            this.f28459c = false;
        }
    }

    @Override // defpackage.sn0
    public void f(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.f28459c = true;
        if (j != -9223372036854775807L) {
            this.f = j;
        }
        this.e = 0;
        this.d = 2;
    }
}
