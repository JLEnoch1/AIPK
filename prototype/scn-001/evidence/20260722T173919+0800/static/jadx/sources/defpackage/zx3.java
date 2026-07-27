package defpackage;

import android.content.Context;
import android.widget.Toast;

/* JADX INFO: loaded from: classes4.dex */
public final class zx3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f28810a;

    public static boolean a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f28810a < 1500) {
            return true;
        }
        f28810a = jCurrentTimeMillis;
        return false;
    }

    public static void b(Context context, String str) {
        if (a()) {
            return;
        }
        Toast.makeText(context.getApplicationContext(), str, 0).show();
    }
}
