package com.netease.nimlib.o;

import android.util.LruCache;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<String, LruCache<Object, Object>> f15892b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f15893a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final r f15894a = new r();
    }

    private LruCache<Object, Object> b(Class cls) {
        String name = cls.getName();
        LruCache<Object, Object> lruCache = f15892b.get(name);
        if (lruCache != null) {
            return lruCache;
        }
        LruCache<Object, Object> lruCache2 = new LruCache<>(512);
        f15892b.put(name, lruCache2);
        return lruCache2;
    }

    public void a(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return;
        }
        synchronized (this.f15893a) {
            b(obj2.getClass()).put(obj, obj2);
        }
    }

    private r() {
        this.f15893a = new Object();
        f15892b = new HashMap();
    }

    public <T> T a(Class<T> cls, Object obj) {
        T t;
        if (obj == null || cls == null) {
            return null;
        }
        synchronized (this.f15893a) {
            t = (T) b(cls).get(obj);
        }
        return t;
    }

    public void a(Class cls) {
        if (cls == null) {
            return;
        }
        synchronized (this.f15893a) {
            b(cls).evictAll();
        }
    }

    public static r a() {
        return a.f15894a;
    }
}
