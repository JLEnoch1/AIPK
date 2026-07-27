package com.facebook.common.references;

import defpackage.kz2;
import defpackage.p73;
import defpackage.su0;
import java.util.IdentityHashMap;
import java.util.Map;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public class SharedReference<T> {

    @GuardedBy
    private static final Map<Object, Integer> d = new IdentityHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy
    private T f9017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy
    private int f9018b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p73<T> f9019c;

    public static class NullReferenceException extends RuntimeException {
        public NullReferenceException() {
            super("Null shared reference");
        }
    }

    public SharedReference(T t, p73<T> p73Var) {
        this.f9017a = (T) kz2.g(t);
        this.f9019c = (p73) kz2.g(p73Var);
        a(t);
    }

    private static void a(Object obj) {
        Map<Object, Integer> map = d;
        synchronized (map) {
            Integer num = map.get(obj);
            if (num == null) {
                map.put(obj, 1);
            } else {
                map.put(obj, Integer.valueOf(num.intValue() + 1));
            }
        }
    }

    private synchronized int c() {
        int i;
        e();
        kz2.b(this.f9018b > 0);
        i = this.f9018b - 1;
        this.f9018b = i;
        return i;
    }

    private void e() {
        if (!h(this)) {
            throw new NullReferenceException();
        }
    }

    public static boolean h(SharedReference<?> sharedReference) {
        return sharedReference != null && sharedReference.g();
    }

    private static void i(Object obj) {
        Map<Object, Integer> map = d;
        synchronized (map) {
            Integer num = map.get(obj);
            if (num == null) {
                su0.y("SharedReference", "No entry in sLiveObjects for value of type %s", obj.getClass());
            } else if (num.intValue() == 1) {
                map.remove(obj);
            } else {
                map.put(obj, Integer.valueOf(num.intValue() - 1));
            }
        }
    }

    public synchronized void b() {
        e();
        this.f9018b++;
    }

    public void d() {
        T t;
        if (c() == 0) {
            synchronized (this) {
                t = this.f9017a;
                this.f9017a = null;
            }
            this.f9019c.release(t);
            i(t);
        }
    }

    public synchronized T f() {
        return this.f9017a;
    }

    public synchronized boolean g() {
        return this.f9018b > 0;
    }
}
