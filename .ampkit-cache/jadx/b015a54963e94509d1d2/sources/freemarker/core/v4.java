package freemarker.core;

/* JADX INFO: loaded from: classes5.dex */
public class v4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f21172a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21173b;

    public v4(int i) {
        if (i != 0 && i != 1 && i != 2) {
            throw new IllegalArgumentException();
        }
        this.f21173b = i;
    }

    private Environment c() {
        Environment environmentF2 = Environment.f2();
        if (environmentF2 != null) {
            return environmentF2;
        }
        throw new IllegalStateException("No current environment");
    }

    private Configurable d(Environment environment) throws Error {
        int i = this.f21173b;
        if (i == 0) {
            return environment;
        }
        if (i == 1) {
            return environment.a0();
        }
        if (i == 2) {
            return environment.a0().a0();
        }
        throw new BugException();
    }

    protected Object a() {
        return null;
    }

    public final Object b() {
        return d(c()).C(this.f21172a, this);
    }
}
