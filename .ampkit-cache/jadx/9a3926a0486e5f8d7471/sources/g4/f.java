package g4;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.Server.a0;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static f f10708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f10709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f10710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f10711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f10712g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f10713h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f10714i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f10715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    SharedPreferences f10716b;

    static {
        if (h.j() != null) {
            new f(MainApplication.f6868r);
        }
        f10709d = "keyUseCount";
        f10710e = "keyAccount";
        f10711f = "keyPassword";
        f10712g = "keyTel";
        f10713h = "keyToken";
        f10714i = "keyTokenExpire";
    }

    public f(Context context) {
        this.f10715a = context;
        this.f10716b = PreferenceManager.getDefaultSharedPreferences(context);
        f10708c = this;
    }

    public static f a() {
        if (f10708c == null) {
            new f(MainApplication.f6868r);
        }
        return f10708c;
    }

    public boolean b(String str) {
        return this.f10716b.getBoolean(str, false);
    }

    public String c() {
        return i("keyGesturePassword", HttpUrl.FRAGMENT_ENCODE_SET);
    }

    public int d(String str, int i6) {
        return this.f10716b.getInt(str, i6);
    }

    public long e(String str, long j6) {
        try {
            return this.f10716b.getLong(str, j6);
        } catch (ClassCastException unused) {
            long j7 = this.f10716b.getInt(str, (int) j6);
            p(str, j7);
            return j7;
        } catch (Exception unused2) {
            return j6;
        }
    }

    public String f() {
        String strI = i(f10710e, HttpUrl.FRAGMENT_ENCODE_SET);
        return strI.isEmpty() ? i(f10712g, HttpUrl.FRAGMENT_ENCODE_SET) : strI;
    }

    public String g() {
        return i(f10711f, HttpUrl.FRAGMENT_ENCODE_SET);
    }

    public String h() {
        if (this.f10716b.getLong(f10714i, 0L) > System.currentTimeMillis()) {
            return i(f10713h, null);
        }
        return null;
    }

    public String i(String str, String str2) {
        return this.f10716b.getString(str, str2);
    }

    public int j() {
        return d(f10709d, 0);
    }

    public void k(String str) {
        SharedPreferences.Editor editorEdit = this.f10716b.edit();
        editorEdit.remove(str);
        editorEdit.commit();
    }

    public void l(String str, String str2, a0.h hVar) {
        SharedPreferences.Editor editorEdit = this.f10716b.edit();
        editorEdit.putString(f10710e, str);
        editorEdit.putString(f10711f, str2);
        editorEdit.commit();
        s(hVar);
        com.secret.prettyhezi.i iVar = com.secret.prettyhezi.i.f8614j;
        if (iVar != null) {
            iVar.f();
        }
    }

    public void m(String str, boolean z5) {
        SharedPreferences.Editor editorEdit = this.f10716b.edit();
        editorEdit.putBoolean(str, z5);
        editorEdit.commit();
    }

    public void n(String str) {
        q("keyGesturePassword", str);
    }

    public void o(String str, int i6) {
        SharedPreferences.Editor editorEdit = this.f10716b.edit();
        editorEdit.putInt(str, i6);
        editorEdit.commit();
    }

    public void p(String str, long j6) {
        SharedPreferences.Editor editorEdit = this.f10716b.edit();
        editorEdit.putLong(str, j6);
        editorEdit.commit();
    }

    public void q(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.f10716b.edit();
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }

    public void r() {
        o(f10709d, j() + 1);
    }

    public void s(a0.h hVar) {
        String str;
        long j6;
        String str2;
        SharedPreferences.Editor editorEdit = this.f10716b.edit();
        if (hVar == null || (str2 = hVar.token) == null || str2.length() <= 0) {
            editorEdit.putString(f10713h, HttpUrl.FRAGMENT_ENCODE_SET);
            str = f10714i;
            j6 = 0;
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            editorEdit.putString(f10713h, hVar.token);
            long j7 = (hVar.expires - hVar.timestamp) - 600;
            str = f10714i;
            j6 = jCurrentTimeMillis + (j7 * 1000);
        }
        editorEdit.putLong(str, j6);
        editorEdit.commit();
    }
}
