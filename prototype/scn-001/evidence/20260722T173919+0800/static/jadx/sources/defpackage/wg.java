package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes5.dex */
public abstract class wg<T> extends gn2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f27411a = AtomicReferenceFieldUpdater.newUpdater(wg.class, Object.class, "_consensus");
    private volatile /* synthetic */ Object _consensus = vg.f27085a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gn2
    public wg<?> a() {
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gn2
    public final Object c(Object obj) {
        Object objE = this._consensus;
        if (objE == vg.f27085a) {
            objE = e(i(obj));
        }
        d(obj, objE);
        return objE;
    }

    public abstract void d(T t, Object obj);

    public final Object e(Object obj) {
        Object obj2 = this._consensus;
        Object obj3 = vg.f27085a;
        return obj2 != obj3 ? obj2 : i0.a(f27411a, this, obj3, obj) ? obj : this._consensus;
    }

    public final Object f() {
        return this._consensus;
    }

    public long g() {
        return 0L;
    }

    public final boolean h() {
        return this._consensus != vg.f27085a;
    }

    public abstract Object i(T t);
}
