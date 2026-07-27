package s3;

import io.jsonwebtoken.JwtParser;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f13532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13533b;

    public a() {
        this.f13533b = 0;
        this.f13532a = new int[1];
    }

    private void e(int i6) {
        if (i6 > (this.f13532a.length << 5)) {
            int[] iArrI = i(i6);
            int[] iArr = this.f13532a;
            System.arraycopy(iArr, 0, iArrI, 0, iArr.length);
            this.f13532a = iArrI;
        }
    }

    private static int[] i(int i6) {
        return new int[(i6 + 31) / 32];
    }

    public void a(boolean z5) {
        e(this.f13533b + 1);
        if (z5) {
            int[] iArr = this.f13532a;
            int i6 = this.f13533b;
            int i7 = i6 / 32;
            iArr[i7] = (1 << (i6 & 31)) | iArr[i7];
        }
        this.f13533b++;
    }

    public void b(a aVar) {
        int i6 = aVar.f13533b;
        e(this.f13533b + i6);
        for (int i7 = 0; i7 < i6; i7++) {
            a(aVar.f(i7));
        }
    }

    public void c(int i6, int i7) {
        if (i7 < 0 || i7 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        e(this.f13533b + i7);
        while (i7 > 0) {
            boolean z5 = true;
            if (((i6 >> (i7 - 1)) & 1) != 1) {
                z5 = false;
            }
            a(z5);
            i7--;
        }
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a clone() {
        return new a((int[]) this.f13532a.clone(), this.f13533b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f13533b == aVar.f13533b && Arrays.equals(this.f13532a, aVar.f13532a);
    }

    public boolean f(int i6) {
        return ((1 << (i6 & 31)) & this.f13532a[i6 / 32]) != 0;
    }

    public int g() {
        return this.f13533b;
    }

    public int h() {
        return (this.f13533b + 7) / 8;
    }

    public int hashCode() {
        return (this.f13533b * 31) + Arrays.hashCode(this.f13532a);
    }

    public void j(int i6, byte[] bArr, int i7, int i8) {
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = 0;
            for (int i11 = 0; i11 < 8; i11++) {
                if (f(i6)) {
                    i10 |= 1 << (7 - i11);
                }
                i6++;
            }
            bArr[i7 + i9] = (byte) i10;
        }
    }

    public void k(a aVar) {
        if (this.f13533b != aVar.f13533b) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i6 = 0;
        while (true) {
            int[] iArr = this.f13532a;
            if (i6 >= iArr.length) {
                return;
            }
            iArr[i6] = iArr[i6] ^ aVar.f13532a[i6];
            i6++;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.f13533b);
        for (int i6 = 0; i6 < this.f13533b; i6++) {
            if ((i6 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(f(i6) ? 'X' : JwtParser.SEPARATOR_CHAR);
        }
        return sb.toString();
    }

    a(int[] iArr, int i6) {
        this.f13532a = iArr;
        this.f13533b = i6;
    }
}
