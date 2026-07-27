package j$.util.concurrent;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
abstract class b implements Collection, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ConcurrentHashMap f11284a;

    b(ConcurrentHashMap concurrentHashMap) {
        this.f11284a = concurrentHashMap;
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f11284a.clear();
    }

    @Override // java.util.Collection
    public abstract boolean contains(Object obj);

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        if (collection == this) {
            return true;
        }
        for (Object obj : collection) {
            if (obj == null || !contains(obj)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f11284a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public abstract Iterator iterator();

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z5 = true;
            }
        }
        return z5;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        Iterator it = iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
                z5 = true;
            }
        }
        return z5;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f11284a.size();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        long jL = this.f11284a.l();
        if (jL < 0) {
            jL = 0;
        }
        if (jL > 2147483639) {
            throw new OutOfMemoryError("Required array size too large");
        }
        int i6 = (int) jL;
        Object[] objArrCopyOf = new Object[i6];
        int i7 = 0;
        for (Object obj : this) {
            if (i7 == i6) {
                if (i6 >= 2147483639) {
                    throw new OutOfMemoryError("Required array size too large");
                }
                int i8 = i6 < 1073741819 ? (i6 >>> 1) + 1 + i6 : 2147483639;
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i8);
                i6 = i8;
            }
            objArrCopyOf[i7] = obj;
            i7++;
        }
        return i7 == i6 ? objArrCopyOf : Arrays.copyOf(objArrCopyOf, i7);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        long jL = this.f11284a.l();
        if (jL < 0) {
            jL = 0;
        }
        if (jL > 2147483639) {
            throw new OutOfMemoryError("Required array size too large");
        }
        int i6 = (int) jL;
        Object[] objArrCopyOf = objArr.length >= i6 ? objArr : (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i6);
        int length = objArrCopyOf.length;
        int i7 = 0;
        for (Object obj : this) {
            if (i7 == length) {
                if (length >= 2147483639) {
                    throw new OutOfMemoryError("Required array size too large");
                }
                int i8 = length < 1073741819 ? (length >>> 1) + 1 + length : 2147483639;
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i8);
                length = i8;
            }
            objArrCopyOf[i7] = obj;
            i7++;
        }
        if (objArr != objArrCopyOf || i7 >= length) {
            return i7 == length ? objArrCopyOf : Arrays.copyOf(objArrCopyOf, i7);
        }
        objArrCopyOf[i7] = null;
        return objArrCopyOf;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        if (it.hasNext()) {
            while (true) {
                Object next = it.next();
                if (next == this) {
                    next = "(this Collection)";
                }
                sb.append(next);
                if (!it.hasNext()) {
                    break;
                }
                sb.append(", ");
            }
        }
        sb.append(']');
        return sb.toString();
    }
}
