package defpackage;

import com.bykv.vk.component.ttvideo.player.C;

/* JADX INFO: loaded from: classes3.dex */
final class lj implements ij {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23932c;
    public final int d;
    public final int e;
    public final int f;

    private lj(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f23930a = i;
        this.f23931b = i2;
        this.f23932c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }

    public static lj c(cq2 cq2Var) {
        int iS = cq2Var.s();
        cq2Var.T(12);
        int iS2 = cq2Var.s();
        int iS3 = cq2Var.s();
        int iS4 = cq2Var.s();
        cq2Var.T(4);
        int iS5 = cq2Var.s();
        int iS6 = cq2Var.s();
        cq2Var.T(8);
        return new lj(iS, iS2, iS3, iS4, iS5, iS6);
    }

    public long a() {
        return p54.R0(this.e, ((long) this.f23932c) * C.MICROS_PER_SECOND, this.d);
    }

    public int b() {
        int i = this.f23930a;
        if (i == 1935960438) {
            return 2;
        }
        if (i == 1935963489) {
            return 1;
        }
        if (i == 1937012852) {
            return 3;
        }
        yy1.i("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.f23930a));
        return -1;
    }

    @Override // defpackage.ij
    public int getType() {
        return 1752331379;
    }
}
