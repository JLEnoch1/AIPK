package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.example.config.APPConfig;
import com.umeng.analytics.pro.f;
import defpackage.ii3;
import defpackage.ke;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class xc4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f27723a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final String a(Context context, String str) {
            pn1.f(context, f.X);
            pn1.f(str, "userAgent");
            return str + ";platform:Android;appType:" + APPConfig.INSTANCE.getBuildConfig().getBaseInfo().getAppType() + ";version:" + es3.f20589a.d(context) + ";corporation:@zcy";
        }

        public final ArrayList<String> b(Context context, String str) {
            String string;
            String string2;
            pn1.f(str, "url");
            if (context == null) {
                return new ArrayList<>();
            }
            ArrayList<String> arrayList = new ArrayList<>();
            String str2 = "_zcy_log_client_uuid=" + ii3.m(context);
            boolean z = (TextUtils.isEmpty(ii3.l(context)) || TextUtils.isEmpty(ii3.b(context))) ? false : true;
            StringBuilder sb = new StringBuilder();
            sb.append("zcyAppToken=");
            String str3 = "";
            if (z) {
                StringBuilder sb2 = new StringBuilder();
                String strL = ii3.l(context);
                if (strL == null) {
                    strL = "";
                }
                sb2.append(strL);
                sb2.append(' ');
                String strB = ii3.b(context);
                if (strB == null) {
                    strB = "";
                }
                sb2.append(strB);
                string = sb2.toString();
            } else {
                string = "";
            }
            sb.append(string);
            String string3 = sb.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(ii3.a.f22250a);
            sb3.append('=');
            if (z) {
                StringBuilder sb4 = new StringBuilder();
                String strL2 = ii3.l(context);
                if (strL2 == null) {
                    strL2 = "";
                }
                sb4.append(strL2);
                sb4.append(' ');
                String strB2 = ii3.b(context);
                if (strB2 == null) {
                    strB2 = "";
                }
                sb4.append(strB2);
                string2 = sb4.toString();
            } else {
                string2 = "";
            }
            sb3.append(string2);
            String string4 = sb3.toString();
            StringBuilder sb5 = new StringBuilder();
            sb5.append("appType=");
            ke.a aVar = ke.f23322a;
            sb5.append(aVar.b());
            String string5 = sb5.toString();
            String str4 = "districtCode=" + ii3.e(context);
            String str5 = "districtName=" + ii3.f(context);
            String str6 = "uid=" + ii3.g(context);
            Uri uri = Uri.parse(str);
            pn1.e(uri, "parse(url)");
            if (uri.getHost() != null) {
                String host = uri.getHost();
                pn1.c(host);
                if (new Regex("\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}").matches(host)) {
                    str3 = "; path=/; domain=" + uri.getHost();
                } else {
                    String host2 = uri.getHost();
                    pn1.c(host2);
                    List listK0 = CollectionsKt___CollectionsKt.k0(StringsKt__StringsKt.i0(host2, new String[]{"."}, false, 0, 6, null));
                    if (true ^ listK0.isEmpty()) {
                        listK0.remove(0);
                        str3 = "; path=/; domain=." + CollectionsKt___CollectionsKt.U(listK0, ".", null, null, 0, null, null, 62, null);
                    }
                }
            }
            if (aVar.g()) {
                arrayList.add(str6 + str3);
            }
            if (aVar.h() || aVar.c() || aVar.d()) {
                arrayList.add(string4 + str3);
                arrayList.add(str4 + str3);
                arrayList.add(str5 + str3);
            } else if (z) {
                arrayList.add(string3 + str3);
                arrayList.add(string4 + str3);
            }
            arrayList.add(("aid=" + ii3.c(context)) + str3);
            arrayList.add(str2 + str3);
            arrayList.add(string5 + str3);
            if (APPConfig.INSTANCE.getBuildConfig().getBaseInfo().isDebug()) {
                Log.i("WebViewHelper", "塞给WebView cookieList:" + arrayList);
            }
            return arrayList;
        }
    }
}
