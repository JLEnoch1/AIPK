package w1;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public interface t0 {

    public static class a implements t0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Random f14447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f14448b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f14449c;

        public a(int i6) {
            this(i6, new Random());
        }

        private static int[] i(int i6, Random random) {
            int[] iArr = new int[i6];
            int i7 = 0;
            while (i7 < i6) {
                int i8 = i7 + 1;
                int iNextInt = random.nextInt(i8);
                iArr[i7] = iArr[iNextInt];
                iArr[iNextInt] = i7;
                i7 = i8;
            }
            return iArr;
        }

        @Override // w1.t0
        public int a() {
            return this.f14448b.length;
        }

        @Override // w1.t0
        public t0 b(int i6, int i7) {
            int i8 = i7 - i6;
            int[] iArr = new int[this.f14448b.length - i8];
            int i9 = 0;
            int i10 = 0;
            while (true) {
                int[] iArr2 = this.f14448b;
                if (i9 >= iArr2.length) {
                    return new a(iArr, new Random(this.f14447a.nextLong()));
                }
                int i11 = iArr2[i9];
                if (i11 < i6 || i11 >= i7) {
                    int i12 = i9 - i10;
                    if (i11 >= i6) {
                        i11 -= i8;
                    }
                    iArr[i12] = i11;
                } else {
                    i10++;
                }
                i9++;
            }
        }

        @Override // w1.t0
        public int c(int i6) {
            int i7 = this.f14449c[i6] + 1;
            int[] iArr = this.f14448b;
            if (i7 < iArr.length) {
                return iArr[i7];
            }
            return -1;
        }

        @Override // w1.t0
        public t0 d(int i6, int i7) {
            int[] iArr = new int[i7];
            int[] iArr2 = new int[i7];
            int i8 = 0;
            int i9 = 0;
            while (i9 < i7) {
                iArr[i9] = this.f14447a.nextInt(this.f14448b.length + 1);
                int i10 = i9 + 1;
                int iNextInt = this.f14447a.nextInt(i10);
                iArr2[i9] = iArr2[iNextInt];
                iArr2[iNextInt] = i9 + i6;
                i9 = i10;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f14448b.length + i7];
            int i11 = 0;
            int i12 = 0;
            while (true) {
                int[] iArr4 = this.f14448b;
                if (i8 >= iArr4.length + i7) {
                    return new a(iArr3, new Random(this.f14447a.nextLong()));
                }
                if (i11 >= i7 || i12 != iArr[i11]) {
                    int i13 = i12 + 1;
                    int i14 = iArr4[i12];
                    iArr3[i8] = i14;
                    if (i14 >= i6) {
                        iArr3[i8] = i14 + i7;
                    }
                    i12 = i13;
                } else {
                    iArr3[i8] = iArr2[i11];
                    i11++;
                }
                i8++;
            }
        }

        @Override // w1.t0
        public int e() {
            int[] iArr = this.f14448b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // w1.t0
        public int f(int i6) {
            int i7 = this.f14449c[i6] - 1;
            if (i7 >= 0) {
                return this.f14448b[i7];
            }
            return -1;
        }

        @Override // w1.t0
        public int g() {
            int[] iArr = this.f14448b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // w1.t0
        public t0 h() {
            return new a(0, new Random(this.f14447a.nextLong()));
        }

        private a(int i6, Random random) {
            this(i(i6, random), random);
        }

        private a(int[] iArr, Random random) {
            this.f14448b = iArr;
            this.f14447a = random;
            this.f14449c = new int[iArr.length];
            for (int i6 = 0; i6 < iArr.length; i6++) {
                this.f14449c[iArr[i6]] = i6;
            }
        }
    }

    int a();

    t0 b(int i6, int i7);

    int c(int i6);

    t0 d(int i6, int i7);

    int e();

    int f(int i6);

    int g();

    t0 h();
}
