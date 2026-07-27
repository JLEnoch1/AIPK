package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.v0;
import com.uc.crashsdk.export.LogType;
import defpackage.c14;
import defpackage.n;
import java.util.Arrays;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class n5 implements sn0 {
    private static final byte[] v = {73, 68, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f24494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bq2 f24495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cq2 f24496c;

    @Nullable
    private final String d;
    private String e;
    private cz3 f;
    private cz3 g;
    private int h;
    private int i;
    private int j;
    private boolean k;
    private boolean l;
    private int m;
    private int n;
    private int o;
    private boolean p;
    private long q;
    private int r;
    private long s;
    private cz3 t;
    private long u;

    public n5(boolean z) {
        this(z, null);
    }

    @EnsuresNonNull({"output", "currentOutput", "id3Output"})
    private void b() {
        mf.e(this.f);
        p54.j(this.t);
        p54.j(this.g);
    }

    private void g(cq2 cq2Var) {
        if (cq2Var.a() == 0) {
            return;
        }
        this.f24495b.f2211a[0] = cq2Var.e()[cq2Var.f()];
        this.f24495b.p(2);
        int iH = this.f24495b.h(4);
        int i = this.n;
        if (i != -1 && iH != i) {
            q();
            return;
        }
        if (!this.l) {
            this.l = true;
            this.m = this.o;
            this.n = iH;
        }
        t();
    }

    private boolean h(cq2 cq2Var, int i) {
        cq2Var.S(i + 1);
        if (!w(cq2Var, this.f24495b.f2211a, 1)) {
            return false;
        }
        this.f24495b.p(4);
        int iH = this.f24495b.h(1);
        int i2 = this.m;
        if (i2 != -1 && iH != i2) {
            return false;
        }
        if (this.n != -1) {
            if (!w(cq2Var, this.f24495b.f2211a, 1)) {
                return true;
            }
            this.f24495b.p(2);
            if (this.f24495b.h(4) != this.n) {
                return false;
            }
            cq2Var.S(i + 2);
        }
        if (!w(cq2Var, this.f24495b.f2211a, 4)) {
            return true;
        }
        this.f24495b.p(14);
        int iH2 = this.f24495b.h(13);
        if (iH2 < 7) {
            return false;
        }
        byte[] bArrE = cq2Var.e();
        int iG = cq2Var.g();
        int i3 = i + iH2;
        if (i3 >= iG) {
            return true;
        }
        byte b2 = bArrE[i3];
        if (b2 == -1) {
            int i4 = i3 + 1;
            if (i4 == iG) {
                return true;
            }
            return l((byte) -1, bArrE[i4]) && ((bArrE[i4] & 8) >> 3) == iH;
        }
        if (b2 != 73) {
            return false;
        }
        int i5 = i3 + 1;
        if (i5 == iG) {
            return true;
        }
        if (bArrE[i5] != 68) {
            return false;
        }
        int i6 = i3 + 2;
        return i6 == iG || bArrE[i6] == 51;
    }

    private boolean i(cq2 cq2Var, byte[] bArr, int i) {
        int iMin = Math.min(cq2Var.a(), i - this.i);
        cq2Var.j(bArr, this.i, iMin);
        int i2 = this.i + iMin;
        this.i = i2;
        return i2 == i;
    }

    private void j(cq2 cq2Var) {
        byte[] bArrE = cq2Var.e();
        int iF = cq2Var.f();
        int iG = cq2Var.g();
        while (iF < iG) {
            int i = iF + 1;
            int i2 = bArrE[iF] & 255;
            if (this.j == 512 && l((byte) -1, (byte) i2) && (this.l || h(cq2Var, i - 2))) {
                this.o = (i2 & 8) >> 3;
                this.k = (i2 & 1) == 0;
                if (this.l) {
                    t();
                } else {
                    r();
                }
                cq2Var.S(i);
                return;
            }
            int i3 = this.j;
            int i4 = i2 | i3;
            if (i4 == 329) {
                this.j = LogType.UNEXP_OTHER;
            } else if (i4 == 511) {
                this.j = 512;
            } else if (i4 == 836) {
                this.j = 1024;
            } else if (i4 == 1075) {
                u();
                cq2Var.S(i);
                return;
            } else if (i3 != 256) {
                this.j = 256;
                i--;
            }
            iF = i;
        }
        cq2Var.S(iF);
    }

    private boolean l(byte b2, byte b3) {
        return m(((b2 & 255) << 8) | (b3 & 255));
    }

    public static boolean m(int i) {
        return (i & 65526) == 65520;
    }

    @RequiresNonNull({"output"})
    private void n() throws ParserException {
        this.f24495b.p(0);
        if (this.p) {
            this.f24495b.r(10);
        } else {
            int iH = this.f24495b.h(2) + 1;
            if (iH != 2) {
                yy1.i("AdtsReader", "Detected audio object type: " + iH + ", but assuming AAC LC.");
                iH = 2;
            }
            this.f24495b.r(5);
            byte[] bArrB = n.b(iH, this.n, this.f24495b.h(3));
            n.b bVarF = n.f(bArrB);
            v0 v0VarG = new v0.b().U(this.e).g0("audio/mp4a-latm").K(bVarF.f24451c).J(bVarF.f24450b).h0(bVarF.f24449a).V(Collections.singletonList(bArrB)).X(this.d).G();
            this.q = 1024000000 / ((long) v0VarG.z);
            this.f.d(v0VarG);
            this.p = true;
        }
        this.f24495b.r(4);
        int iH2 = (this.f24495b.h(13) - 2) - 5;
        if (this.k) {
            iH2 -= 2;
        }
        v(this.f, this.q, 0, iH2);
    }

    @RequiresNonNull({"id3Output"})
    private void o() {
        this.g.a(this.f24496c, 10);
        this.f24496c.S(6);
        v(this.g, 0L, 10, this.f24496c.E() + 10);
    }

    @RequiresNonNull({"currentOutput"})
    private void p(cq2 cq2Var) {
        int iMin = Math.min(cq2Var.a(), this.r - this.i);
        this.t.a(cq2Var, iMin);
        int i = this.i + iMin;
        this.i = i;
        int i2 = this.r;
        if (i == i2) {
            long j = this.s;
            if (j != -9223372036854775807L) {
                this.t.b(j, 1, i2, 0, null);
                this.s += this.u;
            }
            s();
        }
    }

    private void q() {
        this.l = false;
        s();
    }

    private void r() {
        this.h = 1;
        this.i = 0;
    }

    private void s() {
        this.h = 0;
        this.i = 0;
        this.j = 256;
    }

    private void t() {
        this.h = 3;
        this.i = 0;
    }

    private void u() {
        this.h = 2;
        this.i = v.length;
        this.r = 0;
        this.f24496c.S(0);
    }

    private void v(cz3 cz3Var, long j, int i, int i2) {
        this.h = 4;
        this.i = i;
        this.t = cz3Var;
        this.u = j;
        this.r = i2;
    }

    private boolean w(cq2 cq2Var, byte[] bArr, int i) {
        if (cq2Var.a() < i) {
            return false;
        }
        cq2Var.j(bArr, 0, i);
        return true;
    }

    @Override // defpackage.sn0
    public void a(cq2 cq2Var) throws ParserException {
        b();
        while (cq2Var.a() > 0) {
            int i = this.h;
            if (i == 0) {
                j(cq2Var);
            } else if (i == 1) {
                g(cq2Var);
            } else if (i != 2) {
                if (i == 3) {
                    if (i(cq2Var, this.f24495b.f2211a, this.k ? 7 : 5)) {
                        n();
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException();
                    }
                    p(cq2Var);
                }
            } else if (i(cq2Var, this.f24496c.e(), 10)) {
                o();
            }
        }
    }

    @Override // defpackage.sn0
    public void c() {
        this.s = -9223372036854775807L;
        q();
    }

    @Override // defpackage.sn0
    public void d(ps0 ps0Var, c14.d dVar) {
        dVar.a();
        this.e = dVar.b();
        cz3 cz3VarF = ps0Var.f(dVar.c(), 1);
        this.f = cz3VarF;
        this.t = cz3VarF;
        if (!this.f24494a) {
            this.g = new pm0();
            return;
        }
        dVar.a();
        cz3 cz3VarF2 = ps0Var.f(dVar.c(), 5);
        this.g = cz3VarF2;
        cz3VarF2.d(new v0.b().U(dVar.b()).g0("application/id3").G());
    }

    @Override // defpackage.sn0
    public void e() {
    }

    @Override // defpackage.sn0
    public void f(long j, int i) {
        if (j != -9223372036854775807L) {
            this.s = j;
        }
    }

    public long k() {
        return this.q;
    }

    public n5(boolean z, @Nullable String str) {
        this.f24495b = new bq2(new byte[7]);
        this.f24496c = new cq2(Arrays.copyOf(v, 10));
        s();
        this.m = -1;
        this.n = -1;
        this.q = -9223372036854775807L;
        this.s = -9223372036854775807L;
        this.f24494a = z;
        this.d = str;
    }
}
