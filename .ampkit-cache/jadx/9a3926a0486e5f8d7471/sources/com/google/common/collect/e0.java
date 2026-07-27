package com.google.common.collect;

import com.google.common.collect.l1;
import com.google.common.collect.v0;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.j2objc.annotations.Weak;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public abstract class e0 extends com.google.common.collect.g implements Serializable {
    private static final long serialVersionUID = 0;
    final transient a0 map;
    final transient int size;

    class a extends s1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator f5760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f5761b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Iterator f5762c = n0.e();

        a() {
            this.f5760a = e0.this.map.entrySet().iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (!this.f5762c.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f5760a.next();
                this.f5761b = entry.getKey();
                this.f5762c = ((w) entry.getValue()).iterator();
            }
            return s0.d(this.f5761b, this.f5762c.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f5762c.hasNext() || this.f5760a.hasNext();
        }
    }

    class b extends s1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Iterator f5764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Iterator f5765b = n0.e();

        b() {
            this.f5764a = e0.this.map.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f5765b.hasNext() || this.f5764a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f5765b.hasNext()) {
                this.f5765b = ((w) this.f5764a.next()).iterator();
            }
            return this.f5765b.next();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Map f5767a = d1.d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Comparator f5768b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Comparator f5769c;

        public e0 a() {
            Collection collectionEntrySet = this.f5767a.entrySet();
            Comparator comparator = this.f5768b;
            if (comparator != null) {
                collectionEntrySet = c1.from(comparator).onKeys().immutableSortedCopy(collectionEntrySet);
            }
            return z.fromMapEntries(collectionEntrySet, this.f5769c);
        }

        Collection b() {
            return new ArrayList();
        }

        public c c(Object obj, Object obj2) {
            i.a(obj, obj2);
            Collection collection = (Collection) this.f5767a.get(obj);
            if (collection == null) {
                Map map = this.f5767a;
                Collection collectionB = b();
                map.put(obj, collectionB);
                collection = collectionB;
            }
            collection.add(obj2);
            return this;
        }

        public c d(Map.Entry entry) {
            return c(entry.getKey(), entry.getValue());
        }

        public c e(Iterable iterable) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                d((Map.Entry) it.next());
            }
            return this;
        }

        public c f(Object obj, Iterable iterable) {
            if (obj == null) {
                throw new NullPointerException("null key in entry: null=" + m0.g(iterable));
            }
            Collection collection = (Collection) this.f5767a.get(obj);
            Iterator it = iterable.iterator();
            if (collection != null) {
                while (it.hasNext()) {
                    Object next = it.next();
                    i.a(obj, next);
                    collection.add(next);
                }
                return this;
            }
            if (!it.hasNext()) {
                return this;
            }
            Collection collectionB = b();
            while (it.hasNext()) {
                Object next2 = it.next();
                i.a(obj, next2);
                collectionB.add(next2);
            }
            this.f5767a.put(obj, collectionB);
            return this;
        }

        public c g(Object obj, Object... objArr) {
            return f(obj, Arrays.asList(objArr));
        }
    }

    private static class d extends w {
        private static final long serialVersionUID = 0;

        @Weak
        final e0 multimap;

        d(e0 e0Var) {
            this.multimap = e0Var;
        }

        @Override // com.google.common.collect.w, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.multimap.containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.w
        boolean isPartialView() {
            return this.multimap.isPartialView();
        }

        @Override // com.google.common.collect.w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public s1 iterator() {
            return this.multimap.m0entryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.multimap.size();
        }
    }

    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final l1.b f5770a = l1.a(e0.class, "map");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final l1.b f5771b = l1.a(e0.class, "size");
    }

    class f extends f0 {
        f() {
        }

        @Override // com.google.common.collect.f0, com.google.common.collect.w, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@NullableDecl Object obj) {
            return e0.this.containsKey(obj);
        }

        @Override // com.google.common.collect.f0, com.google.common.collect.v0
        public int count(@NullableDecl Object obj) {
            Collection collection = (Collection) e0.this.map.get(obj);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        @Override // com.google.common.collect.f0, com.google.common.collect.v0
        public h0 elementSet() {
            return e0.this.m2keySet();
        }

        @Override // com.google.common.collect.f0
        v0.a getEntry(int i6) {
            Map.Entry entry = (Map.Entry) e0.this.map.entrySet().asList().get(i6);
            return w0.f(entry.getKey(), ((Collection) entry.getValue()).size());
        }

        @Override // com.google.common.collect.w
        boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.v0
        public int size() {
            return e0.this.size();
        }

        @Override // com.google.common.collect.f0, com.google.common.collect.w
        Object writeReplace() {
            return new g(e0.this);
        }
    }

    private static final class g implements Serializable {
        final e0 multimap;

        g(e0 e0Var) {
            this.multimap = e0Var;
        }

        Object readResolve() {
            return this.multimap.keys();
        }
    }

    private static final class h extends w {
        private static final long serialVersionUID = 0;

        @Weak
        private final transient e0 multimap;

        h(e0 e0Var) {
            this.multimap = e0Var;
        }

        @Override // com.google.common.collect.w, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@NullableDecl Object obj) {
            return this.multimap.containsValue(obj);
        }

        @Override // com.google.common.collect.w
        int copyIntoArray(Object[] objArr, int i6) {
            s1 it = this.multimap.map.values().iterator();
            while (it.hasNext()) {
                i6 = ((w) it.next()).copyIntoArray(objArr, i6);
            }
            return i6;
        }

        @Override // com.google.common.collect.w
        boolean isPartialView() {
            return true;
        }

        @Override // com.google.common.collect.w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public s1 iterator() {
            return this.multimap.m5valueIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.multimap.size();
        }
    }

    e0(a0 a0Var, int i6) {
        this.map = a0Var;
        this.size = i6;
    }

    public static <K, V> c builder() {
        return new c();
    }

    public static <K, V> e0 copyOf(t0 t0Var) {
        if (t0Var instanceof e0) {
            e0 e0Var = (e0) t0Var;
            if (!e0Var.isPartialView()) {
                return e0Var;
            }
        }
        return z.copyOf(t0Var);
    }

    public static <K, V> e0 of() {
        return z.of();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.t0
    public a0 asMap() {
        return this.map;
    }

    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.d
    public /* bridge */ /* synthetic */ boolean containsEntry(@NullableDecl Object obj, @NullableDecl Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    public boolean containsKey(@NullableDecl Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // com.google.common.collect.d
    public boolean containsValue(@NullableDecl Object obj) {
        return obj != null && super.containsValue(obj);
    }

    Map<Object, Collection<Object>> createAsMap() {
        throw new AssertionError("should never be called");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.d
    public w createEntries() {
        return new d(this);
    }

    Set<Object> createKeySet() {
        throw new AssertionError("unreachable");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.d
    public f0 createKeys() {
        return new f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.d
    public w createValues() {
        return new h(this);
    }

    @Override // com.google.common.collect.d
    public w entries() {
        return (w) super.entries();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: entryIterator, reason: merged with bridge method [inline-methods] */
    public s1 m0entryIterator() {
        return new a();
    }

    @Override // com.google.common.collect.d
    public /* bridge */ /* synthetic */ boolean equals(@NullableDecl Object obj) {
        return super.equals(obj);
    }

    @Override // 
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public abstract w mo1get(Object obj);

    @Override // com.google.common.collect.d
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public abstract e0 inverse();

    @Override // com.google.common.collect.d, com.google.common.collect.t0
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    boolean isPartialView() {
        return this.map.isPartialView();
    }

    /* JADX INFO: renamed from: keySet, reason: merged with bridge method [inline-methods] */
    public h0 m2keySet() {
        return this.map.keySet();
    }

    @Override // com.google.common.collect.d
    public f0 keys() {
        return (f0) super.keys();
    }

    @CanIgnoreReturnValue
    @Deprecated
    public boolean put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @CanIgnoreReturnValue
    @Deprecated
    public boolean putAll(t0 t0Var) {
        throw new UnsupportedOperationException();
    }

    @CanIgnoreReturnValue
    @Deprecated
    public boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // 
    @CanIgnoreReturnValue
    @Deprecated
    /* JADX INFO: renamed from: removeAll, reason: merged with bridge method [inline-methods] */
    public w mo3removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @CanIgnoreReturnValue
    @Deprecated
    public w replaceValues(Object obj, Iterable<Object> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.t0
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.d
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: valueIterator, reason: merged with bridge method [inline-methods] */
    public s1 m5valueIterator() {
        return new b();
    }

    @Override // com.google.common.collect.d
    public w values() {
        return (w) super.values();
    }

    public static <K, V> e0 copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return z.copyOf((Iterable) iterable);
    }

    public static <K, V> e0 of(K k6, V v5) {
        return z.of((Object) k6, (Object) v5);
    }

    @CanIgnoreReturnValue
    @Deprecated
    public boolean putAll(Object obj, Iterable<Object> iterable) {
        throw new UnsupportedOperationException();
    }

    @CanIgnoreReturnValue
    @Deprecated
    /* JADX INFO: renamed from: replaceValues, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Collection mo4replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    public static <K, V> e0 of(K k6, V v5, K k7, V v6) {
        return z.of((Object) k6, (Object) v5, (Object) k7, (Object) v6);
    }

    public static <K, V> e0 of(K k6, V v5, K k7, V v6, K k8, V v7) {
        return z.of((Object) k6, (Object) v5, (Object) k7, (Object) v6, (Object) k8, (Object) v7);
    }

    public static <K, V> e0 of(K k6, V v5, K k7, V v6, K k8, V v7, K k9, V v8) {
        return z.of((Object) k6, (Object) v5, (Object) k7, (Object) v6, (Object) k8, (Object) v7, (Object) k9, (Object) v8);
    }

    public static <K, V> e0 of(K k6, V v5, K k7, V v6, K k8, V v7, K k9, V v8, K k10, V v9) {
        return z.of((Object) k6, (Object) v5, (Object) k7, (Object) v6, (Object) k8, (Object) v7, (Object) k9, (Object) v8, (Object) k10, (Object) v9);
    }
}
