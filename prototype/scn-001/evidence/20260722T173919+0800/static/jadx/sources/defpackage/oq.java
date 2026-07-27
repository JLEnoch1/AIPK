package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final class oq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private static Method f24903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private static Method f24904b;

    @Nullable
    public static IBinder a(Bundle bundle, @Nullable String str) {
        return p54.f25124a >= 18 ? bundle.getBinder(str) : b(bundle, str);
    }

    @Nullable
    private static IBinder b(Bundle bundle, @Nullable String str) {
        Method method = f24903a;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("getIBinder", String.class);
                f24903a = method2;
                method2.setAccessible(true);
                method = f24903a;
            } catch (NoSuchMethodException e) {
                yy1.g("BundleUtil", "Failed to retrieve getIBinder method", e);
                return null;
            }
        }
        try {
            return (IBinder) method.invoke(bundle, str);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e2) {
            yy1.g("BundleUtil", "Failed to invoke getIBinder via reflection", e2);
            return null;
        }
    }

    public static void c(Bundle bundle, @Nullable String str, @Nullable IBinder iBinder) {
        if (p54.f25124a >= 18) {
            bundle.putBinder(str, iBinder);
        } else {
            d(bundle, str, iBinder);
        }
    }

    private static void d(Bundle bundle, @Nullable String str, @Nullable IBinder iBinder) {
        Method method = f24904b;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("putIBinder", String.class, IBinder.class);
                f24904b = method2;
                method2.setAccessible(true);
                method = f24904b;
            } catch (NoSuchMethodException e) {
                yy1.g("BundleUtil", "Failed to retrieve putIBinder method", e);
                return;
            }
        }
        try {
            method.invoke(bundle, str, iBinder);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e2) {
            yy1.g("BundleUtil", "Failed to invoke putIBinder via reflection", e2);
        }
    }
}
