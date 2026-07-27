package defpackage;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public interface gl3 {

    public static class a implements gl3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Random f21599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f21600b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f21601c;

        public a(int i) {
            this(i, new Random());
        }

        private static int[] h(int i, Random random) {
            int[] iArr = new int[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = i2 + 1;
                int iNextInt = random.nextInt(i3);
                iArr[i2] = iArr[iNextInt];
                iArr[iNextInt] = i2;
                i2 = i3;
            }
            return iArr;
        }

        @Override // defpackage.gl3
        public gl3 a(int i, int i2) {
            int i3 = i2 - i;
            int[] iArr = new int[this.f21600b.length - i3];
            int i4 = 0;
            int i5 = 0;
            while (true) {
                int[] iArr2 = this.f21600b;
                if (i4 >= iArr2.length) {
                    return new a(iArr, new Random(this.f21599a.nextLong()));
                }
                int i6 = iArr2[i4];
                if (i6 < i || i6 >= i2) {
                    int i7 = i4 - i5;
                    if (i6 >= i) {
                        i6 -= i3;
                    }
                    iArr[i7] = i6;
                } else {
                    i5++;
                }
                i4++;
            }
        }

        @Override // defpackage.gl3
        public int b(int i) {
            int i2 = this.f21601c[i] - 1;
            if (i2 >= 0) {
                return this.f21600b[i2];
            }
            return -1;
        }

        @Override // defpackage.gl3
        public int c(int i) {
            int i2 = this.f21601c[i] + 1;
            int[] iArr = this.f21600b;
            if (i2 < iArr.length) {
                return iArr[i2];
            }
            return -1;
        }

        @Override // defpackage.gl3
        public int d() {
            int[] iArr = this.f21600b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // defpackage.gl3
        public gl3 e() {
            return new a(0, new Random(this.f21599a.nextLong()));
        }

        @Override // defpackage.gl3
        public int f() {
            int[] iArr = this.f21600b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // defpackage.gl3
        public gl3 g(int i, int i2) {
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int i3 = 0;
            int i4 = 0;
            while (i4 < i2) {
                iArr[i4] = this.f21599a.nextInt(this.f21600b.length + 1);
                int i5 = i4 + 1;
                int iNextInt = this.f21599a.nextInt(i5);
                iArr2[i4] = iArr2[iNextInt];
                iArr2[iNextInt] = i4 + i;
                i4 = i5;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f21600b.length + i2];
            int i6 = 0;
            int i7 = 0;
            while (true) {
                int[] iArr4 = this.f21600b;
                if (i3 >= iArr4.length + i2) {
                    return new a(iArr3, new Random(this.f21599a.nextLong()));
                }
                if (i6 >= i2 || i7 != iArr[i6]) {
                    int i8 = i7 + 1;
                    int i9 = iArr4[i7];
                    iArr3[i3] = i9;
                    if (i9 >= i) {
                        iArr3[i3] = i9 + i2;
                    }
                    i7 = i8;
                } else {
                    iArr3[i3] = iArr2[i6];
                    i6++;
                }
                i3++;
            }
        }

        @Override // defpackage.gl3
        public int getLength() {
            return this.f21600b.length;
        }

        private a(int i, Random random) {
            this(h(i, random), random);
        }

        private a(int[] iArr, Random random) {
            this.f21600b = iArr;
            this.f21599a = random;
            this.f21601c = new int[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                this.f21601c[iArr[i]] = i;
            }
        }
    }

    gl3 a(int i, int i2);

    int b(int i);

    int c(int i);

    int d();

    gl3 e();

    int f();

    gl3 g(int i, int i2);

    int getLength();
}
