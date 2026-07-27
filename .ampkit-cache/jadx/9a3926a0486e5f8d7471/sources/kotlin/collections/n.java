package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class n extends m {
    public static final Collection c(Object[] objArr) {
        kotlin.jvm.internal.l.d(objArr, "<this>");
        return new d(objArr, false);
    }

    public static final int d(List list, Comparable comparable, int i6, int i7) {
        kotlin.jvm.internal.l.d(list, "<this>");
        m(list.size(), i6, i7);
        int i8 = i7 - 1;
        while (i6 <= i8) {
            int i9 = (i6 + i8) >>> 1;
            int iA = i4.b.a((Comparable) list.get(i9), comparable);
            if (iA < 0) {
                i6 = i9 + 1;
            } else {
                if (iA <= 0) {
                    return i9;
                }
                i8 = i9 - 1;
            }
        }
        return -(i6 + 1);
    }

    public static /* synthetic */ int e(List list, Comparable comparable, int i6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            i7 = list.size();
        }
        return d(list, comparable, i6, i7);
    }

    public static List f() {
        return x.INSTANCE;
    }

    public static r4.c g(Collection collection) {
        kotlin.jvm.internal.l.d(collection, "<this>");
        return new r4.c(0, collection.size() - 1);
    }

    public static int h(List list) {
        kotlin.jvm.internal.l.d(list, "<this>");
        return list.size() - 1;
    }

    public static List i(Object... objArr) {
        kotlin.jvm.internal.l.d(objArr, "elements");
        return objArr.length > 0 ? i.c(objArr) : f();
    }

    public static List j(Object... objArr) {
        kotlin.jvm.internal.l.d(objArr, "elements");
        return j.p(objArr);
    }

    public static List k(Object... objArr) {
        kotlin.jvm.internal.l.d(objArr, "elements");
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new d(objArr, true));
    }

    public static List l(List list) {
        kotlin.jvm.internal.l.d(list, "<this>");
        int size = list.size();
        return size != 0 ? size != 1 ? list : m.b(list.get(0)) : f();
    }

    private static final void m(int i6, int i7, int i8) {
        if (i7 > i8) {
            throw new IllegalArgumentException("fromIndex (" + i7 + ") is greater than toIndex (" + i8 + ").");
        }
        if (i7 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i7 + ") is less than zero.");
        }
        if (i8 <= i6) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i8 + ") is greater than size (" + i6 + ").");
    }

    public static void n() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void o() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
