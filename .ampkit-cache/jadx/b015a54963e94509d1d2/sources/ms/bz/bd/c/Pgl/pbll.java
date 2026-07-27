package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes5.dex */
public final class pbll {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f24361a;

    public static String a(Context context) {
        if (context != null) {
            try {
                new DisplayMetrics();
                f24361a = context.getResources().getDisplayMetrics().densityDpi;
            } catch (Throwable unused) {
            }
        }
        return "" + f24361a;
    }
}
