package g1;

import c1.j;

/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long[] f10614d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f10615a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10617c;

    public static long a(byte[] bArr, int i6, boolean z5) {
        long j6 = ((long) bArr[0]) & 255;
        if (z5) {
            j6 &= ~f10614d[i6 - 1];
        }
        for (int i7 = 1; i7 < i6; i7++) {
            j6 = (j6 << 8) | (((long) bArr[i7]) & 255);
        }
        return j6;
    }

    public static int c(int i6) {
        long j6;
        int i7 = 0;
        do {
            long[] jArr = f10614d;
            if (i7 >= jArr.length) {
                return -1;
            }
            j6 = jArr[i7] & ((long) i6);
            i7++;
        } while (j6 == 0);
        return i7;
    }

    public int b() {
        return this.f10617c;
    }

    public long d(j jVar, boolean z5, boolean z6, int i6) {
        if (this.f10616b == 0) {
            if (!jVar.d(this.f10615a, 0, 1, z5)) {
                return -1L;
            }
            int iC = c(this.f10615a[0] & 255);
            this.f10617c = iC;
            if (iC == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f10616b = 1;
        }
        int i7 = this.f10617c;
        if (i7 > i6) {
            this.f10616b = 0;
            return -2L;
        }
        if (i7 != 1) {
            jVar.readFully(this.f10615a, 1, i7 - 1);
        }
        this.f10616b = 0;
        return a(this.f10615a, this.f10617c, z6);
    }

    public void e() {
        this.f10616b = 0;
        this.f10617c = 0;
    }
}
