package kotlin.collections;

import defpackage.pn1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class k extends j {
    public static <T> T A(T[] tArr) {
        pn1.f(tArr, "<this>");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    public static <T, C extends Collection<? super T>> C B(T[] tArr, C c2) {
        pn1.f(tArr, "<this>");
        pn1.f(c2, "destination");
        for (T t : tArr) {
            c2.add(t);
        }
        return c2;
    }

    public static <T> List<T> C(T[] tArr) {
        pn1.f(tArr, "<this>");
        int length = tArr.length;
        return length != 0 ? length != 1 ? D(tArr) : n.e(tArr[0]) : o.j();
    }

    public static <T> List<T> D(T[] tArr) {
        pn1.f(tArr, "<this>");
        return new ArrayList(o.g(tArr));
    }

    public static final <T> Set<T> E(T[] tArr) {
        pn1.f(tArr, "<this>");
        int length = tArr.length;
        return length != 0 ? length != 1 ? (Set) B(tArr, new LinkedHashSet(a0.e(tArr.length))) : g0.c(tArr[0]) : h0.d();
    }

    public static <T> boolean p(T[] tArr, T t) {
        pn1.f(tArr, "<this>");
        return x(tArr, t) >= 0;
    }

    public static <T> List<T> q(T[] tArr) {
        pn1.f(tArr, "<this>");
        return (List) r(tArr, new ArrayList());
    }

    public static final <C extends Collection<? super T>, T> C r(T[] tArr, C c2) {
        pn1.f(tArr, "<this>");
        pn1.f(c2, "destination");
        for (T t : tArr) {
            if (t != null) {
                c2.add(t);
            }
        }
        return c2;
    }

    public static double s(double[] dArr) {
        pn1.f(dArr, "<this>");
        if (dArr.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return dArr[0];
    }

    public static <T> T t(T[] tArr) {
        pn1.f(tArr, "<this>");
        if (tArr.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return tArr[0];
    }

    public static final int u(double[] dArr) {
        pn1.f(dArr, "<this>");
        return dArr.length - 1;
    }

    public static final <T> int v(T[] tArr) {
        pn1.f(tArr, "<this>");
        return tArr.length - 1;
    }

    public static <T> T w(T[] tArr, int i) {
        pn1.f(tArr, "<this>");
        if (i < 0 || i > v(tArr)) {
            return null;
        }
        return tArr[i];
    }

    public static <T> int x(T[] tArr, T t) {
        pn1.f(tArr, "<this>");
        int i = 0;
        if (t == null) {
            int length = tArr.length;
            while (i < length) {
                if (tArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i < length2) {
            if (pn1.a(t, tArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static double y(double[] dArr) {
        pn1.f(dArr, "<this>");
        if (dArr.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return dArr[u(dArr)];
    }

    public static char z(char[] cArr) {
        pn1.f(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }
}
