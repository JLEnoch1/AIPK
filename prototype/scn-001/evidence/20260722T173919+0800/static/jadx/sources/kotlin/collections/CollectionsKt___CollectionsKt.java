package kotlin.collections;

import defpackage.c31;
import defpackage.e31;
import defpackage.k14;
import defpackage.nh3;
import defpackage.pn1;
import defpackage.uk1;
import defpackage.vk1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class CollectionsKt___CollectionsKt extends v {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements nh3<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f23430a;

        public a(Iterable iterable) {
            this.f23430a = iterable;
        }

        @Override // defpackage.nh3
        public Iterator<T> iterator() {
            return this.f23430a.iterator();
        }
    }

    public static <T> nh3<T> H(Iterable<? extends T> iterable) {
        pn1.f(iterable, "<this>");
        return new a(iterable);
    }

    public static <T> List<T> I(Iterable<? extends T> iterable) {
        pn1.f(iterable, "<this>");
        return i0(l0(iterable));
    }

    public static <T> List<T> J(Iterable<? extends T> iterable) {
        pn1.f(iterable, "<this>");
        return (List) K(iterable, new ArrayList());
    }

    public static final <C extends Collection<? super T>, T> C K(Iterable<? extends T> iterable, C c2) {
        pn1.f(iterable, "<this>");
        pn1.f(c2, "destination");
        for (T t : iterable) {
            if (t != null) {
                c2.add(t);
            }
        }
        return c2;
    }

    public static <T> T L(Iterable<? extends T> iterable) {
        pn1.f(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) M((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static <T> T M(List<? extends T> list) {
        pn1.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static <T> T N(Iterable<? extends T> iterable) {
        pn1.f(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(0);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static <T> T O(List<? extends T> list) {
        pn1.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static <T> T P(List<? extends T> list, int i) {
        pn1.f(list, "<this>");
        if (i < 0 || i > o.l(list)) {
            return null;
        }
        return list.get(i);
    }

    public static <T> Set<T> Q(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        pn1.f(iterable, "<this>");
        pn1.f(iterable2, "other");
        Set<T> setL0 = l0(iterable);
        t.F(setL0, iterable2);
        return setL0;
    }

    public static final <T, A extends Appendable> A R(Iterable<? extends T> iterable, A a2, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, e31<? super T, ? extends CharSequence> e31Var) throws IOException {
        pn1.f(iterable, "<this>");
        pn1.f(a2, "buffer");
        pn1.f(charSequence, "separator");
        pn1.f(charSequence2, "prefix");
        pn1.f(charSequence3, "postfix");
        pn1.f(charSequence4, "truncated");
        a2.append(charSequence2);
        int i2 = 0;
        for (T t : iterable) {
            i2++;
            if (i2 > 1) {
                a2.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            kotlin.text.i.a(a2, t, e31Var);
        }
        if (i >= 0 && i2 > i) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    public static final <T> String T(Iterable<? extends T> iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, e31<? super T, ? extends CharSequence> e31Var) {
        pn1.f(iterable, "<this>");
        pn1.f(charSequence, "separator");
        pn1.f(charSequence2, "prefix");
        pn1.f(charSequence3, "postfix");
        pn1.f(charSequence4, "truncated");
        String string = ((StringBuilder) R(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, e31Var)).toString();
        pn1.e(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        return string;
    }

    public static /* synthetic */ String U(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, e31 e31Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            e31Var = null;
        }
        return T(iterable, charSequence, charSequence5, charSequence6, i3, charSequence7, e31Var);
    }

    public static <T> T V(Iterable<? extends T> iterable) {
        pn1.f(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) W((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static <T> T W(List<? extends T> list) {
        pn1.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(o.l(list));
    }

    public static <T> T X(List<? extends T> list) {
        pn1.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static <T extends Comparable<? super T>> T Y(Iterable<? extends T> iterable) {
        pn1.f(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    public static <T extends Comparable<? super T>> T Z(Iterable<? extends T> iterable) {
        pn1.f(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    public static <T> List<T> a0(Collection<? extends T> collection, Iterable<? extends T> iterable) {
        pn1.f(collection, "<this>");
        pn1.f(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            t.w(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static <T> List<T> b0(Collection<? extends T> collection, T[] tArr) {
        pn1.f(collection, "<this>");
        pn1.f(tArr, "elements");
        ArrayList arrayList = new ArrayList(collection.size() + tArr.length);
        arrayList.addAll(collection);
        t.x(arrayList, tArr);
        return arrayList;
    }

    public static <T> T c0(Iterable<? extends T> iterable) {
        pn1.f(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) d0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    public static final <T> T d0(List<? extends T> list) {
        pn1.f(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static <T> T e0(List<? extends T> list) {
        pn1.f(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> List<T> f0(Iterable<? extends T> iterable, Comparator<? super T> comparator) {
        pn1.f(iterable, "<this>");
        pn1.f(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List<T> listJ0 = j0(iterable);
            s.v(listJ0, comparator);
            return listJ0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return i0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        j.o(array, comparator);
        return j.c(array);
    }

    public static <T> List<T> g0(Iterable<? extends T> iterable, int i) {
        pn1.f(iterable, "<this>");
        int i2 = 0;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return o.j();
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return i0(iterable);
            }
            if (i == 1) {
                return n.e(L(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return o.o(arrayList);
    }

    public static <T, C extends Collection<? super T>> C h0(Iterable<? extends T> iterable, C c2) {
        pn1.f(iterable, "<this>");
        pn1.f(c2, "destination");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            c2.add(it.next());
        }
        return c2;
    }

    public static <T> List<T> i0(Iterable<? extends T> iterable) {
        pn1.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return o.o(j0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return o.j();
        }
        if (size != 1) {
            return k0(collection);
        }
        return n.e(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static final <T> List<T> j0(Iterable<? extends T> iterable) {
        pn1.f(iterable, "<this>");
        return iterable instanceof Collection ? k0((Collection) iterable) : (List) h0(iterable, new ArrayList());
    }

    public static <T> List<T> k0(Collection<? extends T> collection) {
        pn1.f(collection, "<this>");
        return new ArrayList(collection);
    }

    public static final <T> Set<T> l0(Iterable<? extends T> iterable) {
        pn1.f(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) h0(iterable, new LinkedHashSet());
    }

    public static <T> Set<T> m0(Iterable<? extends T> iterable) {
        pn1.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return h0.e((Set) h0(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return h0.d();
        }
        if (size != 1) {
            return (Set) h0(iterable, new LinkedHashSet(a0.e(collection.size())));
        }
        return g0.c(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static <T> Iterable<uk1<T>> n0(final Iterable<? extends T> iterable) {
        pn1.f(iterable, "<this>");
        return new vk1(new c31<Iterator<? extends T>>() { // from class: kotlin.collections.CollectionsKt___CollectionsKt$withIndex$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // defpackage.c31
            public final Iterator<T> invoke() {
                return iterable.iterator();
            }
        });
    }

    public static <T, R> List<Pair<T, R>> o0(Iterable<? extends T> iterable, Iterable<? extends R> iterable2) {
        pn1.f(iterable, "<this>");
        pn1.f(iterable2, "other");
        Iterator<? extends T> it = iterable.iterator();
        Iterator<? extends R> it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(p.s(iterable, 10), p.s(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(k14.a(it.next(), it2.next()));
        }
        return arrayList;
    }
}
