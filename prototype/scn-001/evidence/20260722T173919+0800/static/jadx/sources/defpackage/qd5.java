package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.Closeable;

/* JADX INFO: loaded from: classes5.dex */
public class qd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f25530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f25531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f25532c;

    public static Object a(Object obj, String str, int i) {
        try {
            return ((PackageManager) obj).getPackageInfo(str, i);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String b() {
        if (TextUtils.isEmpty(f25532c)) {
            f25532c = Build.BOARD;
        }
        return f25532c;
    }

    public static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean d(Context context) {
        return UMUtils.checkPermission(context, "android.permission.QUERY_ALL_PACKAGES");
    }

    public static String e() {
        if (TextUtils.isEmpty(f25530a)) {
            String str = Build.BRAND;
            f25530a = str;
            if (TextUtils.isEmpty(str)) {
                f25530a = Build.MANUFACTURER;
            }
        }
        return f25530a;
    }

    public static String f() {
        if (TextUtils.isEmpty(f25531b)) {
            f25531b = Build.MODEL;
        }
        return f25531b;
    }
}
