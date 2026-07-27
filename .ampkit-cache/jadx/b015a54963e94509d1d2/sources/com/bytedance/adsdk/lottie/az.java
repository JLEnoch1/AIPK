package com.bytedance.adsdk.lottie;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
abstract class az<K, V> {
    az<K, V>.xt xt;

    final class j<T> implements Iterator<T> {
        int cw;
        final int j;
        boolean r = false;
        int xt;

        j(int i) {
            this.j = i;
            this.xt = az.this.j();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.cw < this.xt;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T t = (T) az.this.j(this.cw, this.j);
            this.cw++;
            this.r = true;
            return t;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.r) {
                throw new IllegalStateException();
            }
            int i = this.cw - 1;
            this.cw = i;
            this.xt--;
            this.r = false;
            az.this.j(i);
        }
    }

    final class xt implements Set<K> {
        xt() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            az.this.cw();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return az.this.j(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return az.j(az.this.xt(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return az.j(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int iJ = az.this.j() - 1; iJ >= 0; iJ--) {
                Object objJ = az.this.j(iJ, 0);
                iHashCode += objJ == null ? 0 : objJ.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return az.this.j() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new j(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iJ = az.this.j(obj);
            if (iJ < 0) {
                return false;
            }
            az.this.j(iJ);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return az.xt(az.this.xt(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return az.cw(az.this.xt(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return az.this.j();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return az.this.xt(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) az.this.j(tArr, 0);
        }
    }

    az() {
    }

    public static <K, V> boolean cw(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    public static <K, V> boolean j(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!map.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static <K, V> boolean xt(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
        return size != map.size();
    }

    protected abstract void cw();

    protected abstract int j();

    protected abstract int j(Object obj);

    protected abstract Object j(int i, int i2);

    protected abstract void j(int i);

    public Set<K> r() {
        if (this.xt == null) {
            this.xt = new xt();
        }
        return this.xt;
    }

    protected abstract Map<K, V> xt();

    public <T> T[] j(T[] tArr, int i) {
        int iJ = j();
        if (tArr.length < iJ) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), iJ));
        }
        for (int i2 = 0; i2 < iJ; i2++) {
            tArr[i2] = j(i2, i);
        }
        if (tArr.length > iJ) {
            tArr[iJ] = null;
        }
        return tArr;
    }

    public Object[] xt(int i) {
        int iJ = j();
        Object[] objArr = new Object[iJ];
        for (int i2 = 0; i2 < iJ; i2++) {
            objArr[i2] = j(i2, i);
        }
        return objArr;
    }

    public static <T> boolean j(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }
}
