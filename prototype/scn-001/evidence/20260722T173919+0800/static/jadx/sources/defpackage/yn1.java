package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class yn1 extends tw2 {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f28463a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Integer f28464b;

        static {
            Object obj;
            Integer num = null;
            try {
                obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Throwable unused) {
            }
            Integer num2 = obj instanceof Integer ? (Integer) obj : null;
            if (num2 != null) {
                if (num2.intValue() > 0) {
                    num = num2;
                }
            }
            f28464b = num;
        }

        private a() {
        }
    }

    private final boolean c(int i) {
        Integer num = a.f28464b;
        return num == null || num.intValue() >= i;
    }

    @Override // defpackage.tw2
    public void a(Throwable th, Throwable th2) {
        pn1.f(th, "cause");
        pn1.f(th2, "exception");
        if (c(19)) {
            th.addSuppressed(th2);
        } else {
            super.a(th, th2);
        }
    }
}
