package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.nz2;
import defpackage.o31;
import defpackage.xz2;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class b0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> extends o<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f11408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ xz2 f11409c;

        a(Iterable iterable, xz2 xz2Var) {
            this.f11408b = iterable;
            this.f11409c = xz2Var;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.l(this.f11408b.iterator(), this.f11409c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> extends o<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f11410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o31 f11411c;

        b(Iterable iterable, o31 o31Var) {
            this.f11410b = iterable;
            this.f11411c = o31Var;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.B(this.f11410b.iterator(), this.f11411c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class c<T> extends o<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f11412b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f11413c;

        class a implements Iterator<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            boolean f11414a = true;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Iterator f11415b;

            a(c cVar, Iterator it) {
                this.f11415b = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f11415b.hasNext();
            }

            @Override // java.util.Iterator
            public T next() {
                T t = (T) this.f11415b.next();
                this.f11414a = false;
                return t;
            }

            @Override // java.util.Iterator
            public void remove() {
                k.e(!this.f11414a);
                this.f11415b.remove();
            }
        }

        c(Iterable iterable, int i) {
            this.f11412b = iterable;
            this.f11413c = i;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            Iterable iterable = this.f11412b;
            if (iterable instanceof List) {
                List list = (List) iterable;
                return list.subList(Math.min(list.size(), this.f11413c), list.size()).iterator();
            }
            Iterator<T> it = iterable.iterator();
            Iterators.b(it, this.f11413c);
            return new a(this, it);
        }
    }

    @CanIgnoreReturnValue
    public static <T> boolean a(Collection<T> collection, Iterable<? extends T> iterable) {
        return iterable instanceof Collection ? collection.addAll((Collection) iterable) : Iterators.a(collection, ((Iterable) nz2.p(iterable)).iterator());
    }

    public static <T> boolean b(Iterable<T> iterable, xz2<? super T> xz2Var) {
        return Iterators.c(iterable.iterator(), xz2Var);
    }

    private static <E> Collection<E> c(Iterable<E> iterable) {
        return iterable instanceof Collection ? (Collection) iterable : Lists.l(iterable.iterator());
    }

    public static <T> Iterable<T> d(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        return o.a(iterable, iterable2);
    }

    public static <T> Iterable<T> e(Iterable<T> iterable, xz2<? super T> xz2Var) {
        nz2.p(iterable);
        nz2.p(xz2Var);
        return new a(iterable, xz2Var);
    }

    public static <T> T f(Iterable<? extends T> iterable, T t) {
        return (T) Iterators.p(iterable.iterator(), t);
    }

    public static <T> T g(Iterable<T> iterable) {
        if (!(iterable instanceof List)) {
            return (T) Iterators.n(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return (T) i(list);
    }

    public static <T> T h(Iterable<? extends T> iterable, T t) {
        if (iterable instanceof Collection) {
            if (((Collection) iterable).isEmpty()) {
                return t;
            }
            if (iterable instanceof List) {
                return (T) i(Lists.b(iterable));
            }
        }
        return (T) Iterators.o(iterable.iterator(), t);
    }

    private static <T> T i(List<T> list) {
        return list.get(list.size() - 1);
    }

    public static <T> T j(Iterable<T> iterable) {
        return (T) Iterators.q(iterable.iterator());
    }

    public static boolean k(Iterable<?> iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).isEmpty() : !iterable.iterator().hasNext();
    }

    @CanIgnoreReturnValue
    public static <T> boolean l(Iterable<T> iterable, xz2<? super T> xz2Var) {
        return ((iterable instanceof RandomAccess) && (iterable instanceof List)) ? m((List) iterable, (xz2) nz2.p(xz2Var)) : Iterators.w(iterable.iterator(), xz2Var);
    }

    private static <T> boolean m(List<T> list, xz2<? super T> xz2Var) {
        int i = 0;
        int i2 = 0;
        while (i < list.size()) {
            T t = list.get(i);
            if (!xz2Var.apply(t)) {
                if (i > i2) {
                    try {
                        list.set(i2, t);
                    } catch (IllegalArgumentException unused) {
                        o(list, xz2Var, i2, i);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        o(list, xz2Var, i2, i);
                        return true;
                    }
                }
                i2++;
            }
            i++;
        }
        list.subList(i2, list.size()).clear();
        return i != i2;
    }

    public static <T> Iterable<T> n(Iterable<T> iterable, int i) {
        nz2.p(iterable);
        nz2.e(i >= 0, "number to skip cannot be negative");
        return new c(iterable, i);
    }

    private static <T> void o(List<T> list, xz2<? super T> xz2Var, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (xz2Var.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }

    static Object[] p(Iterable<?> iterable) {
        return c(iterable).toArray();
    }

    static <T> T[] q(Iterable<? extends T> iterable, T[] tArr) {
        return (T[]) c(iterable).toArray(tArr);
    }

    public static String r(Iterable<?> iterable) {
        return Iterators.A(iterable.iterator());
    }

    public static <F, T> Iterable<T> s(Iterable<F> iterable, o31<? super F, ? extends T> o31Var) {
        nz2.p(iterable);
        nz2.p(o31Var);
        return new b(iterable, o31Var);
    }
}
