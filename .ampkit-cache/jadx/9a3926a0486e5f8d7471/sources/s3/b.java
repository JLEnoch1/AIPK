package s3;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f13534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f13536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f13537d;

    public b(int i6) {
        this(i6, i6);
    }

    private String a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.f13535b * (this.f13534a + 1));
        for (int i6 = 0; i6 < this.f13535b; i6++) {
            for (int i7 = 0; i7 < this.f13534a; i7++) {
                sb.append(e(i7, i6) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    public void b() {
        int length = this.f13537d.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.f13537d[i6] = 0;
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b clone() {
        return new b(this.f13534a, this.f13535b, this.f13536c, (int[]) this.f13537d.clone());
    }

    public void d(int i6, int i7) {
        int i8 = (i7 * this.f13536c) + (i6 / 32);
        int[] iArr = this.f13537d;
        iArr[i8] = (1 << (i6 & 31)) ^ iArr[i8];
    }

    public boolean e(int i6, int i7) {
        return ((this.f13537d[(i7 * this.f13536c) + (i6 / 32)] >>> (i6 & 31)) & 1) != 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f13534a == bVar.f13534a && this.f13535b == bVar.f13535b && this.f13536c == bVar.f13536c && Arrays.equals(this.f13537d, bVar.f13537d);
    }

    public int[] f() {
        int length = this.f13537d.length - 1;
        while (length >= 0 && this.f13537d[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i6 = this.f13536c;
        int i7 = length / i6;
        int i8 = (length % i6) << 5;
        int i9 = 31;
        while ((this.f13537d[length] >>> i9) == 0) {
            i9--;
        }
        return new int[]{i8 + i9, i7};
    }

    public int g() {
        return this.f13535b;
    }

    public int[] h() {
        int[] iArr;
        int i6 = 0;
        while (true) {
            iArr = this.f13537d;
            if (i6 >= iArr.length || iArr[i6] != 0) {
                break;
            }
            i6++;
        }
        if (i6 == iArr.length) {
            return null;
        }
        int i7 = this.f13536c;
        int i8 = i6 / i7;
        int i9 = (i6 % i7) << 5;
        int i10 = iArr[i6];
        int i11 = 0;
        while ((i10 << (31 - i11)) == 0) {
            i11++;
        }
        return new int[]{i9 + i11, i8};
    }

    public int hashCode() {
        int i6 = this.f13534a;
        return (((((((i6 * 31) + i6) * 31) + this.f13535b) * 31) + this.f13536c) * 31) + Arrays.hashCode(this.f13537d);
    }

    public int i() {
        return this.f13534a;
    }

    public void j(int i6, int i7) {
        int i8 = (i7 * this.f13536c) + (i6 / 32);
        int[] iArr = this.f13537d;
        iArr[i8] = (1 << (i6 & 31)) | iArr[i8];
    }

    public void k(int i6, int i7, int i8, int i9) {
        if (i7 < 0 || i6 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i9 <= 0 || i8 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i10 = i8 + i6;
        int i11 = i9 + i7;
        if (i11 > this.f13535b || i10 > this.f13534a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i7 < i11) {
            int i12 = this.f13536c * i7;
            for (int i13 = i6; i13 < i10; i13++) {
                int[] iArr = this.f13537d;
                int i14 = (i13 / 32) + i12;
                iArr[i14] = iArr[i14] | (1 << (i13 & 31));
            }
            i7++;
        }
    }

    public String l(String str, String str2) {
        return a(str, str2, "\n");
    }

    public String toString() {
        return l("X ", "  ");
    }

    public b(int i6, int i7) {
        if (i6 <= 0 || i7 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f13534a = i6;
        this.f13535b = i7;
        int i8 = (i6 + 31) / 32;
        this.f13536c = i8;
        this.f13537d = new int[i8 * i7];
    }

    private b(int i6, int i7, int i8, int[] iArr) {
        this.f13534a = i6;
        this.f13535b = i7;
        this.f13536c = i8;
        this.f13537d = iArr;
    }
}
