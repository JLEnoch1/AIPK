package kotlinx.coroutines.debug.internal;

import defpackage.a0;
import defpackage.c20;
import defpackage.ce0;
import defpackage.k34;
import defpackage.os1;
import defpackage.pn1;
import defpackage.s31;
import defpackage.yc1;
import defpackage.z33;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.KotlinNothingValueException;
import kotlinx.coroutines.debug.internal.ConcurrentWeakMap;

/* JADX INFO: loaded from: classes5.dex */
public final class ConcurrentWeakMap<K, V> extends a0<K, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f23530b = AtomicIntegerFieldUpdater.newUpdater(ConcurrentWeakMap.class, "_size");
    private volatile /* synthetic */ int _size;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReferenceQueue<K> f23531a;
    volatile /* synthetic */ Object core;

    private final class a {
        private static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(a.class, "load");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f23532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f23533b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f23534c;
        /* synthetic */ AtomicReferenceArray d;
        /* synthetic */ AtomicReferenceArray e;
        private volatile /* synthetic */ int load = 0;

        /* JADX INFO: renamed from: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$a$a, reason: collision with other inner class name */
        private final class C0702a<E> implements Iterator<E>, os1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final s31<K, V, E> f23535a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f23536b = -1;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private K f23537c;
            private V d;

            /* JADX WARN: Multi-variable type inference failed */
            public C0702a(s31<? super K, ? super V, ? extends E> s31Var) {
                this.f23535a = s31Var;
                a();
            }

            private final void a() {
                K k;
                while (true) {
                    int i = this.f23536b + 1;
                    this.f23536b = i;
                    if (i >= ((a) a.this).f23532a) {
                        return;
                    }
                    yc1 yc1Var = (yc1) a.this.d.get(this.f23536b);
                    if (yc1Var != null && (k = (K) yc1Var.get()) != null) {
                        this.f23537c = k;
                        Object obj = (V) a.this.e.get(this.f23536b);
                        if (obj instanceof d) {
                            obj = (V) ((d) obj).f23554a;
                        }
                        if (obj != null) {
                            this.d = (V) obj;
                            return;
                        }
                    }
                }
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void remove() {
                kotlinx.coroutines.debug.internal.a.e();
                throw new KotlinNothingValueException();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f23536b < ((a) a.this).f23532a;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.util.Iterator
            public E next() {
                if (this.f23536b >= ((a) a.this).f23532a) {
                    throw new NoSuchElementException();
                }
                s31<K, V, E> s31Var = this.f23535a;
                K k = this.f23537c;
                if (k == false) {
                    pn1.x("key");
                    k = (K) k34.f23233a;
                }
                V v = this.d;
                if (v == false) {
                    pn1.x("value");
                    v = (V) k34.f23233a;
                }
                E e = (E) s31Var.invoke(k, v);
                a();
                return e;
            }
        }

        public a(int i) {
            this.f23532a = i;
            this.f23533b = Integer.numberOfLeadingZeros(i) + 1;
            this.f23534c = (i * 2) / 3;
            this.d = new AtomicReferenceArray(i);
            this.e = new AtomicReferenceArray(i);
        }

        private final int d(int i) {
            return (i * (-1640531527)) >>> this.f23533b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object g(a aVar, Object obj, Object obj2, yc1 yc1Var, int i, Object obj3) {
            if ((i & 4) != 0) {
                yc1Var = null;
            }
            return aVar.f(obj, obj2, yc1Var);
        }

        private final void i(int i) {
            Object obj;
            do {
                obj = this.e.get(i);
                if (obj == null || (obj instanceof d)) {
                    return;
                }
            } while (!c20.a(this.e, i, obj, null));
            ConcurrentWeakMap.this.h();
        }

        public final void b(yc1<?> yc1Var) {
            int iD = d(yc1Var.f28375a);
            while (true) {
                yc1<?> yc1Var2 = (yc1) this.d.get(iD);
                if (yc1Var2 == null) {
                    return;
                }
                if (yc1Var2 == yc1Var) {
                    i(iD);
                    return;
                } else {
                    if (iD == 0) {
                        iD = this.f23532a;
                    }
                    iD--;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final V c(K k) {
            int iD = d(k.hashCode());
            while (true) {
                yc1 yc1Var = (yc1) this.d.get(iD);
                if (yc1Var == null) {
                    return null;
                }
                T t = yc1Var.get();
                if (pn1.a(k, t)) {
                    V v = (V) this.e.get(iD);
                    return v instanceof d ? (V) ((d) v).f23554a : v;
                }
                if (t == 0) {
                    i(iD);
                }
                if (iD == 0) {
                    iD = this.f23532a;
                }
                iD--;
            }
        }

        public final <E> Iterator<E> e(s31<? super K, ? super V, ? extends E> s31Var) {
            return new C0702a(s31Var);
        }

        public final Object f(K k, V v, yc1<K> yc1Var) {
            int i;
            Object obj;
            int iD = d(k.hashCode());
            boolean z = false;
            while (true) {
                yc1 yc1Var2 = (yc1) this.d.get(iD);
                if (yc1Var2 != null) {
                    T t = yc1Var2.get();
                    if (!pn1.a(k, t)) {
                        if (t == 0) {
                            i(iD);
                        }
                        if (iD == 0) {
                            iD = this.f23532a;
                        }
                        iD--;
                    } else if (z) {
                        g.decrementAndGet(this);
                    }
                } else if (v != null) {
                    if (!z) {
                        do {
                            i = this.load;
                            if (i >= this.f23534c) {
                                return kotlinx.coroutines.debug.internal.a.f23545a;
                            }
                        } while (!g.compareAndSet(this, i, i + 1));
                        z = true;
                    }
                    if (yc1Var == null) {
                        yc1Var = new yc1<>(k, ((ConcurrentWeakMap) ConcurrentWeakMap.this).f23531a);
                    }
                    if (c20.a(this.d, iD, null, yc1Var)) {
                        break;
                    }
                } else {
                    return null;
                }
            }
            do {
                obj = this.e.get(iD);
                if (obj instanceof d) {
                    return kotlinx.coroutines.debug.internal.a.f23545a;
                }
            } while (!c20.a(this.e, iD, obj, v));
            return obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final ConcurrentWeakMap<K, V>.a h() {
            int i;
            Object obj;
            while (true) {
                ConcurrentWeakMap<K, V>.a aVar = (ConcurrentWeakMap<K, V>.a) ConcurrentWeakMap.this.new a(Integer.highestOneBit(z33.b(ConcurrentWeakMap.this.size(), 4)) * 4);
                int i2 = this.f23532a;
                while (i < i2) {
                    yc1 yc1Var = (yc1) this.d.get(i);
                    Object obj2 = yc1Var != null ? yc1Var.get() : null;
                    if (yc1Var != null && obj2 == null) {
                        i(i);
                    }
                    while (true) {
                        obj = this.e.get(i);
                        if (obj instanceof d) {
                            obj = ((d) obj).f23554a;
                            break;
                        }
                        if (c20.a(this.e, i, obj, kotlinx.coroutines.debug.internal.a.d(obj))) {
                            break;
                        }
                    }
                    i = (obj2 == null || obj == null || aVar.f(obj2, obj, yc1Var) != kotlinx.coroutines.debug.internal.a.f23545a) ? i + 1 : 0;
                }
                return aVar;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b<K, V> implements Map.Entry<K, V>, os1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f23538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final V f23539b;

        public b(K k, V v) {
            this.f23538a = k;
            this.f23539b = v;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f23538a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f23539b;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            kotlinx.coroutines.debug.internal.a.e();
            throw new KotlinNothingValueException();
        }
    }

    private final class c<E> extends kotlin.collections.d<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s31<K, V, E> f23540a;

        /* JADX WARN: Multi-variable type inference failed */
        public c(s31<? super K, ? super V, ? extends E> s31Var) {
            this.f23540a = s31Var;
        }

        @Override // kotlin.collections.d, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(E e) {
            kotlinx.coroutines.debug.internal.a.e();
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.collections.d
        public int getSize() {
            return ConcurrentWeakMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return ((a) ConcurrentWeakMap.this.core).e(this.f23540a);
        }
    }

    public ConcurrentWeakMap() {
        this(false, 1, null);
    }

    public /* synthetic */ ConcurrentWeakMap(boolean z, int i, ce0 ce0Var) {
        this((i & 1) != 0 ? false : z);
    }

    private final void g(yc1<?> yc1Var) {
        ((a) this.core).b(yc1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        f23530b.decrementAndGet(this);
    }

    private final synchronized V i(K k, V v) {
        V v2;
        a aVarH = (a) this.core;
        while (true) {
            v2 = (V) a.g(aVarH, k, v, null, 4, null);
            if (v2 == kotlinx.coroutines.debug.internal.a.f23545a) {
                aVarH = aVarH.h();
                this.core = aVarH;
            }
        }
        return v2;
    }

    @Override // defpackage.a0
    public Set<Map.Entry<K, V>> a() {
        return new c(new s31<K, V, Map.Entry<K, V>>() { // from class: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$entries$1
            @Override // defpackage.s31
            public final Map.Entry<K, V> invoke(K k, V v) {
                return new ConcurrentWeakMap.b(k, v);
            }
        });
    }

    @Override // defpackage.a0
    public Set<K> b() {
        return new c(new s31<K, V, K>() { // from class: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$keys$1
            @Override // defpackage.s31
            public final K invoke(K k, V v) {
                return k;
            }
        });
    }

    @Override // defpackage.a0
    public int c() {
        return this._size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Iterator<K> it = keySet().iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        return (V) ((a) this.core).c(obj);
    }

    public final void j() {
        if (!(this.f23531a != null)) {
            throw new IllegalStateException("Must be created with weakRefQueue = true".toString());
        }
        while (true) {
            try {
                Reference<? extends K> referenceRemove = this.f23531a.remove();
                if (referenceRemove == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.debug.internal.HashedWeakRef<*>");
                }
                g((yc1) referenceRemove);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        V vI = (V) a.g((a) this.core, k, v, null, 4, null);
        if (vI == kotlinx.coroutines.debug.internal.a.f23545a) {
            vI = i(k, v);
        }
        if (vI == null) {
            f23530b.incrementAndGet(this);
        }
        return vI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == 0) {
            return null;
        }
        V vI = (V) a.g((a) this.core, obj, null, null, 4, null);
        if (vI == kotlinx.coroutines.debug.internal.a.f23545a) {
            vI = i(obj, null);
        }
        if (vI != null) {
            f23530b.decrementAndGet(this);
        }
        return vI;
    }

    public ConcurrentWeakMap(boolean z) {
        this._size = 0;
        this.core = new a(16);
        this.f23531a = z ? new ReferenceQueue<>() : null;
    }
}
