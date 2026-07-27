package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class r8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f25834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static q8 f25835b;

    public static q8 a(rw2 rw2Var, zq0 zq0Var, j50<xr, vx> j50Var) {
        if (!f25834a) {
            try {
                f25835b = (q8) Class.forName("com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl").getConstructor(rw2.class, zq0.class, j50.class).newInstance(rw2Var, zq0Var, j50Var);
            } catch (Throwable unused) {
            }
            if (f25835b != null) {
                f25834a = true;
            }
        }
        return f25835b;
    }
}
