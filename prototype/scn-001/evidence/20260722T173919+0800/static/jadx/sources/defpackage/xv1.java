package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class xv1 {
    private static xv1 e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f27875a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f27876b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f27877c;
    String d;

    public static xv1 c() {
        if (e == null) {
            synchronized (xv1.class) {
                if (e == null) {
                    e = new xv1();
                }
            }
        }
        return e;
    }

    public String a() {
        return this.f27875a;
    }

    public String b() {
        return this.f27877c;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        return this.f27876b;
    }

    public void f(String str) {
        this.f27875a = str;
    }

    public void g(String str) {
        this.f27877c = str;
    }

    public void h(String str) {
        this.d = str;
    }

    public void i(String str) {
        this.f27876b = str;
    }
}
