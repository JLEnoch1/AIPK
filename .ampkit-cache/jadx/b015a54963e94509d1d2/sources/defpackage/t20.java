package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class t20<T> implements nh3<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<nh3<T>> f26368a;

    public t20(nh3<? extends T> nh3Var) {
        pn1.f(nh3Var, "sequence");
        this.f26368a = new AtomicReference<>(nh3Var);
    }

    @Override // defpackage.nh3
    public Iterator<T> iterator() {
        nh3<T> andSet = this.f26368a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
