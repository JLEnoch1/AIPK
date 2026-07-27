package l1;

import com.google.android.exoplayer2.s0;
import java.util.Collections;
import java.util.List;
import l1.i0;

/* JADX INFO: loaded from: classes.dex */
public final class l implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f11787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c1.a0[] f11788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f11792f;

    public l(List list) {
        this.f11787a = list;
        this.f11788b = new c1.a0[list.size()];
    }

    private boolean b(com.google.android.exoplayer2.util.y yVar, int i6) {
        if (yVar.a() == 0) {
            return false;
        }
        if (yVar.A() != i6) {
            this.f11789c = false;
        }
        this.f11790d--;
        return this.f11789c;
    }

    @Override // l1.m
    public void a() {
        this.f11789c = false;
    }

    @Override // l1.m
    public void c(com.google.android.exoplayer2.util.y yVar) {
        if (this.f11789c) {
            if (this.f11790d != 2 || b(yVar, 32)) {
                if (this.f11790d != 1 || b(yVar, 0)) {
                    int iD = yVar.d();
                    int iA = yVar.a();
                    for (c1.a0 a0Var : this.f11788b) {
                        yVar.M(iD);
                        a0Var.a(yVar, iA);
                    }
                    this.f11791e += iA;
                }
            }
        }
    }

    @Override // l1.m
    public void d() {
        if (this.f11789c) {
            for (c1.a0 a0Var : this.f11788b) {
                a0Var.d(this.f11792f, 1, this.f11791e, 0, null);
            }
            this.f11789c = false;
        }
    }

    @Override // l1.m
    public void e(long j6, int i6) {
        if ((i6 & 4) == 0) {
            return;
        }
        this.f11789c = true;
        this.f11792f = j6;
        this.f11791e = 0;
        this.f11790d = 2;
    }

    @Override // l1.m
    public void f(c1.k kVar, i0.d dVar) {
        for (int i6 = 0; i6 < this.f11788b.length; i6++) {
            i0.a aVar = (i0.a) this.f11787a.get(i6);
            dVar.a();
            c1.a0 a0VarE = kVar.e(dVar.c(), 3);
            a0VarE.e(new s0.b().S(dVar.b()).e0("application/dvbsubs").T(Collections.singletonList(aVar.f11762c)).V(aVar.f11760a).E());
            this.f11788b[i6] = a0VarE;
        }
    }
}
