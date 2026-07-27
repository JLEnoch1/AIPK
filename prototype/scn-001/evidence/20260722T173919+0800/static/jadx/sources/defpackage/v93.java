package defpackage;

import com.bykv.vk.component.ttvideo.player.C;
import com.google.android.exoplayer2.source.rtsp.h;
import defpackage.u0;

/* JADX INFO: loaded from: classes3.dex */
public final class v93 implements z93 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f27013a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private cz3 f27015c;
    private int d;
    private long f;
    private long g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bq2 f27014b = new bq2();
    private long e = -9223372036854775807L;

    public v93(h hVar) {
        this.f27013a = hVar;
    }

    private void e() {
        if (this.d > 0) {
            f();
        }
    }

    private void f() {
        ((cz3) p54.j(this.f27015c)).b(this.f, 1, this.d, 0, null);
        this.d = 0;
    }

    private void g(cq2 cq2Var, boolean z, int i, long j) {
        int iA = cq2Var.a();
        ((cz3) mf.e(this.f27015c)).a(cq2Var, iA);
        this.d += iA;
        this.f = j;
        if (z && i == 3) {
            f();
        }
    }

    private void h(cq2 cq2Var, int i, long j) {
        this.f27014b.n(cq2Var.e());
        this.f27014b.s(2);
        for (int i2 = 0; i2 < i; i2++) {
            u0.b bVarF = u0.f(this.f27014b);
            ((cz3) mf.e(this.f27015c)).a(cq2Var, bVarF.e);
            ((cz3) p54.j(this.f27015c)).b(j, 1, bVarF.e, 0, null);
            j += ((long) (bVarF.f / bVarF.f26647c)) * C.MICROS_PER_SECOND;
            this.f27014b.s(bVarF.e);
        }
    }

    private void i(cq2 cq2Var, long j) {
        int iA = cq2Var.a();
        ((cz3) mf.e(this.f27015c)).a(cq2Var, iA);
        ((cz3) p54.j(this.f27015c)).b(j, 1, iA, 0, null);
    }

    private static long j(long j, long j2, long j3, int i) {
        return j + p54.R0(j2 - j3, C.MICROS_PER_SECOND, i);
    }

    @Override // defpackage.z93
    public void a(long j, long j2) {
        this.e = j;
        this.g = j2;
    }

    @Override // defpackage.z93
    public void b(ps0 ps0Var, int i) {
        cz3 cz3VarF = ps0Var.f(i, 1);
        this.f27015c = cz3VarF;
        cz3VarF.d(this.f27013a.f9908c);
    }

    @Override // defpackage.z93
    public void c(long j, int i) {
        mf.g(this.e == -9223372036854775807L);
        this.e = j;
    }

    @Override // defpackage.z93
    public void d(cq2 cq2Var, long j, int i, boolean z) {
        int iF = cq2Var.F() & 3;
        int iF2 = cq2Var.F() & 255;
        long j2 = j(this.g, j, this.e, this.f27013a.f9907b);
        if (iF == 0) {
            e();
            if (iF2 == 1) {
                i(cq2Var, j2);
                return;
            } else {
                h(cq2Var, iF2, j2);
                return;
            }
        }
        if (iF == 1 || iF == 2) {
            e();
        } else if (iF != 3) {
            throw new IllegalArgumentException(String.valueOf(iF));
        }
        g(cq2Var, z, iF, j2);
    }
}
