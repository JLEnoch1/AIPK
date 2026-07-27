package defpackage;

import android.text.TextUtils;
import android.util.Log;
import com.ss.android.downloadlib.up.j;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class cz4 implements z95 {

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static cz4 f19980a = new cz4();
    }

    public static cz4 a() {
        return a.f19980a;
    }

    public static String b(Throwable th) {
        try {
            return Log.getStackTraceString(th);
        } catch (Exception unused) {
            return null;
        }
    }

    private void g(Throwable th) {
        if (vc5.m(ij5.getContext())) {
            throw new j(th);
        }
    }

    private boolean i() {
        return ij5.f().optInt("enable_monitor", 1) != 1;
    }

    public void c(String str) {
        d(true, str);
    }

    public void d(boolean z, String str) {
        if (i()) {
            return;
        }
        if (z) {
            g(new RuntimeException(str));
        }
        JSONObject jSONObject = new JSONObject();
        wa5.u(jSONObject, "msg", str);
        wa5.u(jSONObject, "stack", b(new Throwable()));
        ij5.D();
    }

    public void e(boolean z, Throwable th, String str) {
        if (i()) {
            return;
        }
        if (th == null) {
            th = new Throwable();
        }
        if (z) {
            g(th);
        }
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            str = th.getMessage();
        }
        wa5.u(jSONObject, "msg", str);
        wa5.u(jSONObject, "stack", Log.getStackTraceString(th));
        ij5.D();
    }

    public void f(String str) {
        h(true, str);
    }

    public void h(boolean z, String str) {
        if (i()) {
            return;
        }
        if (z) {
            g(new RuntimeException(str));
        }
        JSONObject jSONObject = new JSONObject();
        wa5.u(jSONObject, "msg", str);
        wa5.u(jSONObject, "stack", b(new Throwable()));
        ij5.D();
    }

    @Override // defpackage.z95
    public void j(Throwable th, String str) {
        e(true, th, str);
    }
}
