package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class ku2 implements re1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ku2 f23723b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private re1 f23724a;

    private ku2() {
    }

    public static ku2 b() {
        if (f23723b == null) {
            synchronized (ku2.class) {
                if (f23723b == null) {
                    f23723b = new ku2();
                }
            }
        }
        return f23723b;
    }

    @Override // defpackage.re1
    public bw2 a() {
        re1 re1Var = this.f23724a;
        if (re1Var == null) {
            return null;
        }
        re1Var.a();
        return null;
    }
}
