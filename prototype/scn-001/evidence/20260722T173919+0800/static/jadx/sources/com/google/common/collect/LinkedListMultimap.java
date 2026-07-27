package com.google.common.collect;

import com.google.common.collect.Multimaps;
import com.google.common.collect.Sets;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.cv1;
import defpackage.nz2;
import defpackage.xc2;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public class LinkedListMultimap<K, V> extends com.google.common.collect.c<K, V> implements cv1<K, V>, Serializable {
    private static final long serialVersionUID = 0;

    @CheckForNull
    private transient g<K, V> head;
    private transient Map<K, f<K, V>> keyToKeyList;
    private transient int modCount;
    private transient int size;

    @CheckForNull
    private transient g<K, V> tail;

    class a extends AbstractSequentialList<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f11246a;

        a(Object obj) {
            this.f11246a = obj;
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<V> listIterator(int i) {
            return new i(this.f11246a, i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            f fVar = (f) LinkedListMultimap.this.keyToKeyList.get(this.f11246a);
            if (fVar == null) {
                return 0;
            }
            return fVar.f11257c;
        }
    }

    class b extends AbstractSequentialList<Map.Entry<K, V>> {
        b() {
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<Map.Entry<K, V>> listIterator(int i) {
            return new h(i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return LinkedListMultimap.this.size;
        }
    }

    class c extends Sets.d<K> {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object obj) {
            return LinkedListMultimap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new e(LinkedListMultimap.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object obj) {
            return !LinkedListMultimap.this.removeAll(obj).isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedListMultimap.this.keyToKeyList.size();
        }
    }

    class d extends AbstractSequentialList<V> {

        class a extends r0<Map.Entry<K, V>, V> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f11251b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, ListIterator listIterator, h hVar) {
                super(listIterator);
                this.f11251b = hVar;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.q0
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public V a(Map.Entry<K, V> entry) {
                return entry.getValue();
            }

            @Override // com.google.common.collect.r0, java.util.ListIterator
            public void set(V v) {
                this.f11251b.g(v);
            }
        }

        d() {
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<V> listIterator(int i) {
            h hVar = new h(i);
            return new a(this, hVar, hVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return LinkedListMultimap.this.size;
        }
    }

    private static class f<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g<K, V> f11255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g<K, V> f11256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f11257c;

        f(g<K, V> gVar) {
            this.f11255a = gVar;
            this.f11256b = gVar;
            gVar.f = null;
            gVar.e = null;
            this.f11257c = 1;
        }
    }

    private static final class g<K, V> extends com.google.common.collect.b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f11258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        V f11259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @CheckForNull
        g<K, V> f11260c;

        @CheckForNull
        g<K, V> d;

        @CheckForNull
        g<K, V> e;

        @CheckForNull
        g<K, V> f;

        g(K k, V v) {
            this.f11258a = k;
            this.f11259b = v;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public K getKey() {
            return this.f11258a;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V getValue() {
            return this.f11259b;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.f11259b;
            this.f11259b = v;
            return v2;
        }
    }

    private class h implements ListIterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11261a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @CheckForNull
        g<K, V> f11262b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @CheckForNull
        g<K, V> f11263c;

        @CheckForNull
        g<K, V> d;
        int e;

        h(int i) {
            this.e = LinkedListMultimap.this.modCount;
            int size = LinkedListMultimap.this.size();
            nz2.s(i, size);
            if (i < size / 2) {
                this.f11262b = LinkedListMultimap.this.head;
                while (true) {
                    int i2 = i - 1;
                    if (i <= 0) {
                        break;
                    }
                    next();
                    i = i2;
                }
            } else {
                this.d = LinkedListMultimap.this.tail;
                this.f11261a = size;
                while (true) {
                    int i3 = i + 1;
                    if (i >= size) {
                        break;
                    }
                    previous();
                    i = i3;
                }
            }
            this.f11263c = null;
        }

        private void b() {
            if (LinkedListMultimap.this.modCount != this.e) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        @CanIgnoreReturnValue
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public g<K, V> next() {
            b();
            g<K, V> gVar = this.f11262b;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.f11263c = gVar;
            this.d = gVar;
            this.f11262b = gVar.f11260c;
            this.f11261a++;
            return gVar;
        }

        @Override // java.util.ListIterator
        @CanIgnoreReturnValue
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public g<K, V> previous() {
            b();
            g<K, V> gVar = this.d;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.f11263c = gVar;
            this.f11262b = gVar;
            this.d = gVar.d;
            this.f11261a--;
            return gVar;
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void set(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        void g(V v) {
            nz2.v(this.f11263c != null);
            this.f11263c.f11259b = v;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            b();
            return this.f11262b != null;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            b();
            return this.d != null;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f11261a;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f11261a - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            b();
            nz2.w(this.f11263c != null, "no calls to next() since the last call to remove()");
            g<K, V> gVar = this.f11263c;
            if (gVar != this.f11262b) {
                this.d = gVar.d;
                this.f11261a--;
            } else {
                this.f11262b = gVar.f11260c;
            }
            LinkedListMultimap.this.removeNode(gVar);
            this.f11263c = null;
            this.e = LinkedListMultimap.this.modCount;
        }
    }

    LinkedListMultimap() {
        this(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @CanIgnoreReturnValue
    public g<K, V> addNode(K k, V v, @CheckForNull g<K, V> gVar) {
        g<K, V> gVar2 = new g<>(k, v);
        if (this.head == null) {
            this.tail = gVar2;
            this.head = gVar2;
            this.keyToKeyList.put(k, new f<>(gVar2));
            this.modCount++;
        } else if (gVar == null) {
            g<K, V> gVar3 = this.tail;
            Objects.requireNonNull(gVar3);
            gVar3.f11260c = gVar2;
            gVar2.d = this.tail;
            this.tail = gVar2;
            f<K, V> fVar = this.keyToKeyList.get(k);
            if (fVar == null) {
                this.keyToKeyList.put(k, new f<>(gVar2));
                this.modCount++;
            } else {
                fVar.f11257c++;
                g<K, V> gVar4 = fVar.f11256b;
                gVar4.e = gVar2;
                gVar2.f = gVar4;
                fVar.f11256b = gVar2;
            }
        } else {
            f<K, V> fVar2 = this.keyToKeyList.get(k);
            Objects.requireNonNull(fVar2);
            fVar2.f11257c++;
            gVar2.d = gVar.d;
            gVar2.f = gVar.f;
            gVar2.f11260c = gVar;
            gVar2.e = gVar;
            g<K, V> gVar5 = gVar.f;
            if (gVar5 == null) {
                fVar2.f11255a = gVar2;
            } else {
                gVar5.e = gVar2;
            }
            g<K, V> gVar6 = gVar.d;
            if (gVar6 == null) {
                this.head = gVar2;
            } else {
                gVar6.f11260c = gVar2;
            }
            gVar.d = gVar2;
            gVar.f = gVar2;
        }
        this.size++;
        return gVar2;
    }

    public static <K, V> LinkedListMultimap<K, V> create() {
        return new LinkedListMultimap<>();
    }

    private List<V> getCopy(K k) {
        return Collections.unmodifiableList(Lists.l(new i(k)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.keyToKeyList = CompactLinkedHashMap.create();
        int i2 = objectInputStream.readInt();
        for (int i3 = 0; i3 < i2; i3++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAllNodes(K k) {
        Iterators.e(new i(k));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeNode(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.d;
        if (gVar2 != null) {
            gVar2.f11260c = gVar.f11260c;
        } else {
            this.head = gVar.f11260c;
        }
        g<K, V> gVar3 = gVar.f11260c;
        if (gVar3 != null) {
            gVar3.d = gVar2;
        } else {
            this.tail = gVar2;
        }
        if (gVar.f == null && gVar.e == null) {
            f<K, V> fVarRemove = this.keyToKeyList.remove(gVar.f11258a);
            Objects.requireNonNull(fVarRemove);
            fVarRemove.f11257c = 0;
            this.modCount++;
        } else {
            f<K, V> fVar = this.keyToKeyList.get(gVar.f11258a);
            Objects.requireNonNull(fVar);
            fVar.f11257c--;
            g<K, V> gVar4 = gVar.f;
            if (gVar4 == null) {
                g<K, V> gVar5 = gVar.e;
                Objects.requireNonNull(gVar5);
                fVar.f11255a = gVar5;
            } else {
                gVar4.e = gVar.e;
            }
            g<K, V> gVar6 = gVar.e;
            if (gVar6 == null) {
                g<K, V> gVar7 = gVar.f;
                Objects.requireNonNull(gVar7);
                fVar.f11256b = gVar7;
            } else {
                gVar6.f = gVar.f;
            }
        }
        this.size--;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        for (Map.Entry<K, V> entry : entries()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    @Override // com.google.common.collect.c, defpackage.xc2
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // defpackage.xc2
    public void clear() {
        this.head = null;
        this.tail = null;
        this.keyToKeyList.clear();
        this.size = 0;
        this.modCount++;
    }

    @Override // com.google.common.collect.c, defpackage.xc2
    public /* bridge */ /* synthetic */ boolean containsEntry(@CheckForNull Object obj, @CheckForNull Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    @Override // defpackage.xc2
    public boolean containsKey(@CheckForNull Object obj) {
        return this.keyToKeyList.containsKey(obj);
    }

    @Override // com.google.common.collect.c, defpackage.xc2
    public boolean containsValue(@CheckForNull Object obj) {
        return values().contains(obj);
    }

    @Override // com.google.common.collect.c
    Map<K, Collection<V>> createAsMap() {
        return new Multimaps.a(this);
    }

    @Override // com.google.common.collect.c
    Set<K> createKeySet() {
        return new c();
    }

    @Override // com.google.common.collect.c
    c0<K> createKeys() {
        return new Multimaps.c(this);
    }

    @Override // com.google.common.collect.c
    Iterator<Map.Entry<K, V>> entryIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.c, defpackage.xc2
    public /* bridge */ /* synthetic */ boolean equals(@CheckForNull Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.c, defpackage.xc2
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.c, defpackage.xc2
    public boolean isEmpty() {
        return this.head == null;
    }

    @Override // com.google.common.collect.c, defpackage.xc2
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.c, defpackage.xc2
    public /* bridge */ /* synthetic */ c0 keys() {
        return super.keys();
    }

    @Override // com.google.common.collect.c, defpackage.xc2
    @CanIgnoreReturnValue
    public boolean put(K k, V v) {
        addNode(k, v, null);
        return true;
    }

    @Override // com.google.common.collect.c, defpackage.xc2
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ boolean putAll(xc2 xc2Var) {
        return super.putAll(xc2Var);
    }

    @Override // com.google.common.collect.c, defpackage.xc2
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ boolean remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
        return super.remove(obj, obj2);
    }

    @Override // defpackage.xc2
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.c
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    private LinkedListMultimap(int i2) {
        this.keyToKeyList = h0.c(i2);
    }

    public static <K, V> LinkedListMultimap<K, V> create(int i2) {
        return new LinkedListMultimap<>(i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.c
    public List<Map.Entry<K, V>> createEntries() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.c
    public List<V> createValues() {
        return new d();
    }

    @Override // com.google.common.collect.c, defpackage.xc2
    public List<Map.Entry<K, V>> entries() {
        return (List) super.entries();
    }

    @Override // defpackage.xc2
    public List<V> get(K k) {
        return new a(k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.c, defpackage.xc2
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ boolean putAll(Object obj, Iterable iterable) {
        return super.putAll(obj, iterable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xc2
    @CanIgnoreReturnValue
    public List<V> removeAll(Object obj) {
        List<V> copy = getCopy(obj);
        removeAllNodes(obj);
        return copy;
    }

    @Override // com.google.common.collect.c, defpackage.xc2
    @CanIgnoreReturnValue
    public List<V> replaceValues(K k, Iterable<? extends V> iterable) {
        List<V> copy = getCopy(k);
        i iVar = new i(k);
        Iterator<? extends V> it = iterable.iterator();
        while (iVar.hasNext() && it.hasNext()) {
            iVar.next();
            iVar.set(it.next());
        }
        while (iVar.hasNext()) {
            iVar.next();
            iVar.remove();
        }
        while (it.hasNext()) {
            iVar.add(it.next());
        }
        return copy;
    }

    @Override // com.google.common.collect.c, defpackage.xc2
    public List<V> values() {
        return (List) super.values();
    }

    public static <K, V> LinkedListMultimap<K, V> create(xc2<? extends K, ? extends V> xc2Var) {
        return new LinkedListMultimap<>(xc2Var);
    }

    private class e implements Iterator<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set<K> f11252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @CheckForNull
        g<K, V> f11253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @CheckForNull
        g<K, V> f11254c;
        int d;

        private e() {
            this.f11252a = Sets.g(LinkedListMultimap.this.keySet().size());
            this.f11253b = LinkedListMultimap.this.head;
            this.d = LinkedListMultimap.this.modCount;
        }

        private void a() {
            if (LinkedListMultimap.this.modCount != this.d) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f11253b != null;
        }

        @Override // java.util.Iterator
        public K next() {
            g<K, V> gVar;
            a();
            g<K, V> gVar2 = this.f11253b;
            if (gVar2 == null) {
                throw new NoSuchElementException();
            }
            this.f11254c = gVar2;
            this.f11252a.add(gVar2.f11258a);
            do {
                gVar = this.f11253b.f11260c;
                this.f11253b = gVar;
                if (gVar == null) {
                    break;
                }
            } while (!this.f11252a.add(gVar.f11258a));
            return this.f11254c.f11258a;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            nz2.w(this.f11254c != null, "no calls to next() since the last call to remove()");
            LinkedListMultimap.this.removeAllNodes(this.f11254c.f11258a);
            this.f11254c = null;
            this.d = LinkedListMultimap.this.modCount;
        }

        /* synthetic */ e(LinkedListMultimap linkedListMultimap, a aVar) {
            this();
        }
    }

    private class i implements ListIterator<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f11264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f11265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @CheckForNull
        g<K, V> f11266c;

        @CheckForNull
        g<K, V> d;

        @CheckForNull
        g<K, V> e;

        i(K k) {
            this.f11264a = k;
            f fVar = (f) LinkedListMultimap.this.keyToKeyList.get(k);
            this.f11266c = fVar == null ? null : fVar.f11255a;
        }

        @Override // java.util.ListIterator
        public void add(V v) {
            this.e = LinkedListMultimap.this.addNode(this.f11264a, v, this.f11266c);
            this.f11265b++;
            this.d = null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f11266c != null;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.e != null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        @CanIgnoreReturnValue
        public V next() {
            g<K, V> gVar = this.f11266c;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.d = gVar;
            this.e = gVar;
            this.f11266c = gVar.e;
            this.f11265b++;
            return gVar.f11259b;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f11265b;
        }

        @Override // java.util.ListIterator
        @CanIgnoreReturnValue
        public V previous() {
            g<K, V> gVar = this.e;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.d = gVar;
            this.f11266c = gVar;
            this.e = gVar.f;
            this.f11265b--;
            return gVar.f11259b;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f11265b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            nz2.w(this.d != null, "no calls to next() since the last call to remove()");
            g<K, V> gVar = this.d;
            if (gVar != this.f11266c) {
                this.e = gVar.f;
                this.f11265b--;
            } else {
                this.f11266c = gVar.e;
            }
            LinkedListMultimap.this.removeNode(gVar);
            this.d = null;
        }

        @Override // java.util.ListIterator
        public void set(V v) {
            nz2.v(this.d != null);
            this.d.f11259b = v;
        }

        public i(K k, int i) {
            f fVar = (f) LinkedListMultimap.this.keyToKeyList.get(k);
            int i2 = fVar == null ? 0 : fVar.f11257c;
            nz2.s(i, i2);
            if (i >= i2 / 2) {
                this.e = fVar == null ? null : fVar.f11256b;
                this.f11265b = i2;
                while (true) {
                    int i3 = i + 1;
                    if (i >= i2) {
                        break;
                    }
                    previous();
                    i = i3;
                }
            } else {
                this.f11266c = fVar == null ? null : fVar.f11255a;
                while (true) {
                    int i4 = i - 1;
                    if (i <= 0) {
                        break;
                    }
                    next();
                    i = i4;
                }
            }
            this.f11264a = k;
            this.d = null;
        }
    }

    private LinkedListMultimap(xc2<? extends K, ? extends V> xc2Var) {
        this(xc2Var.keySet().size());
        putAll(xc2Var);
    }
}
