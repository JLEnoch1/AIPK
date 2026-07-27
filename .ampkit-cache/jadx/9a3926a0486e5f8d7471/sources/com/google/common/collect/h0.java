package com.google.common.collect;

import com.google.common.collect.w;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public abstract class h0 extends w implements Set {
    private static final int CUTOFF = 751619276;
    private static final double DESIRED_LOAD_FACTOR = 0.7d;
    static final int MAX_TABLE_SIZE = 1073741824;

    @RetainedWith
    @NullableDecl
    @LazyInit
    private transient y asList;

    public static class a extends w.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object[] f5779d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f5780e;

        public a() {
            super(4);
        }

        private void k(Object obj) {
            int length = this.f5779d.length - 1;
            int iHashCode = obj.hashCode();
            int iB = v.b(iHashCode);
            while (true) {
                int i6 = iB & length;
                Object[] objArr = this.f5779d;
                Object obj2 = objArr[i6];
                if (obj2 == null) {
                    objArr[i6] = obj;
                    this.f5780e += iHashCode;
                    super.f(obj);
                    return;
                } else if (obj2.equals(obj)) {
                    return;
                } else {
                    iB = i6 + 1;
                }
            }
        }

        @Override // com.google.common.collect.w.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a a(Object obj) {
            com.google.common.base.j.j(obj);
            if (this.f5779d != null && h0.chooseTableSize(this.f5856b) <= this.f5779d.length) {
                k(obj);
                return this;
            }
            this.f5779d = null;
            super.f(obj);
            return this;
        }

        public a i(Object... objArr) {
            if (this.f5779d != null) {
                for (Object obj : objArr) {
                    a(obj);
                }
            } else {
                super.b(objArr);
            }
            return this;
        }

        public a j(Iterator it) {
            com.google.common.base.j.j(it);
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }

        public h0 l() {
            h0 h0VarConstruct;
            int i6 = this.f5856b;
            if (i6 == 0) {
                return h0.of();
            }
            if (i6 == 1) {
                return h0.of(this.f5855a[0]);
            }
            if (this.f5779d == null || h0.chooseTableSize(i6) != this.f5779d.length) {
                h0VarConstruct = h0.construct(this.f5856b, this.f5855a);
                this.f5856b = h0VarConstruct.size();
            } else {
                Object[] objArrCopyOf = h0.shouldTrim(this.f5856b, this.f5855a.length) ? Arrays.copyOf(this.f5855a, this.f5856b) : this.f5855a;
                h0VarConstruct = new h1(objArrCopyOf, this.f5780e, this.f5779d, r5.length - 1, this.f5856b);
            }
            this.f5857c = true;
            this.f5779d = null;
            return h0VarConstruct;
        }

        a(int i6) {
            super(i6);
            this.f5779d = new Object[h0.chooseTableSize(i6)];
        }
    }

    private static class b implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] elements;

        b(Object[] objArr) {
            this.elements = objArr;
        }

        Object readResolve() {
            return h0.copyOf(this.elements);
        }
    }

    h0() {
    }

    public static <E> a builder() {
        return new a();
    }

    public static <E> a builderWithExpectedSize(int i6) {
        i.b(i6, "expectedSize");
        return new a(i6);
    }

    static int chooseTableSize(int i6) {
        int iMax = Math.max(i6, 2);
        if (iMax >= CUTOFF) {
            com.google.common.base.j.e(iMax < MAX_TABLE_SIZE, "collection too large");
            return MAX_TABLE_SIZE;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * DESIRED_LOAD_FACTOR < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> h0 construct(int i6, Object... objArr) {
        if (i6 == 0) {
            return of();
        }
        if (i6 == 1) {
            return of(objArr[0]);
        }
        int iChooseTableSize = chooseTableSize(i6);
        Object[] objArr2 = new Object[iChooseTableSize];
        int i7 = iChooseTableSize - 1;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < i6; i10++) {
            Object objA = a1.a(objArr[i10], i10);
            int iHashCode = objA.hashCode();
            int iB = v.b(iHashCode);
            while (true) {
                int i11 = iB & i7;
                Object obj = objArr2[i11];
                if (obj == null) {
                    objArr[i9] = objA;
                    objArr2[i11] = objA;
                    i8 += iHashCode;
                    i9++;
                    break;
                }
                if (obj.equals(objA)) {
                    break;
                }
                iB++;
            }
        }
        Arrays.fill(objArr, i9, i6, (Object) null);
        if (i9 == 1) {
            return new n1(objArr[0], i8);
        }
        if (chooseTableSize(i9) < iChooseTableSize / 2) {
            return construct(i9, objArr);
        }
        if (shouldTrim(i9, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i9);
        }
        return new h1(objArr, i8, objArr2, i7, i9);
    }

    public static <E> h0 copyOf(Iterable<? extends E> iterable) {
        return iterable instanceof Collection ? copyOf((Collection) iterable) : copyOf(iterable.iterator());
    }

    public static <E> h0 of() {
        return h1.EMPTY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean shouldTrim(int i6, int i7) {
        return i6 < (i7 >> 1) + (i7 >> 2);
    }

    @Override // com.google.common.collect.w
    public y asList() {
        y yVar = this.asList;
        if (yVar != null) {
            return yVar;
        }
        y yVarCreateAsList = createAsList();
        this.asList = yVarCreateAsList;
        return yVarCreateAsList;
    }

    y createAsList() {
        return y.asImmutableList(toArray());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof h0) && isHashCodeFast() && ((h0) obj).isHashCodeFast() && hashCode() != obj.hashCode()) {
            return false;
        }
        return m1.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return m1.b(this);
    }

    boolean isHashCodeFast() {
        return false;
    }

    @Override // com.google.common.collect.w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public abstract s1 iterator();

    @Override // com.google.common.collect.w
    Object writeReplace() {
        return new b(toArray());
    }

    public static <E> h0 copyOf(Collection<? extends E> collection) {
        if ((collection instanceof h0) && !(collection instanceof SortedSet)) {
            h0 h0Var = (h0) collection;
            if (!h0Var.isPartialView()) {
                return h0Var;
            }
        }
        Object[] array = collection.toArray();
        return construct(array.length, array);
    }

    public static <E> h0 of(E e6) {
        return new n1(e6);
    }

    public static <E> h0 copyOf(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return of();
        }
        E next = it.next();
        return !it.hasNext() ? of((Object) next) : new a().a(next).j(it).l();
    }

    public static <E> h0 of(E e6, E e7) {
        return construct(2, e6, e7);
    }

    public static <E> h0 copyOf(E[] eArr) {
        int length = eArr.length;
        return length != 0 ? length != 1 ? construct(eArr.length, (Object[]) eArr.clone()) : of((Object) eArr[0]) : of();
    }

    public static <E> h0 of(E e6, E e7, E e8) {
        return construct(3, e6, e7, e8);
    }

    public static <E> h0 of(E e6, E e7, E e8, E e9) {
        return construct(4, e6, e7, e8, e9);
    }

    public static <E> h0 of(E e6, E e7, E e8, E e9, E e10) {
        return construct(5, e6, e7, e8, e9, e10);
    }

    @SafeVarargs
    public static <E> h0 of(E e6, E e7, E e8, E e9, E e10, E e11, E... eArr) {
        com.google.common.base.j.e(eArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = eArr.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e6;
        objArr[1] = e7;
        objArr[2] = e8;
        objArr[3] = e9;
        objArr[4] = e10;
        objArr[5] = e11;
        System.arraycopy(eArr, 0, objArr, 6, eArr.length);
        return construct(length, objArr);
    }
}
