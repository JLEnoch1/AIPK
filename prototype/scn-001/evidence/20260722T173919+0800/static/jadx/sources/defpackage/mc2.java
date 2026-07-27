package defpackage;

import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.C;
import com.google.android.exoplayer2.v0;
import defpackage.c14;
import defpackage.nc2;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class mc2 implements sn0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cq2 f24164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final nc2.a f24165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f24166c;
    private cz3 d;
    private String e;
    private int f;
    private int g;
    private boolean h;
    private boolean i;
    private long j;
    private int k;
    private long l;

    public mc2() {
        this(null);
    }

    private void b(cq2 cq2Var) {
        byte[] bArrE = cq2Var.e();
        int iG = cq2Var.g();
        for (int iF = cq2Var.f(); iF < iG; iF++) {
            byte b2 = bArrE[iF];
            boolean z = (b2 & 255) == 255;
            boolean z2 = this.i && (b2 & 224) == 224;
            this.i = z;
            if (z2) {
                cq2Var.S(iF + 1);
                this.i = false;
                this.f24164a.e()[1] = bArrE[iF];
                this.g = 2;
                this.f = 1;
                return;
            }
        }
        cq2Var.S(iG);
    }

    @RequiresNonNull({"output"})
    private void g(cq2 cq2Var) {
        int iMin = Math.min(cq2Var.a(), this.k - this.g);
        this.d.a(cq2Var, iMin);
        int i = this.g + iMin;
        this.g = i;
        int i2 = this.k;
        if (i < i2) {
            return;
        }
        long j = this.l;
        if (j != -9223372036854775807L) {
            this.d.b(j, 1, i2, 0, null);
            this.l += this.j;
        }
        this.g = 0;
        this.f = 0;
    }

    @RequiresNonNull({"output"})
    private void h(cq2 cq2Var) {
        int iMin = Math.min(cq2Var.a(), 4 - this.g);
        cq2Var.j(this.f24164a.e(), this.g, iMin);
        int i = this.g + iMin;
        this.g = i;
        if (i < 4) {
            return;
        }
        this.f24164a.S(0);
        if (!this.f24165b.a(this.f24164a.o())) {
            this.g = 0;
            this.f = 1;
            return;
        }
        nc2.a aVar = this.f24165b;
        this.k = aVar.f24543c;
        if (!this.h) {
            this.j = (((long) aVar.g) * C.MICROS_PER_SECOND) / ((long) aVar.d);
            this.d.d(new v0.b().U(this.e).g0(this.f24165b.f24542b).Y(4096).J(this.f24165b.e).h0(this.f24165b.d).X(this.f24166c).G());
            this.h = true;
        }
        this.f24164a.S(0);
        this.d.a(this.f24164a, 4);
        this.f = 2;
    }

    @Override // defpackage.sn0
    public void a(cq2 cq2Var) {
        mf.i(this.d);
        while (cq2Var.a() > 0) {
            int i = this.f;
            if (i == 0) {
                b(cq2Var);
            } else if (i == 1) {
                h(cq2Var);
            } else {
                if (i != 2) {
                    throw new IllegalStateException();
                }
                g(cq2Var);
            }
        }
    }

    @Override // defpackage.sn0
    public void c() {
        this.f = 0;
        this.g = 0;
        this.i = false;
        this.l = -9223372036854775807L;
    }

    @Override // defpackage.sn0
    public void d(ps0 ps0Var, c14.d dVar) {
        dVar.a();
        this.e = dVar.b();
        this.d = ps0Var.f(dVar.c(), 1);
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

    public mc2(@Nullable String str) {
        this.f = 0;
        cq2 cq2Var = new cq2(4);
        this.f24164a = cq2Var;
        cq2Var.e()[0] = -1;
        this.f24165b = new nc2.a();
        this.l = -9223372036854775807L;
        this.f24166c = str;
    }
}
