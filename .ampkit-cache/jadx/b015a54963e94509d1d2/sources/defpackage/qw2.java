package defpackage;

import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class qw2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f25729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static boolean f25730b;

    static {
        try {
            f25729a = "The Android Project".equals(System.getProperty("java.vendor"));
        } catch (Throwable unused) {
            f25729a = false;
        }
        try {
            String property = System.getProperty("java.specification.version");
            if (property != null) {
                f25730b = Double.valueOf(property).doubleValue() >= 9.0d;
            } else {
                f25730b = false;
            }
        } catch (Throwable unused2) {
            f25730b = false;
        }
    }

    public static boolean a() {
        return f25729a;
    }

    public static boolean b() {
        return f25730b;
    }

    public static boolean c() {
        return !f25729a;
    }
}
