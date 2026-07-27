package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import com.umeng.analytics.pro.f;

/* JADX INFO: loaded from: classes.dex */
public final class es3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f20589a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        private final String b(Context context) {
            return t54.f26395a.e(Settings.Secure.getString(context.getContentResolver(), "android_id") + Build.SERIAL);
        }

        public final String a(Context context) {
            pn1.f(context, f.X);
            return b(context);
        }

        public final String c() {
            String str = Build.VERSION.RELEASE;
            pn1.e(str, "RELEASE");
            return str;
        }

        public final String d(Context context) {
            pn1.f(context, f.X);
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                pn1.e(packageInfo, "packageManager.getPackag…o(context.packageName, 0)");
                String str = packageInfo.versionName;
                pn1.e(str, "packInfo.versionName");
                return str;
            } catch (PackageManager.NameNotFoundException unused) {
                return "1.0";
            }
        }
    }
}
