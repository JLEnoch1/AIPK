package l4;

import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes.dex */
public class a extends k4.a {

    /* JADX INFO: renamed from: l4.a$a, reason: collision with other inner class name */
    private static final class C0193a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0193a f12140a = new C0193a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Integer f12141b;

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
            f12141b = num;
        }

        private C0193a() {
        }
    }

    private final boolean b(int i6) {
        Integer num = C0193a.f12141b;
        return num == null || num.intValue() >= i6;
    }

    @Override // k4.a
    public void a(Throwable th, Throwable th2) {
        l.d(th, "cause");
        l.d(th2, "exception");
        if (b(19)) {
            th.addSuppressed(th2);
        } else {
            super.a(th, th2);
        }
    }
}
