package defpackage;

import defpackage.hx;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class ay5 extends PhantomReference implements hx.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f1943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f1944b;

    /* synthetic */ ay5(Object obj, ReferenceQueue referenceQueue, Set set, Runnable runnable, iw5 iw5Var) {
        super(obj, referenceQueue);
        this.f1943a = set;
        this.f1944b = runnable;
    }

    @Override // hx.a
    public final void clean() {
        if (this.f1943a.remove(this)) {
            clear();
            this.f1944b.run();
        }
    }
}
