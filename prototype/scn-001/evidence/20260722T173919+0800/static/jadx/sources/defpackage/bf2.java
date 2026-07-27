package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class bf2 implements c72 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static bf2 f2091a;

    public static synchronized bf2 b() {
        if (f2091a == null) {
            f2091a = new bf2();
        }
        return f2091a;
    }

    @Override // defpackage.c72
    public void a(b72 b72Var) {
    }
}
