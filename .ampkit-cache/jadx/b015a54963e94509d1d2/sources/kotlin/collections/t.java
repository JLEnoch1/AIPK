package kotlin.collections;

import defpackage.am1;
import defpackage.e31;
import defpackage.em1;
import defpackage.pn1;
import defpackage.s14;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class t extends s {
    private static final <T> boolean A(List<T> list, e31<? super T, Boolean> e31Var, boolean z) {
        if (!(list instanceof RandomAccess)) {
            pn1.d(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            return z(s14.b(list), e31Var, z);
        }
        am1 it = new em1(0, o.l(list)).iterator();
        int i = 0;
        while (it.hasNext()) {
            int iNextInt = it.nextInt();
            T t = list.get(iNextInt);
            if (e31Var.invoke(t).booleanValue() != z) {
                if (i != iNextInt) {
                    list.set(i, t);
                }
                i++;
            }
        }
        if (i >= list.size()) {
            return false;
        }
        int iL = o.l(list);
        if (i > iL) {
            return true;
        }
        while (true) {
            list.remove(iL);
            if (iL == i) {
                return true;
            }
            iL--;
        }
    }

    public static <T> boolean B(List<T> list, e31<? super T, Boolean> e31Var) {
        pn1.f(list, "<this>");
        pn1.f(e31Var, "predicate");
        return A(list, e31Var, true);
    }

    public static <T> T C(List<T> list) {
        pn1.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0);
    }

    public static <T> T D(List<T> list) {
        pn1.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(o.l(list));
    }

    public static <T> boolean E(Iterable<? extends T> iterable, e31<? super T, Boolean> e31Var) {
        pn1.f(iterable, "<this>");
        pn1.f(e31Var, "predicate");
        return z(iterable, e31Var, false);
    }

    public static final <T> boolean F(Collection<? super T> collection, Iterable<? extends T> iterable) {
        pn1.f(collection, "<this>");
        pn1.f(iterable, "elements");
        return collection.retainAll(y(iterable));
    }

    public static <T> boolean w(Collection<? super T> collection, Iterable<? extends T> iterable) {
        pn1.f(collection, "<this>");
        pn1.f(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z = true;
            }
        }
        return z;
    }

    public static <T> boolean x(Collection<? super T> collection, T[] tArr) {
        pn1.f(collection, "<this>");
        pn1.f(tArr, "elements");
        return collection.addAll(j.c(tArr));
    }

    public static final <T> Collection<T> y(Iterable<? extends T> iterable) {
        pn1.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            iterable = CollectionsKt___CollectionsKt.i0(iterable);
        }
        return (Collection) iterable;
    }

    private static final <T> boolean z(Iterable<? extends T> iterable, e31<? super T, Boolean> e31Var, boolean z) {
        Iterator<? extends T> it = iterable.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (e31Var.invoke(it.next()).booleanValue() == z) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }
}
