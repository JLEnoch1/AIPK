package defpackage;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public class rh1<K, T> implements ph1<K, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<K, Reference<T>> f25917a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReentrantLock f25918b = new ReentrantLock();

    @Override // defpackage.ph1
    public void a(Iterable<K> iterable) {
        this.f25918b.lock();
        try {
            Iterator<K> it = iterable.iterator();
            while (it.hasNext()) {
                this.f25917a.remove(it.next());
            }
        } finally {
            this.f25918b.unlock();
        }
    }

    @Override // defpackage.ph1
    public void b(K k, T t) {
        this.f25917a.put(k, new WeakReference(t));
    }

    @Override // defpackage.ph1
    public T c(K k) {
        Reference<T> reference = this.f25917a.get(k);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // defpackage.ph1
    public void clear() {
        this.f25918b.lock();
        try {
            this.f25917a.clear();
        } finally {
            this.f25918b.unlock();
        }
    }

    @Override // defpackage.ph1
    public void d(int i) {
    }

    @Override // defpackage.ph1
    public boolean e(K k, T t) {
        this.f25918b.lock();
        try {
            if (get(k) != t || t == null) {
                this.f25918b.unlock();
                return false;
            }
            remove(k);
            this.f25918b.unlock();
            return true;
        } catch (Throwable th) {
            this.f25918b.unlock();
            throw th;
        }
    }

    @Override // defpackage.ph1
    public T get(K k) {
        this.f25918b.lock();
        try {
            Reference<T> reference = this.f25917a.get(k);
            if (reference != null) {
                return reference.get();
            }
            return null;
        } finally {
            this.f25918b.unlock();
        }
    }

    @Override // defpackage.ph1
    public void lock() {
        this.f25918b.lock();
    }

    @Override // defpackage.ph1
    public void put(K k, T t) {
        this.f25918b.lock();
        try {
            this.f25917a.put(k, new WeakReference(t));
        } finally {
            this.f25918b.unlock();
        }
    }

    @Override // defpackage.ph1
    public void remove(K k) {
        this.f25918b.lock();
        try {
            this.f25917a.remove(k);
        } finally {
            this.f25918b.unlock();
        }
    }

    @Override // defpackage.ph1
    public void unlock() {
        this.f25918b.unlock();
    }
}
