package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
final class i1 extends j0 {
    static final i1 NATURAL_EMPTY_SET = new i1(y.of(), c1.natural());
    final transient y elements;

    i1(y yVar, Comparator<Object> comparator) {
        super(comparator);
        this.elements = yVar;
    }

    private int unsafeBinarySearch(Object obj) {
        return Collections.binarySearch(this.elements, obj, unsafeComparator());
    }

    @Override // com.google.common.collect.h0, com.google.common.collect.w
    public y asList() {
        return this.elements;
    }

    @Override // com.google.common.collect.j0, java.util.NavigableSet
    public Object ceiling(Object obj) {
        int iTailIndex = tailIndex(obj, true);
        if (iTailIndex == size()) {
            return null;
        }
        return this.elements.get(iTailIndex);
    }

    @Override // com.google.common.collect.w, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@NullableDecl Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return unsafeBinarySearch(obj) >= 0;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        if (collection instanceof v0) {
            collection = ((v0) collection).elementSet();
        }
        if (!p1.b(comparator(), collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        s1 it = iterator();
        Iterator<?> it2 = collection.iterator();
        if (!it.hasNext()) {
            return false;
        }
        Object next = it2.next();
        Object next2 = it.next();
        while (true) {
            try {
                int iUnsafeCompare = unsafeCompare(next2, next);
                if (iUnsafeCompare < 0) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    next2 = it.next();
                } else if (iUnsafeCompare == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iUnsafeCompare > 0) {
                    break;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // com.google.common.collect.w
    int copyIntoArray(Object[] objArr, int i6) {
        return this.elements.copyIntoArray(objArr, i6);
    }

    @Override // com.google.common.collect.j0
    j0 createDescendingSet() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.comparator);
        return isEmpty() ? j0.emptySet(comparatorReverseOrder) : new i1(this.elements.reverse(), comparatorReverseOrder);
    }

    @Override // com.google.common.collect.j0, java.util.NavigableSet
    public s1 descendingIterator() {
        return this.elements.reverse().iterator();
    }

    @Override // com.google.common.collect.h0, java.util.Collection, java.util.Set
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!p1.b(this.comparator, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            s1 it2 = iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                Object next2 = it.next();
                if (next2 == null || unsafeCompare(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // com.google.common.collect.j0, java.util.SortedSet
    public Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.elements.get(0);
    }

    @Override // com.google.common.collect.j0, java.util.NavigableSet
    public Object floor(Object obj) {
        int iHeadIndex = headIndex(obj, true) - 1;
        if (iHeadIndex == -1) {
            return null;
        }
        return this.elements.get(iHeadIndex);
    }

    i1 getSubSet(int i6, int i7) {
        return (i6 == 0 && i7 == size()) ? this : i6 < i7 ? new i1(this.elements.subList(i6, i7), this.comparator) : j0.emptySet(this.comparator);
    }

    int headIndex(Object obj, boolean z5) {
        int iBinarySearch = Collections.binarySearch(this.elements, com.google.common.base.j.j(obj), comparator());
        return iBinarySearch >= 0 ? z5 ? iBinarySearch + 1 : iBinarySearch : ~iBinarySearch;
    }

    @Override // com.google.common.collect.j0
    j0 headSetImpl(Object obj, boolean z5) {
        return getSubSet(0, headIndex(obj, z5));
    }

    @Override // com.google.common.collect.j0, java.util.NavigableSet
    public Object higher(Object obj) {
        int iTailIndex = tailIndex(obj, false);
        if (iTailIndex == size()) {
            return null;
        }
        return this.elements.get(iTailIndex);
    }

    @Override // com.google.common.collect.j0
    int indexOf(@NullableDecl Object obj) {
        if (obj == null) {
            return -1;
        }
        try {
            int iBinarySearch = Collections.binarySearch(this.elements, obj, unsafeComparator());
            if (iBinarySearch >= 0) {
                return iBinarySearch;
            }
            return -1;
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    @Override // com.google.common.collect.w
    Object[] internalArray() {
        return this.elements.internalArray();
    }

    @Override // com.google.common.collect.w
    int internalArrayEnd() {
        return this.elements.internalArrayEnd();
    }

    @Override // com.google.common.collect.w
    int internalArrayStart() {
        return this.elements.internalArrayStart();
    }

    @Override // com.google.common.collect.w
    boolean isPartialView() {
        return this.elements.isPartialView();
    }

    @Override // com.google.common.collect.j0, com.google.common.collect.h0, com.google.common.collect.w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public s1 iterator() {
        return this.elements.iterator();
    }

    @Override // com.google.common.collect.j0, java.util.SortedSet
    public Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.elements.get(size() - 1);
    }

    @Override // com.google.common.collect.j0, java.util.NavigableSet
    public Object lower(Object obj) {
        int iHeadIndex = headIndex(obj, false) - 1;
        if (iHeadIndex == -1) {
            return null;
        }
        return this.elements.get(iHeadIndex);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.elements.size();
    }

    @Override // com.google.common.collect.j0
    j0 subSetImpl(Object obj, boolean z5, Object obj2, boolean z6) {
        return tailSetImpl(obj, z5).headSetImpl(obj2, z6);
    }

    int tailIndex(Object obj, boolean z5) {
        int iBinarySearch = Collections.binarySearch(this.elements, com.google.common.base.j.j(obj), comparator());
        return iBinarySearch >= 0 ? z5 ? iBinarySearch : iBinarySearch + 1 : ~iBinarySearch;
    }

    @Override // com.google.common.collect.j0
    j0 tailSetImpl(Object obj, boolean z5) {
        return getSubSet(tailIndex(obj, z5), size());
    }

    Comparator<Object> unsafeComparator() {
        return this.comparator;
    }
}
