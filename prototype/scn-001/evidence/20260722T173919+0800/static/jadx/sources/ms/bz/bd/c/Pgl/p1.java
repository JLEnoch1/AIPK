package ms.bz.bd.c.Pgl;

/* JADX INFO: loaded from: classes5.dex */
public final class p1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile p1 f24345b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f24346a = null;

    private p1() {
    }

    public static p1 a() {
        if (f24345b == null) {
            synchronized (p1.class) {
                if (f24345b == null) {
                    f24345b = new p1();
                }
            }
        }
        return f24345b;
    }

    public final synchronized Throwable b() {
        return this.f24346a;
    }
}
