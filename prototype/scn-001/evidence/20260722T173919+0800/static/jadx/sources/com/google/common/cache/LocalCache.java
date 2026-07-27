package com.google.common.cache;

import androidx.core.location.LocationRequestCompat;
import com.google.common.base.Equivalence;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.primitives.Ints;
import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.google.j2objc.annotations.RetainedWith;
import com.google.j2objc.annotations.Weak;
import com.huawei.hms.framework.common.ContainerUtils;
import defpackage.es;
import defpackage.gv1;
import defpackage.j0;
import defpackage.j34;
import defpackage.nz2;
import defpackage.o31;
import defpackage.pd4;
import defpackage.s53;
import defpackage.vr;
import defpackage.vv1;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes2.dex */
class LocalCache<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V> {
    static final Logger w = Logger.getLogger(LocalCache.class.getName());
    static final s<Object, Object> x = new a();
    static final Queue<?> y = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f11048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f11049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Segment<K, V>[] f11050c;
    final int d;
    final Equivalence<Object> e;
    final Equivalence<Object> f;
    final Strength g;
    final Strength h;
    final long i;
    final pd4<K, V> j;
    final long k;
    final long l;
    final long m;
    final Queue<RemovalNotification<K, V>> n;
    final s53<K, V> o;
    final com.google.common.base.k p;
    final EntryFactory q;
    final defpackage.p r;

    @NullableDecl
    final CacheLoader<? super K, V> s;

    @RetainedWith
    @NullableDecl
    Set<K> t;

    @RetainedWith
    @NullableDecl
    Collection<V> u;

    @RetainedWith
    @NullableDecl
    Set<Map.Entry<K, V>> v;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.common.cache.LocalCache$EntryFactory, still in use, count: 1, list:
      (r0v0 com.google.common.cache.LocalCache$EntryFactory) from 0x0058: FILLED_NEW_ARRAY 
      (r0v0 com.google.common.cache.LocalCache$EntryFactory)
      (r1v1 com.google.common.cache.LocalCache$EntryFactory)
      (r3v1 com.google.common.cache.LocalCache$EntryFactory)
      (r5v1 com.google.common.cache.LocalCache$EntryFactory)
      (r7v1 com.google.common.cache.LocalCache$EntryFactory)
      (r9v1 com.google.common.cache.LocalCache$EntryFactory)
      (r11v1 com.google.common.cache.LocalCache$EntryFactory)
      (r13v1 com.google.common.cache.LocalCache$EntryFactory)
     A[WRAPPED] (LINE:89) elemType: com.google.common.cache.LocalCache$EntryFactory
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static abstract class EntryFactory {
        STRONG { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> newEntry(Segment<K, V> segment, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
                return new o(k, i, dVar);
            }
        },
        STRONG_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2) {
                com.google.common.cache.d<K, V> dVarCopyEntry = super.copyEntry(segment, dVar, dVar2);
                copyAccessEntry(dVar, dVarCopyEntry);
                return dVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> newEntry(Segment<K, V> segment, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
                return new m(k, i, dVar);
            }
        },
        STRONG_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2) {
                com.google.common.cache.d<K, V> dVarCopyEntry = super.copyEntry(segment, dVar, dVar2);
                copyWriteEntry(dVar, dVarCopyEntry);
                return dVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> newEntry(Segment<K, V> segment, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
                return new q(k, i, dVar);
            }
        },
        STRONG_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2) {
                com.google.common.cache.d<K, V> dVarCopyEntry = super.copyEntry(segment, dVar, dVar2);
                copyAccessEntry(dVar, dVarCopyEntry);
                copyWriteEntry(dVar, dVarCopyEntry);
                return dVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> newEntry(Segment<K, V> segment, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
                return new n(k, i, dVar);
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> newEntry(Segment<K, V> segment, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
                return new w(segment.keyReferenceQueue, k, i, dVar);
            }
        },
        WEAK_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2) {
                com.google.common.cache.d<K, V> dVarCopyEntry = super.copyEntry(segment, dVar, dVar2);
                copyAccessEntry(dVar, dVarCopyEntry);
                return dVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> newEntry(Segment<K, V> segment, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
                return new u(segment.keyReferenceQueue, k, i, dVar);
            }
        },
        WEAK_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2) {
                com.google.common.cache.d<K, V> dVarCopyEntry = super.copyEntry(segment, dVar, dVar2);
                copyWriteEntry(dVar, dVarCopyEntry);
                return dVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> newEntry(Segment<K, V> segment, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
                return new y(segment.keyReferenceQueue, k, i, dVar);
            }
        },
        WEAK_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2) {
                com.google.common.cache.d<K, V> dVarCopyEntry = super.copyEntry(segment, dVar, dVar2);
                copyAccessEntry(dVar, dVarCopyEntry);
                copyWriteEntry(dVar, dVarCopyEntry);
                return dVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> newEntry(Segment<K, V> segment, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
                return new v(segment.keyReferenceQueue, k, i, dVar);
            }
        };

        static final int ACCESS_MASK = 1;
        static final int WEAK_MASK = 4;
        static final int WRITE_MASK = 2;
        static final EntryFactory[] factories = {new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> newEntry(Segment<K, V> segment, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
                return new o(k, i, dVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2) {
                com.google.common.cache.d<K, V> dVarCopyEntry = super.copyEntry(segment, dVar, dVar2);
                copyAccessEntry(dVar, dVarCopyEntry);
                return dVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> newEntry(Segment<K, V> segment, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
                return new m(k, i, dVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2) {
                com.google.common.cache.d<K, V> dVarCopyEntry = super.copyEntry(segment, dVar, dVar2);
                copyWriteEntry(dVar, dVarCopyEntry);
                return dVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> newEntry(Segment<K, V> segment, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
                return new q(k, i, dVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2) {
                com.google.common.cache.d<K, V> dVarCopyEntry = super.copyEntry(segment, dVar, dVar2);
                copyAccessEntry(dVar, dVarCopyEntry);
                copyWriteEntry(dVar, dVarCopyEntry);
                return dVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> newEntry(Segment<K, V> segment, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
                return new n(k, i, dVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> newEntry(Segment<K, V> segment, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
                return new w(segment.keyReferenceQueue, k, i, dVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2) {
                com.google.common.cache.d<K, V> dVarCopyEntry = super.copyEntry(segment, dVar, dVar2);
                copyAccessEntry(dVar, dVarCopyEntry);
                return dVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> newEntry(Segment<K, V> segment, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
                return new u(segment.keyReferenceQueue, k, i, dVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2) {
                com.google.common.cache.d<K, V> dVarCopyEntry = super.copyEntry(segment, dVar, dVar2);
                copyWriteEntry(dVar, dVarCopyEntry);
                return dVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> newEntry(Segment<K, V> segment, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
                return new y(segment.keyReferenceQueue, k, i, dVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2) {
                com.google.common.cache.d<K, V> dVarCopyEntry = super.copyEntry(segment, dVar, dVar2);
                copyAccessEntry(dVar, dVarCopyEntry);
                copyWriteEntry(dVar, dVarCopyEntry);
                return dVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.d<K, V> newEntry(Segment<K, V> segment, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
                return new v(segment.keyReferenceQueue, k, i, dVar);
            }
        }};

        static {
        }

        private EntryFactory() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        static EntryFactory getFactory(Strength strength, boolean z, boolean z2) {
            return factories[(strength == Strength.WEAK ? (char) 4 : (char) 0) | (z ? 1 : 0) | (z2 ? 2 : 0)];
        }

        public static EntryFactory valueOf(String str) {
            return (EntryFactory) Enum.valueOf(EntryFactory.class, str);
        }

        public static EntryFactory[] values() {
            return (EntryFactory[]) $VALUES.clone();
        }

        <K, V> void copyAccessEntry(com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2) {
            dVar2.setAccessTime(dVar.getAccessTime());
            LocalCache.c(dVar.getPreviousInAccessQueue(), dVar2);
            LocalCache.c(dVar2, dVar.getNextInAccessQueue());
            LocalCache.x(dVar);
        }

        <K, V> com.google.common.cache.d<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2) {
            return newEntry(segment, dVar.getKey(), dVar.getHash(), dVar2);
        }

        <K, V> void copyWriteEntry(com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2) {
            dVar2.setWriteTime(dVar.getWriteTime());
            LocalCache.d(dVar.getPreviousInWriteQueue(), dVar2);
            LocalCache.d(dVar2, dVar.getNextInWriteQueue());
            LocalCache.y(dVar);
        }

        abstract <K, V> com.google.common.cache.d<K, V> newEntry(Segment<K, V> segment, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar);

        /* synthetic */ EntryFactory(a aVar) {
            this(str, i);
        }
    }

    static final class LoadingSerializationProxy<K, V> extends ManualSerializationProxy<K, V> implements vv1<K, V> {
        private static final long serialVersionUID = 1;

        @NullableDecl
        transient vv1<K, V> autoDelegate;

        LoadingSerializationProxy(LocalCache<K, V> localCache) {
            super(localCache);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.autoDelegate = (vv1<K, V>) recreateCacheBuilder().b(this.loader);
        }

        private Object readResolve() {
            return this.autoDelegate;
        }

        @Override // defpackage.vv1, defpackage.o31
        public final V apply(K k) {
            return this.autoDelegate.apply(k);
        }

        @Override // defpackage.vv1
        public V get(K k) throws ExecutionException {
            return this.autoDelegate.get(k);
        }

        @Override // defpackage.vv1
        public ImmutableMap<K, V> getAll(Iterable<? extends K> iterable) throws ExecutionException {
            return this.autoDelegate.getAll(iterable);
        }

        @Override // defpackage.vv1
        public V getUnchecked(K k) {
            return this.autoDelegate.getUnchecked(k);
        }

        @Override // defpackage.vv1
        public void refresh(K k) {
            this.autoDelegate.refresh(k);
        }
    }

    static class LocalLoadingCache<K, V> extends LocalManualCache<K, V> implements vv1<K, V> {
        private static final long serialVersionUID = 1;

        LocalLoadingCache(CacheBuilder<? super K, ? super V> cacheBuilder, CacheLoader<? super K, V> cacheLoader) {
            super(new LocalCache(cacheBuilder, (CacheLoader) nz2.p(cacheLoader)), null);
        }

        @Override // defpackage.vv1, defpackage.o31
        public final V apply(K k) {
            return getUnchecked(k);
        }

        @Override // defpackage.vv1
        public V get(K k) throws ExecutionException {
            return this.localCache.p(k);
        }

        @Override // defpackage.vv1
        public ImmutableMap<K, V> getAll(Iterable<? extends K> iterable) throws ExecutionException {
            return this.localCache.l(iterable);
        }

        @Override // defpackage.vv1
        public V getUnchecked(K k) {
            try {
                return get(k);
            } catch (ExecutionException e) {
                throw new UncheckedExecutionException(e.getCause());
            }
        }

        @Override // defpackage.vv1
        public void refresh(K k) {
            this.localCache.G(k);
        }

        @Override // com.google.common.cache.LocalCache.LocalManualCache
        Object writeReplace() {
            return new LoadingSerializationProxy(this.localCache);
        }
    }

    static class LocalManualCache<K, V> implements vr<K, V>, Serializable {
        private static final long serialVersionUID = 1;
        final LocalCache<K, V> localCache;

        class a extends CacheLoader<Object, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Callable f11051a;

            a(LocalManualCache localManualCache, Callable callable) {
                this.f11051a = callable;
            }

            @Override // com.google.common.cache.CacheLoader
            public V load(Object obj) throws Exception {
                return (V) this.f11051a.call();
            }
        }

        /* synthetic */ LocalManualCache(LocalCache localCache, a aVar) {
            this(localCache);
        }

        @Override // defpackage.vr
        public ConcurrentMap<K, V> asMap() {
            return this.localCache;
        }

        @Override // defpackage.vr
        public void cleanUp() {
            this.localCache.b();
        }

        @Override // defpackage.vr
        public V get(K k, Callable<? extends V> callable) throws ExecutionException {
            nz2.p(callable);
            return this.localCache.k(k, new a(this, callable));
        }

        @Override // defpackage.vr
        public ImmutableMap<K, V> getAllPresent(Iterable<?> iterable) {
            return this.localCache.m(iterable);
        }

        @Override // defpackage.vr
        @NullableDecl
        public V getIfPresent(Object obj) {
            return this.localCache.n(obj);
        }

        @Override // defpackage.vr
        public void invalidate(Object obj) {
            nz2.p(obj);
            this.localCache.remove(obj);
        }

        @Override // defpackage.vr
        public void invalidateAll(Iterable<?> iterable) {
            this.localCache.r(iterable);
        }

        @Override // defpackage.vr
        public void put(K k, V v) {
            this.localCache.put(k, v);
        }

        @Override // defpackage.vr
        public void putAll(Map<? extends K, ? extends V> map) {
            this.localCache.putAll(map);
        }

        @Override // defpackage.vr
        public long size() {
            return this.localCache.u();
        }

        @Override // defpackage.vr
        public es stats() {
            com.google.common.cache.a aVar = new com.google.common.cache.a();
            aVar.g(this.localCache.r);
            for (Segment<K, V> segment : this.localCache.f11050c) {
                aVar.g(segment.statsCounter);
            }
            return aVar.f();
        }

        Object writeReplace() {
            return new ManualSerializationProxy(this.localCache);
        }

        LocalManualCache(CacheBuilder<? super K, ? super V> cacheBuilder) {
            this(new LocalCache(cacheBuilder, null));
        }

        @Override // defpackage.vr
        public void invalidateAll() {
            this.localCache.clear();
        }

        private LocalManualCache(LocalCache<K, V> localCache) {
            this.localCache = localCache;
        }
    }

    static class ManualSerializationProxy<K, V> extends com.google.common.cache.b<K, V> implements Serializable {
        private static final long serialVersionUID = 1;
        final int concurrencyLevel;

        @NullableDecl
        transient vr<K, V> delegate;
        final long expireAfterAccessNanos;
        final long expireAfterWriteNanos;
        final Equivalence<Object> keyEquivalence;
        final Strength keyStrength;
        final CacheLoader<? super K, V> loader;
        final long maxWeight;
        final s53<? super K, ? super V> removalListener;

        @NullableDecl
        final com.google.common.base.k ticker;
        final Equivalence<Object> valueEquivalence;
        final Strength valueStrength;
        final pd4<K, V> weigher;

        ManualSerializationProxy(LocalCache<K, V> localCache) {
            this(localCache.g, localCache.h, localCache.e, localCache.f, localCache.l, localCache.k, localCache.i, localCache.j, localCache.d, localCache.o, localCache.p, localCache.s);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.delegate = (vr<K, V>) recreateCacheBuilder().a();
        }

        private Object readResolve() {
            return this.delegate;
        }

        CacheBuilder<K, V> recreateCacheBuilder() {
            CacheBuilder<K, V> cacheBuilder = (CacheBuilder<K, V>) CacheBuilder.y().A(this.keyStrength).B(this.valueStrength).v(this.keyEquivalence).D(this.valueEquivalence).e(this.concurrencyLevel).z(this.removalListener);
            cacheBuilder.f11040a = false;
            long j = this.expireAfterWriteNanos;
            if (j > 0) {
                cacheBuilder.g(j, TimeUnit.NANOSECONDS);
            }
            long j2 = this.expireAfterAccessNanos;
            if (j2 > 0) {
                cacheBuilder.f(j2, TimeUnit.NANOSECONDS);
            }
            pd4 pd4Var = this.weigher;
            if (pd4Var != CacheBuilder.OneWeigher.INSTANCE) {
                cacheBuilder.E(pd4Var);
                long j3 = this.maxWeight;
                if (j3 != -1) {
                    cacheBuilder.x(j3);
                }
            } else {
                long j4 = this.maxWeight;
                if (j4 != -1) {
                    cacheBuilder.w(j4);
                }
            }
            com.google.common.base.k kVar = this.ticker;
            if (kVar != null) {
                cacheBuilder.C(kVar);
            }
            return cacheBuilder;
        }

        private ManualSerializationProxy(Strength strength, Strength strength2, Equivalence<Object> equivalence, Equivalence<Object> equivalence2, long j, long j2, long j3, pd4<K, V> pd4Var, int i, s53<? super K, ? super V> s53Var, com.google.common.base.k kVar, CacheLoader<? super K, V> cacheLoader) {
            this.keyStrength = strength;
            this.valueStrength = strength2;
            this.keyEquivalence = equivalence;
            this.valueEquivalence = equivalence2;
            this.expireAfterWriteNanos = j;
            this.expireAfterAccessNanos = j2;
            this.maxWeight = j3;
            this.weigher = pd4Var;
            this.concurrencyLevel = i;
            this.removalListener = s53Var;
            this.ticker = (kVar == com.google.common.base.k.b() || kVar == CacheBuilder.t) ? null : kVar;
            this.loader = cacheLoader;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.cache.b, com.google.common.collect.u
        public vr<K, V> delegate() {
            return this.delegate;
        }
    }

    private enum NullEntry implements com.google.common.cache.d<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.d
        public long getAccessTime() {
            return 0L;
        }

        @Override // com.google.common.cache.d
        public int getHash() {
            return 0;
        }

        @Override // com.google.common.cache.d
        public Object getKey() {
            return null;
        }

        @Override // com.google.common.cache.d
        public com.google.common.cache.d<Object, Object> getNext() {
            return null;
        }

        @Override // com.google.common.cache.d
        public com.google.common.cache.d<Object, Object> getNextInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.d
        public com.google.common.cache.d<Object, Object> getNextInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.d
        public com.google.common.cache.d<Object, Object> getPreviousInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.d
        public com.google.common.cache.d<Object, Object> getPreviousInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.d
        public s<Object, Object> getValueReference() {
            return null;
        }

        @Override // com.google.common.cache.d
        public long getWriteTime() {
            return 0L;
        }

        @Override // com.google.common.cache.d
        public void setAccessTime(long j) {
        }

        @Override // com.google.common.cache.d
        public void setNextInAccessQueue(com.google.common.cache.d<Object, Object> dVar) {
        }

        @Override // com.google.common.cache.d
        public void setNextInWriteQueue(com.google.common.cache.d<Object, Object> dVar) {
        }

        @Override // com.google.common.cache.d
        public void setPreviousInAccessQueue(com.google.common.cache.d<Object, Object> dVar) {
        }

        @Override // com.google.common.cache.d
        public void setPreviousInWriteQueue(com.google.common.cache.d<Object, Object> dVar) {
        }

        @Override // com.google.common.cache.d
        public void setValueReference(s<Object, Object> sVar) {
        }

        @Override // com.google.common.cache.d
        public void setWriteTime(long j) {
        }
    }

    enum Strength {
        STRONG { // from class: com.google.common.cache.LocalCache.Strength.1
            @Override // com.google.common.cache.LocalCache.Strength
            Equivalence<Object> defaultEquivalence() {
                return Equivalence.equals();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            <K, V> s<K, V> referenceValue(Segment<K, V> segment, com.google.common.cache.d<K, V> dVar, V v, int i) {
                return i == 1 ? new p(v) : new a0(v, i);
            }
        },
        SOFT { // from class: com.google.common.cache.LocalCache.Strength.2
            @Override // com.google.common.cache.LocalCache.Strength
            Equivalence<Object> defaultEquivalence() {
                return Equivalence.identity();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            <K, V> s<K, V> referenceValue(Segment<K, V> segment, com.google.common.cache.d<K, V> dVar, V v, int i) {
                return i == 1 ? new l(segment.valueReferenceQueue, v, dVar) : new z(segment.valueReferenceQueue, v, dVar, i);
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.Strength.3
            @Override // com.google.common.cache.LocalCache.Strength
            Equivalence<Object> defaultEquivalence() {
                return Equivalence.identity();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            <K, V> s<K, V> referenceValue(Segment<K, V> segment, com.google.common.cache.d<K, V> dVar, V v, int i) {
                return i == 1 ? new x(segment.valueReferenceQueue, v, dVar) : new b0(segment.valueReferenceQueue, v, dVar, i);
            }
        };

        abstract Equivalence<Object> defaultEquivalence();

        abstract <K, V> s<K, V> referenceValue(Segment<K, V> segment, com.google.common.cache.d<K, V> dVar, V v, int i);

        /* synthetic */ Strength(a aVar) {
            this();
        }
    }

    class a implements s<Object, Object> {
        a() {
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.d<Object, Object> a() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean b() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void c(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.s
        public int d() {
            return 0;
        }

        @Override // com.google.common.cache.LocalCache.s
        public s<Object, Object> e(ReferenceQueue<Object> referenceQueue, @NullableDecl Object obj, com.google.common.cache.d<Object, Object> dVar) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.s
        public Object f() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public Object get() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return false;
        }
    }

    static final class a0<K, V> extends p<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f11055b;

        a0(V v, int i) {
            super(v);
            this.f11055b = i;
        }

        @Override // com.google.common.cache.LocalCache.p, com.google.common.cache.LocalCache.s
        public int d() {
            return this.f11055b;
        }
    }

    class b extends AbstractQueue<Object> {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return ImmutableSet.of().iterator();
        }

        @Override // java.util.Queue
        public boolean offer(Object obj) {
            return true;
        }

        @Override // java.util.Queue
        public Object peek() {
            return null;
        }

        @Override // java.util.Queue
        public Object poll() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return 0;
        }
    }

    static final class b0<K, V> extends x<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f11056b;

        b0(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.d<K, V> dVar, int i) {
            super(referenceQueue, v, dVar);
            this.f11056b = i;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.LocalCache.s
        public int d() {
            return this.f11056b;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.LocalCache.s
        public s<K, V> e(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.d<K, V> dVar) {
            return new b0(referenceQueue, v, dVar, this.f11056b);
        }
    }

    abstract class c<T> extends AbstractSet<T> {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LocalCache.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return LocalCache.L(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <E> E[] toArray(E[] eArr) {
            return (E[]) LocalCache.L(this).toArray(eArr);
        }
    }

    static final class c0<K, V> extends AbstractQueue<com.google.common.cache.d<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.common.cache.d<K, V> f11058a = new a(this);

        class a extends d<K, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @Weak
            com.google.common.cache.d<K, V> f11059a = this;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @Weak
            com.google.common.cache.d<K, V> f11060b = this;

            a(c0 c0Var) {
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
            public com.google.common.cache.d<K, V> getNextInWriteQueue() {
                return this.f11059a;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
            public com.google.common.cache.d<K, V> getPreviousInWriteQueue() {
                return this.f11060b;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
            public long getWriteTime() {
                return LocationRequestCompat.PASSIVE_INTERVAL;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
            public void setNextInWriteQueue(com.google.common.cache.d<K, V> dVar) {
                this.f11059a = dVar;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
            public void setPreviousInWriteQueue(com.google.common.cache.d<K, V> dVar) {
                this.f11060b = dVar;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
            public void setWriteTime(long j) {
            }
        }

        class b extends j0<com.google.common.cache.d<K, V>> {
            b(com.google.common.cache.d dVar) {
                super(dVar);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // defpackage.j0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.google.common.cache.d<K, V> a(com.google.common.cache.d<K, V> dVar) {
                com.google.common.cache.d<K, V> nextInWriteQueue = dVar.getNextInWriteQueue();
                if (nextInWriteQueue == c0.this.f11058a) {
                    return null;
                }
                return nextInWriteQueue;
            }
        }

        c0() {
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean offer(com.google.common.cache.d<K, V> dVar) {
            LocalCache.d(dVar.getPreviousInWriteQueue(), dVar.getNextInWriteQueue());
            LocalCache.d(this.f11058a.getPreviousInWriteQueue(), dVar);
            LocalCache.d(dVar, this.f11058a);
            return true;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.d<K, V> peek() {
            com.google.common.cache.d<K, V> nextInWriteQueue = this.f11058a.getNextInWriteQueue();
            if (nextInWriteQueue == this.f11058a) {
                return null;
            }
            return nextInWriteQueue;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.cache.d<K, V> nextInWriteQueue = this.f11058a.getNextInWriteQueue();
            while (true) {
                com.google.common.cache.d<K, V> dVar = this.f11058a;
                if (nextInWriteQueue == dVar) {
                    dVar.setNextInWriteQueue(dVar);
                    com.google.common.cache.d<K, V> dVar2 = this.f11058a;
                    dVar2.setPreviousInWriteQueue(dVar2);
                    return;
                } else {
                    com.google.common.cache.d<K, V> nextInWriteQueue2 = nextInWriteQueue.getNextInWriteQueue();
                    LocalCache.y(nextInWriteQueue);
                    nextInWriteQueue = nextInWriteQueue2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return ((com.google.common.cache.d) obj).getNextInWriteQueue() != NullEntry.INSTANCE;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.d<K, V> poll() {
            com.google.common.cache.d<K, V> nextInWriteQueue = this.f11058a.getNextInWriteQueue();
            if (nextInWriteQueue == this.f11058a) {
                return null;
            }
            remove(nextInWriteQueue);
            return nextInWriteQueue;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f11058a.getNextInWriteQueue() == this.f11058a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<com.google.common.cache.d<K, V>> iterator() {
            return new b(peek());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            com.google.common.cache.d dVar = (com.google.common.cache.d) obj;
            com.google.common.cache.d<K, V> previousInWriteQueue = dVar.getPreviousInWriteQueue();
            com.google.common.cache.d<K, V> nextInWriteQueue = dVar.getNextInWriteQueue();
            LocalCache.d(previousInWriteQueue, nextInWriteQueue);
            LocalCache.y(dVar);
            return nextInWriteQueue != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i = 0;
            for (com.google.common.cache.d<K, V> nextInWriteQueue = this.f11058a.getNextInWriteQueue(); nextInWriteQueue != this.f11058a; nextInWriteQueue = nextInWriteQueue.getNextInWriteQueue()) {
                i++;
            }
            return i;
        }
    }

    static abstract class d<K, V> implements com.google.common.cache.d<K, V> {
        d() {
        }

        @Override // com.google.common.cache.d
        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.d
        public int getHash() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.d
        public K getKey() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.d
        public com.google.common.cache.d<K, V> getNext() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.d
        public com.google.common.cache.d<K, V> getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.d
        public com.google.common.cache.d<K, V> getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.d
        public com.google.common.cache.d<K, V> getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.d
        public com.google.common.cache.d<K, V> getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.d
        public s<K, V> getValueReference() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.d
        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.d
        public void setAccessTime(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.d
        public void setNextInAccessQueue(com.google.common.cache.d<K, V> dVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.d
        public void setNextInWriteQueue(com.google.common.cache.d<K, V> dVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.d
        public void setPreviousInAccessQueue(com.google.common.cache.d<K, V> dVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.d
        public void setPreviousInWriteQueue(com.google.common.cache.d<K, V> dVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.d
        public void setValueReference(s<K, V> sVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.d
        public void setWriteTime(long j) {
            throw new UnsupportedOperationException();
        }
    }

    final class d0 implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f11062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        V f11063b;

        d0(K k, V v) {
            this.f11062a = k;
            this.f11063b = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(@NullableDecl Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f11062a.equals(entry.getKey()) && this.f11063b.equals(entry.getValue());
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f11062a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f11063b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f11062a.hashCode() ^ this.f11063b.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = (V) LocalCache.this.put(this.f11062a, v);
            this.f11063b = v;
            return v2;
        }

        public String toString() {
            String strValueOf = String.valueOf(getKey());
            String strValueOf2 = String.valueOf(getValue());
            StringBuilder sb = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
            sb.append(strValueOf);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(strValueOf2);
            return sb.toString();
        }
    }

    static final class e<K, V> extends AbstractQueue<com.google.common.cache.d<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.common.cache.d<K, V> f11065a = new a(this);

        class a extends d<K, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @Weak
            com.google.common.cache.d<K, V> f11066a = this;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @Weak
            com.google.common.cache.d<K, V> f11067b = this;

            a(e eVar) {
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
            public long getAccessTime() {
                return LocationRequestCompat.PASSIVE_INTERVAL;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
            public com.google.common.cache.d<K, V> getNextInAccessQueue() {
                return this.f11066a;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
            public com.google.common.cache.d<K, V> getPreviousInAccessQueue() {
                return this.f11067b;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
            public void setAccessTime(long j) {
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
            public void setNextInAccessQueue(com.google.common.cache.d<K, V> dVar) {
                this.f11066a = dVar;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
            public void setPreviousInAccessQueue(com.google.common.cache.d<K, V> dVar) {
                this.f11067b = dVar;
            }
        }

        class b extends j0<com.google.common.cache.d<K, V>> {
            b(com.google.common.cache.d dVar) {
                super(dVar);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // defpackage.j0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.google.common.cache.d<K, V> a(com.google.common.cache.d<K, V> dVar) {
                com.google.common.cache.d<K, V> nextInAccessQueue = dVar.getNextInAccessQueue();
                if (nextInAccessQueue == e.this.f11065a) {
                    return null;
                }
                return nextInAccessQueue;
            }
        }

        e() {
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean offer(com.google.common.cache.d<K, V> dVar) {
            LocalCache.c(dVar.getPreviousInAccessQueue(), dVar.getNextInAccessQueue());
            LocalCache.c(this.f11065a.getPreviousInAccessQueue(), dVar);
            LocalCache.c(dVar, this.f11065a);
            return true;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.d<K, V> peek() {
            com.google.common.cache.d<K, V> nextInAccessQueue = this.f11065a.getNextInAccessQueue();
            if (nextInAccessQueue == this.f11065a) {
                return null;
            }
            return nextInAccessQueue;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.cache.d<K, V> nextInAccessQueue = this.f11065a.getNextInAccessQueue();
            while (true) {
                com.google.common.cache.d<K, V> dVar = this.f11065a;
                if (nextInAccessQueue == dVar) {
                    dVar.setNextInAccessQueue(dVar);
                    com.google.common.cache.d<K, V> dVar2 = this.f11065a;
                    dVar2.setPreviousInAccessQueue(dVar2);
                    return;
                } else {
                    com.google.common.cache.d<K, V> nextInAccessQueue2 = nextInAccessQueue.getNextInAccessQueue();
                    LocalCache.x(nextInAccessQueue);
                    nextInAccessQueue = nextInAccessQueue2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return ((com.google.common.cache.d) obj).getNextInAccessQueue() != NullEntry.INSTANCE;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.d<K, V> poll() {
            com.google.common.cache.d<K, V> nextInAccessQueue = this.f11065a.getNextInAccessQueue();
            if (nextInAccessQueue == this.f11065a) {
                return null;
            }
            remove(nextInAccessQueue);
            return nextInAccessQueue;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f11065a.getNextInAccessQueue() == this.f11065a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<com.google.common.cache.d<K, V>> iterator() {
            return new b(peek());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            com.google.common.cache.d dVar = (com.google.common.cache.d) obj;
            com.google.common.cache.d<K, V> previousInAccessQueue = dVar.getPreviousInAccessQueue();
            com.google.common.cache.d<K, V> nextInAccessQueue = dVar.getNextInAccessQueue();
            LocalCache.c(previousInAccessQueue, nextInAccessQueue);
            LocalCache.x(dVar);
            return nextInAccessQueue != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i = 0;
            for (com.google.common.cache.d<K, V> nextInAccessQueue = this.f11065a.getNextInAccessQueue(); nextInAccessQueue != this.f11065a; nextInAccessQueue = nextInAccessQueue.getNextInAccessQueue()) {
                i++;
            }
            return i;
        }
    }

    final class f extends LocalCache<K, V>.h<Map.Entry<K, V>> {
        f(LocalCache localCache) {
            super();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            return c();
        }
    }

    final class g extends LocalCache<K, V>.c<Map.Entry<K, V>> {
        g() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = LocalCache.this.get(key)) != null && LocalCache.this.f.equivalent(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && LocalCache.this.remove(key, entry.getValue());
        }
    }

    abstract class h<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11070a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f11071b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NullableDecl
        Segment<K, V> f11072c;

        @NullableDecl
        AtomicReferenceArray<com.google.common.cache.d<K, V>> d;

        @NullableDecl
        com.google.common.cache.d<K, V> e;

        @NullableDecl
        LocalCache<K, V>.d0 f;

        @NullableDecl
        LocalCache<K, V>.d0 g;

        h() {
            this.f11070a = LocalCache.this.f11050c.length - 1;
            a();
        }

        final void a() {
            this.f = null;
            if (d() || e()) {
                return;
            }
            while (true) {
                int i = this.f11070a;
                if (i < 0) {
                    return;
                }
                Segment<K, V>[] segmentArr = LocalCache.this.f11050c;
                this.f11070a = i - 1;
                Segment<K, V> segment = segmentArr[i];
                this.f11072c = segment;
                if (segment.count != 0) {
                    this.d = this.f11072c.table;
                    this.f11071b = r0.length() - 1;
                    if (e()) {
                        return;
                    }
                }
            }
        }

        boolean b(com.google.common.cache.d<K, V> dVar) {
            try {
                long jA = LocalCache.this.p.a();
                K key = dVar.getKey();
                Object objO = LocalCache.this.o(dVar, jA);
                if (objO == null) {
                    this.f11072c.postReadCleanup();
                    return false;
                }
                this.f = new d0(key, objO);
                this.f11072c.postReadCleanup();
                return true;
            } catch (Throwable th) {
                this.f11072c.postReadCleanup();
                throw th;
            }
        }

        LocalCache<K, V>.d0 c() {
            LocalCache<K, V>.d0 d0Var = this.f;
            if (d0Var == null) {
                throw new NoSuchElementException();
            }
            this.g = d0Var;
            a();
            return this.g;
        }

        boolean d() {
            com.google.common.cache.d<K, V> dVar = this.e;
            if (dVar == null) {
                return false;
            }
            while (true) {
                this.e = dVar.getNext();
                com.google.common.cache.d<K, V> dVar2 = this.e;
                if (dVar2 == null) {
                    return false;
                }
                if (b(dVar2)) {
                    return true;
                }
                dVar = this.e;
            }
        }

        boolean e() {
            while (true) {
                int i = this.f11071b;
                if (i < 0) {
                    return false;
                }
                AtomicReferenceArray<com.google.common.cache.d<K, V>> atomicReferenceArray = this.d;
                this.f11071b = i - 1;
                com.google.common.cache.d<K, V> dVar = atomicReferenceArray.get(i);
                this.e = dVar;
                if (dVar != null && (b(dVar) || d())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            nz2.v(this.g != null);
            LocalCache.this.remove(this.g.getKey());
            this.g = null;
        }
    }

    final class i extends LocalCache<K, V>.h<K> {
        i(LocalCache localCache) {
            super();
        }

        @Override // java.util.Iterator
        public K next() {
            return c().getKey();
        }
    }

    final class j extends LocalCache<K, V>.c<K> {
        j() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LocalCache.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new i(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LocalCache.this.remove(obj) != null;
        }
    }

    static class k<K, V> implements s<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile s<K, V> f11074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.google.common.util.concurrent.p<V> f11075b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final com.google.common.base.i f11076c;

        class a implements o31<V, V> {
            a() {
            }

            @Override // defpackage.o31
            public V apply(V v) {
                k.this.k(v);
                return v;
            }
        }

        public k() {
            this(LocalCache.M());
        }

        private gv1<V> h(Throwable th) {
            return com.google.common.util.concurrent.f.b(th);
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.d<K, V> a() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean b() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void c(@NullableDecl V v) {
            if (v != null) {
                k(v);
            } else {
                this.f11074a = LocalCache.M();
            }
        }

        @Override // com.google.common.cache.LocalCache.s
        public int d() {
            return this.f11074a.d();
        }

        @Override // com.google.common.cache.LocalCache.s
        public s<K, V> e(ReferenceQueue<V> referenceQueue, @NullableDecl V v, com.google.common.cache.d<K, V> dVar) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.s
        public V f() throws ExecutionException {
            return (V) j34.a(this.f11075b);
        }

        public long g() {
            return this.f11076c.e(TimeUnit.NANOSECONDS);
        }

        @Override // com.google.common.cache.LocalCache.s
        public V get() {
            return this.f11074a.get();
        }

        public s<K, V> i() {
            return this.f11074a;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return this.f11074a.isActive();
        }

        public gv1<V> j(K k, CacheLoader<? super K, V> cacheLoader) {
            try {
                this.f11076c.g();
                V v = this.f11074a.get();
                if (v == null) {
                    V vLoad = cacheLoader.load(k);
                    return k(vLoad) ? this.f11075b : com.google.common.util.concurrent.f.c(vLoad);
                }
                gv1<V> gv1VarReload = cacheLoader.reload(k, v);
                return gv1VarReload == null ? com.google.common.util.concurrent.f.c(null) : com.google.common.util.concurrent.f.d(gv1VarReload, new a(), com.google.common.util.concurrent.l.a());
            } catch (Throwable th) {
                gv1<V> gv1VarH = l(th) ? this.f11075b : h(th);
                if (th instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                return gv1VarH;
            }
        }

        public boolean k(@NullableDecl V v) {
            return this.f11075b.C(v);
        }

        public boolean l(Throwable th) {
            return this.f11075b.D(th);
        }

        public k(s<K, V> sVar) {
            this.f11075b = com.google.common.util.concurrent.p.G();
            this.f11076c = com.google.common.base.i.d();
            this.f11074a = sVar;
        }
    }

    static class l<K, V> extends SoftReference<V> implements s<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.common.cache.d<K, V> f11078a;

        l(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.d<K, V> dVar) {
            super(v, referenceQueue);
            this.f11078a = dVar;
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.d<K, V> a() {
            return this.f11078a;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean b() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void c(V v) {
        }

        @Override // com.google.common.cache.LocalCache.s
        public int d() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.s
        public s<K, V> e(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.d<K, V> dVar) {
            return new l(referenceQueue, v, dVar);
        }

        @Override // com.google.common.cache.LocalCache.s
        public V f() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return true;
        }
    }

    static final class m<K, V> extends o<K, V> {
        volatile long e;

        @Weak
        com.google.common.cache.d<K, V> f;

        @Weak
        com.google.common.cache.d<K, V> g;

        m(K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
            super(k, i, dVar);
            this.e = LocationRequestCompat.PASSIVE_INTERVAL;
            this.f = LocalCache.w();
            this.g = LocalCache.w();
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public long getAccessTime() {
            return this.e;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public com.google.common.cache.d<K, V> getNextInAccessQueue() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public com.google.common.cache.d<K, V> getPreviousInAccessQueue() {
            return this.g;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public void setAccessTime(long j) {
            this.e = j;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public void setNextInAccessQueue(com.google.common.cache.d<K, V> dVar) {
            this.f = dVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public void setPreviousInAccessQueue(com.google.common.cache.d<K, V> dVar) {
            this.g = dVar;
        }
    }

    static final class n<K, V> extends o<K, V> {
        volatile long e;

        @Weak
        com.google.common.cache.d<K, V> f;

        @Weak
        com.google.common.cache.d<K, V> g;
        volatile long h;

        @Weak
        com.google.common.cache.d<K, V> i;

        @Weak
        com.google.common.cache.d<K, V> j;

        n(K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
            super(k, i, dVar);
            this.e = LocationRequestCompat.PASSIVE_INTERVAL;
            this.f = LocalCache.w();
            this.g = LocalCache.w();
            this.h = LocationRequestCompat.PASSIVE_INTERVAL;
            this.i = LocalCache.w();
            this.j = LocalCache.w();
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public long getAccessTime() {
            return this.e;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public com.google.common.cache.d<K, V> getNextInAccessQueue() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public com.google.common.cache.d<K, V> getNextInWriteQueue() {
            return this.i;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public com.google.common.cache.d<K, V> getPreviousInAccessQueue() {
            return this.g;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public com.google.common.cache.d<K, V> getPreviousInWriteQueue() {
            return this.j;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public long getWriteTime() {
            return this.h;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public void setAccessTime(long j) {
            this.e = j;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public void setNextInAccessQueue(com.google.common.cache.d<K, V> dVar) {
            this.f = dVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public void setNextInWriteQueue(com.google.common.cache.d<K, V> dVar) {
            this.i = dVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public void setPreviousInAccessQueue(com.google.common.cache.d<K, V> dVar) {
            this.g = dVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public void setPreviousInWriteQueue(com.google.common.cache.d<K, V> dVar) {
            this.j = dVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public void setWriteTime(long j) {
            this.h = j;
        }
    }

    static class o<K, V> extends d<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f11079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f11080b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NullableDecl
        final com.google.common.cache.d<K, V> f11081c;
        volatile s<K, V> d = LocalCache.M();

        o(K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
            this.f11079a = k;
            this.f11080b = i;
            this.f11081c = dVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public int getHash() {
            return this.f11080b;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public K getKey() {
            return this.f11079a;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public com.google.common.cache.d<K, V> getNext() {
            return this.f11081c;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public s<K, V> getValueReference() {
            return this.d;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public void setValueReference(s<K, V> sVar) {
            this.d = sVar;
        }
    }

    static class p<K, V> implements s<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final V f11082a;

        p(V v) {
            this.f11082a = v;
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.d<K, V> a() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean b() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void c(V v) {
        }

        @Override // com.google.common.cache.LocalCache.s
        public int d() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.s
        public s<K, V> e(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.d<K, V> dVar) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.s
        public V f() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.s
        public V get() {
            return this.f11082a;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return true;
        }
    }

    static final class q<K, V> extends o<K, V> {
        volatile long e;

        @Weak
        com.google.common.cache.d<K, V> f;

        @Weak
        com.google.common.cache.d<K, V> g;

        q(K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
            super(k, i, dVar);
            this.e = LocationRequestCompat.PASSIVE_INTERVAL;
            this.f = LocalCache.w();
            this.g = LocalCache.w();
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public com.google.common.cache.d<K, V> getNextInWriteQueue() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public com.google.common.cache.d<K, V> getPreviousInWriteQueue() {
            return this.g;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public long getWriteTime() {
            return this.e;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public void setNextInWriteQueue(com.google.common.cache.d<K, V> dVar) {
            this.f = dVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public void setPreviousInWriteQueue(com.google.common.cache.d<K, V> dVar) {
            this.g = dVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.d
        public void setWriteTime(long j) {
            this.e = j;
        }
    }

    final class r extends LocalCache<K, V>.h<V> {
        r(LocalCache localCache) {
            super();
        }

        @Override // java.util.Iterator
        public V next() {
            return c().getValue();
        }
    }

    interface s<K, V> {
        @NullableDecl
        com.google.common.cache.d<K, V> a();

        boolean b();

        void c(@NullableDecl V v);

        int d();

        s<K, V> e(ReferenceQueue<V> referenceQueue, @NullableDecl V v, com.google.common.cache.d<K, V> dVar);

        V f() throws ExecutionException;

        @NullableDecl
        V get();

        boolean isActive();
    }

    final class t extends AbstractCollection<V> {
        t() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return LocalCache.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new r(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return LocalCache.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return LocalCache.L(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <E> E[] toArray(E[] eArr) {
            return (E[]) LocalCache.L(this).toArray(eArr);
        }
    }

    static final class u<K, V> extends w<K, V> {
        volatile long d;

        @Weak
        com.google.common.cache.d<K, V> e;

        @Weak
        com.google.common.cache.d<K, V> f;

        u(ReferenceQueue<K> referenceQueue, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
            super(referenceQueue, k, i, dVar);
            this.d = LocationRequestCompat.PASSIVE_INTERVAL;
            this.e = LocalCache.w();
            this.f = LocalCache.w();
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public long getAccessTime() {
            return this.d;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public com.google.common.cache.d<K, V> getNextInAccessQueue() {
            return this.e;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public com.google.common.cache.d<K, V> getPreviousInAccessQueue() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public void setAccessTime(long j) {
            this.d = j;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public void setNextInAccessQueue(com.google.common.cache.d<K, V> dVar) {
            this.e = dVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public void setPreviousInAccessQueue(com.google.common.cache.d<K, V> dVar) {
            this.f = dVar;
        }
    }

    static final class v<K, V> extends w<K, V> {
        volatile long d;

        @Weak
        com.google.common.cache.d<K, V> e;

        @Weak
        com.google.common.cache.d<K, V> f;
        volatile long g;

        @Weak
        com.google.common.cache.d<K, V> h;

        @Weak
        com.google.common.cache.d<K, V> i;

        v(ReferenceQueue<K> referenceQueue, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
            super(referenceQueue, k, i, dVar);
            this.d = LocationRequestCompat.PASSIVE_INTERVAL;
            this.e = LocalCache.w();
            this.f = LocalCache.w();
            this.g = LocationRequestCompat.PASSIVE_INTERVAL;
            this.h = LocalCache.w();
            this.i = LocalCache.w();
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public long getAccessTime() {
            return this.d;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public com.google.common.cache.d<K, V> getNextInAccessQueue() {
            return this.e;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public com.google.common.cache.d<K, V> getNextInWriteQueue() {
            return this.h;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public com.google.common.cache.d<K, V> getPreviousInAccessQueue() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public com.google.common.cache.d<K, V> getPreviousInWriteQueue() {
            return this.i;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public long getWriteTime() {
            return this.g;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public void setAccessTime(long j) {
            this.d = j;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public void setNextInAccessQueue(com.google.common.cache.d<K, V> dVar) {
            this.e = dVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public void setNextInWriteQueue(com.google.common.cache.d<K, V> dVar) {
            this.h = dVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public void setPreviousInAccessQueue(com.google.common.cache.d<K, V> dVar) {
            this.f = dVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public void setPreviousInWriteQueue(com.google.common.cache.d<K, V> dVar) {
            this.i = dVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public void setWriteTime(long j) {
            this.g = j;
        }
    }

    static class w<K, V> extends WeakReference<K> implements com.google.common.cache.d<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f11084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NullableDecl
        final com.google.common.cache.d<K, V> f11085b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile s<K, V> f11086c;

        w(ReferenceQueue<K> referenceQueue, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
            super(k, referenceQueue);
            this.f11086c = LocalCache.M();
            this.f11084a = i;
            this.f11085b = dVar;
        }

        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.d
        public int getHash() {
            return this.f11084a;
        }

        @Override // com.google.common.cache.d
        public K getKey() {
            return get();
        }

        @Override // com.google.common.cache.d
        public com.google.common.cache.d<K, V> getNext() {
            return this.f11085b;
        }

        public com.google.common.cache.d<K, V> getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.d<K, V> getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.d<K, V> getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.d<K, V> getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.d
        public s<K, V> getValueReference() {
            return this.f11086c;
        }

        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        public void setAccessTime(long j) {
            throw new UnsupportedOperationException();
        }

        public void setNextInAccessQueue(com.google.common.cache.d<K, V> dVar) {
            throw new UnsupportedOperationException();
        }

        public void setNextInWriteQueue(com.google.common.cache.d<K, V> dVar) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInAccessQueue(com.google.common.cache.d<K, V> dVar) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInWriteQueue(com.google.common.cache.d<K, V> dVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.d
        public void setValueReference(s<K, V> sVar) {
            this.f11086c = sVar;
        }

        public void setWriteTime(long j) {
            throw new UnsupportedOperationException();
        }
    }

    static class x<K, V> extends WeakReference<V> implements s<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.common.cache.d<K, V> f11087a;

        x(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.d<K, V> dVar) {
            super(v, referenceQueue);
            this.f11087a = dVar;
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.d<K, V> a() {
            return this.f11087a;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean b() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void c(V v) {
        }

        public int d() {
            return 1;
        }

        public s<K, V> e(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.d<K, V> dVar) {
            return new x(referenceQueue, v, dVar);
        }

        @Override // com.google.common.cache.LocalCache.s
        public V f() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return true;
        }
    }

    static final class y<K, V> extends w<K, V> {
        volatile long d;

        @Weak
        com.google.common.cache.d<K, V> e;

        @Weak
        com.google.common.cache.d<K, V> f;

        y(ReferenceQueue<K> referenceQueue, K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
            super(referenceQueue, k, i, dVar);
            this.d = LocationRequestCompat.PASSIVE_INTERVAL;
            this.e = LocalCache.w();
            this.f = LocalCache.w();
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public com.google.common.cache.d<K, V> getNextInWriteQueue() {
            return this.e;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public com.google.common.cache.d<K, V> getPreviousInWriteQueue() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public long getWriteTime() {
            return this.d;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public void setNextInWriteQueue(com.google.common.cache.d<K, V> dVar) {
            this.e = dVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public void setPreviousInWriteQueue(com.google.common.cache.d<K, V> dVar) {
            this.f = dVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.d
        public void setWriteTime(long j) {
            this.d = j;
        }
    }

    static final class z<K, V> extends l<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f11088b;

        z(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.d<K, V> dVar, int i) {
            super(referenceQueue, v, dVar);
            this.f11088b = i;
        }

        @Override // com.google.common.cache.LocalCache.l, com.google.common.cache.LocalCache.s
        public int d() {
            return this.f11088b;
        }

        @Override // com.google.common.cache.LocalCache.l, com.google.common.cache.LocalCache.s
        public s<K, V> e(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.d<K, V> dVar) {
            return new z(referenceQueue, v, dVar, this.f11088b);
        }
    }

    LocalCache(CacheBuilder<? super K, ? super V> cacheBuilder, @NullableDecl CacheLoader<? super K, V> cacheLoader) {
        this.d = Math.min(cacheBuilder.h(), 65536);
        Strength strengthM = cacheBuilder.m();
        this.g = strengthM;
        this.h = cacheBuilder.t();
        this.e = cacheBuilder.l();
        this.f = cacheBuilder.s();
        long jN = cacheBuilder.n();
        this.i = jN;
        this.j = (pd4<K, V>) cacheBuilder.u();
        this.k = cacheBuilder.i();
        this.l = cacheBuilder.j();
        this.m = cacheBuilder.o();
        CacheBuilder.NullListener nullListener = (s53<K, V>) cacheBuilder.p();
        this.o = nullListener;
        this.n = nullListener == CacheBuilder.NullListener.INSTANCE ? g() : new ConcurrentLinkedQueue<>();
        this.p = cacheBuilder.r(E());
        this.q = EntryFactory.getFactory(strengthM, N(), R());
        this.r = cacheBuilder.q().get();
        this.s = cacheLoader;
        int iMin = Math.min(cacheBuilder.k(), 1073741824);
        if (h() && !f()) {
            iMin = (int) Math.min(iMin, jN);
        }
        int i2 = 0;
        int i3 = 1;
        int i4 = 1;
        int i5 = 0;
        while (i4 < this.d && (!h() || i4 * 20 <= this.i)) {
            i5++;
            i4 <<= 1;
        }
        this.f11049b = 32 - i5;
        this.f11048a = i4 - 1;
        this.f11050c = v(i4);
        int i6 = iMin / i4;
        while (i3 < (i6 * i4 < iMin ? i6 + 1 : i6)) {
            i3 <<= 1;
        }
        if (h()) {
            long j2 = this.i;
            long j3 = i4;
            long j4 = (j2 / j3) + 1;
            long j5 = j2 % j3;
            while (true) {
                Segment<K, V>[] segmentArr = this.f11050c;
                if (i2 >= segmentArr.length) {
                    return;
                }
                if (i2 == j5) {
                    j4--;
                }
                segmentArr[i2] = e(i3, j4, cacheBuilder.q().get());
                i2++;
            }
        } else {
            while (true) {
                Segment<K, V>[] segmentArr2 = this.f11050c;
                if (i2 >= segmentArr2.length) {
                    return;
                }
                segmentArr2[i2] = e(i3, -1L, cacheBuilder.q().get());
                i2++;
            }
        }
    }

    static int J(int i2) {
        int i3 = i2 + ((i2 << 15) ^ (-12931));
        int i4 = i3 ^ (i3 >>> 10);
        int i5 = i4 + (i4 << 3);
        int i6 = i5 ^ (i5 >>> 6);
        int i7 = i6 + (i6 << 2) + (i6 << 14);
        return i7 ^ (i7 >>> 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> ArrayList<E> L(Collection<E> collection) {
        ArrayList<E> arrayList = new ArrayList<>(collection.size());
        Iterators.a(arrayList, collection.iterator());
        return arrayList;
    }

    static <K, V> s<K, V> M() {
        return (s<K, V>) x;
    }

    static <K, V> void c(com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2) {
        dVar.setNextInAccessQueue(dVar2);
        dVar2.setPreviousInAccessQueue(dVar);
    }

    static <K, V> void d(com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2) {
        dVar.setNextInWriteQueue(dVar2);
        dVar2.setPreviousInWriteQueue(dVar);
    }

    static <E> Queue<E> g() {
        return (Queue<E>) y;
    }

    static <K, V> com.google.common.cache.d<K, V> w() {
        return NullEntry.INSTANCE;
    }

    static <K, V> void x(com.google.common.cache.d<K, V> dVar) {
        com.google.common.cache.d<K, V> dVarW = w();
        dVar.setNextInAccessQueue(dVarW);
        dVar.setPreviousInAccessQueue(dVarW);
    }

    static <K, V> void y(com.google.common.cache.d<K, V> dVar) {
        com.google.common.cache.d<K, V> dVarW = w();
        dVar.setNextInWriteQueue(dVarW);
        dVar.setPreviousInWriteQueue(dVarW);
    }

    void B(com.google.common.cache.d<K, V> dVar) {
        int hash = dVar.getHash();
        K(hash).reclaimKey(dVar, hash);
    }

    void C(s<K, V> sVar) {
        com.google.common.cache.d<K, V> dVarA = sVar.a();
        int hash = dVarA.getHash();
        K(hash).reclaimValue(dVarA.getKey(), hash, sVar);
    }

    boolean D() {
        return i();
    }

    boolean E() {
        return F() || D();
    }

    boolean F() {
        return j() || H();
    }

    void G(K k2) {
        int iQ = q(nz2.p(k2));
        K(iQ).refresh(k2, iQ, this.s, false);
    }

    boolean H() {
        return this.m > 0;
    }

    Segment<K, V> K(int i2) {
        return this.f11050c[(i2 >>> this.f11049b) & this.f11048a];
    }

    boolean N() {
        return O() || D();
    }

    boolean O() {
        return i() || h();
    }

    boolean P() {
        return this.g != Strength.STRONG;
    }

    boolean Q() {
        return this.h != Strength.STRONG;
    }

    boolean R() {
        return S() || F();
    }

    boolean S() {
        return j();
    }

    public void b() {
        for (Segment<K, V> segment : this.f11050c) {
            segment.cleanUp();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (Segment<K, V> segment : this.f11050c) {
            segment.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@NullableDecl Object obj) {
        if (obj == null) {
            return false;
        }
        int iQ = q(obj);
        return K(iQ).containsKey(obj, iQ);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@NullableDecl Object obj) {
        if (obj == null) {
            return false;
        }
        long jA = this.p.a();
        Segment<K, V>[] segmentArr = this.f11050c;
        long j2 = -1;
        int i2 = 0;
        while (i2 < 3) {
            int length = segmentArr.length;
            long j3 = 0;
            int i3 = 0;
            while (i3 < length) {
                Segment<K, V> segment = segmentArr[i3];
                int i4 = segment.count;
                AtomicReferenceArray<com.google.common.cache.d<K, V>> atomicReferenceArray = segment.table;
                for (int i5 = 0; i5 < atomicReferenceArray.length(); i5++) {
                    com.google.common.cache.d<K, V> next = atomicReferenceArray.get(i5);
                    while (next != null) {
                        Segment<K, V>[] segmentArr2 = segmentArr;
                        V liveValue = segment.getLiveValue(next, jA);
                        long j4 = jA;
                        if (liveValue != null && this.f.equivalent(obj, liveValue)) {
                            return true;
                        }
                        next = next.getNext();
                        segmentArr = segmentArr2;
                        jA = j4;
                    }
                }
                j3 += (long) segment.modCount;
                i3++;
                jA = jA;
            }
            long j5 = jA;
            Segment<K, V>[] segmentArr3 = segmentArr;
            if (j3 == j2) {
                return false;
            }
            i2++;
            j2 = j3;
            segmentArr = segmentArr3;
            jA = j5;
        }
        return false;
    }

    Segment<K, V> e(int i2, long j2, defpackage.p pVar) {
        return new Segment<>(this, i2, j2, pVar);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.v;
        if (set != null) {
            return set;
        }
        g gVar = new g();
        this.v = gVar;
        return gVar;
    }

    boolean f() {
        return this.j != CacheBuilder.OneWeigher.INSTANCE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @NullableDecl
    public V get(@NullableDecl Object obj) {
        if (obj == null) {
            return null;
        }
        int iQ = q(obj);
        return K(iQ).get(obj, iQ);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @NullableDecl
    public V getOrDefault(@NullableDecl Object obj, @NullableDecl V v2) {
        V v3 = get(obj);
        return v3 != null ? v3 : v2;
    }

    boolean h() {
        return this.i >= 0;
    }

    boolean i() {
        return this.k > 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment<K, V>[] segmentArr = this.f11050c;
        long j2 = 0;
        for (int i2 = 0; i2 < segmentArr.length; i2++) {
            if (segmentArr[i2].count != 0) {
                return false;
            }
            j2 += (long) segmentArr[i2].modCount;
        }
        if (j2 == 0) {
            return true;
        }
        for (int i3 = 0; i3 < segmentArr.length; i3++) {
            if (segmentArr[i3].count != 0) {
                return false;
            }
            j2 -= (long) segmentArr[i3].modCount;
        }
        return j2 == 0;
    }

    boolean j() {
        return this.l > 0;
    }

    V k(K k2, CacheLoader<? super K, V> cacheLoader) throws ExecutionException {
        int iQ = q(nz2.p(k2));
        return K(iQ).get(k2, iQ, cacheLoader);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.t;
        if (set != null) {
            return set;
        }
        j jVar = new j();
        this.t = jVar;
        return jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    ImmutableMap<K, V> l(Iterable<? extends K> iterable) throws ExecutionException {
        LinkedHashMap linkedHashMapS = Maps.s();
        LinkedHashSet linkedHashSetI = Sets.i();
        int i2 = 0;
        int i3 = 0;
        for (K k2 : iterable) {
            Object obj = get(k2);
            if (!linkedHashMapS.containsKey(k2)) {
                linkedHashMapS.put(k2, obj);
                if (obj == null) {
                    i3++;
                    linkedHashSetI.add(k2);
                } else {
                    i2++;
                }
            }
        }
        try {
            if (!linkedHashSetI.isEmpty()) {
                try {
                    Map mapT = t(linkedHashSetI, this.s);
                    for (Object obj2 : linkedHashSetI) {
                        Object obj3 = mapT.get(obj2);
                        if (obj3 == null) {
                            String strValueOf = String.valueOf(obj2);
                            StringBuilder sb = new StringBuilder(strValueOf.length() + 37);
                            sb.append("loadAll failed to return a value for ");
                            sb.append(strValueOf);
                            throw new CacheLoader.InvalidCacheLoadException(sb.toString());
                        }
                        linkedHashMapS.put(obj2, obj3);
                    }
                } catch (CacheLoader.UnsupportedLoadingOperationException unused) {
                    for (Object obj4 : linkedHashSetI) {
                        i3--;
                        linkedHashMapS.put(obj4, k(obj4, this.s));
                    }
                }
            }
            return ImmutableMap.copyOf((Map) linkedHashMapS);
        } finally {
            this.r.a(i2);
            this.r.b(i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    ImmutableMap<K, V> m(Iterable<?> iterable) {
        LinkedHashMap linkedHashMapS = Maps.s();
        int i2 = 0;
        int i3 = 0;
        for (Object obj : iterable) {
            V v2 = get(obj);
            if (v2 == null) {
                i3++;
            } else {
                linkedHashMapS.put(obj, v2);
                i2++;
            }
        }
        this.r.a(i2);
        this.r.b(i3);
        return ImmutableMap.copyOf((Map) linkedHashMapS);
    }

    @NullableDecl
    public V n(Object obj) {
        int iQ = q(nz2.p(obj));
        V v2 = K(iQ).get(obj, iQ);
        if (v2 == null) {
            this.r.b(1);
        } else {
            this.r.a(1);
        }
        return v2;
    }

    @NullableDecl
    V o(com.google.common.cache.d<K, V> dVar, long j2) {
        V v2;
        if (dVar.getKey() == null || (v2 = dVar.getValueReference().get()) == null || s(dVar, j2)) {
            return null;
        }
        return v2;
    }

    V p(K k2) throws ExecutionException {
        return k(k2, this.s);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k2, V v2) {
        nz2.p(k2);
        nz2.p(v2);
        int iQ = q(k2);
        return K(iQ).put(k2, iQ, v2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k2, V v2) {
        nz2.p(k2);
        nz2.p(v2);
        int iQ = q(k2);
        return K(iQ).put(k2, iQ, v2, true);
    }

    int q(@NullableDecl Object obj) {
        return J(this.e.hash(obj));
    }

    void r(Iterable<?> iterable) {
        Iterator<?> it = iterable.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(@NullableDecl Object obj) {
        if (obj == null) {
            return null;
        }
        int iQ = q(obj);
        return K(iQ).remove(obj, iQ);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k2, @NullableDecl V v2, V v3) {
        nz2.p(k2);
        nz2.p(v3);
        if (v2 == null) {
            return false;
        }
        int iQ = q(k2);
        return K(iQ).replace(k2, iQ, v2, v3);
    }

    boolean s(com.google.common.cache.d<K, V> dVar, long j2) {
        nz2.p(dVar);
        if (!i() || j2 - dVar.getAccessTime() < this.k) {
            return j() && j2 - dVar.getWriteTime() >= this.l;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return Ints.m(u());
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00cd  */
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    java.util.Map<K, V> t(java.util.Set<? extends K> r7, com.google.common.cache.CacheLoader<? super K, V> r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.t(java.util.Set, com.google.common.cache.CacheLoader):java.util.Map");
    }

    long u() {
        long jMax = 0;
        for (Segment<K, V> segment : this.f11050c) {
            jMax += (long) Math.max(0, segment.count);
        }
        return jMax;
    }

    final Segment<K, V>[] v(int i2) {
        return new Segment[i2];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.u;
        if (collection != null) {
            return collection;
        }
        t tVar = new t();
        this.u = tVar;
        return tVar;
    }

    void z() {
        while (true) {
            RemovalNotification<K, V> removalNotificationPoll = this.n.poll();
            if (removalNotificationPoll == null) {
                return;
            }
            try {
                this.o.onRemoval(removalNotificationPoll);
            } catch (Throwable th) {
                w.log(Level.WARNING, "Exception thrown by removal listener", th);
            }
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(@NullableDecl Object obj, @NullableDecl Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iQ = q(obj);
        return K(iQ).remove(obj, iQ, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k2, V v2) {
        nz2.p(k2);
        nz2.p(v2);
        int iQ = q(k2);
        return K(iQ).replace(k2, iQ, v2);
    }

    static class Segment<K, V> extends ReentrantLock {

        @GuardedBy("this")
        final Queue<com.google.common.cache.d<K, V>> accessQueue;
        volatile int count;

        @NullableDecl
        final ReferenceQueue<K> keyReferenceQueue;

        @Weak
        final LocalCache<K, V> map;
        final long maxSegmentWeight;
        int modCount;
        final AtomicInteger readCount = new AtomicInteger();
        final Queue<com.google.common.cache.d<K, V>> recencyQueue;
        final defpackage.p statsCounter;

        @NullableDecl
        volatile AtomicReferenceArray<com.google.common.cache.d<K, V>> table;
        int threshold;

        @GuardedBy("this")
        long totalWeight;

        @NullableDecl
        final ReferenceQueue<V> valueReferenceQueue;

        @GuardedBy("this")
        final Queue<com.google.common.cache.d<K, V>> writeQueue;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f11052a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f11053b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ k f11054c;
            final /* synthetic */ gv1 d;

            a(Object obj, int i, k kVar, gv1 gv1Var) {
                this.f11052a = obj;
                this.f11053b = i;
                this.f11054c = kVar;
                this.d = gv1Var;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Segment.this.getAndRecordStats(this.f11052a, this.f11053b, this.f11054c, this.d);
                } catch (Throwable th) {
                    LocalCache.w.log(Level.WARNING, "Exception thrown during refresh", th);
                    this.f11054c.l(th);
                }
            }
        }

        Segment(LocalCache<K, V> localCache, int i, long j, defpackage.p pVar) {
            this.map = localCache;
            this.maxSegmentWeight = j;
            this.statsCounter = (defpackage.p) nz2.p(pVar);
            initTable(newEntryArray(i));
            this.keyReferenceQueue = localCache.P() ? new ReferenceQueue<>() : null;
            this.valueReferenceQueue = localCache.Q() ? new ReferenceQueue<>() : null;
            this.recencyQueue = localCache.O() ? new ConcurrentLinkedQueue<>() : LocalCache.g();
            this.writeQueue = localCache.S() ? new c0<>() : LocalCache.g();
            this.accessQueue = localCache.O() ? new e<>() : LocalCache.g();
        }

        void cleanUp() {
            runLockedCleanup(this.map.p.a());
            runUnlockedCleanup();
        }

        void clear() {
            if (this.count != 0) {
                lock();
                try {
                    preWriteCleanup(this.map.p.a());
                    AtomicReferenceArray<com.google.common.cache.d<K, V>> atomicReferenceArray = this.table;
                    for (int i = 0; i < atomicReferenceArray.length(); i++) {
                        for (com.google.common.cache.d<K, V> next = atomicReferenceArray.get(i); next != null; next = next.getNext()) {
                            if (next.getValueReference().isActive()) {
                                K key = next.getKey();
                                V v = next.getValueReference().get();
                                enqueueNotification(key, next.getHash(), v, next.getValueReference().d(), (key == null || v == null) ? RemovalCause.COLLECTED : RemovalCause.EXPLICIT);
                            }
                        }
                    }
                    for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                        atomicReferenceArray.set(i2, null);
                    }
                    clearReferenceQueues();
                    this.writeQueue.clear();
                    this.accessQueue.clear();
                    this.readCount.set(0);
                    this.modCount++;
                    this.count = 0;
                } finally {
                    unlock();
                    postWriteCleanup();
                }
            }
        }

        void clearKeyReferenceQueue() {
            while (this.keyReferenceQueue.poll() != null) {
            }
        }

        void clearReferenceQueues() {
            if (this.map.P()) {
                clearKeyReferenceQueue();
            }
            if (this.map.Q()) {
                clearValueReferenceQueue();
            }
        }

        void clearValueReferenceQueue() {
            while (this.valueReferenceQueue.poll() != null) {
            }
        }

        boolean containsKey(Object obj, int i) {
            try {
                if (this.count == 0) {
                    return false;
                }
                com.google.common.cache.d<K, V> liveEntry = getLiveEntry(obj, i, this.map.p.a());
                if (liveEntry == null) {
                    return false;
                }
                return liveEntry.getValueReference().get() != null;
            } finally {
                postReadCleanup();
            }
        }

        boolean containsValue(Object obj) {
            try {
                if (this.count != 0) {
                    long jA = this.map.p.a();
                    AtomicReferenceArray<com.google.common.cache.d<K, V>> atomicReferenceArray = this.table;
                    int length = atomicReferenceArray.length();
                    for (int i = 0; i < length; i++) {
                        for (com.google.common.cache.d<K, V> next = atomicReferenceArray.get(i); next != null; next = next.getNext()) {
                            V liveValue = getLiveValue(next, jA);
                            if (liveValue != null && this.map.f.equivalent(obj, liveValue)) {
                                postReadCleanup();
                                return true;
                            }
                        }
                    }
                }
                return false;
            } finally {
                postReadCleanup();
            }
        }

        @GuardedBy("this")
        com.google.common.cache.d<K, V> copyEntry(com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2) {
            if (dVar.getKey() == null) {
                return null;
            }
            s<K, V> valueReference = dVar.getValueReference();
            V v = valueReference.get();
            if (v == null && valueReference.isActive()) {
                return null;
            }
            com.google.common.cache.d<K, V> dVarCopyEntry = this.map.q.copyEntry(this, dVar, dVar2);
            dVarCopyEntry.setValueReference(valueReference.e(this.valueReferenceQueue, v, dVarCopyEntry));
            return dVarCopyEntry;
        }

        @GuardedBy("this")
        void drainKeyReferenceQueue() {
            int i = 0;
            do {
                Reference<? extends K> referencePoll = this.keyReferenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.B((com.google.common.cache.d) referencePoll);
                i++;
            } while (i != 16);
        }

        @GuardedBy("this")
        void drainRecencyQueue() {
            while (true) {
                com.google.common.cache.d<K, V> dVarPoll = this.recencyQueue.poll();
                if (dVarPoll == null) {
                    return;
                }
                if (this.accessQueue.contains(dVarPoll)) {
                    this.accessQueue.add(dVarPoll);
                }
            }
        }

        @GuardedBy("this")
        void drainReferenceQueues() {
            if (this.map.P()) {
                drainKeyReferenceQueue();
            }
            if (this.map.Q()) {
                drainValueReferenceQueue();
            }
        }

        @GuardedBy("this")
        void drainValueReferenceQueue() {
            int i = 0;
            do {
                Reference<? extends V> referencePoll = this.valueReferenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.C((s) referencePoll);
                i++;
            } while (i != 16);
        }

        @GuardedBy("this")
        void enqueueNotification(@NullableDecl K k, int i, @NullableDecl V v, int i2, RemovalCause removalCause) {
            this.totalWeight -= (long) i2;
            if (removalCause.wasEvicted()) {
                this.statsCounter.c();
            }
            if (this.map.n != LocalCache.y) {
                this.map.n.offer(RemovalNotification.create(k, v, removalCause));
            }
        }

        @GuardedBy("this")
        void evictEntries(com.google.common.cache.d<K, V> dVar) {
            if (this.map.h()) {
                drainRecencyQueue();
                if (dVar.getValueReference().d() > this.maxSegmentWeight && !removeEntry(dVar, dVar.getHash(), RemovalCause.SIZE)) {
                    throw new AssertionError();
                }
                while (this.totalWeight > this.maxSegmentWeight) {
                    com.google.common.cache.d<K, V> nextEvictable = getNextEvictable();
                    if (!removeEntry(nextEvictable, nextEvictable.getHash(), RemovalCause.SIZE)) {
                        throw new AssertionError();
                    }
                }
            }
        }

        @GuardedBy("this")
        void expand() {
            AtomicReferenceArray<com.google.common.cache.d<K, V>> atomicReferenceArray = this.table;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i = this.count;
            AtomicReferenceArray<com.google.common.cache.d<K, V>> atomicReferenceArrayNewEntryArray = newEntryArray(length << 1);
            this.threshold = (atomicReferenceArrayNewEntryArray.length() * 3) / 4;
            int length2 = atomicReferenceArrayNewEntryArray.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                com.google.common.cache.d<K, V> next = atomicReferenceArray.get(i2);
                if (next != null) {
                    com.google.common.cache.d<K, V> next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        atomicReferenceArrayNewEntryArray.set(hash, next);
                    } else {
                        com.google.common.cache.d<K, V> dVar = next;
                        while (next2 != null) {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                dVar = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        }
                        atomicReferenceArrayNewEntryArray.set(hash, dVar);
                        while (next != dVar) {
                            int hash3 = next.getHash() & length2;
                            com.google.common.cache.d<K, V> dVarCopyEntry = copyEntry(next, atomicReferenceArrayNewEntryArray.get(hash3));
                            if (dVarCopyEntry != null) {
                                atomicReferenceArrayNewEntryArray.set(hash3, dVarCopyEntry);
                            } else {
                                removeCollectedEntry(next);
                                i--;
                            }
                            next = next.getNext();
                        }
                    }
                }
            }
            this.table = atomicReferenceArrayNewEntryArray;
            this.count = i;
        }

        @GuardedBy("this")
        void expireEntries(long j) {
            com.google.common.cache.d<K, V> dVarPeek;
            com.google.common.cache.d<K, V> dVarPeek2;
            drainRecencyQueue();
            do {
                dVarPeek = this.writeQueue.peek();
                if (dVarPeek == null || !this.map.s(dVarPeek, j)) {
                    do {
                        dVarPeek2 = this.accessQueue.peek();
                        if (dVarPeek2 == null || !this.map.s(dVarPeek2, j)) {
                            return;
                        }
                    } while (removeEntry(dVarPeek2, dVarPeek2.getHash(), RemovalCause.EXPIRED));
                    throw new AssertionError();
                }
            } while (removeEntry(dVarPeek, dVarPeek.getHash(), RemovalCause.EXPIRED));
            throw new AssertionError();
        }

        V get(K k, int i, CacheLoader<? super K, V> cacheLoader) throws ExecutionException {
            com.google.common.cache.d<K, V> entry;
            nz2.p(k);
            nz2.p(cacheLoader);
            try {
                try {
                    if (this.count != 0 && (entry = getEntry(k, i)) != null) {
                        long jA = this.map.p.a();
                        V liveValue = getLiveValue(entry, jA);
                        if (liveValue != null) {
                            recordRead(entry, jA);
                            this.statsCounter.a(1);
                            return scheduleRefresh(entry, k, i, liveValue, jA, cacheLoader);
                        }
                        s<K, V> valueReference = entry.getValueReference();
                        if (valueReference.b()) {
                            return waitForLoadingValue(entry, k, valueReference);
                        }
                    }
                    return lockedGetOrLoad(k, i, cacheLoader);
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    if (cause instanceof Error) {
                        throw new ExecutionError((Error) cause);
                    }
                    if (cause instanceof RuntimeException) {
                        throw new UncheckedExecutionException(cause);
                    }
                    throw e;
                }
            } finally {
                postReadCleanup();
            }
        }

        V getAndRecordStats(K k, int i, k<K, V> kVar, gv1<V> gv1Var) throws Throwable {
            V v;
            try {
                v = (V) j34.a(gv1Var);
                try {
                    if (v != null) {
                        this.statsCounter.e(kVar.g());
                        storeLoadedValue(k, i, kVar, v);
                        return v;
                    }
                    String strValueOf = String.valueOf(k);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 35);
                    sb.append("CacheLoader returned null for key ");
                    sb.append(strValueOf);
                    sb.append(".");
                    throw new CacheLoader.InvalidCacheLoadException(sb.toString());
                } catch (Throwable th) {
                    th = th;
                    if (v == null) {
                        this.statsCounter.d(kVar.g());
                        removeLoadingValue(k, i, kVar);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                v = null;
            }
        }

        @NullableDecl
        com.google.common.cache.d<K, V> getEntry(Object obj, int i) {
            for (com.google.common.cache.d<K, V> first = getFirst(i); first != null; first = first.getNext()) {
                if (first.getHash() == i) {
                    K key = first.getKey();
                    if (key == null) {
                        tryDrainReferenceQueues();
                    } else if (this.map.e.equivalent(obj, key)) {
                        return first;
                    }
                }
            }
            return null;
        }

        com.google.common.cache.d<K, V> getFirst(int i) {
            return this.table.get(i & (r0.length() - 1));
        }

        @NullableDecl
        com.google.common.cache.d<K, V> getLiveEntry(Object obj, int i, long j) {
            com.google.common.cache.d<K, V> entry = getEntry(obj, i);
            if (entry == null) {
                return null;
            }
            if (!this.map.s(entry, j)) {
                return entry;
            }
            tryExpireEntries(j);
            return null;
        }

        V getLiveValue(com.google.common.cache.d<K, V> dVar, long j) {
            if (dVar.getKey() == null) {
                tryDrainReferenceQueues();
                return null;
            }
            V v = dVar.getValueReference().get();
            if (v == null) {
                tryDrainReferenceQueues();
                return null;
            }
            if (!this.map.s(dVar, j)) {
                return v;
            }
            tryExpireEntries(j);
            return null;
        }

        @GuardedBy("this")
        com.google.common.cache.d<K, V> getNextEvictable() {
            for (com.google.common.cache.d<K, V> dVar : this.accessQueue) {
                if (dVar.getValueReference().d() > 0) {
                    return dVar;
                }
            }
            throw new AssertionError();
        }

        void initTable(AtomicReferenceArray<com.google.common.cache.d<K, V>> atomicReferenceArray) {
            this.threshold = (atomicReferenceArray.length() * 3) / 4;
            if (!this.map.f()) {
                int i = this.threshold;
                if (i == this.maxSegmentWeight) {
                    this.threshold = i + 1;
                }
            }
            this.table = atomicReferenceArray;
        }

        @NullableDecl
        k<K, V> insertLoadingValueReference(K k, int i, boolean z) {
            lock();
            try {
                long jA = this.map.p.a();
                preWriteCleanup(jA);
                AtomicReferenceArray<com.google.common.cache.d<K, V>> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.cache.d<K, V> dVar = (com.google.common.cache.d) atomicReferenceArray.get(length);
                for (com.google.common.cache.d next = dVar; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.e.equivalent(k, key)) {
                        s<K, V> valueReference = next.getValueReference();
                        if (!valueReference.b() && (!z || jA - next.getWriteTime() >= this.map.m)) {
                            this.modCount++;
                            k<K, V> kVar = new k<>(valueReference);
                            next.setValueReference(kVar);
                            return kVar;
                        }
                        unlock();
                        postWriteCleanup();
                        return null;
                    }
                }
                this.modCount++;
                k<K, V> kVar2 = new k<>();
                com.google.common.cache.d<K, V> dVarNewEntry = newEntry(k, i, dVar);
                dVarNewEntry.setValueReference(kVar2);
                atomicReferenceArray.set(length, dVarNewEntry);
                return kVar2;
            } finally {
                unlock();
                postWriteCleanup();
            }
        }

        gv1<V> loadAsync(K k, int i, k<K, V> kVar, CacheLoader<? super K, V> cacheLoader) {
            gv1<V> gv1VarJ = kVar.j(k, cacheLoader);
            gv1VarJ.addListener(new a(k, i, kVar, gv1VarJ), com.google.common.util.concurrent.l.a());
            return gv1VarJ;
        }

        V loadSync(K k, int i, k<K, V> kVar, CacheLoader<? super K, V> cacheLoader) throws ExecutionException {
            return getAndRecordStats(k, i, kVar, kVar.j(k, cacheLoader));
        }

        V lockedGetOrLoad(K k, int i, CacheLoader<? super K, V> cacheLoader) throws ExecutionException {
            k<K, V> kVar;
            s<K, V> sVar;
            boolean z;
            V vLoadSync;
            lock();
            try {
                long jA = this.map.p.a();
                preWriteCleanup(jA);
                int i2 = this.count - 1;
                AtomicReferenceArray<com.google.common.cache.d<K, V>> atomicReferenceArray = this.table;
                int length = i & (atomicReferenceArray.length() - 1);
                com.google.common.cache.d<K, V> dVar = atomicReferenceArray.get(length);
                com.google.common.cache.d<K, V> dVarNewEntry = dVar;
                while (true) {
                    kVar = null;
                    if (dVarNewEntry == null) {
                        sVar = null;
                        break;
                    }
                    K key = dVarNewEntry.getKey();
                    if (dVarNewEntry.getHash() == i && key != null && this.map.e.equivalent(k, key)) {
                        s<K, V> valueReference = dVarNewEntry.getValueReference();
                        if (valueReference.b()) {
                            z = false;
                            sVar = valueReference;
                        } else {
                            V v = valueReference.get();
                            if (v == null) {
                                enqueueNotification(key, i, v, valueReference.d(), RemovalCause.COLLECTED);
                            } else {
                                if (!this.map.s(dVarNewEntry, jA)) {
                                    recordLockedRead(dVarNewEntry, jA);
                                    this.statsCounter.a(1);
                                    return v;
                                }
                                enqueueNotification(key, i, v, valueReference.d(), RemovalCause.EXPIRED);
                            }
                            this.writeQueue.remove(dVarNewEntry);
                            this.accessQueue.remove(dVarNewEntry);
                            this.count = i2;
                            sVar = valueReference;
                        }
                    } else {
                        dVarNewEntry = dVarNewEntry.getNext();
                    }
                }
                z = true;
                if (z) {
                    kVar = new k<>();
                    if (dVarNewEntry == null) {
                        dVarNewEntry = newEntry(k, i, dVar);
                        dVarNewEntry.setValueReference(kVar);
                        atomicReferenceArray.set(length, dVarNewEntry);
                    } else {
                        dVarNewEntry.setValueReference(kVar);
                    }
                }
                if (!z) {
                    return waitForLoadingValue(dVarNewEntry, k, sVar);
                }
                try {
                    synchronized (dVarNewEntry) {
                        vLoadSync = loadSync(k, i, kVar, cacheLoader);
                    }
                    return vLoadSync;
                } finally {
                    this.statsCounter.b(1);
                }
            } finally {
                unlock();
                postWriteCleanup();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @GuardedBy("this")
        com.google.common.cache.d<K, V> newEntry(K k, int i, @NullableDecl com.google.common.cache.d<K, V> dVar) {
            return this.map.q.newEntry(this, nz2.p(k), i, dVar);
        }

        AtomicReferenceArray<com.google.common.cache.d<K, V>> newEntryArray(int i) {
            return new AtomicReferenceArray<>(i);
        }

        void postReadCleanup() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                cleanUp();
            }
        }

        void postWriteCleanup() {
            runUnlockedCleanup();
        }

        @GuardedBy("this")
        void preWriteCleanup(long j) {
            runLockedCleanup(j);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x008f, code lost:
        
            return null;
         */
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        V put(K r15, int r16, V r17, boolean r18) {
            /*
                Method dump skipped, instruction units count: 235
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.put(java.lang.Object, int, java.lang.Object, boolean):java.lang.Object");
        }

        boolean reclaimKey(com.google.common.cache.d<K, V> dVar, int i) {
            lock();
            try {
                AtomicReferenceArray<com.google.common.cache.d<K, V>> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.cache.d<K, V> dVar2 = atomicReferenceArray.get(length);
                for (com.google.common.cache.d<K, V> next = dVar2; next != null; next = next.getNext()) {
                    if (next == dVar) {
                        this.modCount++;
                        com.google.common.cache.d<K, V> dVarRemoveValueFromChain = removeValueFromChain(dVar2, next, next.getKey(), i, next.getValueReference().get(), next.getValueReference(), RemovalCause.COLLECTED);
                        int i2 = this.count - 1;
                        atomicReferenceArray.set(length, dVarRemoveValueFromChain);
                        this.count = i2;
                        return true;
                    }
                }
                unlock();
                postWriteCleanup();
                return false;
            } finally {
                unlock();
                postWriteCleanup();
            }
        }

        boolean reclaimValue(K k, int i, s<K, V> sVar) {
            lock();
            try {
                AtomicReferenceArray<com.google.common.cache.d<K, V>> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.cache.d<K, V> dVar = atomicReferenceArray.get(length);
                for (com.google.common.cache.d<K, V> next = dVar; next != null; next = next.getNext()) {
                    K key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.e.equivalent(k, key)) {
                        if (next.getValueReference() != sVar) {
                            unlock();
                            if (!isHeldByCurrentThread()) {
                                postWriteCleanup();
                            }
                            return false;
                        }
                        this.modCount++;
                        com.google.common.cache.d<K, V> dVarRemoveValueFromChain = removeValueFromChain(dVar, next, key, i, sVar.get(), sVar, RemovalCause.COLLECTED);
                        int i2 = this.count - 1;
                        atomicReferenceArray.set(length, dVarRemoveValueFromChain);
                        this.count = i2;
                        return true;
                    }
                }
                unlock();
                if (!isHeldByCurrentThread()) {
                    postWriteCleanup();
                }
                return false;
            } finally {
                unlock();
                if (!isHeldByCurrentThread()) {
                    postWriteCleanup();
                }
            }
        }

        @GuardedBy("this")
        void recordLockedRead(com.google.common.cache.d<K, V> dVar, long j) {
            if (this.map.D()) {
                dVar.setAccessTime(j);
            }
            this.accessQueue.add(dVar);
        }

        void recordRead(com.google.common.cache.d<K, V> dVar, long j) {
            if (this.map.D()) {
                dVar.setAccessTime(j);
            }
            this.recencyQueue.add(dVar);
        }

        @GuardedBy("this")
        void recordWrite(com.google.common.cache.d<K, V> dVar, int i, long j) {
            drainRecencyQueue();
            this.totalWeight += (long) i;
            if (this.map.D()) {
                dVar.setAccessTime(j);
            }
            if (this.map.F()) {
                dVar.setWriteTime(j);
            }
            this.accessQueue.add(dVar);
            this.writeQueue.add(dVar);
        }

        @NullableDecl
        V refresh(K k, int i, CacheLoader<? super K, V> cacheLoader, boolean z) {
            k<K, V> kVarInsertLoadingValueReference = insertLoadingValueReference(k, i, z);
            if (kVarInsertLoadingValueReference == null) {
                return null;
            }
            gv1<V> gv1VarLoadAsync = loadAsync(k, i, kVarInsertLoadingValueReference, cacheLoader);
            if (gv1VarLoadAsync.isDone()) {
                try {
                    return (V) j34.a(gv1VarLoadAsync);
                } catch (Throwable unused) {
                }
            }
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        
            r9 = r5.getValueReference();
            r12 = r9.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
        
            if (r12 == null) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
        
            r2 = com.google.common.cache.RemovalCause.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            r10 = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
        
            if (r9.isActive() == false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
        
            r2 = com.google.common.cache.RemovalCause.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
        
            r11.modCount++;
            r13 = removeValueFromChain(r4, r5, r6, r13, r12, r9, r10);
            r2 = r11.count - 1;
            r0.set(r1, r13);
            r11.count = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x006b, code lost:
        
            return r12;
         */
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        V remove(java.lang.Object r12, int r13) {
            /*
                r11 = this;
                r11.lock()
                com.google.common.cache.LocalCache<K, V> r0 = r11.map     // Catch: java.lang.Throwable -> L78
                com.google.common.base.k r0 = r0.p     // Catch: java.lang.Throwable -> L78
                long r0 = r0.a()     // Catch: java.lang.Throwable -> L78
                r11.preWriteCleanup(r0)     // Catch: java.lang.Throwable -> L78
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.d<K, V>> r0 = r11.table     // Catch: java.lang.Throwable -> L78
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L78
                int r1 = r1 + (-1)
                r1 = r1 & r13
                java.lang.Object r2 = r0.get(r1)     // Catch: java.lang.Throwable -> L78
                r4 = r2
                com.google.common.cache.d r4 = (com.google.common.cache.d) r4     // Catch: java.lang.Throwable -> L78
                r5 = r4
            L1f:
                r2 = 0
                if (r5 == 0) goto L6c
                java.lang.Object r6 = r5.getKey()     // Catch: java.lang.Throwable -> L78
                int r3 = r5.getHash()     // Catch: java.lang.Throwable -> L78
                if (r3 != r13) goto L73
                if (r6 == 0) goto L73
                com.google.common.cache.LocalCache<K, V> r3 = r11.map     // Catch: java.lang.Throwable -> L78
                com.google.common.base.Equivalence<java.lang.Object> r3 = r3.e     // Catch: java.lang.Throwable -> L78
                boolean r3 = r3.equivalent(r12, r6)     // Catch: java.lang.Throwable -> L78
                if (r3 == 0) goto L73
                com.google.common.cache.LocalCache$s r9 = r5.getValueReference()     // Catch: java.lang.Throwable -> L78
                java.lang.Object r12 = r9.get()     // Catch: java.lang.Throwable -> L78
                if (r12 == 0) goto L46
                com.google.common.cache.RemovalCause r2 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L78
            L44:
                r10 = r2
                goto L4f
            L46:
                boolean r3 = r9.isActive()     // Catch: java.lang.Throwable -> L78
                if (r3 == 0) goto L6c
                com.google.common.cache.RemovalCause r2 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L78
                goto L44
            L4f:
                int r2 = r11.modCount     // Catch: java.lang.Throwable -> L78
                int r2 = r2 + 1
                r11.modCount = r2     // Catch: java.lang.Throwable -> L78
                r3 = r11
                r7 = r13
                r8 = r12
                com.google.common.cache.d r13 = r3.removeValueFromChain(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L78
                int r2 = r11.count     // Catch: java.lang.Throwable -> L78
                int r2 = r2 + (-1)
                r0.set(r1, r13)     // Catch: java.lang.Throwable -> L78
                r11.count = r2     // Catch: java.lang.Throwable -> L78
                r11.unlock()
                r11.postWriteCleanup()
                return r12
            L6c:
                r11.unlock()
                r11.postWriteCleanup()
                return r2
            L73:
                com.google.common.cache.d r5 = r5.getNext()     // Catch: java.lang.Throwable -> L78
                goto L1f
            L78:
                r12 = move-exception
                r11.unlock()
                r11.postWriteCleanup()
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.remove(java.lang.Object, int):java.lang.Object");
        }

        @GuardedBy("this")
        void removeCollectedEntry(com.google.common.cache.d<K, V> dVar) {
            enqueueNotification(dVar.getKey(), dVar.getHash(), dVar.getValueReference().get(), dVar.getValueReference().d(), RemovalCause.COLLECTED);
            this.writeQueue.remove(dVar);
            this.accessQueue.remove(dVar);
        }

        @GuardedBy("this")
        boolean removeEntry(com.google.common.cache.d<K, V> dVar, int i, RemovalCause removalCause) {
            AtomicReferenceArray<com.google.common.cache.d<K, V>> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            com.google.common.cache.d<K, V> dVar2 = atomicReferenceArray.get(length);
            for (com.google.common.cache.d<K, V> next = dVar2; next != null; next = next.getNext()) {
                if (next == dVar) {
                    this.modCount++;
                    com.google.common.cache.d<K, V> dVarRemoveValueFromChain = removeValueFromChain(dVar2, next, next.getKey(), i, next.getValueReference().get(), next.getValueReference(), removalCause);
                    int i2 = this.count - 1;
                    atomicReferenceArray.set(length, dVarRemoveValueFromChain);
                    this.count = i2;
                    return true;
                }
            }
            return false;
        }

        @NullableDecl
        @GuardedBy("this")
        com.google.common.cache.d<K, V> removeEntryFromChain(com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2) {
            int i = this.count;
            com.google.common.cache.d<K, V> next = dVar2.getNext();
            while (dVar != dVar2) {
                com.google.common.cache.d<K, V> dVarCopyEntry = copyEntry(dVar, next);
                if (dVarCopyEntry != null) {
                    next = dVarCopyEntry;
                } else {
                    removeCollectedEntry(dVar);
                    i--;
                }
                dVar = dVar.getNext();
            }
            this.count = i;
            return next;
        }

        boolean removeLoadingValue(K k, int i, k<K, V> kVar) {
            lock();
            try {
                AtomicReferenceArray<com.google.common.cache.d<K, V>> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.cache.d<K, V> dVar = atomicReferenceArray.get(length);
                com.google.common.cache.d<K, V> next = dVar;
                while (true) {
                    if (next == null) {
                        break;
                    }
                    K key = next.getKey();
                    if (next.getHash() != i || key == null || !this.map.e.equivalent(k, key)) {
                        next = next.getNext();
                    } else if (next.getValueReference() == kVar) {
                        if (kVar.isActive()) {
                            next.setValueReference(kVar.i());
                        } else {
                            atomicReferenceArray.set(length, removeEntryFromChain(dVar, next));
                        }
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
                postWriteCleanup();
            }
        }

        @NullableDecl
        @GuardedBy("this")
        com.google.common.cache.d<K, V> removeValueFromChain(com.google.common.cache.d<K, V> dVar, com.google.common.cache.d<K, V> dVar2, @NullableDecl K k, int i, V v, s<K, V> sVar, RemovalCause removalCause) {
            enqueueNotification(k, i, v, sVar.d(), removalCause);
            this.writeQueue.remove(dVar2);
            this.accessQueue.remove(dVar2);
            if (!sVar.b()) {
                return removeEntryFromChain(dVar, dVar2);
            }
            sVar.c(null);
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x006f, code lost:
        
            return false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        boolean replace(K r18, int r19, V r20, V r21) {
            /*
                r17 = this;
                r9 = r17
                r0 = r19
                r17.lock()
                com.google.common.cache.LocalCache<K, V> r1 = r9.map     // Catch: java.lang.Throwable -> Lb5
                com.google.common.base.k r1 = r1.p     // Catch: java.lang.Throwable -> Lb5
                long r7 = r1.a()     // Catch: java.lang.Throwable -> Lb5
                r9.preWriteCleanup(r7)     // Catch: java.lang.Throwable -> Lb5
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.d<K, V>> r10 = r9.table     // Catch: java.lang.Throwable -> Lb5
                int r1 = r10.length()     // Catch: java.lang.Throwable -> Lb5
                r11 = 1
                int r1 = r1 - r11
                r12 = r0 & r1
                java.lang.Object r1 = r10.get(r12)     // Catch: java.lang.Throwable -> Lb5
                r2 = r1
                com.google.common.cache.d r2 = (com.google.common.cache.d) r2     // Catch: java.lang.Throwable -> Lb5
                r13 = r2
            L24:
                r14 = 0
                if (r13 == 0) goto L69
                java.lang.Object r4 = r13.getKey()     // Catch: java.lang.Throwable -> Lb5
                int r1 = r13.getHash()     // Catch: java.lang.Throwable -> Lb5
                if (r1 != r0) goto Lab
                if (r4 == 0) goto Lab
                com.google.common.cache.LocalCache<K, V> r1 = r9.map     // Catch: java.lang.Throwable -> Lb5
                com.google.common.base.Equivalence<java.lang.Object> r1 = r1.e     // Catch: java.lang.Throwable -> Lb5
                r15 = r18
                boolean r1 = r1.equivalent(r15, r4)     // Catch: java.lang.Throwable -> Lb5
                if (r1 == 0) goto Lad
                com.google.common.cache.LocalCache$s r16 = r13.getValueReference()     // Catch: java.lang.Throwable -> Lb5
                java.lang.Object r6 = r16.get()     // Catch: java.lang.Throwable -> Lb5
                if (r6 != 0) goto L70
                boolean r1 = r16.isActive()     // Catch: java.lang.Throwable -> Lb5
                if (r1 == 0) goto L69
                int r1 = r9.modCount     // Catch: java.lang.Throwable -> Lb5
                int r1 = r1 + r11
                r9.modCount = r1     // Catch: java.lang.Throwable -> Lb5
                com.google.common.cache.RemovalCause r8 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> Lb5
                r1 = r17
                r3 = r13
                r5 = r19
                r7 = r16
                com.google.common.cache.d r0 = r1.removeValueFromChain(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> Lb5
                int r1 = r9.count     // Catch: java.lang.Throwable -> Lb5
                int r1 = r1 - r11
                r10.set(r12, r0)     // Catch: java.lang.Throwable -> Lb5
                r9.count = r1     // Catch: java.lang.Throwable -> Lb5
            L69:
                r17.unlock()
                r17.postWriteCleanup()
                return r14
            L70:
                com.google.common.cache.LocalCache<K, V> r1 = r9.map     // Catch: java.lang.Throwable -> Lb5
                com.google.common.base.Equivalence<java.lang.Object> r1 = r1.f     // Catch: java.lang.Throwable -> Lb5
                r3 = r20
                boolean r1 = r1.equivalent(r3, r6)     // Catch: java.lang.Throwable -> Lb5
                if (r1 == 0) goto La7
                int r1 = r9.modCount     // Catch: java.lang.Throwable -> Lb5
                int r1 = r1 + r11
                r9.modCount = r1     // Catch: java.lang.Throwable -> Lb5
                int r5 = r16.d()     // Catch: java.lang.Throwable -> Lb5
                com.google.common.cache.RemovalCause r10 = com.google.common.cache.RemovalCause.REPLACED     // Catch: java.lang.Throwable -> Lb5
                r1 = r17
                r2 = r18
                r3 = r19
                r4 = r6
                r6 = r10
                r1.enqueueNotification(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Lb5
                r1 = r17
                r2 = r13
                r3 = r18
                r4 = r21
                r5 = r7
                r1.setValue(r2, r3, r4, r5)     // Catch: java.lang.Throwable -> Lb5
                r9.evictEntries(r13)     // Catch: java.lang.Throwable -> Lb5
                r17.unlock()
                r17.postWriteCleanup()
                return r11
            La7:
                r9.recordLockedRead(r13, r7)     // Catch: java.lang.Throwable -> Lb5
                goto L69
            Lab:
                r15 = r18
            Lad:
                r3 = r20
                com.google.common.cache.d r13 = r13.getNext()     // Catch: java.lang.Throwable -> Lb5
                goto L24
            Lb5:
                r0 = move-exception
                r17.unlock()
                r17.postWriteCleanup()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.replace(java.lang.Object, int, java.lang.Object, java.lang.Object):boolean");
        }

        void runLockedCleanup(long j) {
            if (tryLock()) {
                try {
                    drainReferenceQueues();
                    expireEntries(j);
                    this.readCount.set(0);
                } finally {
                    unlock();
                }
            }
        }

        void runUnlockedCleanup() {
            if (isHeldByCurrentThread()) {
                return;
            }
            this.map.z();
        }

        V scheduleRefresh(com.google.common.cache.d<K, V> dVar, K k, int i, V v, long j, CacheLoader<? super K, V> cacheLoader) {
            V vRefresh;
            return (!this.map.H() || j - dVar.getWriteTime() <= this.map.m || dVar.getValueReference().b() || (vRefresh = refresh(k, i, cacheLoader, true)) == null) ? v : vRefresh;
        }

        @GuardedBy("this")
        void setValue(com.google.common.cache.d<K, V> dVar, K k, V v, long j) {
            s<K, V> valueReference = dVar.getValueReference();
            int iWeigh = this.map.j.weigh(k, v);
            nz2.w(iWeigh >= 0, "Weights must be non-negative");
            dVar.setValueReference(this.map.h.referenceValue(this, dVar, v, iWeigh));
            recordWrite(dVar, iWeigh, j);
            valueReference.c(v);
        }

        boolean storeLoadedValue(K k, int i, k<K, V> kVar, V v) {
            lock();
            try {
                long jA = this.map.p.a();
                preWriteCleanup(jA);
                int i2 = this.count + 1;
                if (i2 > this.threshold) {
                    expand();
                    i2 = this.count + 1;
                }
                int i3 = i2;
                AtomicReferenceArray<com.google.common.cache.d<K, V>> atomicReferenceArray = this.table;
                int length = i & (atomicReferenceArray.length() - 1);
                com.google.common.cache.d<K, V> dVar = atomicReferenceArray.get(length);
                com.google.common.cache.d<K, V> next = dVar;
                while (true) {
                    if (next == null) {
                        this.modCount++;
                        com.google.common.cache.d<K, V> dVarNewEntry = newEntry(k, i, dVar);
                        setValue(dVarNewEntry, k, v, jA);
                        atomicReferenceArray.set(length, dVarNewEntry);
                        this.count = i3;
                        evictEntries(dVarNewEntry);
                        break;
                    }
                    K key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.e.equivalent(k, key)) {
                        s<K, V> valueReference = next.getValueReference();
                        V v2 = valueReference.get();
                        if (kVar != valueReference && (v2 != null || valueReference == LocalCache.x)) {
                            enqueueNotification(k, i, v, 0, RemovalCause.REPLACED);
                            unlock();
                            postWriteCleanup();
                            return false;
                        }
                        this.modCount++;
                        if (kVar.isActive()) {
                            enqueueNotification(k, i, v2, kVar.d(), v2 == null ? RemovalCause.COLLECTED : RemovalCause.REPLACED);
                            i3--;
                        }
                        setValue(next, k, v, jA);
                        this.count = i3;
                        evictEntries(next);
                    } else {
                        next = next.getNext();
                    }
                }
                return true;
            } finally {
                unlock();
                postWriteCleanup();
            }
        }

        void tryDrainReferenceQueues() {
            if (tryLock()) {
                try {
                    drainReferenceQueues();
                } finally {
                    unlock();
                }
            }
        }

        void tryExpireEntries(long j) {
            if (tryLock()) {
                try {
                    expireEntries(j);
                } finally {
                    unlock();
                }
            }
        }

        V waitForLoadingValue(com.google.common.cache.d<K, V> dVar, K k, s<K, V> sVar) throws ExecutionException {
            if (!sVar.b()) {
                throw new AssertionError();
            }
            nz2.z(!Thread.holdsLock(dVar), "Recursive load of: %s", k);
            try {
                V vF = sVar.f();
                if (vF != null) {
                    recordRead(dVar, this.map.p.a());
                    return vF;
                }
                String strValueOf = String.valueOf(k);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 35);
                sb.append("CacheLoader returned null for key ");
                sb.append(strValueOf);
                sb.append(".");
                throw new CacheLoader.InvalidCacheLoadException(sb.toString());
            } finally {
                this.statsCounter.b(1);
            }
        }

        @NullableDecl
        V get(Object obj, int i) {
            try {
                if (this.count != 0) {
                    long jA = this.map.p.a();
                    com.google.common.cache.d<K, V> liveEntry = getLiveEntry(obj, i, jA);
                    if (liveEntry == null) {
                        return null;
                    }
                    V v = liveEntry.getValueReference().get();
                    if (v != null) {
                        recordRead(liveEntry, jA);
                        return scheduleRefresh(liveEntry, liveEntry.getKey(), i, v, jA, this.map.s);
                    }
                    tryDrainReferenceQueues();
                }
                return null;
            } finally {
                postReadCleanup();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        
            r10 = r6.getValueReference();
            r9 = r10.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
        
            if (r12.map.f.equivalent(r15, r9) == false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
        
            r13 = com.google.common.cache.RemovalCause.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
        
            if (r9 != null) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
        
            if (r10.isActive() == false) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
        
            r13 = com.google.common.cache.RemovalCause.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
        
            r12.modCount++;
            r14 = removeValueFromChain(r5, r6, r7, r14, r9, r10, r13);
            r15 = r12.count - 1;
            r0.set(r1, r14);
            r12.count = r15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
        
            if (r13 != com.google.common.cache.RemovalCause.EXPLICIT) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0070, code lost:
        
            r2 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
        
            return r2;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        boolean remove(java.lang.Object r13, int r14, java.lang.Object r15) {
            /*
                r12 = this;
                r12.lock()
                com.google.common.cache.LocalCache<K, V> r0 = r12.map     // Catch: java.lang.Throwable -> L84
                com.google.common.base.k r0 = r0.p     // Catch: java.lang.Throwable -> L84
                long r0 = r0.a()     // Catch: java.lang.Throwable -> L84
                r12.preWriteCleanup(r0)     // Catch: java.lang.Throwable -> L84
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.d<K, V>> r0 = r12.table     // Catch: java.lang.Throwable -> L84
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L84
                r2 = 1
                int r1 = r1 - r2
                r1 = r1 & r14
                java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L84
                r5 = r3
                com.google.common.cache.d r5 = (com.google.common.cache.d) r5     // Catch: java.lang.Throwable -> L84
                r6 = r5
            L1f:
                r3 = 0
                if (r6 == 0) goto L78
                java.lang.Object r7 = r6.getKey()     // Catch: java.lang.Throwable -> L84
                int r4 = r6.getHash()     // Catch: java.lang.Throwable -> L84
                if (r4 != r14) goto L7f
                if (r7 == 0) goto L7f
                com.google.common.cache.LocalCache<K, V> r4 = r12.map     // Catch: java.lang.Throwable -> L84
                com.google.common.base.Equivalence<java.lang.Object> r4 = r4.e     // Catch: java.lang.Throwable -> L84
                boolean r4 = r4.equivalent(r13, r7)     // Catch: java.lang.Throwable -> L84
                if (r4 == 0) goto L7f
                com.google.common.cache.LocalCache$s r10 = r6.getValueReference()     // Catch: java.lang.Throwable -> L84
                java.lang.Object r9 = r10.get()     // Catch: java.lang.Throwable -> L84
                com.google.common.cache.LocalCache<K, V> r13 = r12.map     // Catch: java.lang.Throwable -> L84
                com.google.common.base.Equivalence<java.lang.Object> r13 = r13.f     // Catch: java.lang.Throwable -> L84
                boolean r13 = r13.equivalent(r15, r9)     // Catch: java.lang.Throwable -> L84
                if (r13 == 0) goto L4d
                com.google.common.cache.RemovalCause r13 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L84
                goto L57
            L4d:
                if (r9 != 0) goto L78
                boolean r13 = r10.isActive()     // Catch: java.lang.Throwable -> L84
                if (r13 == 0) goto L78
                com.google.common.cache.RemovalCause r13 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L84
            L57:
                int r15 = r12.modCount     // Catch: java.lang.Throwable -> L84
                int r15 = r15 + r2
                r12.modCount = r15     // Catch: java.lang.Throwable -> L84
                r4 = r12
                r8 = r14
                r11 = r13
                com.google.common.cache.d r14 = r4.removeValueFromChain(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L84
                int r15 = r12.count     // Catch: java.lang.Throwable -> L84
                int r15 = r15 - r2
                r0.set(r1, r14)     // Catch: java.lang.Throwable -> L84
                r12.count = r15     // Catch: java.lang.Throwable -> L84
                com.google.common.cache.RemovalCause r14 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L84
                if (r13 != r14) goto L70
                goto L71
            L70:
                r2 = 0
            L71:
                r12.unlock()
                r12.postWriteCleanup()
                return r2
            L78:
                r12.unlock()
                r12.postWriteCleanup()
                return r3
            L7f:
                com.google.common.cache.d r6 = r6.getNext()     // Catch: java.lang.Throwable -> L84
                goto L1f
            L84:
                r13 = move-exception
                r12.unlock()
                r12.postWriteCleanup()
                throw r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.remove(java.lang.Object, int, java.lang.Object):boolean");
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0072, code lost:
        
            return null;
         */
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        V replace(K r18, int r19, V r20) {
            /*
                r17 = this;
                r9 = r17
                r0 = r19
                r17.lock()
                com.google.common.cache.LocalCache<K, V> r1 = r9.map     // Catch: java.lang.Throwable -> La7
                com.google.common.base.k r1 = r1.p     // Catch: java.lang.Throwable -> La7
                long r7 = r1.a()     // Catch: java.lang.Throwable -> La7
                r9.preWriteCleanup(r7)     // Catch: java.lang.Throwable -> La7
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.d<K, V>> r10 = r9.table     // Catch: java.lang.Throwable -> La7
                int r1 = r10.length()     // Catch: java.lang.Throwable -> La7
                int r1 = r1 + (-1)
                r11 = r0 & r1
                java.lang.Object r1 = r10.get(r11)     // Catch: java.lang.Throwable -> La7
                r2 = r1
                com.google.common.cache.d r2 = (com.google.common.cache.d) r2     // Catch: java.lang.Throwable -> La7
                r12 = r2
            L24:
                r13 = 0
                if (r12 == 0) goto L6c
                java.lang.Object r4 = r12.getKey()     // Catch: java.lang.Throwable -> La7
                int r1 = r12.getHash()     // Catch: java.lang.Throwable -> La7
                if (r1 != r0) goto L9f
                if (r4 == 0) goto L9f
                com.google.common.cache.LocalCache<K, V> r1 = r9.map     // Catch: java.lang.Throwable -> La7
                com.google.common.base.Equivalence<java.lang.Object> r1 = r1.e     // Catch: java.lang.Throwable -> La7
                r14 = r18
                boolean r1 = r1.equivalent(r14, r4)     // Catch: java.lang.Throwable -> La7
                if (r1 == 0) goto La1
                com.google.common.cache.LocalCache$s r15 = r12.getValueReference()     // Catch: java.lang.Throwable -> La7
                java.lang.Object r16 = r15.get()     // Catch: java.lang.Throwable -> La7
                if (r16 != 0) goto L73
                boolean r1 = r15.isActive()     // Catch: java.lang.Throwable -> La7
                if (r1 == 0) goto L6c
                int r1 = r9.modCount     // Catch: java.lang.Throwable -> La7
                int r1 = r1 + 1
                r9.modCount = r1     // Catch: java.lang.Throwable -> La7
                com.google.common.cache.RemovalCause r8 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> La7
                r1 = r17
                r3 = r12
                r5 = r19
                r6 = r16
                r7 = r15
                com.google.common.cache.d r0 = r1.removeValueFromChain(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> La7
                int r1 = r9.count     // Catch: java.lang.Throwable -> La7
                int r1 = r1 + (-1)
                r10.set(r11, r0)     // Catch: java.lang.Throwable -> La7
                r9.count = r1     // Catch: java.lang.Throwable -> La7
            L6c:
                r17.unlock()
                r17.postWriteCleanup()
                return r13
            L73:
                int r1 = r9.modCount     // Catch: java.lang.Throwable -> La7
                int r1 = r1 + 1
                r9.modCount = r1     // Catch: java.lang.Throwable -> La7
                int r5 = r15.d()     // Catch: java.lang.Throwable -> La7
                com.google.common.cache.RemovalCause r6 = com.google.common.cache.RemovalCause.REPLACED     // Catch: java.lang.Throwable -> La7
                r1 = r17
                r2 = r18
                r3 = r19
                r4 = r16
                r1.enqueueNotification(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> La7
                r1 = r17
                r2 = r12
                r3 = r18
                r4 = r20
                r5 = r7
                r1.setValue(r2, r3, r4, r5)     // Catch: java.lang.Throwable -> La7
                r9.evictEntries(r12)     // Catch: java.lang.Throwable -> La7
                r17.unlock()
                r17.postWriteCleanup()
                return r16
            L9f:
                r14 = r18
            La1:
                com.google.common.cache.d r12 = r12.getNext()     // Catch: java.lang.Throwable -> La7
                goto L24
            La7:
                r0 = move-exception
                r17.unlock()
                r17.postWriteCleanup()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.replace(java.lang.Object, int, java.lang.Object):java.lang.Object");
        }
    }
}
