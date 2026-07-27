package cn.sharesdk.framework.utils.QRCodeUtil;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2835c;
    private final int[] d;

    public c(int i, int i2) {
        if (i < 1 || i2 < 1) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f2833a = i;
        this.f2834b = i2;
        int i3 = (i + 31) / 32;
        this.f2835c = i3;
        this.d = new int[i3 * i2];
    }

    public boolean a(int i, int i2) {
        return ((this.d[(i2 * this.f2835c) + (i / 32)] >>> (i & 31)) & 1) != 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f2833a == cVar.f2833a && this.f2834b == cVar.f2834b && this.f2835c == cVar.f2835c && Arrays.equals(this.d, cVar.d);
    }

    public int hashCode() {
        int i = this.f2833a;
        return (((((((i * 31) + i) * 31) + this.f2834b) * 31) + this.f2835c) * 31) + Arrays.hashCode(this.d);
    }

    public String toString() {
        return a("X ", "\t");
    }

    public void a(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i4 >= 1 && i3 >= 1) {
            int i5 = i3 + i;
            int i6 = i4 + i2;
            if (i6 > this.f2834b || i5 > this.f2833a) {
                throw new IllegalArgumentException("The region must fit inside the matrix");
            }
            while (i2 < i6) {
                int i7 = this.f2835c * i2;
                for (int i8 = i; i8 < i5; i8++) {
                    int[] iArr = this.d;
                    int i9 = (i8 / 32) + i7;
                    iArr[i9] = iArr[i9] | (1 << (i8 & 31));
                }
                i2++;
            }
            return;
        }
        throw new IllegalArgumentException("Height and width must be at least 1");
    }

    private c(int i, int i2, int i3, int[] iArr) {
        this.f2833a = i;
        this.f2834b = i2;
        this.f2835c = i3;
        this.d = iArr;
    }

    public String a(String str, String str2) {
        return a(str, str2, "\n");
    }

    private String a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.f2834b * (this.f2833a + 1));
        for (int i = 0; i < this.f2834b; i++) {
            for (int i2 = 0; i2 < this.f2833a; i2++) {
                sb.append(a(i2, i) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c clone() {
        return new c(this.f2833a, this.f2834b, this.f2835c, (int[]) this.d.clone());
    }
}
