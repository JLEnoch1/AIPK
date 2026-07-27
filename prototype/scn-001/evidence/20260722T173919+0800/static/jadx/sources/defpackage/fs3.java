package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import com.umeng.analytics.pro.f;

/* JADX INFO: loaded from: classes3.dex */
public final class fs3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f21343a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        private final String m(Context context) {
            return v54.f26991a.b(Settings.Secure.getString(context.getContentResolver(), "android_id") + Build.SERIAL);
        }

        public final float a(Context context) {
            pn1.f(context, f.X);
            return context.getResources().getDisplayMetrics().density;
        }

        public final String b() {
            String str = Build.BOARD;
            pn1.e(str, "BOARD");
            return str;
        }

        public final String c() {
            String str = Build.BRAND;
            pn1.e(str, "BRAND");
            return str;
        }

        public final String d() {
            String str = Build.FINGERPRINT;
            pn1.e(str, "FINGERPRINT");
            return str;
        }

        public final String e() {
            String str = Build.HARDWARE;
            pn1.e(str, "HARDWARE");
            return str;
        }

        public final String f() {
            String str = Build.HOST;
            pn1.e(str, "HOST");
            return str;
        }

        public final String g(Context context) {
            pn1.f(context, f.X);
            return m(context);
        }

        public final String h() {
            String str = Build.MANUFACTURER;
            pn1.e(str, "MANUFACTURER");
            return str;
        }

        public final String i() {
            String str = Build.MODEL;
            pn1.e(str, "MODEL");
            return str;
        }

        public final String j() {
            String str = Build.PRODUCT;
            pn1.e(str, "PRODUCT");
            return str;
        }

        public final int k() {
            return Build.VERSION.SDK_INT;
        }

        public final int l(Context context) {
            pn1.f(context, f.X);
            return context.getResources().getDisplayMetrics().heightPixels;
        }

        public final String n() {
            String str = Build.VERSION.RELEASE;
            pn1.e(str, "RELEASE");
            return str;
        }

        public final String o(Context context) {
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

        public final int p(Context context) {
            pn1.f(context, f.X);
            return context.getResources().getDisplayMetrics().widthPixels;
        }
    }
}
