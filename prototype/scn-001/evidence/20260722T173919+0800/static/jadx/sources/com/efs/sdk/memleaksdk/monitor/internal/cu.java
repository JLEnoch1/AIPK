package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.pn1;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class cu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f8764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    byte[] f8765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f8766c;
    int d;
    final boolean e;
    private final a f;
    private int g;
    private final int h;
    private final int i;
    private final double j;

    public static final class b implements cv {
        b() {
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.cv
        public int a(int i, byte[] bArr, int i2, byte[] bArr2, int i3) {
            pn1.f(bArr, "o1Array");
            pn1.f(bArr2, "o2Array");
            cu cuVar = cu.this;
            return cuVar.e ? (cuVar.b(bArr, i2 * i) > cu.this.b(bArr2, i3 * i) ? 1 : (cuVar.b(bArr, i2 * i) == cu.this.b(bArr2, i3 * i) ? 0 : -1)) : pn1.h(cuVar.a(bArr, i2 * i), cu.this.a(bArr2, i3 * i));
        }
    }

    public cu(int i, boolean z, int i2, double d) {
        this.h = i;
        this.e = z;
        this.i = i2;
        this.j = d;
        this.f8764a = i + (z ? 8 : 4);
        this.f = new a();
    }

    public final a a(long j) {
        if (this.f8765b == null) {
            int i = this.i;
            this.g = i;
            this.f8765b = new byte[i * this.f8764a];
        } else {
            int i2 = this.g;
            if (i2 == this.d) {
                int i3 = (int) (((double) i2) * this.j);
                a(i3);
                this.g = i3;
            }
        }
        this.d++;
        this.f8766c = 0;
        this.f.a(j);
        return this.f;
    }

    final long b(byte[] bArr, int i) {
        int i2 = i + 1;
        long j = (((long) bArr[i]) & 255) << 56;
        int i3 = i2 + 1;
        int i4 = i3 + 1;
        long j2 = j | ((((long) bArr[i2]) & 255) << 48) | ((((long) bArr[i3]) & 255) << 40);
        int i5 = i4 + 1;
        long j3 = j2 | ((((long) bArr[i4]) & 255) << 32);
        int i6 = i5 + 1;
        long j4 = j3 | ((((long) bArr[i5]) & 255) << 24);
        int i7 = i6 + 1;
        long j5 = j4 | ((((long) bArr[i6]) & 255) << 16);
        int i8 = i7 + 1;
        return (((long) bArr[i8]) & 255) | j5 | ((((long) bArr[i7]) & 255) << 8);
    }

    public /* synthetic */ cu(int i, boolean z, int i2, double d, int i3) {
        this(i, z, (i3 & 4) != 0 ? 4 : i2, (i3 & 8) != 0 ? 2.0d : d);
    }

    public final class a {
        public a() {
        }

        public final void a(byte b2) {
            cu cuVar = cu.this;
            int i = cuVar.f8766c;
            cuVar.f8766c = i + 1;
            int i2 = cuVar.f8764a;
            if (i >= 0 && i2 >= i) {
                int i3 = ((cuVar.d - 1) * i2) + i;
                byte[] bArr = cuVar.f8765b;
                pn1.c(bArr);
                bArr[i3] = b2;
                return;
            }
            throw new IllegalArgumentException(("Index " + i + " should be between 0 and " + cu.this.f8764a).toString());
        }

        public final void b(long j) {
            cu cuVar = cu.this;
            int i = cuVar.f8766c;
            cuVar.f8766c = i + 8;
            if (!(i >= 0 && i <= cuVar.f8764a - 8)) {
                throw new IllegalArgumentException(("Index " + i + " should be between 0 and " + (cu.this.f8764a - 8)).toString());
            }
            int i2 = ((cuVar.d - 1) * cuVar.f8764a) + i;
            byte[] bArr = cuVar.f8765b;
            pn1.c(bArr);
            int i3 = i2 + 1;
            bArr[i2] = (byte) ((j >>> 56) & 255);
            int i4 = i3 + 1;
            bArr[i3] = (byte) ((j >>> 48) & 255);
            int i5 = i4 + 1;
            bArr[i4] = (byte) ((j >>> 40) & 255);
            int i6 = i5 + 1;
            bArr[i5] = (byte) ((j >>> 32) & 255);
            int i7 = i6 + 1;
            bArr[i6] = (byte) ((j >>> 24) & 255);
            int i8 = i7 + 1;
            bArr[i7] = (byte) ((j >>> 16) & 255);
            bArr[i8] = (byte) ((j >>> 8) & 255);
            bArr[i8 + 1] = (byte) (j & 255);
        }

        public final void a(long j) {
            if (cu.this.e) {
                b(j);
            } else {
                a((int) j);
            }
        }

        public final void a(int i) {
            cu cuVar = cu.this;
            int i2 = cuVar.f8766c;
            cuVar.f8766c = i2 + 4;
            if (i2 >= 0 && i2 <= cuVar.f8764a + (-4)) {
                int i3 = ((cuVar.d - 1) * cuVar.f8764a) + i2;
                byte[] bArr = cuVar.f8765b;
                pn1.c(bArr);
                int i4 = i3 + 1;
                bArr[i3] = (byte) ((i >>> 24) & 255);
                int i5 = i4 + 1;
                bArr[i4] = (byte) ((i >>> 16) & 255);
                bArr[i5] = (byte) ((i >>> 8) & 255);
                bArr[i5 + 1] = (byte) (i & 255);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Index ");
            sb.append(i2);
            sb.append(" should be between 0 and ");
            sb.append(cu.this.f8764a - 4);
            throw new IllegalArgumentException(sb.toString().toString());
        }

        public final void a(long j, int i) {
            cu cuVar = cu.this;
            int i2 = cuVar.f8766c;
            cuVar.f8766c = i2 + i;
            if (i2 >= 0 && i2 <= cuVar.f8764a - i) {
                int i3 = ((cuVar.d - 1) * cuVar.f8764a) + i2;
                byte[] bArr = cuVar.f8765b;
                pn1.c(bArr);
                int i4 = (i - 1) * 8;
                while (i4 >= 8) {
                    bArr[i3] = (byte) (255 & (j >>> i4));
                    i4 -= 8;
                    i3++;
                }
                bArr[i3] = (byte) (j & 255);
                return;
            }
            throw new IllegalArgumentException(("Index " + i2 + " should be between 0 and " + (cu.this.f8764a - i)).toString());
        }
    }

    public final cs a() {
        if (this.d == 0) {
            return new cs(this.e, this.h, new byte[0]);
        }
        byte[] bArrCopyOf = this.f8765b;
        pn1.c(bArrCopyOf);
        cw.f8769a.a(bArrCopyOf, 0, this.d, this.f8764a, new b());
        int length = bArrCopyOf.length;
        int i = this.d;
        int i2 = this.f8764a;
        if (length > i * i2) {
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, i * i2);
            pn1.e(bArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
        }
        this.f8765b = null;
        this.d = 0;
        return new cs(this.e, this.h, bArrCopyOf);
    }

    final int a(byte[] bArr, int i) {
        int i2 = i + 1;
        int i3 = i2 + 1;
        int i4 = ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i5 = i3 + 1;
        return (bArr[i5] & 255) | i4 | ((bArr[i3] & 255) << 8);
    }

    private final void a(int i) {
        int i2 = this.f8764a;
        byte[] bArr = new byte[i * i2];
        System.arraycopy(this.f8765b, 0, bArr, 0, this.d * i2);
        this.f8765b = bArr;
    }
}
