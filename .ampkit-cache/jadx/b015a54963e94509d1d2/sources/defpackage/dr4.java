package defpackage;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import com.ss.android.socialbase.downloader.downloader.cw;
import com.ss.android.socialbase.downloader.m.j;

/* JADX INFO: loaded from: classes5.dex */
public final class dr4 {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f20254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f20255b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Drawable f20256c;
        private String d;
        private String e;
        private int f;
        private boolean g;

        public a(String str, String str2, Drawable drawable, String str3, String str4, int i, boolean z) {
            m(str2);
            f(drawable);
            g(str);
            c(str3);
            k(str4);
            e(i);
            h(z);
        }

        public String a() {
            return this.e;
        }

        public String b() {
            return this.f20254a;
        }

        public void c(String str) {
            this.d = str;
        }

        public Drawable d() {
            return this.f20256c;
        }

        public void e(int i) {
            this.f = i;
        }

        public void f(Drawable drawable) {
            this.f20256c = drawable;
        }

        public void g(String str) {
            this.f20254a = str;
        }

        public void h(boolean z) {
            this.g = z;
        }

        public int i() {
            return this.f;
        }

        public String j() {
            return this.f20255b;
        }

        public void k(String str) {
            this.e = str;
        }

        public String l() {
            return this.d;
        }

        public void m(String str) {
            this.f20255b = str;
        }

        public boolean n() {
            return this.g;
        }

        public String toString() {
            return "{\n  pkg name: " + b() + "\n  app icon: " + d() + "\n  app name: " + j() + "\n  app path: " + l() + "\n  app v name: " + a() + "\n  app v code: " + i() + "\n  is system: " + n() + "}";
        }
    }

    private static boolean a(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static int b(String str) {
        if (a(str)) {
            return -1;
        }
        try {
            PackageInfo packageInfo = cw.nd().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return -1;
            }
            return packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            j.up("AppUtils", "getAppVersionCode:" + e.getMessage());
            return -1;
        }
    }

    private static a c(PackageManager packageManager, PackageInfo packageInfo) {
        Drawable drawableLoadIcon = null;
        if (packageInfo == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        String str = packageInfo.packageName;
        String string = (applicationInfo == null || applicationInfo.loadLabel(packageManager) == null) ? "" : applicationInfo.loadLabel(packageManager).toString();
        try {
            drawableLoadIcon = applicationInfo.loadIcon(packageManager);
        } catch (Exception unused) {
        }
        return new a(str, string, drawableLoadIcon, applicationInfo.sourceDir, packageInfo.versionName, packageInfo.versionCode, (applicationInfo.flags & 1) != 0);
    }

    public static a d(String str) {
        try {
            PackageManager packageManager = cw.nd().getPackageManager();
            if (packageManager == null) {
                return null;
            }
            return c(packageManager, packageManager.getPackageInfo(str, 0));
        } catch (PackageManager.NameNotFoundException e) {
            j.up("AppUtils", "getAppInfo:" + e.getMessage());
            return null;
        }
    }
}
