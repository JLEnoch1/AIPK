package kotlin.collections;

import defpackage.pn1;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class j extends i {
    public static <T> List<T> c(T[] tArr) {
        pn1.f(tArr, "<this>");
        List<T> listA = l.a(tArr);
        pn1.e(listA, "asList(this)");
        return listA;
    }

    public static byte[] d(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        pn1.f(bArr, "<this>");
        pn1.f(bArr2, "destination");
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
        return bArr2;
    }

    public static <T> T[] e(T[] tArr, T[] tArr2, int i, int i2, int i3) {
        pn1.f(tArr, "<this>");
        pn1.f(tArr2, "destination");
        System.arraycopy(tArr, i2, tArr2, i, i3 - i2);
        return tArr2;
    }

    public static /* synthetic */ byte[] f(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length;
        }
        return d(bArr, bArr2, i, i2, i3);
    }

    public static /* synthetic */ Object[] g(Object[] objArr, Object[] objArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = objArr.length;
        }
        return e(objArr, objArr2, i, i2, i3);
    }

    public static byte[] h(byte[] bArr, int i, int i2) {
        pn1.f(bArr, "<this>");
        h.b(i2, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
        pn1.e(bArrCopyOfRange, "copyOfRange(this, fromIndex, toIndex)");
        return bArrCopyOfRange;
    }

    public static char[] i(char[] cArr, int i, int i2) {
        pn1.f(cArr, "<this>");
        h.b(i2, cArr.length);
        char[] cArrCopyOfRange = Arrays.copyOfRange(cArr, i, i2);
        pn1.e(cArrCopyOfRange, "copyOfRange(this, fromIndex, toIndex)");
        return cArrCopyOfRange;
    }

    public static <T> T[] j(T[] tArr, int i, int i2) {
        pn1.f(tArr, "<this>");
        h.b(i2, tArr.length);
        T[] tArr2 = (T[]) Arrays.copyOfRange(tArr, i, i2);
        pn1.e(tArr2, "copyOfRange(this, fromIndex, toIndex)");
        return tArr2;
    }

    public static void k(int[] iArr, int i, int i2, int i3) {
        pn1.f(iArr, "<this>");
        Arrays.fill(iArr, i2, i3, i);
    }

    public static <T> void l(T[] tArr, T t, int i, int i2) {
        pn1.f(tArr, "<this>");
        Arrays.fill(tArr, i, i2, t);
    }

    public static /* synthetic */ void m(Object[] objArr, Object obj, int i, int i2, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = objArr.length;
        }
        l(objArr, obj, i, i2);
    }

    public static <T> T[] n(T[] tArr, T[] tArr2) {
        pn1.f(tArr, "<this>");
        pn1.f(tArr2, "elements");
        int length = tArr.length;
        int length2 = tArr2.length;
        T[] tArr3 = (T[]) Arrays.copyOf(tArr, length + length2);
        System.arraycopy(tArr2, 0, tArr3, length, length2);
        pn1.e(tArr3, "result");
        return tArr3;
    }

    public static final <T> void o(T[] tArr, Comparator<? super T> comparator) {
        pn1.f(tArr, "<this>");
        pn1.f(comparator, "comparator");
        if (tArr.length > 1) {
            Arrays.sort(tArr, comparator);
        }
    }
}
