package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends kotlin.collections.a implements List {
    public static final a Companion = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void a(int i6, int i7, int i8) {
            if (i6 < 0 || i7 > i8) {
                throw new IndexOutOfBoundsException("startIndex: " + i6 + ", endIndex: " + i7 + ", size: " + i8);
            }
            if (i6 <= i7) {
                return;
            }
            throw new IllegalArgumentException("startIndex: " + i6 + " > endIndex: " + i7);
        }

        public final void b(int i6, int i7) {
            if (i6 < 0 || i6 >= i7) {
                throw new IndexOutOfBoundsException("index: " + i6 + ", size: " + i7);
            }
        }

        public final void c(int i6, int i7) {
            if (i6 < 0 || i6 > i7) {
                throw new IndexOutOfBoundsException("index: " + i6 + ", size: " + i7);
            }
        }

        public final void d(int i6, int i7, int i8) {
            if (i6 < 0 || i7 > i8) {
                throw new IndexOutOfBoundsException("fromIndex: " + i6 + ", toIndex: " + i7 + ", size: " + i8);
            }
            if (i6 <= i7) {
                return;
            }
            throw new IllegalArgumentException("fromIndex: " + i6 + " > toIndex: " + i7);
        }

        public final boolean e(Collection collection, Collection collection2) {
            kotlin.jvm.internal.l.d(collection, "c");
            kotlin.jvm.internal.l.d(collection2, "other");
            if (collection.size() != collection2.size()) {
                return false;
            }
            Iterator it = collection2.iterator();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                if (!kotlin.jvm.internal.l.a(it2.next(), it.next())) {
                    return false;
                }
            }
            return true;
        }

        public final int f(Collection collection) {
            kotlin.jvm.internal.l.d(collection, "c");
            Iterator it = collection.iterator();
            int iHashCode = 1;
            while (it.hasNext()) {
                Object next = it.next();
                iHashCode = (iHashCode * 31) + (next != null ? next.hashCode() : 0);
            }
            return iHashCode;
        }
    }

    /* JADX INFO: renamed from: kotlin.collections.b$b, reason: collision with other inner class name */
    private class C0185b implements Iterator, q4.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f11495a;

        public C0185b() {
        }

        protected final int a() {
            return this.f11495a;
        }

        protected final void b(int i6) {
            this.f11495a = i6;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f11495a < b.this.size();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            b bVar = b.this;
            int i6 = this.f11495a;
            this.f11495a = i6 + 1;
            return bVar.get(i6);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private class c extends C0185b implements ListIterator {
        public c(int i6) {
            super();
            b.Companion.c(i6, b.this.size());
            b(i6);
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return a() > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return a();
        }

        @Override // java.util.ListIterator
        public Object previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            b bVar = b.this;
            b(a() - 1);
            return bVar.get(a());
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return a() - 1;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private static final class d extends b implements RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f11498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f11499b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f11500c;

        public d(b bVar, int i6, int i7) {
            kotlin.jvm.internal.l.d(bVar, "list");
            this.f11498a = bVar;
            this.f11499b = i6;
            b.Companion.d(i6, i7, bVar.size());
            this.f11500c = i7 - i6;
        }

        @Override // kotlin.collections.b, java.util.List
        public Object get(int i6) {
            b.Companion.b(i6, this.f11500c);
            return this.f11498a.get(this.f11499b + i6);
        }

        @Override // kotlin.collections.a
        public int getSize() {
            return this.f11500c;
        }
    }

    protected b() {
    }

    @Override // java.util.List
    public void add(int i6, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i6, Collection<Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            return Companion.e(this, (Collection) obj);
        }
        return false;
    }

    @Override // java.util.List
    public abstract Object get(int i6);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return Companion.f(this);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        Iterator it = iterator();
        int i6 = 0;
        while (it.hasNext()) {
            if (kotlin.jvm.internal.l.a(it.next(), obj)) {
                return i6;
            }
            i6++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<Object> iterator() {
        return new C0185b();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        ListIterator listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (kotlin.jvm.internal.l.a(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator<Object> listIterator() {
        return new c(0);
    }

    @Override // java.util.List
    public Object remove(int i6) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public Object set(int i6, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List<Object> subList(int i6, int i7) {
        return new d(this, i6, i7);
    }

    @Override // java.util.List
    public ListIterator<Object> listIterator(int i6) {
        return new c(i6);
    }
}
