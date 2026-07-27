package defpackage;

import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.C;
import com.google.android.exoplayer2.v0;
import defpackage.c14;
import defpackage.u0;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 implements sn0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bq2 f26353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cq2 f26354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f26355c;
    private String d;
    private cz3 e;
    private int f;
    private int g;
    private boolean h;
    private long i;
    private v0 j;
    private int k;
    private long l;

    public t0() {
        this(null);
    }

    private boolean b(cq2 cq2Var, byte[] bArr, int i) {
        int iMin = Math.min(cq2Var.a(), i - this.g);
        cq2Var.j(bArr, this.g, iMin);
        int i2 = this.g + iMin;
        this.g = i2;
        return i2 == i;
    }

    @RequiresNonNull({"output"})
    private void g() {
        this.f26353a.p(0);
        u0.b bVarF = u0.f(this.f26353a);
        v0 v0Var = this.j;
        if (v0Var == null || bVarF.d != v0Var.y || bVarF.f26647c != v0Var.z || !p54.c(bVarF.f26645a, v0Var.l)) {
            v0.b bVarB0 = new v0.b().U(this.d).g0(bVarF.f26645a).J(bVarF.d).h0(bVarF.f26647c).X(this.f26355c).b0(bVarF.g);
            if ("audio/ac3".equals(bVarF.f26645a)) {
                bVarB0.I(bVarF.g);
            }
            v0 v0VarG = bVarB0.G();
            this.j = v0VarG;
            this.e.d(v0VarG);
        }
        this.k = bVarF.e;
        this.i = (((long) bVarF.f) * C.MICROS_PER_SECOND) / ((long) this.j.z);
    }

    private boolean h(cq2 cq2Var) {
        while (true) {
            if (cq2Var.a() <= 0) {
                return false;
            }
            if (this.h) {
                int iF = cq2Var.F();
                if (iF == 119) {
                    this.h = false;
                    return true;
                }
                this.h = iF == 11;
            } else {
                this.h = cq2Var.F() == 11;
            }
        }
    }

    @Override // defpackage.sn0
    public void a(cq2 cq2Var) {
        mf.i(this.e);
        while (cq2Var.a() > 0) {
            int i = this.f;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int iMin = Math.min(cq2Var.a(), this.k - this.g);
                        this.e.a(cq2Var, iMin);
                        int i2 = this.g + iMin;
                        this.g = i2;
                        int i3 = this.k;
                        if (i2 == i3) {
                            long j = this.l;
                            if (j != -9223372036854775807L) {
                                this.e.b(j, 1, i3, 0, null);
                                this.l += this.i;
                            }
                            this.f = 0;
                        }
                    }
                } else if (b(cq2Var, this.f26354b.e(), 128)) {
                    g();
                    this.f26354b.S(0);
                    this.e.a(this.f26354b, 128);
                    this.f = 2;
                }
            } else if (h(cq2Var)) {
                this.f = 1;
                this.f26354b.e()[0] = 11;
                this.f26354b.e()[1] = 119;
                this.g = 2;
            }
        }
    }

    @Override // defpackage.sn0
    public void c() {
        this.f = 0;
        this.g = 0;
        this.h = false;
        this.l = -9223372036854775807L;
    }

    @Override // defpackage.sn0
    public void d(ps0 ps0Var, c14.d dVar) {
        dVar.a();
        this.d = dVar.b();
        this.e = ps0Var.f(dVar.c(), 1);
    }

    @Override // defpackage.sn0
    public void e() {
    }

    @Override // defpackage.sn0
    public void f(long j, int i) {
        if (j != -9223372036854775807L) {
            this.l = j;
        }
    }

    public t0(@Nullable String str) {
        bq2 bq2Var = new bq2(new byte[128]);
        this.f26353a = bq2Var;
        this.f26354b = new cq2(bq2Var.f2211a);
        this.f = 0;
        this.l = -9223372036854775807L;
        this.f26355c = str;
    }
}
