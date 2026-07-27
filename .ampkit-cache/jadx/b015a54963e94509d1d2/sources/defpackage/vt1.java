package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class vt1<T> implements g23<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f27205c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f27206a = f27205c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile g23<T> f27207b;

    public vt1(g23<T> g23Var) {
        this.f27207b = g23Var;
    }

    @Override // defpackage.g23
    public T get() {
        T t = (T) this.f27206a;
        Object obj = f27205c;
        if (t == obj) {
            synchronized (this) {
                t = (T) this.f27206a;
                if (t == obj) {
                    t = this.f27207b.get();
                    this.f27206a = t;
                    this.f27207b = null;
                }
            }
        }
        return t;
    }
}
