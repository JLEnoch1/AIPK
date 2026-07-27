package l1;

import com.google.android.exoplayer2.util.s0;
import l1.i0;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f11660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f11661b = new com.google.android.exoplayer2.util.y(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11665f;

    public c0(b0 b0Var) {
        this.f11660a = b0Var;
    }

    @Override // l1.i0
    public void a() {
        this.f11665f = true;
    }

    @Override // l1.i0
    public void b(com.google.android.exoplayer2.util.k0 k0Var, c1.k kVar, i0.d dVar) {
        this.f11660a.b(k0Var, kVar, dVar);
        this.f11665f = true;
    }

    @Override // l1.i0
    public void c(com.google.android.exoplayer2.util.y yVar, int i6) {
        boolean z5 = (i6 & 1) != 0;
        int iD = z5 ? yVar.d() + yVar.A() : -1;
        if (this.f11665f) {
            if (!z5) {
                return;
            }
            this.f11665f = false;
            yVar.M(iD);
            this.f11663d = 0;
        }
        while (yVar.a() > 0) {
            int i7 = this.f11663d;
            if (i7 < 3) {
                if (i7 == 0) {
                    int iA = yVar.A();
                    yVar.M(yVar.d() - 1);
                    if (iA == 255) {
                        this.f11665f = true;
                        return;
                    }
                }
                int iMin = Math.min(yVar.a(), 3 - this.f11663d);
                yVar.i(this.f11661b.c(), this.f11663d, iMin);
                int i8 = this.f11663d + iMin;
                this.f11663d = i8;
                if (i8 == 3) {
                    this.f11661b.I(3);
                    this.f11661b.N(1);
                    int iA2 = this.f11661b.A();
                    int iA3 = this.f11661b.A();
                    this.f11664e = (iA2 & 128) != 0;
                    this.f11662c = (((iA2 & 15) << 8) | iA3) + 3;
                    if (this.f11661b.b() < this.f11662c) {
                        byte[] bArrC = this.f11661b.c();
                        this.f11661b.I(Math.min(4098, Math.max(this.f11662c, bArrC.length * 2)));
                        System.arraycopy(bArrC, 0, this.f11661b.c(), 0, 3);
                    }
                }
            } else {
                int iMin2 = Math.min(yVar.a(), this.f11662c - this.f11663d);
                yVar.i(this.f11661b.c(), this.f11663d, iMin2);
                int i9 = this.f11663d + iMin2;
                this.f11663d = i9;
                int i10 = this.f11662c;
                if (i9 != i10) {
                    continue;
                } else {
                    if (!this.f11664e) {
                        this.f11661b.I(i10);
                    } else {
                        if (s0.u(this.f11661b.c(), 0, this.f11662c, -1) != 0) {
                            this.f11665f = true;
                            return;
                        }
                        this.f11661b.I(this.f11662c - 4);
                    }
                    this.f11660a.c(this.f11661b);
                    this.f11663d = 0;
                }
            }
        }
    }
}
