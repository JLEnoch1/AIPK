package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class rh5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile rh5 f25919a;

    private rh5() {
    }

    public static rh5 a() {
        if (f25919a == null) {
            synchronized (rh5.class) {
                if (f25919a == null) {
                    f25919a = new rh5();
                }
            }
        }
        return f25919a;
    }

    public rc5 b() {
        return null;
    }
}
