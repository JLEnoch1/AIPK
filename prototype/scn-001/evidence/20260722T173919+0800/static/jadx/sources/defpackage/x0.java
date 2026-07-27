package defpackage;

import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.C;
import com.google.android.exoplayer2.v0;
import defpackage.c14;
import defpackage.y0;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class x0 implements sn0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bq2 f27605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cq2 f27606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f27607c;
    private String d;
    private cz3 e;
    private int f;
    private int g;
    private boolean h;
    private boolean i;
    private long j;
    private v0 k;
    private int l;
    private long m;

    public x0() {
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
        this.f27605a.p(0);
        y0.b bVarD = y0.d(this.f27605a);
        v0 v0Var = this.k;
        if (v0Var == null || bVarD.f28251c != v0Var.y || bVarD.f28250b != v0Var.z || !"audio/ac4".equals(v0Var.l)) {
            v0 v0VarG = new v0.b().U(this.d).g0("audio/ac4").J(bVarD.f28251c).h0(bVarD.f28250b).X(this.f27607c).G();
            this.k = v0VarG;
            this.e.d(v0VarG);
        }
        this.l = bVarD.d;
        this.j = (((long) bVarD.e) * C.MICROS_PER_SECOND) / ((long) this.k.z);
    }

    private boolean h(cq2 cq2Var) {
        int iF;
        while (true) {
            if (cq2Var.a() <= 0) {
                return false;
            }
            if (this.h) {
                iF = cq2Var.F();
                this.h = iF == 172;
                if (iF == 64 || iF == 65) {
                    break;
                }
            } else {
                this.h = cq2Var.F() == 172;
            }
        }
        this.i = iF == 65;
        return true;
    }

    @Override // defpackage.sn0
    public void a(cq2 cq2Var) {
        mf.i(this.e);
        while (cq2Var.a() > 0) {
            int i = this.f;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int iMin = Math.min(cq2Var.a(), this.l - this.g);
                        this.e.a(cq2Var, iMin);
                        int i2 = this.g + iMin;
                        this.g = i2;
                        int i3 = this.l;
                        if (i2 == i3) {
                            long j = this.m;
                            if (j != -9223372036854775807L) {
                                this.e.b(j, 1, i3, 0, null);
                                this.m += this.j;
                            }
                            this.f = 0;
                        }
                    }
                } else if (b(cq2Var, this.f27606b.e(), 16)) {
                    g();
                    this.f27606b.S(0);
                    this.e.a(this.f27606b, 16);
                    this.f = 2;
                }
            } else if (h(cq2Var)) {
                this.f = 1;
                this.f27606b.e()[0] = -84;
                this.f27606b.e()[1] = (byte) (this.i ? 65 : 64);
                this.g = 2;
            }
        }
    }

    @Override // defpackage.sn0
    public void c() {
        this.f = 0;
        this.g = 0;
        this.h = false;
        this.i = false;
        this.m = -9223372036854775807L;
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
            this.m = j;
        }
    }

    public x0(@Nullable String str) {
        bq2 bq2Var = new bq2(new byte[16]);
        this.f27605a = bq2Var;
        this.f27606b = new cq2(bq2Var.f2211a);
        this.f = 0;
        this.g = 0;
        this.h = false;
        this.i = false;
        this.m = -9223372036854775807L;
        this.f27607c = str;
    }
}
