package com.google.gson.internal;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractMap implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new a();
    Comparator<Object> comparator;
    private com.google.gson.internal.h.b entrySet;
    final e header;
    private com.google.gson.internal.h.c keySet;
    int modCount;
    e root;
    int size;

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    class b extends AbstractSet {

        class a extends d {
            a() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return a();
            }
        }

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && h.this.findByEntry((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e eVarFindByEntry;
            if (!(obj instanceof Map.Entry) || (eVarFindByEntry = h.this.findByEntry((Map.Entry) obj)) == null) {
                return false;
            }
            h.this.removeInternal(eVarFindByEntry, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.size;
        }
    }

    final class c extends AbstractSet {

        class a extends d {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public Object next() {
                return a().f5945f;
            }
        }

        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return h.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return h.this.removeInternalByKey(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.size;
        }
    }

    private abstract class d implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e f5936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        e f5937b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5938c;

        d() {
            this.f5936a = h.this.header.f5943d;
            this.f5938c = h.this.modCount;
        }

        final e a() {
            e eVar = this.f5936a;
            h hVar = h.this;
            if (eVar == hVar.header) {
                throw new NoSuchElementException();
            }
            if (hVar.modCount != this.f5938c) {
                throw new ConcurrentModificationException();
            }
            this.f5936a = eVar.f5943d;
            this.f5937b = eVar;
            return eVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f5936a != h.this.header;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e eVar = this.f5937b;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            h.this.removeInternal(eVar, true);
            this.f5937b = null;
            this.f5938c = h.this.modCount;
        }
    }

    static final class e implements Map.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e f5940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        e f5941b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e f5942c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        e f5943d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        e f5944e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Object f5945f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f5946g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f5947h;

        e() {
            this.f5945f = null;
            this.f5944e = this;
            this.f5943d = this;
        }

        public e a() {
            e eVar = this;
            for (e eVar2 = this.f5941b; eVar2 != null; eVar2 = eVar2.f5941b) {
                eVar = eVar2;
            }
            return eVar;
        }

        public e b() {
            e eVar = this;
            for (e eVar2 = this.f5942c; eVar2 != null; eVar2 = eVar2.f5942c) {
                eVar = eVar2;
            }
            return eVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f5945f;
            if (obj2 == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!obj2.equals(entry.getKey())) {
                return false;
            }
            Object obj3 = this.f5946g;
            Object value = entry.getValue();
            if (obj3 == null) {
                if (value != null) {
                    return false;
                }
            } else if (!obj3.equals(value)) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f5945f;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f5946g;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = this.f5945f;
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.f5946g;
            return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object obj2 = this.f5946g;
            this.f5946g = obj;
            return obj2;
        }

        public String toString() {
            return this.f5945f + "=" + this.f5946g;
        }

        e(e eVar, Object obj, e eVar2, e eVar3) {
            this.f5940a = eVar;
            this.f5945f = obj;
            this.f5947h = 1;
            this.f5943d = eVar2;
            this.f5944e = eVar3;
            eVar3.f5943d = this;
            eVar2.f5944e = this;
        }
    }

    public h() {
        this(NATURAL_ORDER);
    }

    private boolean equal(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private void rebalance(e eVar, boolean z5) {
        while (eVar != null) {
            e eVar2 = eVar.f5941b;
            e eVar3 = eVar.f5942c;
            int i6 = eVar2 != null ? eVar2.f5947h : 0;
            int i7 = eVar3 != null ? eVar3.f5947h : 0;
            int i8 = i6 - i7;
            if (i8 == -2) {
                e eVar4 = eVar3.f5941b;
                e eVar5 = eVar3.f5942c;
                int i9 = (eVar4 != null ? eVar4.f5947h : 0) - (eVar5 != null ? eVar5.f5947h : 0);
                if (i9 != -1 && (i9 != 0 || z5)) {
                    rotateRight(eVar3);
                }
                rotateLeft(eVar);
                if (z5) {
                    return;
                }
            } else if (i8 == 2) {
                e eVar6 = eVar2.f5941b;
                e eVar7 = eVar2.f5942c;
                int i10 = (eVar6 != null ? eVar6.f5947h : 0) - (eVar7 != null ? eVar7.f5947h : 0);
                if (i10 != 1 && (i10 != 0 || z5)) {
                    rotateLeft(eVar2);
                }
                rotateRight(eVar);
                if (z5) {
                    return;
                }
            } else if (i8 == 0) {
                eVar.f5947h = i6 + 1;
                if (z5) {
                    return;
                }
            } else {
                eVar.f5947h = Math.max(i6, i7) + 1;
                if (!z5) {
                    return;
                }
            }
            eVar = eVar.f5940a;
        }
    }

    private void replaceInParent(e eVar, e eVar2) {
        e eVar3 = eVar.f5940a;
        eVar.f5940a = null;
        if (eVar2 != null) {
            eVar2.f5940a = eVar3;
        }
        if (eVar3 == null) {
            this.root = eVar2;
        } else if (eVar3.f5941b == eVar) {
            eVar3.f5941b = eVar2;
        } else {
            eVar3.f5942c = eVar2;
        }
    }

    private void rotateLeft(e eVar) {
        e eVar2 = eVar.f5941b;
        e eVar3 = eVar.f5942c;
        e eVar4 = eVar3.f5941b;
        e eVar5 = eVar3.f5942c;
        eVar.f5942c = eVar4;
        if (eVar4 != null) {
            eVar4.f5940a = eVar;
        }
        replaceInParent(eVar, eVar3);
        eVar3.f5941b = eVar;
        eVar.f5940a = eVar3;
        int iMax = Math.max(eVar2 != null ? eVar2.f5947h : 0, eVar4 != null ? eVar4.f5947h : 0) + 1;
        eVar.f5947h = iMax;
        eVar3.f5947h = Math.max(iMax, eVar5 != null ? eVar5.f5947h : 0) + 1;
    }

    private void rotateRight(e eVar) {
        e eVar2 = eVar.f5941b;
        e eVar3 = eVar.f5942c;
        e eVar4 = eVar2.f5941b;
        e eVar5 = eVar2.f5942c;
        eVar.f5941b = eVar5;
        if (eVar5 != null) {
            eVar5.f5940a = eVar;
        }
        replaceInParent(eVar, eVar2);
        eVar2.f5942c = eVar;
        eVar.f5940a = eVar2;
        int iMax = Math.max(eVar3 != null ? eVar3.f5947h : 0, eVar5 != null ? eVar5.f5947h : 0) + 1;
        eVar.f5947h = iMax;
        eVar2.f5947h = Math.max(iMax, eVar4 != null ? eVar4.f5947h : 0) + 1;
    }

    private Object writeReplace() {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        e eVar = this.header;
        eVar.f5944e = eVar;
        eVar.f5943d = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return findByObject(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<Object, Object>> entrySet() {
        com.google.gson.internal.h.b bVar = this.entrySet;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.entrySet = bVar2;
        return bVar2;
    }

    e find(Object obj, boolean z5) {
        int iCompareTo;
        e eVar;
        Comparator<Object> comparator = this.comparator;
        e eVar2 = this.root;
        if (eVar2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) obj : null;
            while (true) {
                Object obj2 = eVar2.f5945f;
                iCompareTo = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (iCompareTo == 0) {
                    return eVar2;
                }
                e eVar3 = iCompareTo < 0 ? eVar2.f5941b : eVar2.f5942c;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z5) {
            return null;
        }
        e eVar4 = this.header;
        if (eVar2 != null) {
            eVar = new e(eVar2, obj, eVar4, eVar4.f5944e);
            if (iCompareTo < 0) {
                eVar2.f5941b = eVar;
            } else {
                eVar2.f5942c = eVar;
            }
            rebalance(eVar2, true);
        } else {
            if (comparator == NATURAL_ORDER && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName() + " is not Comparable");
            }
            eVar = new e(eVar2, obj, eVar4, eVar4.f5944e);
            this.root = eVar;
        }
        this.size++;
        this.modCount++;
        return eVar;
    }

    e findByEntry(Map.Entry<?, ?> entry) {
        e eVarFindByObject = findByObject(entry.getKey());
        if (eVarFindByObject != null && equal(eVarFindByObject.f5946g, entry.getValue())) {
            return eVarFindByObject;
        }
        return null;
    }

    e findByObject(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return find(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        e eVarFindByObject = findByObject(obj);
        if (eVarFindByObject != null) {
            return eVarFindByObject.f5946g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Object> keySet() {
        com.google.gson.internal.h.c cVar = this.keySet;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.keySet = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        e eVarFind = find(obj, true);
        Object obj3 = eVarFind.f5946g;
        eVarFind.f5946g = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        e eVarRemoveInternalByKey = removeInternalByKey(obj);
        if (eVarRemoveInternalByKey != null) {
            return eVarRemoveInternalByKey.f5946g;
        }
        return null;
    }

    void removeInternal(e eVar, boolean z5) {
        int i6;
        if (z5) {
            e eVar2 = eVar.f5944e;
            eVar2.f5943d = eVar.f5943d;
            eVar.f5943d.f5944e = eVar2;
        }
        e eVar3 = eVar.f5941b;
        e eVar4 = eVar.f5942c;
        e eVar5 = eVar.f5940a;
        int i7 = 0;
        if (eVar3 == null || eVar4 == null) {
            if (eVar3 != null) {
                replaceInParent(eVar, eVar3);
                eVar.f5941b = null;
            } else if (eVar4 != null) {
                replaceInParent(eVar, eVar4);
                eVar.f5942c = null;
            } else {
                replaceInParent(eVar, null);
            }
            rebalance(eVar5, false);
            this.size--;
            this.modCount++;
            return;
        }
        e eVarB = eVar3.f5947h > eVar4.f5947h ? eVar3.b() : eVar4.a();
        removeInternal(eVarB, false);
        e eVar6 = eVar.f5941b;
        if (eVar6 != null) {
            i6 = eVar6.f5947h;
            eVarB.f5941b = eVar6;
            eVar6.f5940a = eVarB;
            eVar.f5941b = null;
        } else {
            i6 = 0;
        }
        e eVar7 = eVar.f5942c;
        if (eVar7 != null) {
            i7 = eVar7.f5947h;
            eVarB.f5942c = eVar7;
            eVar7.f5940a = eVarB;
            eVar.f5942c = null;
        }
        eVarB.f5947h = Math.max(i6, i7) + 1;
        replaceInParent(eVar, eVarB);
    }

    e removeInternalByKey(Object obj) {
        e eVarFindByObject = findByObject(obj);
        if (eVarFindByObject != null) {
            removeInternal(eVarFindByObject, true);
        }
        return eVarFindByObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public h(Comparator<Object> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.header = new e();
        this.comparator = comparator == null ? NATURAL_ORDER : comparator;
    }
}
