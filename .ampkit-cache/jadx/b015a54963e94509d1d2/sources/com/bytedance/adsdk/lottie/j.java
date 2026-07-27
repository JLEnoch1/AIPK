package com.bytedance.adsdk.lottie;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class j<E> implements Collection<E>, Set<E> {
    private static Object[] ae;
    private static int m;
    private static int tl;
    private static Object[] up;
    private int[] g;
    Object[] j;
    private az<E, E> oq;
    int xt;
    private static final int[] cw = new int[0];
    private static final Object[] r = new Object[0];

    public j() {
        this(0);
    }

    private int j(Object obj, int i) {
        int i2 = this.xt;
        if (i2 == 0) {
            return -1;
        }
        int iJ = xt.j(this.g, i2, i);
        if (iJ < 0 || obj.equals(this.j[iJ])) {
            return iJ;
        }
        int i3 = iJ + 1;
        while (i3 < i2 && this.g[i3] == i) {
            if (obj.equals(this.j[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iJ - 1; i4 >= 0 && this.g[i4] == i; i4--) {
            if (obj.equals(this.j[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    private void r(int i) {
        if (i == 8) {
            synchronized (j.class) {
                Object[] objArr = ae;
                if (objArr != null) {
                    this.j = objArr;
                    ae = (Object[]) objArr[0];
                    this.g = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    tl--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (j.class) {
                Object[] objArr2 = up;
                if (objArr2 != null) {
                    this.j = objArr2;
                    up = (Object[]) objArr2[0];
                    this.g = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    m--;
                    return;
                }
            }
        }
        this.g = new int[i];
        this.j = new Object[i];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e) {
        int i;
        int iJ;
        if (e == null) {
            iJ = j();
            i = 0;
        } else {
            int iHashCode = e.hashCode();
            i = iHashCode;
            iJ = j(e, iHashCode);
        }
        if (iJ >= 0) {
            return false;
        }
        int i2 = ~iJ;
        int i3 = this.xt;
        int[] iArr = this.g;
        if (i3 >= iArr.length) {
            int i4 = 8;
            if (i3 >= 8) {
                i4 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.j;
            r(i4);
            int[] iArr2 = this.g;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.j, 0, objArr.length);
            }
            j(iArr, objArr, this.xt);
        }
        int i5 = this.xt;
        if (i2 < i5) {
            int[] iArr3 = this.g;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr2 = this.j;
            System.arraycopy(objArr2, i2, objArr2, i6, this.xt - i2);
        }
        this.g[i2] = i;
        this.j[i2] = e;
        this.xt++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        j(this.xt + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.xt;
        if (i != 0) {
            j(this.g, this.j, i);
            this.g = cw;
            this.j = r;
            this.xt = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return j(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public E cw(int i) {
        Object[] objArr = this.j;
        E e = (E) objArr[i];
        int i2 = this.xt;
        if (i2 <= 1) {
            j(this.g, objArr, i2);
            this.g = cw;
            this.j = r;
            this.xt = 0;
        } else {
            int[] iArr = this.g;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                int i3 = i2 - 1;
                this.xt = i3;
                if (i < i3) {
                    int i4 = i + 1;
                    System.arraycopy(iArr, i4, iArr, i, i3 - i);
                    Object[] objArr2 = this.j;
                    System.arraycopy(objArr2, i4, objArr2, i, this.xt - i);
                }
                this.j[this.xt] = null;
            } else {
                r(i2 > 8 ? i2 + (i2 >> 1) : 8);
                this.xt--;
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.g, 0, i);
                    System.arraycopy(objArr, 0, this.j, 0, i);
                }
                int i5 = this.xt;
                if (i < i5) {
                    int i6 = i + 1;
                    System.arraycopy(iArr, i6, this.g, i, i5 - i);
                    System.arraycopy(objArr, i6, this.j, i, this.xt - i);
                }
            }
        }
        return e;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i = 0; i < this.xt; i++) {
                try {
                    if (!set.contains(xt(i))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.g;
        int i = this.xt;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.xt <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return xt().r().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iJ = j(obj);
        if (iJ < 0) {
            return false;
        }
        cw(iJ);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int i = this.xt - 1; i >= 0; i--) {
            if (!collection.contains(this.j[i])) {
                cw(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.xt;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i = this.xt;
        Object[] objArr = new Object[i];
        System.arraycopy(this.j, 0, objArr, 0, i);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.xt * 14);
        sb.append('{');
        for (int i = 0; i < this.xt; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E eXt = xt(i);
            if (eXt != this) {
                sb.append(eXt);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public E xt(int i) {
        return (E) this.j[i];
    }

    public j(int i) {
        if (i == 0) {
            this.g = cw;
            this.j = r;
        } else {
            r(i);
        }
        this.xt = 0;
    }

    private az<E, E> xt() {
        if (this.oq == null) {
            this.oq = new az<E, E>() { // from class: com.bytedance.adsdk.lottie.j.1
                @Override // com.bytedance.adsdk.lottie.az
                protected void cw() {
                    j.this.clear();
                }

                @Override // com.bytedance.adsdk.lottie.az
                protected int j() {
                    return j.this.xt;
                }

                @Override // com.bytedance.adsdk.lottie.az
                protected Map<E, E> xt() {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // com.bytedance.adsdk.lottie.az
                protected Object j(int i, int i2) {
                    return j.this.j[i];
                }

                @Override // com.bytedance.adsdk.lottie.az
                protected int j(Object obj) {
                    return j.this.j(obj);
                }

                @Override // com.bytedance.adsdk.lottie.az
                protected void j(int i) {
                    j.this.cw(i);
                }
            };
        }
        return this.oq;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.xt) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.xt));
        }
        System.arraycopy(this.j, 0, tArr, 0, this.xt);
        int length = tArr.length;
        int i = this.xt;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }

    private int j() {
        int i = this.xt;
        if (i == 0) {
            return -1;
        }
        int iJ = xt.j(this.g, i, 0);
        if (iJ < 0 || this.j[iJ] == null) {
            return iJ;
        }
        int i2 = iJ + 1;
        while (i2 < i && this.g[i2] == 0) {
            if (this.j[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iJ - 1; i3 >= 0 && this.g[i3] == 0; i3--) {
            if (this.j[i3] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    private static void j(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (j.class) {
                if (tl < 10) {
                    objArr[0] = ae;
                    objArr[1] = iArr;
                    for (int i2 = i - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    ae = objArr;
                    tl++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (j.class) {
                if (m < 10) {
                    objArr[0] = up;
                    objArr[1] = iArr;
                    for (int i3 = i - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    up = objArr;
                    m++;
                }
            }
        }
    }

    public void j(int i) {
        int[] iArr = this.g;
        if (iArr.length < i) {
            Object[] objArr = this.j;
            r(i);
            int i2 = this.xt;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.g, 0, i2);
                System.arraycopy(objArr, 0, this.j, 0, this.xt);
            }
            j(iArr, objArr, this.xt);
        }
    }

    public int j(Object obj) {
        return obj == null ? j() : j(obj, obj.hashCode());
    }
}
