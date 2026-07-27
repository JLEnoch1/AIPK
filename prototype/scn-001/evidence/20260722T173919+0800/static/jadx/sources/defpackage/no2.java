package defpackage;

import androidx.annotation.GuardedBy;

/* JADX INFO: loaded from: classes4.dex */
class no2<T> implements g23<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final jh0<Object> f24615c = lo2.b();
    private static final g23<Object> d = mo2.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    private jh0<T> f24616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile g23<T> f24617b;

    private no2(jh0<T> jh0Var, g23<T> g23Var) {
        this.f24616a = jh0Var;
        this.f24617b = g23Var;
    }

    static <T> no2<T> a() {
        return new no2<>(f24615c, d);
    }

    static /* synthetic */ void b(g23 g23Var) {
    }

    static /* synthetic */ Object c() {
        return null;
    }

    void d(g23<T> g23Var) {
        jh0<T> jh0Var;
        if (this.f24617b != d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            jh0Var = this.f24616a;
            this.f24616a = null;
            this.f24617b = g23Var;
        }
        jh0Var.a(g23Var);
    }

    @Override // defpackage.g23
    public T get() {
        return this.f24617b.get();
    }
}
