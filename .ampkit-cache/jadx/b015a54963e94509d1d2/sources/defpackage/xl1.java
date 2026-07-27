package defpackage;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class xl1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f27795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private static Boolean f27796b;

    public static synchronized boolean a(@NonNull Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f27795a;
        if (context2 != null && (bool = f27796b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f27796b = null;
        if (ax2.f()) {
            f27796b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f27796b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f27796b = Boolean.FALSE;
            }
        }
        f27795a = applicationContext;
        return f27796b.booleanValue();
    }
}
