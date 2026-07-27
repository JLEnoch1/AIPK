package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.v0;
import defpackage.c14;
import defpackage.n;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class qt1 implements sn0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f25702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cq2 f25703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final bq2 f25704c;
    private cz3 d;
    private String e;
    private v0 f;
    private int g;
    private int h;
    private int i;
    private int j;
    private long k;
    private boolean l;
    private int m;
    private int n;
    private int o;
    private boolean p;
    private long q;
    private int r;
    private long s;
    private int t;

    @Nullable
    private String u;

    public qt1(@Nullable String str) {
        this.f25702a = str;
        cq2 cq2Var = new cq2(1024);
        this.f25703b = cq2Var;
        this.f25704c = new bq2(cq2Var.e());
        this.k = -9223372036854775807L;
    }

    private static long b(bq2 bq2Var) {
        return bq2Var.h((bq2Var.h(2) + 1) * 8);
    }

    @RequiresNonNull({"output"})
    private void g(bq2 bq2Var) throws ParserException {
        if (!bq2Var.g()) {
            this.l = true;
            l(bq2Var);
        } else if (!this.l) {
            return;
        }
        if (this.m != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        if (this.n != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        k(bq2Var, j(bq2Var));
        if (this.p) {
            bq2Var.r((int) this.q);
        }
    }

    private int h(bq2 bq2Var) throws ParserException {
        int iB = bq2Var.b();
        n.b bVarE = n.e(bq2Var, true);
        this.u = bVarE.f24451c;
        this.r = bVarE.f24449a;
        this.t = bVarE.f24450b;
        return iB - bq2Var.b();
    }

    private void i(bq2 bq2Var) {
        int iH = bq2Var.h(3);
        this.o = iH;
        if (iH == 0) {
            bq2Var.r(8);
            return;
        }
        if (iH == 1) {
            bq2Var.r(9);
            return;
        }
        if (iH == 3 || iH == 4 || iH == 5) {
            bq2Var.r(6);
        } else {
            if (iH != 6 && iH != 7) {
                throw new IllegalStateException();
            }
            bq2Var.r(1);
        }
    }

    private int j(bq2 bq2Var) throws ParserException {
        int iH;
        if (this.o != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        int i = 0;
        do {
            iH = bq2Var.h(8);
            i += iH;
        } while (iH == 255);
        return i;
    }

    @RequiresNonNull({"output"})
    private void k(bq2 bq2Var, int i) {
        int iE = bq2Var.e();
        if ((iE & 7) == 0) {
            this.f25703b.S(iE >> 3);
        } else {
            bq2Var.i(this.f25703b.e(), 0, i * 8);
            this.f25703b.S(0);
        }
        this.d.a(this.f25703b, i);
        long j = this.k;
        if (j != -9223372036854775807L) {
            this.d.b(j, 1, i, 0, null);
            this.k += this.s;
        }
    }

    @RequiresNonNull({"output"})
    private void l(bq2 bq2Var) throws ParserException {
        boolean zG;
        int iH = bq2Var.h(1);
        int iH2 = iH == 1 ? bq2Var.h(1) : 0;
        this.m = iH2;
        if (iH2 != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        if (iH == 1) {
            b(bq2Var);
        }
        if (!bq2Var.g()) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        this.n = bq2Var.h(6);
        int iH3 = bq2Var.h(4);
        int iH4 = bq2Var.h(3);
        if (iH3 != 0 || iH4 != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        if (iH == 0) {
            int iE = bq2Var.e();
            int iH5 = h(bq2Var);
            bq2Var.p(iE);
            byte[] bArr = new byte[(iH5 + 7) / 8];
            bq2Var.i(bArr, 0, iH5);
            v0 v0VarG = new v0.b().U(this.e).g0("audio/mp4a-latm").K(this.u).J(this.t).h0(this.r).V(Collections.singletonList(bArr)).X(this.f25702a).G();
            if (!v0VarG.equals(this.f)) {
                this.f = v0VarG;
                this.s = 1024000000 / ((long) v0VarG.z);
                this.d.d(v0VarG);
            }
        } else {
            bq2Var.r(((int) b(bq2Var)) - h(bq2Var));
        }
        i(bq2Var);
        boolean zG2 = bq2Var.g();
        this.p = zG2;
        this.q = 0L;
        if (zG2) {
            if (iH == 1) {
                this.q = b(bq2Var);
            } else {
                do {
                    zG = bq2Var.g();
                    this.q = (this.q << 8) + ((long) bq2Var.h(8));
                } while (zG);
            }
        }
        if (bq2Var.g()) {
            bq2Var.r(8);
        }
    }

    private void m(int i) {
        this.f25703b.O(i);
        this.f25704c.n(this.f25703b.e());
    }

    @Override // defpackage.sn0
    public void a(cq2 cq2Var) throws ParserException {
        mf.i(this.d);
        while (cq2Var.a() > 0) {
            int i = this.g;
            if (i != 0) {
                if (i == 1) {
                    int iF = cq2Var.F();
                    if ((iF & 224) == 224) {
                        this.j = iF;
                        this.g = 2;
                    } else if (iF != 86) {
                        this.g = 0;
                    }
                } else if (i == 2) {
                    int iF2 = ((this.j & (-225)) << 8) | cq2Var.F();
                    this.i = iF2;
                    if (iF2 > this.f25703b.e().length) {
                        m(this.i);
                    }
                    this.h = 0;
                    this.g = 3;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(cq2Var.a(), this.i - this.h);
                    cq2Var.j(this.f25704c.f2211a, this.h, iMin);
                    int i2 = this.h + iMin;
                    this.h = i2;
                    if (i2 == this.i) {
                        this.f25704c.p(0);
                        g(this.f25704c);
                        this.g = 0;
                    }
                }
            } else if (cq2Var.F() == 86) {
                this.g = 1;
            }
        }
    }

    @Override // defpackage.sn0
    public void c() {
        this.g = 0;
        this.k = -9223372036854775807L;
        this.l = false;
    }

    @Override // defpackage.sn0
    public void d(ps0 ps0Var, c14.d dVar) {
        dVar.a();
        this.d = ps0Var.f(dVar.c(), 1);
        this.e = dVar.b();
    }

    @Override // defpackage.sn0
    public void e() {
    }

    @Override // defpackage.sn0
    public void f(long j, int i) {
        if (j != -9223372036854775807L) {
            this.k = j;
        }
    }
}
