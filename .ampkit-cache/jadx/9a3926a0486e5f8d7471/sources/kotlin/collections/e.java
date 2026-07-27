package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f11503d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object[] f11504e = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f11506b = f11504e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11507c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final int a(int i6, int i7) {
            int i8 = i6 + (i6 >> 1);
            if (i8 - i7 < 0) {
                i8 = i7;
            }
            return i8 - 2147483639 > 0 ? i7 > 2147483639 ? Integer.MAX_VALUE : 2147483639 : i8;
        }
    }

    private final void e(int i6, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f11506b.length;
        while (i6 < length && it.hasNext()) {
            this.f11506b[i6] = it.next();
            i6++;
        }
        int i7 = this.f11505a;
        for (int i8 = 0; i8 < i7 && it.hasNext(); i8++) {
            this.f11506b[i8] = it.next();
        }
        this.f11507c = size() + collection.size();
    }

    private final void f(int i6) {
        Object[] objArr = new Object[i6];
        Object[] objArr2 = this.f11506b;
        i.e(objArr2, objArr, 0, this.f11505a, objArr2.length);
        Object[] objArr3 = this.f11506b;
        int length = objArr3.length;
        int i7 = this.f11505a;
        i.e(objArr3, objArr, length - i7, 0, i7);
        this.f11505a = 0;
        this.f11506b = objArr;
    }

    private final int g(int i6) {
        return i6 == 0 ? j.r(this.f11506b) : i6 - 1;
    }

    private final void h(int i6) {
        if (i6 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f11506b;
        if (i6 <= objArr.length) {
            return;
        }
        if (objArr == f11504e) {
            this.f11506b = new Object[r4.f.b(i6, 10)];
        } else {
            f(f11503d.a(objArr.length, i6));
        }
    }

    private final int i(int i6) {
        if (i6 == j.r(this.f11506b)) {
            return 0;
        }
        return i6 + 1;
    }

    private final int j(int i6) {
        return i6 < 0 ? i6 + this.f11506b.length : i6;
    }

    private final int k(int i6) {
        Object[] objArr = this.f11506b;
        return i6 >= objArr.length ? i6 - objArr.length : i6;
    }

    @Override // kotlin.collections.c
    public int a() {
        return this.f11507c;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i6, Object obj) {
        b.Companion.c(i6, size());
        if (i6 == size()) {
            d(obj);
            return;
        }
        if (i6 == 0) {
            c(obj);
            return;
        }
        h(size() + 1);
        int iK = k(this.f11505a + i6);
        if (i6 < ((size() + 1) >> 1)) {
            int iG = g(iK);
            int iG2 = g(this.f11505a);
            int i7 = this.f11505a;
            if (iG >= i7) {
                Object[] objArr = this.f11506b;
                objArr[iG2] = objArr[i7];
                i.e(objArr, objArr, i7, i7 + 1, iG + 1);
            } else {
                Object[] objArr2 = this.f11506b;
                i.e(objArr2, objArr2, i7 - 1, i7, objArr2.length);
                Object[] objArr3 = this.f11506b;
                objArr3[objArr3.length - 1] = objArr3[0];
                i.e(objArr3, objArr3, 0, 1, iG + 1);
            }
            this.f11506b[iG] = obj;
            this.f11505a = iG2;
        } else {
            int iK2 = k(this.f11505a + size());
            Object[] objArr4 = this.f11506b;
            if (iK < iK2) {
                i.e(objArr4, objArr4, iK + 1, iK, iK2);
            } else {
                i.e(objArr4, objArr4, 1, 0, iK2);
                Object[] objArr5 = this.f11506b;
                objArr5[0] = objArr5[objArr5.length - 1];
                i.e(objArr5, objArr5, iK + 1, iK, objArr5.length - 1);
            }
            this.f11506b[iK] = obj;
        }
        this.f11507c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i6, Collection collection) {
        kotlin.jvm.internal.l.d(collection, "elements");
        b.Companion.c(i6, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i6 == size()) {
            return addAll(collection);
        }
        h(size() + collection.size());
        int iK = k(this.f11505a + size());
        int iK2 = k(this.f11505a + i6);
        int size = collection.size();
        if (i6 < ((size() + 1) >> 1)) {
            int i7 = this.f11505a;
            int length = i7 - size;
            if (iK2 < i7) {
                Object[] objArr = this.f11506b;
                i.e(objArr, objArr, length, i7, objArr.length);
                Object[] objArr2 = this.f11506b;
                if (size >= iK2) {
                    i.e(objArr2, objArr2, objArr2.length - size, 0, iK2);
                } else {
                    i.e(objArr2, objArr2, objArr2.length - size, 0, size);
                    Object[] objArr3 = this.f11506b;
                    i.e(objArr3, objArr3, 0, size, iK2);
                }
            } else if (length >= 0) {
                Object[] objArr4 = this.f11506b;
                i.e(objArr4, objArr4, length, i7, iK2);
            } else {
                Object[] objArr5 = this.f11506b;
                length += objArr5.length;
                int i8 = iK2 - i7;
                int length2 = objArr5.length - length;
                if (length2 >= i8) {
                    i.e(objArr5, objArr5, length, i7, iK2);
                } else {
                    i.e(objArr5, objArr5, length, i7, i7 + length2);
                    Object[] objArr6 = this.f11506b;
                    i.e(objArr6, objArr6, 0, this.f11505a + length2, iK2);
                }
            }
            this.f11505a = length;
            e(j(iK2 - size), collection);
        } else {
            int length3 = iK2 + size;
            if (iK2 < iK) {
                int i9 = size + iK;
                Object[] objArr7 = this.f11506b;
                if (i9 <= objArr7.length) {
                    i.e(objArr7, objArr7, length3, iK2, iK);
                } else if (length3 >= objArr7.length) {
                    length3 -= objArr7.length;
                    i.e(objArr7, objArr7, length3, iK2, iK);
                } else {
                    int length4 = iK - (i9 - objArr7.length);
                    i.e(objArr7, objArr7, 0, length4, iK);
                    Object[] objArr8 = this.f11506b;
                    i.e(objArr8, objArr8, length3, iK2, length4);
                }
            } else {
                Object[] objArr9 = this.f11506b;
                i.e(objArr9, objArr9, size, 0, iK);
                Object[] objArr10 = this.f11506b;
                if (length3 >= objArr10.length) {
                    i.e(objArr10, objArr10, length3 - objArr10.length, iK2, objArr10.length);
                } else {
                    i.e(objArr10, objArr10, 0, objArr10.length - size, objArr10.length);
                    Object[] objArr11 = this.f11506b;
                    i.e(objArr11, objArr11, length3, iK2, objArr11.length - size);
                }
            }
            e(iK2, collection);
        }
        return true;
    }

    @Override // kotlin.collections.c
    public Object b(int i6) {
        b.Companion.b(i6, size());
        if (i6 == n.h(this)) {
            return m();
        }
        if (i6 == 0) {
            return l();
        }
        int iK = k(this.f11505a + i6);
        Object obj = this.f11506b[iK];
        if (i6 < (size() >> 1)) {
            int i7 = this.f11505a;
            if (iK >= i7) {
                Object[] objArr = this.f11506b;
                i.e(objArr, objArr, i7 + 1, i7, iK);
            } else {
                Object[] objArr2 = this.f11506b;
                i.e(objArr2, objArr2, 1, 0, iK);
                Object[] objArr3 = this.f11506b;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i8 = this.f11505a;
                i.e(objArr3, objArr3, i8 + 1, i8, objArr3.length - 1);
            }
            Object[] objArr4 = this.f11506b;
            int i9 = this.f11505a;
            objArr4[i9] = null;
            this.f11505a = i(i9);
        } else {
            int iK2 = k(this.f11505a + n.h(this));
            Object[] objArr5 = this.f11506b;
            if (iK <= iK2) {
                i.e(objArr5, objArr5, iK, iK + 1, iK2 + 1);
            } else {
                i.e(objArr5, objArr5, iK, iK + 1, objArr5.length);
                Object[] objArr6 = this.f11506b;
                objArr6[objArr6.length - 1] = objArr6[0];
                i.e(objArr6, objArr6, 0, 1, iK2 + 1);
            }
            this.f11506b[iK2] = null;
        }
        this.f11507c = size() - 1;
        return obj;
    }

    public final void c(Object obj) {
        h(size() + 1);
        int iG = g(this.f11505a);
        this.f11505a = iG;
        this.f11506b[iG] = obj;
        this.f11507c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int iK = k(this.f11505a + size());
        int i6 = this.f11505a;
        if (i6 < iK) {
            i.k(this.f11506b, null, i6, iK);
        } else if (!isEmpty()) {
            Object[] objArr = this.f11506b;
            i.k(objArr, null, this.f11505a, objArr.length);
            i.k(this.f11506b, null, 0, iK);
        }
        this.f11505a = 0;
        this.f11507c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(Object obj) {
        h(size() + 1);
        this.f11506b[k(this.f11505a + size())] = obj;
        this.f11507c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i6) {
        b.Companion.b(i6, size());
        return this.f11506b[k(this.f11505a + i6)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int iK = k(this.f11505a + size());
        int length = this.f11505a;
        if (length < iK) {
            while (length < iK) {
                if (!kotlin.jvm.internal.l.a(obj, this.f11506b[length])) {
                    length++;
                }
            }
            return -1;
        }
        if (length < iK) {
            return -1;
        }
        int length2 = this.f11506b.length;
        while (true) {
            if (length >= length2) {
                for (int i6 = 0; i6 < iK; i6++) {
                    if (kotlin.jvm.internal.l.a(obj, this.f11506b[i6])) {
                        length = i6 + this.f11506b.length;
                    }
                }
                return -1;
            }
            if (kotlin.jvm.internal.l.a(obj, this.f11506b[length])) {
                break;
            }
            length++;
        }
        return length - this.f11505a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    public final Object l() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.f11506b;
        int i6 = this.f11505a;
        Object obj = objArr[i6];
        objArr[i6] = null;
        this.f11505a = i(i6);
        this.f11507c = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iR;
        int iK = k(this.f11505a + size());
        int i6 = this.f11505a;
        if (i6 < iK) {
            iR = iK - 1;
            if (i6 <= iR) {
                while (!kotlin.jvm.internal.l.a(obj, this.f11506b[iR])) {
                    if (iR != i6) {
                        iR--;
                    }
                }
                return iR - this.f11505a;
            }
            return -1;
        }
        if (i6 > iK) {
            int i7 = iK - 1;
            while (true) {
                if (-1 >= i7) {
                    iR = j.r(this.f11506b);
                    int i8 = this.f11505a;
                    if (i8 <= iR) {
                        while (!kotlin.jvm.internal.l.a(obj, this.f11506b[iR])) {
                            if (iR != i8) {
                                iR--;
                            }
                        }
                    }
                } else {
                    if (kotlin.jvm.internal.l.a(obj, this.f11506b[i7])) {
                        iR = i7 + this.f11506b.length;
                        break;
                    }
                    i7--;
                }
            }
        }
        return -1;
    }

    public final Object m() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int iK = k(this.f11505a + n.h(this));
        Object[] objArr = this.f11506b;
        Object obj = objArr[iK];
        objArr[iK] = null;
        this.f11507c = size() - 1;
        return obj;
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
    public boolean removeAll(Collection collection) {
        int iK;
        kotlin.jvm.internal.l.d(collection, "elements");
        boolean z5 = false;
        z5 = false;
        z5 = false;
        if (!isEmpty()) {
            if (!(this.f11506b.length == 0)) {
                int iK2 = k(this.f11505a + size());
                int i6 = this.f11505a;
                if (i6 < iK2) {
                    iK = i6;
                    while (i6 < iK2) {
                        Object obj = this.f11506b[i6];
                        if (!collection.contains(obj)) {
                            this.f11506b[iK] = obj;
                            iK++;
                        } else {
                            z5 = true;
                        }
                        i6++;
                    }
                    i.k(this.f11506b, null, iK, iK2);
                } else {
                    int length = this.f11506b.length;
                    int i7 = i6;
                    boolean z6 = false;
                    while (i6 < length) {
                        Object[] objArr = this.f11506b;
                        Object obj2 = objArr[i6];
                        objArr[i6] = null;
                        if (!collection.contains(obj2)) {
                            this.f11506b[i7] = obj2;
                            i7++;
                        } else {
                            z6 = true;
                        }
                        i6++;
                    }
                    iK = k(i7);
                    for (int i8 = 0; i8 < iK2; i8++) {
                        Object[] objArr2 = this.f11506b;
                        Object obj3 = objArr2[i8];
                        objArr2[i8] = null;
                        if (!collection.contains(obj3)) {
                            this.f11506b[iK] = obj3;
                            iK = i(iK);
                        } else {
                            z6 = true;
                        }
                    }
                    z5 = z6;
                }
                if (z5) {
                    this.f11507c = j(iK - this.f11505a);
                }
            }
        }
        return z5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        int iK;
        kotlin.jvm.internal.l.d(collection, "elements");
        boolean z5 = false;
        z5 = false;
        z5 = false;
        if (!isEmpty()) {
            if (!(this.f11506b.length == 0)) {
                int iK2 = k(this.f11505a + size());
                int i6 = this.f11505a;
                if (i6 < iK2) {
                    iK = i6;
                    while (i6 < iK2) {
                        Object obj = this.f11506b[i6];
                        if (collection.contains(obj)) {
                            this.f11506b[iK] = obj;
                            iK++;
                        } else {
                            z5 = true;
                        }
                        i6++;
                    }
                    i.k(this.f11506b, null, iK, iK2);
                } else {
                    int length = this.f11506b.length;
                    int i7 = i6;
                    boolean z6 = false;
                    while (i6 < length) {
                        Object[] objArr = this.f11506b;
                        Object obj2 = objArr[i6];
                        objArr[i6] = null;
                        if (collection.contains(obj2)) {
                            this.f11506b[i7] = obj2;
                            i7++;
                        } else {
                            z6 = true;
                        }
                        i6++;
                    }
                    iK = k(i7);
                    for (int i8 = 0; i8 < iK2; i8++) {
                        Object[] objArr2 = this.f11506b;
                        Object obj3 = objArr2[i8];
                        objArr2[i8] = null;
                        if (collection.contains(obj3)) {
                            this.f11506b[iK] = obj3;
                            iK = i(iK);
                        } else {
                            z6 = true;
                        }
                    }
                    z5 = z6;
                }
                if (z5) {
                    this.f11507c = j(iK - this.f11505a);
                }
            }
        }
        return z5;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i6, Object obj) {
        b.Companion.b(i6, size());
        int iK = k(this.f11505a + i6);
        Object[] objArr = this.f11506b;
        Object obj2 = objArr[iK];
        objArr[iK] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        d(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        kotlin.jvm.internal.l.d(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        h(size() + collection.size());
        e(k(this.f11505a + size()), collection);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        kotlin.jvm.internal.l.d(objArr, "array");
        if (objArr.length < size()) {
            objArr = g.a(objArr, size());
        }
        int iK = k(this.f11505a + size());
        int i6 = this.f11505a;
        if (i6 < iK) {
            i.g(this.f11506b, objArr, 0, i6, iK, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f11506b;
            i.e(objArr2, objArr, 0, this.f11505a, objArr2.length);
            Object[] objArr3 = this.f11506b;
            i.e(objArr3, objArr, objArr3.length - this.f11505a, 0, iK);
        }
        if (objArr.length > size()) {
            objArr[size()] = null;
        }
        return objArr;
    }
}
