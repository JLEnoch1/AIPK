package com.google.common.collect;

import com.google.common.collect.y;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public abstract class w extends AbstractCollection implements Serializable {
    private static final Object[] EMPTY_ARRAY = new Object[0];

    static abstract class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object[] f5855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5856b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f5857c;

        a(int i6) {
            i.b(i6, "initialCapacity");
            this.f5855a = new Object[i6];
            this.f5856b = 0;
        }

        private void g(int i6) {
            Object[] objArr = this.f5855a;
            if (objArr.length < i6) {
                this.f5855a = Arrays.copyOf(objArr, b.e(objArr.length, i6));
            } else if (!this.f5857c) {
                return;
            } else {
                this.f5855a = (Object[]) objArr.clone();
            }
            this.f5857c = false;
        }

        @Override // com.google.common.collect.w.b
        public b b(Object... objArr) {
            a1.b(objArr);
            g(this.f5856b + objArr.length);
            System.arraycopy(objArr, 0, this.f5855a, this.f5856b, objArr.length);
            this.f5856b += objArr.length;
            return this;
        }

        public a f(Object obj) {
            com.google.common.base.j.j(obj);
            g(this.f5856b + 1);
            Object[] objArr = this.f5855a;
            int i6 = this.f5856b;
            this.f5856b = i6 + 1;
            objArr[i6] = obj;
            return this;
        }
    }

    public static abstract class b {
        b() {
        }

        static int e(int i6, int i7) {
            if (i7 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = i6 + (i6 >> 1) + 1;
            if (iHighestOneBit < i7) {
                iHighestOneBit = Integer.highestOneBit(i7 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        public abstract b a(Object obj);

        public b b(Object... objArr) {
            for (Object obj : objArr) {
                a(obj);
            }
            return this;
        }

        public b c(Iterable iterable) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }

        public b d(Iterator it) {
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }
    }

    w() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @Deprecated
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @Deprecated
    public final boolean addAll(Collection<Object> collection) {
        throw new UnsupportedOperationException();
    }

    public y asList() {
        return isEmpty() ? y.of() : y.asImmutableList(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(@NullableDecl Object obj);

    @CanIgnoreReturnValue
    int copyIntoArray(Object[] objArr, int i6) {
        s1 it = iterator();
        while (it.hasNext()) {
            objArr[i6] = it.next();
            i6++;
        }
        return i6;
    }

    Object[] internalArray() {
        return null;
    }

    int internalArrayEnd() {
        throw new UnsupportedOperationException();
    }

    int internalArrayStart() {
        throw new UnsupportedOperationException();
    }

    abstract boolean isPartialView();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public abstract s1 iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(EMPTY_ARRAY);
    }

    Object writeReplace() {
        return new y.d(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final <T> T[] toArray(T[] tArr) {
        com.google.common.base.j.j(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] objArrInternalArray = internalArray();
            if (objArrInternalArray != null) {
                return (T[]) d1.a(objArrInternalArray, internalArrayStart(), internalArrayEnd(), tArr);
            }
            tArr = (T[]) a1.d(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        copyIntoArray(tArr, 0);
        return tArr;
    }
}
