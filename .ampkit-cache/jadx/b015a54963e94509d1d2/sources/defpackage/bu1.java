package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
class bu1<T> implements g23<Set<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Set<T> f2266b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Set<g23<T>> f2265a = Collections.newSetFromMap(new ConcurrentHashMap());

    bu1(Collection<g23<T>> collection) {
        this.f2265a.addAll(collection);
    }

    static bu1<?> b(Collection<g23<?>> collection) {
        return new bu1<>((Set) collection);
    }

    private synchronized void d() {
        Iterator<g23<T>> it = this.f2265a.iterator();
        while (it.hasNext()) {
            this.f2266b.add(it.next().get());
        }
        this.f2265a = null;
    }

    synchronized void a(g23<T> g23Var) {
        if (this.f2266b == null) {
            this.f2265a.add(g23Var);
        } else {
            this.f2266b.add(g23Var.get());
        }
    }

    @Override // defpackage.g23
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set<T> get() {
        if (this.f2266b == null) {
            synchronized (this) {
                if (this.f2266b == null) {
                    this.f2266b = Collections.newSetFromMap(new ConcurrentHashMap());
                    d();
                }
            }
        }
        return Collections.unmodifiableSet(this.f2266b);
    }
}
