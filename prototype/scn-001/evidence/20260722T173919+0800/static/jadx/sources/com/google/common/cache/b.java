package com.google.common.cache;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.u;
import defpackage.es;
import defpackage.vr;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b<K, V> extends u implements vr<K, V> {
    protected b() {
    }

    @Override // defpackage.vr
    public ConcurrentMap<K, V> asMap() {
        return delegate().asMap();
    }

    @Override // defpackage.vr
    public void cleanUp() {
        delegate().cleanUp();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.u
    public abstract vr<K, V> delegate();

    @Override // defpackage.vr
    public V get(K k, Callable<? extends V> callable) throws ExecutionException {
        return delegate().get(k, callable);
    }

    @Override // defpackage.vr
    public ImmutableMap<K, V> getAllPresent(Iterable<? extends Object> iterable) {
        return delegate().getAllPresent(iterable);
    }

    @Override // defpackage.vr
    @CheckForNull
    public V getIfPresent(Object obj) {
        return delegate().getIfPresent(obj);
    }

    @Override // defpackage.vr
    public void invalidate(Object obj) {
        delegate().invalidate(obj);
    }

    @Override // defpackage.vr
    public void invalidateAll(Iterable<? extends Object> iterable) {
        delegate().invalidateAll(iterable);
    }

    @Override // defpackage.vr
    public void put(K k, V v) {
        delegate().put(k, v);
    }

    @Override // defpackage.vr
    public void putAll(Map<? extends K, ? extends V> map) {
        delegate().putAll(map);
    }

    @Override // defpackage.vr
    public long size() {
        return delegate().size();
    }

    @Override // defpackage.vr
    public es stats() {
        return delegate().stats();
    }

    @Override // defpackage.vr
    public void invalidateAll() {
        delegate().invalidateAll();
    }
}
