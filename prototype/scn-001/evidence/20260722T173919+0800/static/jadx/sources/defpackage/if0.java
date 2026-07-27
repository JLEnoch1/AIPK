package defpackage;

import com.umeng.analytics.pro.ei;
import defpackage.si1;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class if0 implements si1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f22209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f22210c;
    private static final byte[] d;
    private static final int e;
    private static final byte[] f;
    private static final byte[] g;
    private static final byte[] h;
    private static final int i;
    private static final byte[] j;
    private static final int k;
    private static final String[] l;
    private static final int m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f22211a = qn1.a(21, 20, f22210c, e, 6, i, k, m);

    static {
        byte[] bArr = {-1, -40, -1};
        f22209b = bArr;
        f22210c = bArr.length;
        byte[] bArr2 = {-119, 80, 78, 71, ei.k, 10, 26, 10};
        d = bArr2;
        e = bArr2.length;
        f = ui1.a("GIF87a");
        g = ui1.a("GIF89a");
        byte[] bArrA = ui1.a("BM");
        h = bArrA;
        i = bArrA.length;
        byte[] bArr3 = {0, 0, 1, 0};
        j = bArr3;
        k = bArr3.length;
        String[] strArr = {"heic", "heix", "hevc", "hevx", "mif1", "msf1"};
        l = strArr;
        m = ui1.a("ftyp" + strArr[0]).length;
    }

    private static si1 c(byte[] bArr, int i2) {
        kz2.b(ad4.h(bArr, 0, i2));
        return ad4.g(bArr, 0) ? jf0.f : ad4.f(bArr, 0) ? jf0.g : ad4.c(bArr, 0, i2) ? ad4.b(bArr, 0) ? jf0.j : ad4.d(bArr, 0) ? jf0.i : jf0.h : si1.f26209c;
    }

    private static boolean d(byte[] bArr, int i2) {
        byte[] bArr2 = h;
        if (i2 < bArr2.length) {
            return false;
        }
        return ui1.c(bArr, bArr2);
    }

    private static boolean e(byte[] bArr, int i2) {
        if (i2 < 6) {
            return false;
        }
        return ui1.c(bArr, f) || ui1.c(bArr, g);
    }

    private static boolean f(byte[] bArr, int i2) {
        if (i2 < m || bArr[3] < 8) {
            return false;
        }
        for (String str : l) {
            if (ui1.b(bArr, bArr.length, ui1.a("ftyp" + str), m) > -1) {
                return true;
            }
        }
        return false;
    }

    private static boolean g(byte[] bArr, int i2) {
        byte[] bArr2 = j;
        if (i2 < bArr2.length) {
            return false;
        }
        return ui1.c(bArr, bArr2);
    }

    private static boolean h(byte[] bArr, int i2) {
        byte[] bArr2 = f22209b;
        return i2 >= bArr2.length && ui1.c(bArr, bArr2);
    }

    private static boolean i(byte[] bArr, int i2) {
        byte[] bArr2 = d;
        return i2 >= bArr2.length && ui1.c(bArr, bArr2);
    }

    @Override // si1.a
    @Nullable
    public final si1 a(byte[] bArr, int i2) {
        kz2.g(bArr);
        return ad4.h(bArr, 0, i2) ? c(bArr, i2) : h(bArr, i2) ? jf0.f23052a : i(bArr, i2) ? jf0.f23053b : e(bArr, i2) ? jf0.f23054c : d(bArr, i2) ? jf0.d : g(bArr, i2) ? jf0.e : f(bArr, i2) ? jf0.k : si1.f26209c;
    }

    @Override // si1.a
    public int b() {
        return this.f22211a;
    }
}
