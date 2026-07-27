package defpackage;

import com.bykv.vk.component.ttvideo.player.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.rtsp.h;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
final class x93 implements z93 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f27687c;
    private cz3 d;
    private int e;
    private int h;
    private long i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cq2 f27686b = new cq2(jd2.f23021a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cq2 f27685a = new cq2();
    private long f = -9223372036854775807L;
    private int g = -1;

    public x93(h hVar) {
        this.f27687c = hVar;
    }

    private static int e(int i) {
        return i == 5 ? 1 : 0;
    }

    @RequiresNonNull({"trackOutput"})
    private void f(cq2 cq2Var, int i) {
        byte b2 = cq2Var.e()[0];
        byte b3 = cq2Var.e()[1];
        int i2 = (b2 & 224) | (b3 & 31);
        boolean z = (b3 & 128) > 0;
        boolean z2 = (b3 & 64) > 0;
        if (z) {
            this.h += j();
            cq2Var.e()[1] = (byte) i2;
            this.f27685a.P(cq2Var.e());
            this.f27685a.S(1);
        } else {
            int iB = y93.b(this.g);
            if (i != iB) {
                yy1.i("RtpH264Reader", p54.C("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(iB), Integer.valueOf(i)));
                return;
            } else {
                this.f27685a.P(cq2Var.e());
                this.f27685a.S(2);
            }
        }
        int iA = this.f27685a.a();
        this.d.a(this.f27685a, iA);
        this.h += iA;
        if (z2) {
            this.e = e(i2 & 31);
        }
    }

    @RequiresNonNull({"trackOutput"})
    private void g(cq2 cq2Var) {
        int iA = cq2Var.a();
        this.h += j();
        this.d.a(cq2Var, iA);
        this.h += iA;
        this.e = e(cq2Var.e()[0] & 31);
    }

    @RequiresNonNull({"trackOutput"})
    private void h(cq2 cq2Var) {
        cq2Var.F();
        while (cq2Var.a() > 4) {
            int iL = cq2Var.L();
            this.h += j();
            this.d.a(cq2Var, iL);
            this.h += iL;
        }
        this.e = 0;
    }

    private static long i(long j, long j2, long j3) {
        return j + p54.R0(j2 - j3, C.MICROS_PER_SECOND, 90000L);
    }

    private int j() {
        this.f27686b.S(0);
        int iA = this.f27686b.a();
        ((cz3) mf.e(this.d)).a(this.f27686b, iA);
        return iA;
    }

    @Override // defpackage.z93
    public void a(long j, long j2) {
        this.f = j;
        this.h = 0;
        this.i = j2;
    }

    @Override // defpackage.z93
    public void b(ps0 ps0Var, int i) {
        cz3 cz3VarF = ps0Var.f(i, 2);
        this.d = cz3VarF;
        ((cz3) p54.j(cz3VarF)).d(this.f27687c.f9908c);
    }

    @Override // defpackage.z93
    public void c(long j, int i) {
    }

    @Override // defpackage.z93
    public void d(cq2 cq2Var, long j, int i, boolean z) throws ParserException {
        try {
            int i2 = cq2Var.e()[0] & 31;
            mf.i(this.d);
            if (i2 > 0 && i2 < 24) {
                g(cq2Var);
            } else if (i2 == 24) {
                h(cq2Var);
            } else {
                if (i2 != 28) {
                    throw ParserException.createForMalformedManifest(String.format("RTP H264 packetization mode [%d] not supported.", Integer.valueOf(i2)), null);
                }
                f(cq2Var, i);
            }
            if (z) {
                if (this.f == -9223372036854775807L) {
                    this.f = j;
                }
                this.d.b(i(this.i, j, this.f), this.e, this.h, 0, null);
                this.h = 0;
            }
            this.g = i;
        } catch (IndexOutOfBoundsException e) {
            throw ParserException.createForMalformedManifest(null, e);
        }
    }
}
