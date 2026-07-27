package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class mb5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile kt4 f24158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final mb5 f24159b = new mb5();

    public final void a(Context context) {
        if (f24158a == null) {
            f24158a = new kt4(context, "push");
        }
    }

    public synchronized void b(Context context, String str) {
        String strP;
        a(context);
        if (TextUtils.isEmpty(str)) {
            f24158a.a("key_push_token");
        } else {
            String strE = i55.e(context, context.getPackageName());
            byte[] bArrN = i55.n("EA23F5B8C7577CDC744ABD1C6D7E143D5123F8F282BF4E7853C1EC86BD2EDD22");
            String strEncodeToString = Base64.encodeToString(y75.b(y75.a(y75.b(y75.a(bArrN, -4), i55.n(strE)), 6), i55.m(32)), 0);
            boolean zB = f24158a.b("key_aes_gcm", strEncodeToString);
            try {
                strP = i55.p(str, Base64.decode(strEncodeToString, 0));
            } catch (Exception e) {
                Log.e("AesGcmUtil", "encrypt error:" + e);
                strP = null;
            }
            if (zB && !TextUtils.isEmpty(strP)) {
                f24158a.b("key_push_token", strP);
            }
        }
    }

    public synchronized String c(Context context) {
        String str;
        kt4 kt4Var;
        String str2;
        String strF;
        a(context);
        str = "";
        SharedPreferences sharedPreferences = f24158a.f23717a;
        boolean z = true;
        if (sharedPreferences != null && sharedPreferences.contains("key_push_token")) {
            SharedPreferences sharedPreferences2 = f24158a.f23717a;
            if (sharedPreferences2 == null || !sharedPreferences2.contains("key_aes_gcm")) {
                z = false;
            }
            if (z) {
                SharedPreferences sharedPreferences3 = f24158a.f23717a;
                String string = sharedPreferences3 != null ? sharedPreferences3.getString("key_push_token", "") : "";
                SharedPreferences sharedPreferences4 = f24158a.f23717a;
                try {
                    strF = i55.f(string, Base64.decode(sharedPreferences4 != null ? sharedPreferences4.getString("key_aes_gcm", "") : "", 0));
                } catch (Exception e) {
                    Log.e("AesGcmUtil", "encrypt error:" + e);
                    strF = null;
                }
                if (TextUtils.isEmpty(strF)) {
                    f24158a.a("key_aes_gcm");
                    kt4Var = f24158a;
                    str2 = "key_push_token";
                } else {
                    str = strF;
                }
            } else {
                kt4Var = f24158a;
                str2 = "key_push_token";
            }
            kt4Var.a(str2);
        }
        return str;
    }
}
