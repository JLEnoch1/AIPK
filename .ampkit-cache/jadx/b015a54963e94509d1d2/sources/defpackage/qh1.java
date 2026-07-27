package defpackage;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public class qh1<T> implements ph1<Long, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final yz1<Reference<T>> f25576a = new yz1<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReentrantLock f25577b = new ReentrantLock();

    @Override // defpackage.ph1
    public void a(Iterable<Long> iterable) {
        this.f25577b.lock();
        try {
            Iterator<Long> it = iterable.iterator();
            while (it.hasNext()) {
                this.f25576a.d(it.next().longValue());
            }
        } finally {
            this.f25577b.unlock();
        }
    }

    @Override // defpackage.ph1
    public void clear() {
        this.f25577b.lock();
        try {
            this.f25576a.a();
        } finally {
            this.f25577b.unlock();
        }
    }

    @Override // defpackage.ph1
    public void d(int i) {
        this.f25576a.e(i);
    }

    @Override // defpackage.ph1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean e(Long l, T t) {
        this.f25577b.lock();
        try {
            if (get(l) != t || t == null) {
                this.f25577b.unlock();
                return false;
            }
            remove(l);
            this.f25577b.unlock();
            return true;
        } catch (Throwable th) {
            this.f25577b.unlock();
            throw th;
        }
    }

    @Override // defpackage.ph1
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public T get(Long l) {
        return h(l.longValue());
    }

    public T h(long j) {
        this.f25577b.lock();
        try {
            Reference<T> referenceB = this.f25576a.b(j);
            if (referenceB != null) {
                return referenceB.get();
            }
            return null;
        } finally {
            this.f25577b.unlock();
        }
    }

    public T i(long j) {
        Reference<T> referenceB = this.f25576a.b(j);
        if (referenceB != null) {
            return referenceB.get();
        }
        return null;
    }

    @Override // defpackage.ph1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public T c(Long l) {
        return i(l.longValue());
    }

    @Override // defpackage.ph1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void put(Long l, T t) {
        l(l.longValue(), t);
    }

    public void l(long j, T t) {
        this.f25577b.lock();
        try {
            this.f25576a.c(j, new WeakReference(t));
        } finally {
            this.f25577b.unlock();
        }
    }

    @Override // defpackage.ph1
    public void lock() {
        this.f25577b.lock();
    }

    public void m(long j, T t) {
        this.f25576a.c(j, new WeakReference(t));
    }

    @Override // defpackage.ph1
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void b(Long l, T t) {
        m(l.longValue(), t);
    }

    @Override // defpackage.ph1
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void remove(Long l) {
        this.f25577b.lock();
        try {
            this.f25576a.d(l.longValue());
        } finally {
            this.f25577b.unlock();
        }
    }

    @Override // defpackage.ph1
    public void unlock() {
        this.f25577b.unlock();
    }
}
