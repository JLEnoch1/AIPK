package l1;

import com.google.android.exoplayer2.s0;
import l1.i0;

/* JADX INFO: loaded from: classes.dex */
public final class r implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f11917a = new com.google.android.exoplayer2.util.y(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c1.a0 f11918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f11920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11922f;

    @Override // l1.m
    public void a() {
        this.f11919c = false;
    }

    @Override // l1.m
    public void c(com.google.android.exoplayer2.util.y yVar) {
        com.google.android.exoplayer2.util.a.i(this.f11918b);
        if (this.f11919c) {
            int iA = yVar.a();
            int i6 = this.f11922f;
            if (i6 < 10) {
                int iMin = Math.min(iA, 10 - i6);
                System.arraycopy(yVar.c(), yVar.d(), this.f11917a.c(), this.f11922f, iMin);
                if (this.f11922f + iMin == 10) {
                    this.f11917a.M(0);
                    if (73 != this.f11917a.A() || 68 != this.f11917a.A() || 51 != this.f11917a.A()) {
                        com.google.android.exoplayer2.util.n.h("Id3Reader", "Discarding invalid ID3 tag");
                        this.f11919c = false;
                        return;
                    } else {
                        this.f11917a.N(3);
                        this.f11921e = this.f11917a.z() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iA, this.f11921e - this.f11922f);
            this.f11918b.a(yVar, iMin2);
            this.f11922f += iMin2;
        }
    }

    @Override // l1.m
    public void d() {
        int i6;
        com.google.android.exoplayer2.util.a.i(this.f11918b);
        if (this.f11919c && (i6 = this.f11921e) != 0 && this.f11922f == i6) {
            this.f11918b.d(this.f11920d, 1, i6, 0, null);
            this.f11919c = false;
        }
    }

    @Override // l1.m
    public void e(long j6, int i6) {
        if ((i6 & 4) == 0) {
            return;
        }
        this.f11919c = true;
        this.f11920d = j6;
        this.f11921e = 0;
        this.f11922f = 0;
    }

    @Override // l1.m
    public void f(c1.k kVar, i0.d dVar) {
        dVar.a();
        c1.a0 a0VarE = kVar.e(dVar.c(), 4);
        this.f11918b = a0VarE;
        a0VarE.e(new s0.b().S(dVar.b()).e0("application/id3").E());
    }
}
