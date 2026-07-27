package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class z21 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f28597a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile d f28598b = null;

    public interface b {
    }

    private static final class c implements b {
        private c() {
        }
    }

    public interface d {
        void a(String str);

        void b();

        boolean isTracing();
    }

    private z21() {
    }

    public static void a(String str) {
        c().a(str);
    }

    public static void b() {
        c().b();
    }

    private static d c() {
        if (f28598b == null) {
            synchronized (z21.class) {
                if (f28598b == null) {
                    f28598b = new ye0();
                }
            }
        }
        return f28598b;
    }

    public static boolean d() {
        return c().isTracing();
    }
}
