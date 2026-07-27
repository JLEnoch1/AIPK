package defpackage;

import kotlin.random.Random;

/* JADX INFO: loaded from: classes5.dex */
public class zn1 extends yn1 {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f28741a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Integer f28742b;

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
            f28742b = num;
        }

        private a() {
        }
    }

    private final boolean c(int i) {
        Integer num = a.f28742b;
        return num == null || num.intValue() >= i;
    }

    @Override // defpackage.tw2
    public Random b() {
        return c(34) ? new zw2() : super.b();
    }
}
