package defpackage;

import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.aliyun.ams.emas.push.notification.b;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class y95 {
    public static Uri a(Context context, String str) {
        String string = Settings.System.getString(context.getContentResolver(), "persit.sys.tid");
        Uri.Builder builder = new Uri.Builder();
        return (oi5.g() && ij5.f().optInt("enable_honor_market_scheme_opt", 1) == 1) ? builder.scheme("honormarket").authority("details").appendQueryParameter("id", str).build() : (TextUtils.isEmpty(string) || ij5.f().optInt("enable_persit_market_scheme_opt", 1) != 1) ? Uri.parse("market://details?id=".concat(String.valueOf(str))) : builder.scheme("prizeappcenter").authority("details").appendQueryParameter("pkg", str).build();
    }

    public static boolean b(Uri uri) {
        if (uri == null) {
            return false;
        }
        String scheme = uri.getScheme();
        if (TextUtils.isEmpty(scheme)) {
            return false;
        }
        return ij5.f().optInt("market_url_opt", 1) == 0 ? "market".equals(scheme) : "market".equals(scheme) || "appmarket".equals(scheme) || "oaps".equals(scheme) || "oppomarket".equals(scheme) || "mimarket".equals(scheme) || "vivomarket".equals(scheme) || "vivoMarket".equals(scheme) || "gomarket".equals(scheme) || "goMarket".equals(scheme) || "mstore".equals(scheme) || "samsungapps".equals(scheme) || "honormarket".equals(scheme) || "prizeappcenter".equals(scheme);
    }

    public static String c(@NonNull Uri uri) {
        String scheme = uri.getScheme();
        List<String> pathSegments = uri.getPathSegments();
        return (ij5.f().optInt("market_scheme_opt") == 1 && oi5.a() && "samsungapps".equals(scheme) && pathSegments != null && pathSegments.size() == 1) ? pathSegments.get(0) : cl5.b(uri.getQueryParameter("id"), uri.getQueryParameter("packagename"), uri.getQueryParameter("pkg"), uri.getQueryParameter("package_name"), uri.getQueryParameter(b.APP_ID));
    }
}
