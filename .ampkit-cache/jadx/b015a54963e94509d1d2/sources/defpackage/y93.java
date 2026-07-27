package defpackage;

import androidx.annotation.Nullable;
import com.google.common.math.c;

/* JADX INFO: loaded from: classes3.dex */
public final class y93 {
    private static final byte[] l = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f28332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f28333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f28334c;
    public final byte d;
    public final boolean e;
    public final byte f;
    public final int g;
    public final long h;
    public final int i;
    public final byte[] j;
    public final byte[] k;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f28335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f28336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte f28337c;
        private int d;
        private long e;
        private int f;
        private byte[] g = y93.l;
        private byte[] h = y93.l;

        public y93 i() {
            return new y93(this);
        }

        public b j(byte[] bArr) {
            mf.e(bArr);
            this.g = bArr;
            return this;
        }

        public b k(boolean z) {
            this.f28336b = z;
            return this;
        }

        public b l(boolean z) {
            this.f28335a = z;
            return this;
        }

        public b m(byte[] bArr) {
            mf.e(bArr);
            this.h = bArr;
            return this;
        }

        public b n(byte b2) {
            this.f28337c = b2;
            return this;
        }

        public b o(int i) {
            mf.a(i >= 0 && i <= 65535);
            this.d = i & 65535;
            return this;
        }

        public b p(int i) {
            this.f = i;
            return this;
        }

        public b q(long j) {
            this.e = j;
            return this;
        }
    }

    public static int b(int i) {
        return c.g(i + 1, 65536);
    }

    public static int c(int i) {
        return c.g(i - 1, 65536);
    }

    @Nullable
    public static y93 d(cq2 cq2Var) {
        byte[] bArr;
        if (cq2Var.a() < 12) {
            return null;
        }
        int iF = cq2Var.F();
        byte b2 = (byte) (iF >> 6);
        boolean z = ((iF >> 5) & 1) == 1;
        byte b3 = (byte) (iF & 15);
        if (b2 != 2) {
            return null;
        }
        int iF2 = cq2Var.F();
        boolean z2 = ((iF2 >> 7) & 1) == 1;
        byte b4 = (byte) (iF2 & 127);
        int iL = cq2Var.L();
        long jH = cq2Var.H();
        int iO = cq2Var.o();
        if (b3 > 0) {
            bArr = new byte[b3 * 4];
            for (int i = 0; i < b3; i++) {
                cq2Var.j(bArr, i * 4, 4);
            }
        } else {
            bArr = l;
        }
        byte[] bArr2 = new byte[cq2Var.a()];
        cq2Var.j(bArr2, 0, cq2Var.a());
        return new b().l(z).k(z2).n(b4).o(iL).q(jH).p(iO).j(bArr).m(bArr2).i();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y93.class != obj.getClass()) {
            return false;
        }
        y93 y93Var = (y93) obj;
        return this.f == y93Var.f && this.g == y93Var.g && this.e == y93Var.e && this.h == y93Var.h && this.i == y93Var.i;
    }

    public int hashCode() {
        int i = (((((527 + this.f) * 31) + this.g) * 31) + (this.e ? 1 : 0)) * 31;
        long j = this.h;
        return ((i + ((int) (j ^ (j >>> 32)))) * 31) + this.i;
    }

    public String toString() {
        return p54.C("RtpPacket(payloadType=%d, seq=%d, timestamp=%d, ssrc=%x, marker=%b)", Byte.valueOf(this.f), Integer.valueOf(this.g), Long.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.e));
    }

    private y93(b bVar) {
        this.f28332a = (byte) 2;
        this.f28333b = bVar.f28335a;
        this.f28334c = false;
        this.e = bVar.f28336b;
        this.f = bVar.f28337c;
        this.g = bVar.d;
        this.h = bVar.e;
        this.i = bVar.f;
        byte[] bArr = bVar.g;
        this.j = bArr;
        this.d = (byte) (bArr.length / 4);
        this.k = bVar.h;
    }
}
