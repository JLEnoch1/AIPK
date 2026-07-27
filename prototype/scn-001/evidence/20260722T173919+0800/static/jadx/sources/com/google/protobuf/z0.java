package com.google.protobuf;

import com.google.protobuf.t;
import com.huawei.hms.framework.common.ContainerUtils;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
class z0<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<z0<K, V>.e> f11790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<K, V> f11791c;
    private boolean d;
    private volatile z0<K, V>.g e;
    private Map<K, V> f;
    private volatile z0<K, V>.c g;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    static class a<FieldDescriptorType> extends z0<FieldDescriptorType, Object> {
        a(int i) {
            super(i, null);
        }

        @Override // com.google.protobuf.z0
        public void p() {
            if (!o()) {
                for (int i = 0; i < k(); i++) {
                    Map.Entry<FieldDescriptorType, Object> entryJ = j(i);
                    if (((t.b) entryJ.getKey()).I()) {
                        entryJ.setValue(Collections.unmodifiableList((List) entryJ.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : m()) {
                    if (((t.b) entry.getKey()).I()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.p();
        }

        @Override // com.google.protobuf.z0, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.put((t.b) obj, obj2);
        }
    }

    private class c extends z0<K, V>.g {
        private c() {
            super(z0.this, null);
        }

        @Override // com.google.protobuf.z0.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(z0.this, null);
        }

        /* synthetic */ c(z0 z0Var, a aVar) {
            this();
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterator<Object> f11796a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable<Object> f11797b = new b();

        static class a implements Iterator<Object> {
            a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        static class b implements Iterable<Object> {
            b() {
            }

            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return d.f11796a;
            }
        }

        static <T> Iterable<T> b() {
            return (Iterable<T>) f11797b;
        }
    }

    private class e implements Map.Entry<K, V>, Comparable<z0<K, V>.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f11798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private V f11799b;

        e(z0 z0Var, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        private boolean c(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(z0<K, V>.e eVar) {
            return getKey().compareTo(eVar.getKey());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f11798a;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return c(this.f11798a, entry.getKey()) && c(this.f11799b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f11799b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.f11798a;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v = this.f11799b;
            return iHashCode ^ (v != null ? v.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            z0.this.g();
            V v2 = this.f11799b;
            this.f11799b = v;
            return v2;
        }

        public String toString() {
            return this.f11798a + ContainerUtils.KEY_VALUE_DELIMITER + this.f11799b;
        }

        e(K k, V v) {
            this.f11798a = k;
            this.f11799b = v;
        }
    }

    private class g extends AbstractSet<Map.Entry<K, V>> {
        private g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            z0.this.put(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            z0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = z0.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(z0.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            z0.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return z0.this.size();
        }

        /* synthetic */ g(z0 z0Var, a aVar) {
            this();
        }
    }

    /* synthetic */ z0(int i, a aVar) {
        this(i);
    }

    private int f(K k) {
        int size = this.f11790b.size() - 1;
        if (size >= 0) {
            int iCompareTo = k.compareTo(this.f11790b.get(size).getKey());
            if (iCompareTo > 0) {
                return -(size + 2);
            }
            if (iCompareTo == 0) {
                return size;
            }
        }
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) / 2;
            int iCompareTo2 = k.compareTo(this.f11790b.get(i2).getKey());
            if (iCompareTo2 < 0) {
                size = i2 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i2;
                }
                i = i2 + 1;
            }
        }
        return -(i + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.d) {
            throw new UnsupportedOperationException();
        }
    }

    private void i() {
        g();
        if (!this.f11790b.isEmpty() || (this.f11790b instanceof ArrayList)) {
            return;
        }
        this.f11790b = new ArrayList(this.f11789a);
    }

    private SortedMap<K, V> n() {
        g();
        if (this.f11791c.isEmpty() && !(this.f11791c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f11791c = treeMap;
            this.f = treeMap.descendingMap();
        }
        return (SortedMap) this.f11791c;
    }

    static <FieldDescriptorType extends t.b<FieldDescriptorType>> z0<FieldDescriptorType, Object> q(int i) {
        return new a(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V s(int i) {
        g();
        V value = this.f11790b.remove(i).getValue();
        if (!this.f11791c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = n().entrySet().iterator();
            this.f11790b.add(new e(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        g();
        if (!this.f11790b.isEmpty()) {
            this.f11790b.clear();
        }
        if (this.f11791c.isEmpty()) {
            return;
        }
        this.f11791c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return f(comparable) >= 0 || this.f11791c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.e == null) {
            this.e = new g(this, null);
        }
        return this.e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return super.equals(obj);
        }
        z0 z0Var = (z0) obj;
        int size = size();
        if (size != z0Var.size()) {
            return false;
        }
        int iK = k();
        if (iK != z0Var.k()) {
            return entrySet().equals(z0Var.entrySet());
        }
        for (int i = 0; i < iK; i++) {
            if (!j(i).equals(z0Var.j(i))) {
                return false;
            }
        }
        if (iK != size) {
            return this.f11791c.equals(z0Var.f11791c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        return iF >= 0 ? this.f11790b.get(iF).getValue() : this.f11791c.get(comparable);
    }

    Set<Map.Entry<K, V>> h() {
        if (this.g == null) {
            this.g = new c(this, null);
        }
        return this.g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iK = k();
        int iHashCode = 0;
        for (int i = 0; i < iK; i++) {
            iHashCode += this.f11790b.get(i).hashCode();
        }
        return l() > 0 ? iHashCode + this.f11791c.hashCode() : iHashCode;
    }

    public Map.Entry<K, V> j(int i) {
        return this.f11790b.get(i);
    }

    public int k() {
        return this.f11790b.size();
    }

    public int l() {
        return this.f11791c.size();
    }

    public Iterable<Map.Entry<K, V>> m() {
        return this.f11791c.isEmpty() ? d.b() : this.f11791c.entrySet();
    }

    public boolean o() {
        return this.d;
    }

    public void p() {
        if (this.d) {
            return;
        }
        this.f11791c = this.f11791c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f11791c);
        this.f = this.f.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f);
        this.d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public V put(K k, V v) {
        g();
        int iF = f(k);
        if (iF >= 0) {
            return this.f11790b.get(iF).setValue(v);
        }
        i();
        int i = -(iF + 1);
        if (i >= this.f11789a) {
            return n().put(k, v);
        }
        int size = this.f11790b.size();
        int i2 = this.f11789a;
        if (size == i2) {
            z0<K, V>.e eVarRemove = this.f11790b.remove(i2 - 1);
            n().put(eVarRemove.getKey(), eVarRemove.getValue());
        }
        this.f11790b.add(i, new e(k, v));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        if (iF >= 0) {
            return s(iF);
        }
        if (this.f11791c.isEmpty()) {
            return null;
        }
        return this.f11791c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f11790b.size() + this.f11791c.size();
    }

    private class b implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f11792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f11793b;

        private b() {
            this.f11792a = z0.this.f11790b.size();
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f11793b == null) {
                this.f11793b = z0.this.f.entrySet().iterator();
            }
            return this.f11793b;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (a().hasNext()) {
                return a().next();
            }
            List list = z0.this.f11790b;
            int i = this.f11792a - 1;
            this.f11792a = i;
            return (Map.Entry) list.get(i);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i = this.f11792a;
            return (i > 0 && i <= z0.this.f11790b.size()) || a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(z0 z0Var, a aVar) {
            this();
        }
    }

    private class f implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f11801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f11802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f11803c;

        private f() {
            this.f11801a = -1;
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f11803c == null) {
                this.f11803c = z0.this.f11791c.entrySet().iterator();
            }
            return this.f11803c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f11802b = true;
            int i = this.f11801a + 1;
            this.f11801a = i;
            return i < z0.this.f11790b.size() ? (Map.Entry) z0.this.f11790b.get(this.f11801a) : a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f11801a + 1 >= z0.this.f11790b.size()) {
                return !z0.this.f11791c.isEmpty() && a().hasNext();
            }
            return true;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f11802b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f11802b = false;
            z0.this.g();
            if (this.f11801a >= z0.this.f11790b.size()) {
                a().remove();
                return;
            }
            z0 z0Var = z0.this;
            int i = this.f11801a;
            this.f11801a = i - 1;
            z0Var.s(i);
        }

        /* synthetic */ f(z0 z0Var, a aVar) {
            this();
        }
    }

    private z0(int i) {
        this.f11789a = i;
        this.f11790b = Collections.emptyList();
        this.f11791c = Collections.emptyMap();
        this.f = Collections.emptyMap();
    }
}
