package g4;

import android.util.Log;
import g4.c;
import java.io.File;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static b f10697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static long f10698d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f10699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f10700b = new Object();

    class a implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f10701a;

        a(long j6) {
            this.f10701a = j6;
        }

        @Override // g4.c.a
        public boolean a(File file) {
            return file.lastModified() <= this.f10701a;
        }
    }

    public b(String str) {
        String str2 = File.separator;
        if (!str.endsWith(str2)) {
            str = str + str2;
        }
        this.f10699a = str;
    }

    public static void b() {
        if (System.currentTimeMillis() - f10698d > 18000000) {
            f10698d = System.currentTimeMillis();
            long jF = f(g().h());
            Log.e("cacheSize", jF + HttpUrl.FRAGMENT_ENCODE_SET);
            if (jF > 204800000) {
                c(10.0f);
            }
        }
    }

    public static void c(float f6) {
        c.j(g().h(), new a(System.currentTimeMillis() - ((long) (f6 * 8.64E7f))));
    }

    private String e(String str) {
        return this.f10699a + str.replaceAll("[^\\w]", HttpUrl.FRAGMENT_ENCODE_SET);
    }

    public static long f(String str) {
        return c.d(str);
    }

    public static b g() {
        if (f10697c == null) {
            String str = h.j().getFilesDir().getAbsolutePath() + "/defaultcache";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdir();
            }
            f10697c = new b(str);
        }
        return f10697c;
    }

    public String a(String str, String str2, boolean z5) {
        String strE;
        synchronized (this.f10700b) {
            strE = e(str);
            if (z5) {
                c.i(str2, strE);
            } else {
                c.b(str2, strE);
            }
        }
        return strE;
    }

    public String d(String str) {
        String strE = e(str);
        if (!c.e(strE)) {
            return null;
        }
        try {
            new File(strE).setLastModified(System.currentTimeMillis());
        } catch (Exception unused) {
        }
        return strE;
    }

    public String h() {
        return this.f10699a;
    }
}
