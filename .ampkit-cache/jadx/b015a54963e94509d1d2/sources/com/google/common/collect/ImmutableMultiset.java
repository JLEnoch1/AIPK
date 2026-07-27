package com.google.common.collect;

import androidx.exifinterface.media.ExifInterface;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.c0;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.CompatibleWith;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.concurrent.LazyInit;
import defpackage.nz2;
import defpackage.r34;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ImmutableMultiset<E> extends ImmutableMultisetGwtSerializationDependencies<E> implements c0<E> {

    @CheckForNull
    @LazyInit
    private transient ImmutableList<E> asList;

    @CheckForNull
    @LazyInit
    private transient ImmutableSet<c0.a<E>> entrySet;

    private final class EntrySet extends IndexedImmutableSet<c0.a<E>> {
        private static final long serialVersionUID = 0;

        private EntrySet() {
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object obj) {
            if (!(obj instanceof c0.a)) {
                return false;
            }
            c0.a aVar = (c0.a) obj;
            return aVar.getCount() > 0 && ImmutableMultiset.this.count(aVar.getElement()) == aVar.getCount();
        }

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return ImmutableMultiset.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return ImmutableMultiset.this.isPartialView();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ImmutableMultiset.this.elementSet().size();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        Object writeReplace() {
            return new EntrySetSerializedForm(ImmutableMultiset.this);
        }

        /* synthetic */ EntrySet(ImmutableMultiset immutableMultiset, a aVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.IndexedImmutableSet
        public c0.a<E> get(int i) {
            return ImmutableMultiset.this.getEntry(i);
        }
    }

    static class EntrySetSerializedForm<E> implements Serializable {
        final ImmutableMultiset<E> multiset;

        EntrySetSerializedForm(ImmutableMultiset<E> immutableMultiset) {
            this.multiset = immutableMultiset;
        }

        Object readResolve() {
            return this.multiset.entrySet();
        }
    }

    class a extends r34<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @CheckForNull
        E f11209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Iterator f11210c;

        a(ImmutableMultiset immutableMultiset, Iterator it) {
            this.f11210c = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f11208a > 0 || this.f11210c.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (this.f11208a <= 0) {
                c0.a aVar = (c0.a) this.f11210c.next();
                this.f11209b = (E) aVar.getElement();
                this.f11208a = aVar.getCount();
            }
            this.f11208a--;
            E e = this.f11209b;
            Objects.requireNonNull(e);
            return e;
        }
    }

    public static class b<E> extends ImmutableCollection.b<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @CheckForNull
        f0<E> f11211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f11212b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f11213c;

        public b() {
            this(4);
        }

        @CheckForNull
        static <T> f0<T> l(Iterable<T> iterable) {
            if (iterable instanceof RegularImmutableMultiset) {
                return ((RegularImmutableMultiset) iterable).contents;
            }
            if (iterable instanceof AbstractMapBasedMultiset) {
                return ((AbstractMapBasedMultiset) iterable).backingMap;
            }
            return null;
        }

        @Override // com.google.common.collect.ImmutableCollection.b
        @CanIgnoreReturnValue
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public b<E> a(E e) {
            return j(e, 1);
        }

        @CanIgnoreReturnValue
        public b<E> g(E... eArr) {
            super.b(eArr);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @CanIgnoreReturnValue
        public b<E> h(Iterable<? extends E> iterable) {
            Objects.requireNonNull(this.f11211a);
            if (iterable instanceof c0) {
                c0 c0VarD = Multisets.d(iterable);
                f0 f0VarL = l(c0VarD);
                if (f0VarL != null) {
                    f0<E> f0Var = this.f11211a;
                    f0Var.d(Math.max(f0Var.C(), f0VarL.C()));
                    for (int iE = f0VarL.e(); iE >= 0; iE = f0VarL.s(iE)) {
                        j(f0VarL.i(iE), f0VarL.k(iE));
                    }
                } else {
                    Set<c0.a<E>> setEntrySet = c0VarD.entrySet();
                    f0<E> f0Var2 = this.f11211a;
                    f0Var2.d(Math.max(f0Var2.C(), setEntrySet.size()));
                    for (c0.a<E> aVar : c0VarD.entrySet()) {
                        j(aVar.getElement(), aVar.getCount());
                    }
                }
            } else {
                super.c(iterable);
            }
            return this;
        }

        @CanIgnoreReturnValue
        public b<E> i(Iterator<? extends E> it) {
            super.d(it);
            return this;
        }

        @CanIgnoreReturnValue
        public b<E> j(E e, int i) {
            Objects.requireNonNull(this.f11211a);
            if (i == 0) {
                return this;
            }
            if (this.f11212b) {
                this.f11211a = new f0<>(this.f11211a);
                this.f11213c = false;
            }
            this.f11212b = false;
            nz2.p(e);
            f0<E> f0Var = this.f11211a;
            f0Var.u(e, i + f0Var.f(e));
            return this;
        }

        public ImmutableMultiset<E> k() {
            Objects.requireNonNull(this.f11211a);
            if (this.f11211a.C() == 0) {
                return ImmutableMultiset.of();
            }
            if (this.f11213c) {
                this.f11211a = new f0<>(this.f11211a);
                this.f11213c = false;
            }
            this.f11212b = true;
            return new RegularImmutableMultiset(this.f11211a);
        }

        b(int i) {
            this.f11212b = false;
            this.f11213c = false;
            this.f11211a = f0.c(i);
        }

        b(boolean z) {
            this.f11212b = false;
            this.f11213c = false;
            this.f11211a = null;
        }
    }

    ImmutableMultiset() {
    }

    public static <E> b<E> builder() {
        return new b<>();
    }

    private static <E> ImmutableMultiset<E> copyFromElements(E... eArr) {
        return new b().g(eArr).k();
    }

    static <E> ImmutableMultiset<E> copyFromEntries(Collection<? extends c0.a<? extends E>> collection) {
        b bVar = new b(collection.size());
        for (c0.a<? extends E> aVar : collection) {
            bVar.j(aVar.getElement(), aVar.getCount());
        }
        return bVar.k();
    }

    public static <E> ImmutableMultiset<E> copyOf(E[] eArr) {
        return copyFromElements(eArr);
    }

    private ImmutableSet<c0.a<E>> createEntrySet() {
        return isEmpty() ? ImmutableSet.of() : new EntrySet(this, null);
    }

    public static <E> ImmutableMultiset<E> of() {
        return RegularImmutableMultiset.EMPTY;
    }

    @Override // com.google.common.collect.c0
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final int add(E e, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList<E> asList() {
        ImmutableList<E> immutableList = this.asList;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> immutableListAsList = super.asList();
        this.asList = immutableListAsList;
        return immutableListAsList;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return count(obj) > 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    int copyIntoArray(Object[] objArr, int i) {
        r34<c0.a<E>> it = entrySet().iterator();
        while (it.hasNext()) {
            c0.a<E> next = it.next();
            Arrays.fill(objArr, i, next.getCount() + i, next.getElement());
            i += next.getCount();
        }
        return i;
    }

    public abstract /* synthetic */ int count(@CheckForNull @CompatibleWith(ExifInterface.LONGITUDE_EAST) Object obj);

    @Override // com.google.common.collect.c0
    public abstract ImmutableSet<E> elementSet();

    @Override // java.util.Collection, com.google.common.collect.c0
    public boolean equals(@CheckForNull Object obj) {
        return Multisets.f(this, obj);
    }

    abstract c0.a<E> getEntry(int i);

    @Override // java.util.Collection, com.google.common.collect.c0
    public int hashCode() {
        return Sets.d(entrySet());
    }

    @Override // com.google.common.collect.c0
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final int remove(@CheckForNull Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c0
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final int setCount(E e, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.ImmutableCollection
    abstract Object writeReplace();

    public static <E> ImmutableMultiset<E> copyOf(Iterable<? extends E> iterable) {
        if (iterable instanceof ImmutableMultiset) {
            ImmutableMultiset<E> immutableMultiset = (ImmutableMultiset) iterable;
            if (!immutableMultiset.isPartialView()) {
                return immutableMultiset;
            }
        }
        b bVar = new b(Multisets.h(iterable));
        bVar.h(iterable);
        return bVar.k();
    }

    public static <E> ImmutableMultiset<E> of(E e) {
        return copyFromElements(e);
    }

    @Override // com.google.common.collect.c0
    public ImmutableSet<c0.a<E>> entrySet() {
        ImmutableSet<c0.a<E>> immutableSet = this.entrySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<c0.a<E>> immutableSetCreateEntrySet = createEntrySet();
        this.entrySet = immutableSetCreateEntrySet;
        return immutableSetCreateEntrySet;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public r34<E> iterator() {
        return new a(this, entrySet().iterator());
    }

    @Override // com.google.common.collect.c0
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final boolean setCount(E e, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2) {
        return copyFromElements(e, e2);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3) {
        return copyFromElements(e, e2, e3);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4) {
        return copyFromElements(e, e2, e3, e4);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4, E e5) {
        return copyFromElements(e, e2, e3, e4, e5);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        return new b().a(e).a(e2).a(e3).a(e4).a(e5).a(e6).g(eArr).k();
    }

    public static <E> ImmutableMultiset<E> copyOf(Iterator<? extends E> it) {
        return new b().i(it).k();
    }
}
