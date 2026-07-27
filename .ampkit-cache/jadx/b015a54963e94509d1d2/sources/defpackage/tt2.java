package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import defpackage.c14;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class tt2 implements c14 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final sn0 f26580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bq2 f26581b = new bq2(new byte[10]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f26582c = 0;
    private int d;
    private wx3 e;
    private boolean f;
    private boolean g;
    private boolean h;
    private int i;
    private int j;
    private boolean k;
    private long l;

    public tt2(sn0 sn0Var) {
        this.f26580a = sn0Var;
    }

    private boolean d(cq2 cq2Var, @Nullable byte[] bArr, int i) {
        int iMin = Math.min(cq2Var.a(), i - this.d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            cq2Var.T(iMin);
        } else {
            cq2Var.j(bArr, this.d, iMin);
        }
        int i2 = this.d + iMin;
        this.d = i2;
        return i2 == i;
    }

    private boolean e() {
        this.f26581b.p(0);
        int iH = this.f26581b.h(24);
        if (iH != 1) {
            yy1.i("PesReader", "Unexpected start code prefix: " + iH);
            this.j = -1;
            return false;
        }
        this.f26581b.r(8);
        int iH2 = this.f26581b.h(16);
        this.f26581b.r(5);
        this.k = this.f26581b.g();
        this.f26581b.r(2);
        this.f = this.f26581b.g();
        this.g = this.f26581b.g();
        this.f26581b.r(6);
        int iH3 = this.f26581b.h(8);
        this.i = iH3;
        if (iH2 == 0) {
            this.j = -1;
        } else {
            int i = ((iH2 + 6) - 9) - iH3;
            this.j = i;
            if (i < 0) {
                yy1.i("PesReader", "Found negative packet payload size: " + this.j);
                this.j = -1;
            }
        }
        return true;
    }

    @RequiresNonNull({"timestampAdjuster"})
    private void f() {
        this.f26581b.p(0);
        this.l = -9223372036854775807L;
        if (this.f) {
            this.f26581b.r(4);
            long jH = ((long) this.f26581b.h(3)) << 30;
            this.f26581b.r(1);
            long jH2 = jH | ((long) (this.f26581b.h(15) << 15));
            this.f26581b.r(1);
            long jH3 = jH2 | ((long) this.f26581b.h(15));
            this.f26581b.r(1);
            if (!this.h && this.g) {
                this.f26581b.r(4);
                long jH4 = ((long) this.f26581b.h(3)) << 30;
                this.f26581b.r(1);
                long jH5 = jH4 | ((long) (this.f26581b.h(15) << 15));
                this.f26581b.r(1);
                long jH6 = jH5 | ((long) this.f26581b.h(15));
                this.f26581b.r(1);
                this.e.b(jH6);
                this.h = true;
            }
            this.l = this.e.b(jH3);
        }
    }

    private void g(int i) {
        this.f26582c = i;
        this.d = 0;
    }

    @Override // defpackage.c14
    public final void a(cq2 cq2Var, int i) throws ParserException {
        mf.i(this.e);
        if ((i & 1) != 0) {
            int i2 = this.f26582c;
            if (i2 != 0 && i2 != 1) {
                if (i2 == 2) {
                    yy1.i("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.j != -1) {
                        yy1.i("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    this.f26580a.e();
                }
            }
            g(1);
        }
        while (cq2Var.a() > 0) {
            int i3 = this.f26582c;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        if (d(cq2Var, this.f26581b.f2211a, Math.min(10, this.i)) && d(cq2Var, null, this.i)) {
                            f();
                            i |= this.k ? 4 : 0;
                            this.f26580a.f(this.l, i);
                            g(3);
                        }
                    } else {
                        if (i3 != 3) {
                            throw new IllegalStateException();
                        }
                        int iA = cq2Var.a();
                        int i4 = this.j;
                        int i5 = i4 != -1 ? iA - i4 : 0;
                        if (i5 > 0) {
                            iA -= i5;
                            cq2Var.R(cq2Var.f() + iA);
                        }
                        this.f26580a.a(cq2Var);
                        int i6 = this.j;
                        if (i6 != -1) {
                            int i7 = i6 - iA;
                            this.j = i7;
                            if (i7 == 0) {
                                this.f26580a.e();
                                g(1);
                            }
                        }
                    }
                } else if (d(cq2Var, this.f26581b.f2211a, 9)) {
                    g(e() ? 2 : 0);
                }
            } else {
                cq2Var.T(cq2Var.a());
            }
        }
    }

    @Override // defpackage.c14
    public void b(wx3 wx3Var, ps0 ps0Var, c14.d dVar) {
        this.e = wx3Var;
        this.f26580a.d(ps0Var, dVar);
    }

    @Override // defpackage.c14
    public final void c() {
        this.f26582c = 0;
        this.d = 0;
        this.h = false;
        this.f26580a.c();
    }
}
