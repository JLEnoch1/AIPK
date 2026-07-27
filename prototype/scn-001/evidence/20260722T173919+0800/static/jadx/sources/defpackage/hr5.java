package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.errorprone.annotations.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public final class hr5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f21981a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("lock")
    private static boolean f21982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private static String f21983c;
    private static int d;

    public static int a(Context context) {
        b(context);
        return d;
    }

    private static void b(Context context) {
        synchronized (f21981a) {
            if (f21982b) {
                return;
            }
            f21982b = true;
            try {
                Bundle bundle = sg4.a(context).a(context.getPackageName(), 128).metaData;
                if (bundle == null) {
                    return;
                }
                f21983c = bundle.getString("com.google.app.id");
                d = bundle.getInt("com.google.android.gms.version");
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf("MetadataValueReader", "This should never happen.", e);
            }
        }
    }
}
