package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class rw3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rw3 f26019a = new rw3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal<rp0> f26020b = new ThreadLocal<>();

    private rw3() {
    }

    public final rp0 a() {
        return f26020b.get();
    }

    public final rp0 b() {
        ThreadLocal<rp0> threadLocal = f26020b;
        rp0 rp0Var = threadLocal.get();
        if (rp0Var != null) {
            return rp0Var;
        }
        rp0 rp0VarA = tp0.a();
        threadLocal.set(rp0VarA);
        return rp0VarA;
    }

    public final void c() {
        f26020b.set(null);
    }

    public final void d(rp0 rp0Var) {
        f26020b.set(rp0Var);
    }
}
