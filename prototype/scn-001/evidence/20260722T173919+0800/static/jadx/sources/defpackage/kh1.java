package defpackage;

import com.google.android.exoplayer2.v0;
import defpackage.c14;

/* JADX INFO: loaded from: classes3.dex */
public final class kh1 implements sn0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private cz3 f23366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f23367c;
    private int e;
    private int f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cq2 f23365a = new cq2(10);
    private long d = -9223372036854775807L;

    @Override // defpackage.sn0
    public void a(cq2 cq2Var) {
        mf.i(this.f23366b);
        if (this.f23367c) {
            int iA = cq2Var.a();
            int i = this.f;
            if (i < 10) {
                int iMin = Math.min(iA, 10 - i);
                System.arraycopy(cq2Var.e(), cq2Var.f(), this.f23365a.e(), this.f, iMin);
                if (this.f + iMin == 10) {
                    this.f23365a.S(0);
                    if (73 != this.f23365a.F() || 68 != this.f23365a.F() || 51 != this.f23365a.F()) {
                        yy1.i("Id3Reader", "Discarding invalid ID3 tag");
                        this.f23367c = false;
                        return;
                    } else {
                        this.f23365a.T(3);
                        this.e = this.f23365a.E() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iA, this.e - this.f);
            this.f23366b.a(cq2Var, iMin2);
            this.f += iMin2;
        }
    }

    @Override // defpackage.sn0
    public void c() {
        this.f23367c = false;
        this.d = -9223372036854775807L;
    }

    @Override // defpackage.sn0
    public void d(ps0 ps0Var, c14.d dVar) {
        dVar.a();
        cz3 cz3VarF = ps0Var.f(dVar.c(), 5);
        this.f23366b = cz3VarF;
        cz3VarF.d(new v0.b().U(dVar.b()).g0("application/id3").G());
    }

    @Override // defpackage.sn0
    public void e() {
        int i;
        mf.i(this.f23366b);
        if (this.f23367c && (i = this.e) != 0 && this.f == i) {
            long j = this.d;
            if (j != -9223372036854775807L) {
                this.f23366b.b(j, 1, i, 0, null);
            }
            this.f23367c = false;
        }
    }

    @Override // defpackage.sn0
    public void f(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.f23367c = true;
        if (j != -9223372036854775807L) {
            this.d = j;
        }
        this.e = 0;
        this.f = 0;
    }
}
