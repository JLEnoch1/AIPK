package defpackage;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ii3 {

    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f22250a;

        static {
            f22250a = ke.f23322a.g() ? "gysAppToken" : "zcyAppToken";
        }
    }

    public static void A(Context context, @Nullable String str) {
        zz2.i(context, "cai_share_preference", "LOGIN_USER_TYPE", str);
    }

    public static boolean a(Context context) {
        return ke.f23322a.f() ? !TextUtils.isEmpty(k(context)) : !TextUtils.isEmpty(k(context)) && n(context);
    }

    public static String b(Context context) {
        return zz2.e(context, "cai_share_preference", "ACCESS_TOKEN");
    }

    public static String c(Context context) {
        return zz2.e(context, "cai_share_preference", "AID_TYPE");
    }

    public static String d(Context context) {
        return zz2.e(context, "cai_share_preference", "DEBUG_URL");
    }

    public static String e(Context context) {
        return zz2.f(context, "cai_share_preference", "LOGIN_DISTRICT_CODE", "339900");
    }

    public static String f(Context context) {
        String strEncode;
        try {
            strEncode = URLEncoder.encode("浙江省本级", "utf-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            strEncode = "";
        }
        return zz2.f(context, "cai_share_preference", "LOGIN_DISTRICT_NAME", strEncode);
    }

    public static String g(Context context) {
        try {
            Long lC = zz2.c(context, "cai_share_preference", "LOGIN_OPERATOR_ID");
            if (lC != null) {
                String strValueOf = String.valueOf(lC);
                u(context, strValueOf);
                return strValueOf;
            }
        } catch (Exception unused) {
        }
        try {
            return zz2.e(context, "cai_share_preference", "LOGIN_OPERATOR_ID");
        } catch (Exception unused2) {
            return null;
        }
    }

    public static int h(Context context) {
        return zz2.b(context, "cai_share_preference", "LOGIN_STATUS", Integer.MIN_VALUE);
    }

    public static Long i(Context context) {
        return zz2.c(context, "cai_share_preference", "LOGIN_USER_ID");
    }

    public static String j(Context context) {
        return zz2.e(context, "cai_third_apps_share_preference", "mobTec_privacy");
    }

    public static String k(Context context) {
        return zz2.f(context, "cai_share_preference", "PUSH_DEVICE_ID", null);
    }

    public static String l(Context context) {
        return zz2.e(context, "cai_share_preference", "TOKEN_TYPE");
    }

    public static String m(Context context) {
        String strE = zz2.e(context, "cai_share_preference", "_zcy_log_client_uuid");
        if (!TextUtils.isEmpty(strE)) {
            return strE;
        }
        String string = UUID.randomUUID().toString();
        zz2.i(context, "cai_share_preference", "_zcy_log_client_uuid", string);
        return string;
    }

    public static boolean n(Context context) {
        return h(context) >= 0;
    }

    public static void o(Context context, String str) {
        zz2.i(context, "cai_share_preference", "DEBUG_URL", str);
    }

    public static void p(Context context, @Nullable String str) {
        zz2.i(context, "cai_share_preference", "ACCESS_TOKEN", str);
    }

    public static void q(Context context, String str) {
        zz2.i(context, "cai_share_preference", "AID_TYPE", str);
    }

    public static void r(Context context, @Nullable String str) {
        zz2.i(context, "cai_share_preference", "LOGIN_DISTRICT_CODE", str);
    }

    public static void s(Context context, @Nullable String str) {
        zz2.i(context, "cai_share_preference", "LOGIN_DISTRICT_NAME", str);
    }

    public static void t(Context context, JSONObject jSONObject) {
        zz2.i(context, "cai_share_preference", "LOGIN_INFO", jSONObject != null ? jSONObject.toString() : "");
    }

    public static void u(Context context, String str) {
        zz2.i(context, "cai_share_preference", "LOGIN_OPERATOR_ID", str);
    }

    public static void v(Context context, int i) {
        zz2.g(context, "cai_share_preference", "LOGIN_STATUS", i);
    }

    public static void w(Context context, long j) {
        zz2.h(context, "cai_share_preference", "LOGIN_USER_ID", Long.valueOf(j));
    }

    public static void x(Context context, String str) {
        zz2.i(context, "cai_third_apps_share_preference", "mobTec_privacy", str);
    }

    public static void y(Context context, String str) {
        zz2.i(context, "cai_share_preference", "PUSH_DEVICE_ID", str);
    }

    public static void z(Context context, @Nullable String str) {
        zz2.i(context, "cai_share_preference", "TOKEN_TYPE", str);
    }
}
