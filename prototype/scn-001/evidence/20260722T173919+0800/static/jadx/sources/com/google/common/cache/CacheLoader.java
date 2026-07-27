package com.google.common.cache;

import com.google.common.util.concurrent.f;
import com.google.errorprone.annotations.CheckReturnValue;
import defpackage.dr3;
import defpackage.gv1;
import defpackage.hv1;
import defpackage.nz2;
import defpackage.o31;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CacheLoader<K, V> {

    private static final class FunctionToCacheLoader<K, V> extends CacheLoader<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final o31<K, V> computingFunction;

        public FunctionToCacheLoader(o31<K, V> o31Var) {
            this.computingFunction = (o31) nz2.p(o31Var);
        }

        @Override // com.google.common.cache.CacheLoader
        public V load(K k) {
            return this.computingFunction.apply((K) nz2.p(k));
        }
    }

    public static final class InvalidCacheLoadException extends RuntimeException {
        public InvalidCacheLoadException(String str) {
            super(str);
        }
    }

    private static final class SupplierToCacheLoader<V> extends CacheLoader<Object, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final dr3<V> computingSupplier;

        public SupplierToCacheLoader(dr3<V> dr3Var) {
            this.computingSupplier = (dr3) nz2.p(dr3Var);
        }

        @Override // com.google.common.cache.CacheLoader
        public V load(Object obj) {
            nz2.p(obj);
            return this.computingSupplier.get();
        }
    }

    public static final class UnsupportedLoadingOperationException extends UnsupportedOperationException {
        UnsupportedLoadingOperationException() {
        }
    }

    class a extends CacheLoader<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Executor f11044b;

        /* JADX INFO: renamed from: com.google.common.cache.CacheLoader$a$a, reason: collision with other inner class name */
        class CallableC0453a implements Callable<V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f11045a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f11046b;

            CallableC0453a(Object obj, Object obj2) {
                this.f11045a = obj;
                this.f11046b = obj2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public V call() throws Exception {
                return CacheLoader.this.reload(this.f11045a, this.f11046b).get();
            }
        }

        a(Executor executor) {
            this.f11044b = executor;
        }

        @Override // com.google.common.cache.CacheLoader
        public V load(K k) throws Exception {
            return (V) CacheLoader.this.load(k);
        }

        @Override // com.google.common.cache.CacheLoader
        public Map<K, V> loadAll(Iterable<? extends K> iterable) throws Exception {
            return CacheLoader.this.loadAll(iterable);
        }

        @Override // com.google.common.cache.CacheLoader
        public gv1<V> reload(K k, V v) throws Exception {
            hv1 hv1VarA = hv1.a(new CallableC0453a(k, v));
            this.f11044b.execute(hv1VarA);
            return hv1VarA;
        }
    }

    protected CacheLoader() {
    }

    @CheckReturnValue
    public static <K, V> CacheLoader<K, V> asyncReloading(CacheLoader<K, V> cacheLoader, Executor executor) {
        nz2.p(cacheLoader);
        nz2.p(executor);
        return cacheLoader.new a(executor);
    }

    @CheckReturnValue
    public static <K, V> CacheLoader<K, V> from(o31<K, V> o31Var) {
        return new FunctionToCacheLoader(o31Var);
    }

    public abstract V load(K k) throws Exception;

    public Map<K, V> loadAll(Iterable<? extends K> iterable) throws Exception {
        throw new UnsupportedLoadingOperationException();
    }

    public gv1<V> reload(K k, V v) throws Exception {
        nz2.p(k);
        nz2.p(v);
        return f.c(load(k));
    }

    @CheckReturnValue
    public static <V> CacheLoader<Object, V> from(dr3<V> dr3Var) {
        return new SupplierToCacheLoader(dr3Var);
    }
}
