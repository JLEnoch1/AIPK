package com.google.common.collect;

import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.nz2;
import defpackage.o31;
import defpackage.or2;
import defpackage.r34;
import defpackage.sl2;
import defpackage.t34;
import defpackage.xz2;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Queue;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class Iterators {

    private enum EmptyModifiableIterator implements Iterator<Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            k.e(false);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> extends r34<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f11223a;

        a(Iterator it) {
            this.f11223a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f11223a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return (T) this.f11223a.next();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> extends AbstractIterator<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Iterator f11224c;
        final /* synthetic */ xz2 d;

        b(Iterator it, xz2 xz2Var) {
            this.f11224c = it;
            this.d = xz2Var;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.google.common.collect.AbstractIterator
        @CheckForNull
        protected T a() {
            while (this.f11224c.hasNext()) {
                T t = (T) this.f11224c.next();
                if (this.d.apply(t)) {
                    return t;
                }
            }
            return b();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, F] */
    class c<F, T> extends q0<F, T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o31 f11225b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Iterator it, o31 o31Var) {
            super(it);
            this.f11225b = o31Var;
        }

        @Override // com.google.common.collect.q0
        T a(F f) {
            return (T) this.f11225b.apply(f);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class d<T> extends r34<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f11226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f11227b;

        d(Object obj) {
            this.f11227b = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f11226a;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f11226a) {
                throw new NoSuchElementException();
            }
            this.f11226a = true;
            return (T) this.f11227b;
        }
    }

    private static final class e<T> extends com.google.common.collect.a<T> {
        static final t34<Object> e = new e(new Object[0], 0, 0, 0);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final T[] f11228c;
        private final int d;

        e(T[] tArr, int i, int i2, int i3) {
            super(i2, i3);
            this.f11228c = tArr;
            this.d = i;
        }

        @Override // com.google.common.collect.a
        protected T a(int i) {
            return this.f11228c[this.d + i];
        }
    }

    private static class f<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @CheckForNull
        private Iterator<? extends T> f11229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator<? extends T> f11230b = Iterators.i();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @CheckForNull
        private Iterator<? extends Iterator<? extends T>> f11231c;

        @CheckForNull
        private Deque<Iterator<? extends Iterator<? extends T>>> d;

        f(Iterator<? extends Iterator<? extends T>> it) {
            this.f11231c = (Iterator) nz2.p(it);
        }

        @CheckForNull
        private Iterator<? extends Iterator<? extends T>> a() {
            while (true) {
                Iterator<? extends Iterator<? extends T>> it = this.f11231c;
                if (it != null && it.hasNext()) {
                    return this.f11231c;
                }
                Deque<Iterator<? extends Iterator<? extends T>>> deque = this.d;
                if (deque == null || deque.isEmpty()) {
                    return null;
                }
                this.f11231c = this.d.removeFirst();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!((Iterator) nz2.p(this.f11230b)).hasNext()) {
                Iterator<? extends Iterator<? extends T>> itA = a();
                this.f11231c = itA;
                if (itA == null) {
                    return false;
                }
                Iterator<? extends T> next = itA.next();
                this.f11230b = next;
                if (next instanceof f) {
                    f fVar = (f) next;
                    this.f11230b = fVar.f11230b;
                    if (this.d == null) {
                        this.d = new ArrayDeque();
                    }
                    this.d.addFirst(this.f11231c);
                    if (fVar.d != null) {
                        while (!fVar.d.isEmpty()) {
                            this.d.addFirst(fVar.d.removeLast());
                        }
                    }
                    this.f11231c = fVar.f11231c;
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Iterator<? extends T> it = this.f11230b;
            this.f11229a = it;
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            Iterator<? extends T> it = this.f11229a;
            if (it == null) {
                throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
            it.remove();
            this.f11229a = null;
        }
    }

    private static class g<T> extends r34<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Queue<or2<T>> f11232a;

        class a implements Comparator<or2<T>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Comparator f11233a;

            a(g gVar, Comparator comparator) {
                this.f11233a = comparator;
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(or2<T> or2Var, or2<T> or2Var2) {
                return this.f11233a.compare(or2Var.peek(), or2Var2.peek());
            }
        }

        public g(Iterable<? extends Iterator<? extends T>> iterable, Comparator<? super T> comparator) {
            this.f11232a = new PriorityQueue(2, new a(this, comparator));
            for (Iterator<? extends T> it : iterable) {
                if (it.hasNext()) {
                    this.f11232a.add(Iterators.t(it));
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f11232a.isEmpty();
        }

        @Override // java.util.Iterator
        public T next() {
            or2<T> or2VarRemove = this.f11232a.remove();
            T next = or2VarRemove.next();
            if (or2VarRemove.hasNext()) {
                this.f11232a.add(or2VarRemove);
            }
            return next;
        }
    }

    private static class h<E> implements or2<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator<? extends E> f11234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f11235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @CheckForNull
        private E f11236c;

        public h(Iterator<? extends E> it) {
            this.f11234a = (Iterator) nz2.p(it);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f11235b || this.f11234a.hasNext();
        }

        @Override // defpackage.or2, java.util.Iterator
        public E next() {
            if (!this.f11235b) {
                return this.f11234a.next();
            }
            E e = (E) d0.a(this.f11236c);
            this.f11235b = false;
            this.f11236c = null;
            return e;
        }

        @Override // defpackage.or2
        public E peek() {
            if (!this.f11235b) {
                this.f11236c = this.f11234a.next();
                this.f11235b = true;
            }
            return (E) d0.a(this.f11236c);
        }

        @Override // java.util.Iterator
        public void remove() {
            nz2.w(!this.f11235b, "Can't remove after you've peeked at next");
            this.f11234a.remove();
        }
    }

    public static String A(Iterator<?> it) {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        boolean z = true;
        while (it.hasNext()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(it.next());
            z = false;
        }
        sb.append(']');
        return sb.toString();
    }

    public static <F, T> Iterator<T> B(Iterator<F> it, o31<? super F, ? extends T> o31Var) {
        nz2.p(o31Var);
        return new c(it, o31Var);
    }

    public static <T> r34<T> C(Iterator<? extends T> it) {
        nz2.p(it);
        return it instanceof r34 ? (r34) it : new a(it);
    }

    @CanIgnoreReturnValue
    public static <T> boolean a(Collection<T> collection, Iterator<? extends T> it) {
        nz2.p(collection);
        nz2.p(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    @CanIgnoreReturnValue
    public static int b(Iterator<?> it, int i) {
        nz2.p(it);
        int i2 = 0;
        nz2.e(i >= 0, "numberToAdvance must be nonnegative");
        while (i2 < i && it.hasNext()) {
            it.next();
            i2++;
        }
        return i2;
    }

    public static <T> boolean c(Iterator<T> it, xz2<? super T> xz2Var) {
        return r(it, xz2Var) != -1;
    }

    static <T> ListIterator<T> d(Iterator<T> it) {
        return (ListIterator) it;
    }

    static void e(Iterator<?> it) {
        nz2.p(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    public static <T> Iterator<T> f(Iterator<? extends Iterator<? extends T>> it) {
        return new f(it);
    }

    public static boolean g(Iterator<?> it, @CheckForNull Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean h(Iterator<?> it, Iterator<?> it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !sl2.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    static <T> r34<T> i() {
        return j();
    }

    static <T> t34<T> j() {
        return (t34<T>) e.e;
    }

    static <T> Iterator<T> k() {
        return EmptyModifiableIterator.INSTANCE;
    }

    public static <T> r34<T> l(Iterator<T> it, xz2<? super T> xz2Var) {
        nz2.p(it);
        nz2.p(xz2Var);
        return new b(it, xz2Var);
    }

    public static <T> T m(Iterator<T> it, xz2<? super T> xz2Var) {
        nz2.p(it);
        nz2.p(xz2Var);
        while (it.hasNext()) {
            T next = it.next();
            if (xz2Var.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    public static <T> T n(Iterator<T> it) {
        T next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static <T> T o(Iterator<? extends T> it, T t) {
        return it.hasNext() ? (T) n(it) : t;
    }

    public static <T> T p(Iterator<? extends T> it, T t) {
        return it.hasNext() ? it.next() : t;
    }

    public static <T> T q(Iterator<T> it) {
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("expected one element but was: <");
        sb.append(next);
        for (int i = 0; i < 4 && it.hasNext(); i++) {
            sb.append(", ");
            sb.append(it.next());
        }
        if (it.hasNext()) {
            sb.append(", ...");
        }
        sb.append('>');
        throw new IllegalArgumentException(sb.toString());
    }

    public static <T> int r(Iterator<T> it, xz2<? super T> xz2Var) {
        nz2.q(xz2Var, "predicate");
        int i = 0;
        while (it.hasNext()) {
            if (xz2Var.apply(it.next())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static <T> r34<T> s(Iterable<? extends Iterator<? extends T>> iterable, Comparator<? super T> comparator) {
        nz2.q(iterable, "iterators");
        nz2.q(comparator, "comparator");
        return new g(iterable, comparator);
    }

    public static <T> or2<T> t(Iterator<? extends T> it) {
        return it instanceof h ? (h) it : new h(it);
    }

    @CheckForNull
    static <T> T u(Iterator<T> it) {
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        it.remove();
        return next;
    }

    @CanIgnoreReturnValue
    public static boolean v(Iterator<?> it, Collection<?> collection) {
        nz2.p(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    @CanIgnoreReturnValue
    public static <T> boolean w(Iterator<T> it, xz2<? super T> xz2Var) {
        nz2.p(xz2Var);
        boolean z = false;
        while (it.hasNext()) {
            if (xz2Var.apply(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    @CanIgnoreReturnValue
    public static boolean x(Iterator<?> it, Collection<?> collection) {
        nz2.p(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static <T> r34<T> y(T t) {
        return new d(t);
    }

    public static int z(Iterator<?> it) {
        long j = 0;
        while (it.hasNext()) {
            it.next();
            j++;
        }
        return Ints.m(j);
    }
}
