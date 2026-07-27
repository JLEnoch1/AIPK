package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class i64 {
    private static final long[] d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f22111a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22113c;

    public static long a(byte[] bArr, int i, boolean z) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            j &= ~d[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (((long) bArr[i2]) & 255);
        }
        return j;
    }

    public static int c(int i) {
        int i2 = 0;
        while (true) {
            long[] jArr = d;
            if (i2 >= jArr.length) {
                return -1;
            }
            if ((jArr[i2] & ((long) i)) != 0) {
                return i2 + 1;
            }
            i2++;
        }
    }

    public int b() {
        return this.f22113c;
    }

    public long d(os0 os0Var, boolean z, boolean z2, int i) throws IOException {
        if (this.f22112b == 0) {
            if (!os0Var.f(this.f22111a, 0, 1, z)) {
                return -1L;
            }
            int iC = c(this.f22111a[0] & 255);
            this.f22113c = iC;
            if (iC == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f22112b = 1;
        }
        int i2 = this.f22113c;
        if (i2 > i) {
            this.f22112b = 0;
            return -2L;
        }
        if (i2 != 1) {
            os0Var.readFully(this.f22111a, 1, i2 - 1);
        }
        this.f22112b = 0;
        return a(this.f22111a, this.f22113c, z2);
    }

    public void e() {
        this.f22112b = 0;
        this.f22113c = 0;
    }
}
