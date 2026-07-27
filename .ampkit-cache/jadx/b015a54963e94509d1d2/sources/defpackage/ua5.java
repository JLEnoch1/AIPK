package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public class ua5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile ua5 f26743b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f26744a;

    private ua5() {
    }

    public static ua5 a() {
        if (f26743b == null) {
            synchronized (ua5.class) {
                if (f26743b == null) {
                    f26743b = new ua5();
                }
            }
        }
        return f26743b;
    }

    public void b(int i) {
        if (i <= 0) {
            return;
        }
        this.f26744a = i;
    }

    public int c() {
        return this.f26744a;
    }
}
