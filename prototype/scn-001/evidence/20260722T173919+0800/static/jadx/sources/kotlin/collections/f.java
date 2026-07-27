package kotlin.collections;

import defpackage.ce0;
import defpackage.pn1;
import defpackage.z33;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public final class f<E> extends c<E> {
    public static final a d = new a(null);
    private static final Object[] e = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f23454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f23455b = e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23456c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final int a(int i, int i2) {
            int i3 = i + (i >> 1);
            if (i3 - i2 < 0) {
                i3 = i2;
            }
            return i3 - 2147483639 > 0 ? i2 > 2147483639 ? Integer.MAX_VALUE : 2147483639 : i3;
        }
    }

    private final void a(int i, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.f23455b.length;
        while (i < length && it.hasNext()) {
            this.f23455b[i] = it.next();
            i++;
        }
        int i2 = this.f23454a;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.f23455b[i3] = it.next();
        }
        this.f23456c = size() + collection.size();
    }

    private final void c(int i) {
        Object[] objArr = new Object[i];
        Object[] objArr2 = this.f23455b;
        j.e(objArr2, objArr, 0, this.f23454a, objArr2.length);
        Object[] objArr3 = this.f23455b;
        int length = objArr3.length;
        int i2 = this.f23454a;
        j.e(objArr3, objArr, length - i2, 0, i2);
        this.f23454a = 0;
        this.f23455b = objArr;
    }

    private final int e(int i) {
        return i == 0 ? k.v(this.f23455b) : i - 1;
    }

    private final void ensureCapacity(int i) {
        if (i < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f23455b;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == e) {
            this.f23455b = new Object[z33.b(i, 10)];
        } else {
            c(d.a(objArr.length, i));
        }
    }

    private final int f(int i) {
        if (i == k.v(this.f23455b)) {
            return 0;
        }
        return i + 1;
    }

    private final int i(int i) {
        return i < 0 ? i + this.f23455b.length : i;
    }

    private final int j(int i) {
        Object[] objArr = this.f23455b;
        return i >= objArr.length ? i - objArr.length : i;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e2) {
        addLast(e2);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> collection) {
        pn1.f(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        ensureCapacity(size() + collection.size());
        a(j(this.f23454a + size()), collection);
        return true;
    }

    public final void addFirst(E e2) {
        ensureCapacity(size() + 1);
        int iE = e(this.f23454a);
        this.f23454a = iE;
        this.f23455b[iE] = e2;
        this.f23456c = size() + 1;
    }

    public final void addLast(E e2) {
        ensureCapacity(size() + 1);
        this.f23455b[j(this.f23454a + size())] = e2;
        this.f23456c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int iJ = j(this.f23454a + size());
        int i = this.f23454a;
        if (i < iJ) {
            j.l(this.f23455b, null, i, iJ);
        } else if (!isEmpty()) {
            Object[] objArr = this.f23455b;
            j.l(objArr, null, this.f23454a, objArr.length);
            j.l(this.f23455b, null, 0, iJ);
        }
        this.f23454a = 0;
        this.f23456c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        b.Companion.a(i, size());
        return (E) this.f23455b[j(this.f23454a + i)];
    }

    @Override // kotlin.collections.c
    public int getSize() {
        return this.f23456c;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i;
        int iJ = j(this.f23454a + size());
        int length = this.f23454a;
        if (length < iJ) {
            while (length < iJ) {
                if (pn1.a(obj, this.f23455b[length])) {
                    i = this.f23454a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iJ) {
            return -1;
        }
        int length2 = this.f23455b.length;
        while (true) {
            if (length >= length2) {
                for (int i2 = 0; i2 < iJ; i2++) {
                    if (pn1.a(obj, this.f23455b[i2])) {
                        length = i2 + this.f23455b.length;
                        i = this.f23454a;
                    }
                }
                return -1;
            }
            if (pn1.a(obj, this.f23455b[length])) {
                i = this.f23454a;
                break;
            }
            length++;
        }
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    public final E last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.f23455b[j(this.f23454a + o.l(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iV;
        int i;
        int iJ = j(this.f23454a + size());
        int i2 = this.f23454a;
        if (i2 < iJ) {
            iV = iJ - 1;
            if (i2 <= iV) {
                while (!pn1.a(obj, this.f23455b[iV])) {
                    if (iV != i2) {
                        iV--;
                    }
                }
                i = this.f23454a;
                return iV - i;
            }
            return -1;
        }
        if (i2 > iJ) {
            int i3 = iJ - 1;
            while (true) {
                if (-1 >= i3) {
                    iV = k.v(this.f23455b);
                    int i4 = this.f23454a;
                    if (i4 <= iV) {
                        while (!pn1.a(obj, this.f23455b[iV])) {
                            if (iV != i4) {
                                iV--;
                            }
                        }
                        i = this.f23454a;
                    }
                } else {
                    if (pn1.a(obj, this.f23455b[i3])) {
                        iV = i3 + this.f23455b.length;
                        i = this.f23454a;
                        break;
                    }
                    i3--;
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<? extends Object> collection) {
        int iJ;
        pn1.f(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty()) {
            if (!(this.f23455b.length == 0)) {
                int iJ2 = j(this.f23454a + size());
                int i = this.f23454a;
                if (i < iJ2) {
                    iJ = i;
                    while (i < iJ2) {
                        Object obj = this.f23455b[i];
                        if (!collection.contains(obj)) {
                            this.f23455b[iJ] = obj;
                            iJ++;
                        } else {
                            z = true;
                        }
                        i++;
                    }
                    j.l(this.f23455b, null, iJ, iJ2);
                } else {
                    int length = this.f23455b.length;
                    int i2 = i;
                    boolean z2 = false;
                    while (i < length) {
                        Object[] objArr = this.f23455b;
                        Object obj2 = objArr[i];
                        objArr[i] = null;
                        if (!collection.contains(obj2)) {
                            this.f23455b[i2] = obj2;
                            i2++;
                        } else {
                            z2 = true;
                        }
                        i++;
                    }
                    iJ = j(i2);
                    for (int i3 = 0; i3 < iJ2; i3++) {
                        Object[] objArr2 = this.f23455b;
                        Object obj3 = objArr2[i3];
                        objArr2[i3] = null;
                        if (!collection.contains(obj3)) {
                            this.f23455b[iJ] = obj3;
                            iJ = f(iJ);
                        } else {
                            z2 = true;
                        }
                    }
                    z = z2;
                }
                if (z) {
                    this.f23456c = i(iJ - this.f23454a);
                }
            }
        }
        return z;
    }

    @Override // kotlin.collections.c
    public E removeAt(int i) {
        b.Companion.a(i, size());
        if (i == o.l(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        int iJ = j(this.f23454a + i);
        E e2 = (E) this.f23455b[iJ];
        if (i < (size() >> 1)) {
            int i2 = this.f23454a;
            if (iJ >= i2) {
                Object[] objArr = this.f23455b;
                j.e(objArr, objArr, i2 + 1, i2, iJ);
            } else {
                Object[] objArr2 = this.f23455b;
                j.e(objArr2, objArr2, 1, 0, iJ);
                Object[] objArr3 = this.f23455b;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i3 = this.f23454a;
                j.e(objArr3, objArr3, i3 + 1, i3, objArr3.length - 1);
            }
            Object[] objArr4 = this.f23455b;
            int i4 = this.f23454a;
            objArr4[i4] = null;
            this.f23454a = f(i4);
        } else {
            int iJ2 = j(this.f23454a + o.l(this));
            if (iJ <= iJ2) {
                Object[] objArr5 = this.f23455b;
                j.e(objArr5, objArr5, iJ, iJ + 1, iJ2 + 1);
            } else {
                Object[] objArr6 = this.f23455b;
                j.e(objArr6, objArr6, iJ, iJ + 1, objArr6.length);
                Object[] objArr7 = this.f23455b;
                objArr7[objArr7.length - 1] = objArr7[0];
                j.e(objArr7, objArr7, 0, 1, iJ2 + 1);
            }
            this.f23455b[iJ2] = null;
        }
        this.f23456c = size() - 1;
        return e2;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.f23455b;
        int i = this.f23454a;
        E e2 = (E) objArr[i];
        objArr[i] = null;
        this.f23454a = f(i);
        this.f23456c = size() - 1;
        return e2;
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int iJ = j(this.f23454a + o.l(this));
        Object[] objArr = this.f23455b;
        E e2 = (E) objArr[iJ];
        objArr[iJ] = null;
        this.f23456c = size() - 1;
        return e2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<? extends Object> collection) {
        int iJ;
        pn1.f(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty()) {
            if (!(this.f23455b.length == 0)) {
                int iJ2 = j(this.f23454a + size());
                int i = this.f23454a;
                if (i < iJ2) {
                    iJ = i;
                    while (i < iJ2) {
                        Object obj = this.f23455b[i];
                        if (collection.contains(obj)) {
                            this.f23455b[iJ] = obj;
                            iJ++;
                        } else {
                            z = true;
                        }
                        i++;
                    }
                    j.l(this.f23455b, null, iJ, iJ2);
                } else {
                    int length = this.f23455b.length;
                    int i2 = i;
                    boolean z2 = false;
                    while (i < length) {
                        Object[] objArr = this.f23455b;
                        Object obj2 = objArr[i];
                        objArr[i] = null;
                        if (collection.contains(obj2)) {
                            this.f23455b[i2] = obj2;
                            i2++;
                        } else {
                            z2 = true;
                        }
                        i++;
                    }
                    iJ = j(i2);
                    for (int i3 = 0; i3 < iJ2; i3++) {
                        Object[] objArr2 = this.f23455b;
                        Object obj3 = objArr2[i3];
                        objArr2[i3] = null;
                        if (collection.contains(obj3)) {
                            this.f23455b[iJ] = obj3;
                            iJ = f(iJ);
                        } else {
                            z2 = true;
                        }
                    }
                    z = z2;
                }
                if (z) {
                    this.f23456c = i(iJ - this.f23454a);
                }
            }
        }
        return z;
    }

    @Override // kotlin.collections.c, java.util.AbstractList, java.util.List
    public E set(int i, E e2) {
        b.Companion.a(i, size());
        int iJ = j(this.f23454a + i);
        Object[] objArr = this.f23455b;
        E e3 = (E) objArr[iJ];
        objArr[iJ] = e2;
        return e3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] tArr) {
        pn1.f(tArr, "array");
        if (tArr.length < size()) {
            tArr = (T[]) h.a(tArr, size());
        }
        int iJ = j(this.f23454a + size());
        int i = this.f23454a;
        if (i < iJ) {
            j.g(this.f23455b, tArr, 0, i, iJ, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr = this.f23455b;
            j.e(objArr, tArr, 0, this.f23454a, objArr.length);
            Object[] objArr2 = this.f23455b;
            j.e(objArr2, tArr, objArr2.length - this.f23454a, 0, iJ);
        }
        if (tArr.length > size()) {
            tArr[size()] = null;
        }
        return tArr;
    }

    @Override // kotlin.collections.c, java.util.AbstractList, java.util.List
    public void add(int i, E e2) {
        b.Companion.b(i, size());
        if (i == size()) {
            addLast(e2);
            return;
        }
        if (i == 0) {
            addFirst(e2);
            return;
        }
        ensureCapacity(size() + 1);
        int iJ = j(this.f23454a + i);
        if (i < ((size() + 1) >> 1)) {
            int iE = e(iJ);
            int iE2 = e(this.f23454a);
            int i2 = this.f23454a;
            if (iE >= i2) {
                Object[] objArr = this.f23455b;
                objArr[iE2] = objArr[i2];
                j.e(objArr, objArr, i2, i2 + 1, iE + 1);
            } else {
                Object[] objArr2 = this.f23455b;
                j.e(objArr2, objArr2, i2 - 1, i2, objArr2.length);
                Object[] objArr3 = this.f23455b;
                objArr3[objArr3.length - 1] = objArr3[0];
                j.e(objArr3, objArr3, 0, 1, iE + 1);
            }
            this.f23455b[iE] = e2;
            this.f23454a = iE2;
        } else {
            int iJ2 = j(this.f23454a + size());
            if (iJ < iJ2) {
                Object[] objArr4 = this.f23455b;
                j.e(objArr4, objArr4, iJ + 1, iJ, iJ2);
            } else {
                Object[] objArr5 = this.f23455b;
                j.e(objArr5, objArr5, 1, 0, iJ2);
                Object[] objArr6 = this.f23455b;
                objArr6[0] = objArr6[objArr6.length - 1];
                j.e(objArr6, objArr6, iJ + 1, iJ, objArr6.length - 1);
            }
            this.f23455b[iJ] = e2;
        }
        this.f23456c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends E> collection) {
        pn1.f(collection, "elements");
        b.Companion.b(i, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i == size()) {
            return addAll(collection);
        }
        ensureCapacity(size() + collection.size());
        int iJ = j(this.f23454a + size());
        int iJ2 = j(this.f23454a + i);
        int size = collection.size();
        if (i < ((size() + 1) >> 1)) {
            int i2 = this.f23454a;
            int length = i2 - size;
            if (iJ2 < i2) {
                Object[] objArr = this.f23455b;
                j.e(objArr, objArr, length, i2, objArr.length);
                if (size >= iJ2) {
                    Object[] objArr2 = this.f23455b;
                    j.e(objArr2, objArr2, objArr2.length - size, 0, iJ2);
                } else {
                    Object[] objArr3 = this.f23455b;
                    j.e(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f23455b;
                    j.e(objArr4, objArr4, 0, size, iJ2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f23455b;
                j.e(objArr5, objArr5, length, i2, iJ2);
            } else {
                Object[] objArr6 = this.f23455b;
                length += objArr6.length;
                int i3 = iJ2 - i2;
                int length2 = objArr6.length - length;
                if (length2 >= i3) {
                    j.e(objArr6, objArr6, length, i2, iJ2);
                } else {
                    j.e(objArr6, objArr6, length, i2, i2 + length2);
                    Object[] objArr7 = this.f23455b;
                    j.e(objArr7, objArr7, 0, this.f23454a + length2, iJ2);
                }
            }
            this.f23454a = length;
            a(i(iJ2 - size), collection);
        } else {
            int i4 = iJ2 + size;
            if (iJ2 < iJ) {
                int i5 = size + iJ;
                Object[] objArr8 = this.f23455b;
                if (i5 <= objArr8.length) {
                    j.e(objArr8, objArr8, i4, iJ2, iJ);
                } else if (i4 >= objArr8.length) {
                    j.e(objArr8, objArr8, i4 - objArr8.length, iJ2, iJ);
                } else {
                    int length3 = iJ - (i5 - objArr8.length);
                    j.e(objArr8, objArr8, 0, length3, iJ);
                    Object[] objArr9 = this.f23455b;
                    j.e(objArr9, objArr9, i4, iJ2, length3);
                }
            } else {
                Object[] objArr10 = this.f23455b;
                j.e(objArr10, objArr10, size, 0, iJ);
                Object[] objArr11 = this.f23455b;
                if (i4 >= objArr11.length) {
                    j.e(objArr11, objArr11, i4 - objArr11.length, iJ2, objArr11.length);
                } else {
                    j.e(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f23455b;
                    j.e(objArr12, objArr12, i4, iJ2, objArr12.length - size);
                }
            }
            a(iJ2, collection);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
