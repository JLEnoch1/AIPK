package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.up.j;
import defpackage.aa5;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ij5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JSONObject f22253a = new JSONObject();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f22254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static cr4 f22255c;
    private static fz4 d;
    private static xj5 e;
    private static v65 f;
    private static de5 g;
    private static lj5 h;
    private static aa5 i;
    private static el5 j;
    private static g65 k;
    private static gd5 l;
    private static z95 m;
    private static tb5 n;
    private static j55 o;
    private static cf5 p;

    static class a implements fz4 {
        a() {
        }
    }

    static class b implements g65 {
        b() {
        }

        @Override // defpackage.g65
        public void j(cw cwVar, j jVar, int i) {
        }
    }

    static class c implements gd5 {
        c() {
        }
    }

    static class d implements z95 {
        d() {
        }

        @Override // defpackage.z95
        public void j(Throwable th, String str) {
        }
    }

    static class e implements j55 {
        e() {
        }
    }

    public static rr4 A() {
        return null;
    }

    public static v65 B() {
        return f;
    }

    @NonNull
    public static j55 C() {
        if (o == null) {
            o = new e();
        }
        return o;
    }

    @NonNull
    public static gd5 D() {
        if (l == null) {
            l = new c();
        }
        return l;
    }

    @NonNull
    public static de5 E() {
        if (g == null) {
            g = new bl5();
        }
        return g;
    }

    public static String F() {
        try {
            int i2 = getContext().getApplicationInfo().targetSdkVersion;
            if (Build.VERSION.SDK_INT >= 29 && ((i2 == 29 && !Environment.isExternalStorageLegacy()) || i2 > 29)) {
                return getContext().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath();
            }
            return Environment.getExternalStorageDirectory().getPath() + File.separator + f().optString("default_save_dir_name", "ByteDownload");
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public static el5 G() {
        return j;
    }

    @NonNull
    public static tb5 H() {
        return n;
    }

    public static String I() {
        return "1.7.0";
    }

    public static boolean J() {
        return (f22255c == null || f == null || h == null || j == null || n == null) ? false : true;
    }

    @NonNull
    public static fz4 K() {
        if (d == null) {
            d = new a();
        }
        return d;
    }

    public static void L(Context context) {
        if (f22254b != null || context == null || context.getApplicationContext() == null) {
            return;
        }
        f22254b = context.getApplicationContext();
    }

    public static sj5 a() {
        return null;
    }

    public static ki5 b() {
        return null;
    }

    public static pf5 c() {
        return null;
    }

    @NonNull
    public static xj5 d() {
        if (e == null) {
            e = new j95();
        }
        return e;
    }

    public static cf5 e() {
        return p;
    }

    @NonNull
    public static JSONObject f() {
        lj5 lj5Var = h;
        return (lj5Var == null || lj5Var.j() == null) ? f22253a : h.j();
    }

    public static xa5 g() {
        return null;
    }

    public static Context getContext() {
        Context context = f22254b;
        if (context != null) {
            return context;
        }
        throw new IllegalArgumentException("Context is null");
    }

    public static cr4 h() {
        return f22255c;
    }

    public static void i(@NonNull cr4 cr4Var) {
        f22255c = cr4Var;
    }

    public static void j(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            throw new IllegalArgumentException("Context is null");
        }
        f22254b = context.getApplicationContext();
    }

    public static void k(gz4 gz4Var) {
        com.ss.android.socialbase.appdownloader.a.L().B(gz4Var);
    }

    public static void l(@NonNull v65 v65Var) {
        f = v65Var;
    }

    public static void m(z95 z95Var) {
        m = z95Var;
    }

    public static void n(@NonNull aa5 aa5Var) {
        i = aa5Var;
    }

    public static void o(String str) {
        com.ss.android.socialbase.appdownloader.a.L().C(str);
    }

    public static void p(tb5 tb5Var) {
        n = tb5Var;
    }

    public static void q(@NonNull de5 de5Var) {
        g = de5Var;
    }

    public static void r(cf5 cf5Var) {
        p = cf5Var;
    }

    public static void s(@NonNull lj5 lj5Var) {
        h = lj5Var;
    }

    public static void t(@NonNull xj5 xj5Var) {
        e = xj5Var;
    }

    public static void u(@NonNull el5 el5Var) {
        j = el5Var;
    }

    @Nullable
    public static kr4 v() {
        return null;
    }

    @NonNull
    public static z95 w() {
        if (m == null) {
            m = new d();
        }
        return m;
    }

    public static g65 x() {
        if (k == null) {
            k = new b();
        }
        return k;
    }

    public static dk5 y() {
        return null;
    }

    @NonNull
    public static aa5 z() {
        if (i == null) {
            i = new aa5.a().d();
        }
        return i;
    }
}
