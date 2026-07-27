package defpackage;

import com.bykv.vk.component.ttvideo.player.C;
import com.google.android.exoplayer2.source.rtsp.h;
import com.taobao.accs.common.Constants;

/* JADX INFO: loaded from: classes3.dex */
final class u93 implements z93 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f26729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bq2 f26730b = new bq2();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f26731c;
    private final int d;
    private final int e;
    private final int f;
    private long g;
    private cz3 h;
    private long i;

    public u93(h hVar) {
        this.f26729a = hVar;
        this.f26731c = hVar.f9907b;
        String str = (String) mf.e(hVar.d.get(Constants.KEY_MODE));
        if (lf.a(str, "AAC-hbr")) {
            this.d = 13;
            this.e = 3;
        } else {
            if (!lf.a(str, "AAC-lbr")) {
                throw new UnsupportedOperationException("AAC mode not supported");
            }
            this.d = 6;
            this.e = 2;
        }
        this.f = this.e + this.d;
    }

    private static void e(cz3 cz3Var, long j, int i) {
        cz3Var.b(j, 1, i, 0, null);
    }

    private static long f(long j, long j2, long j3, int i) {
        return j + p54.R0(j2 - j3, C.MICROS_PER_SECOND, i);
    }

    @Override // defpackage.z93
    public void a(long j, long j2) {
        this.g = j;
        this.i = j2;
    }

    @Override // defpackage.z93
    public void b(ps0 ps0Var, int i) {
        cz3 cz3VarF = ps0Var.f(i, 1);
        this.h = cz3VarF;
        cz3VarF.d(this.f26729a.f9908c);
    }

    @Override // defpackage.z93
    public void c(long j, int i) {
        this.g = j;
    }

    @Override // defpackage.z93
    public void d(cq2 cq2Var, long j, int i, boolean z) {
        mf.e(this.h);
        short sB = cq2Var.B();
        int i2 = sB / this.f;
        long jF = f(this.i, j, this.g, this.f26731c);
        this.f26730b.m(cq2Var);
        if (i2 == 1) {
            int iH = this.f26730b.h(this.d);
            this.f26730b.r(this.e);
            this.h.a(cq2Var, cq2Var.a());
            if (z) {
                e(this.h, jF, iH);
                return;
            }
            return;
        }
        cq2Var.T((sB + 7) / 8);
        for (int i3 = 0; i3 < i2; i3++) {
            int iH2 = this.f26730b.h(this.d);
            this.f26730b.r(this.e);
            this.h.a(cq2Var, iH2);
            e(this.h, jF, iH2);
            jF += p54.R0(i2, C.MICROS_PER_SECOND, this.f26731c);
        }
    }
}
