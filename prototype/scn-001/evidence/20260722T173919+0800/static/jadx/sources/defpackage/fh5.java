package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.baidu.idl.face.platform.common.ConstantHelper;
import com.baidu.mapapi.SDKInitializer;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.huawei.hms.common.PackageConstants;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.ss.android.downloadlib.activity.JumpKllkActivity;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.ss.android.downloadlib.j.j.xt;
import com.ss.android.socialbase.downloader.jy.j;
import com.umeng.analytics.pro.bt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class fh5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20804a = "fh5";

    static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ij5.d().j(8, ij5.getContext(), null, "浏览器跳转失败，正在前往应用商店", null, 0);
        }
    }

    static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f20805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Intent f20806b;

        b(Context context, Intent intent) {
            this.f20805a = context;
            this.f20806b = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20805a.startActivity(this.f20806b);
        }
    }

    static class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ij5.d().j(12, ij5.getContext(), null, "正在前往浏览器下载", null, 0);
        }
    }

    static class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f20807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Intent f20808b;

        d(Context context, Intent intent) {
            this.f20807a = context;
            this.f20808b = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20807a.startActivity(this.f20808b);
        }
    }

    static class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f20809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f20810b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ti5 f20811c;

        e(Context context, String str, ti5 ti5Var) {
            this.f20809a = context;
            this.f20810b = str;
            this.f20811c = ti5Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            i95.a(fh5.h(this.f20809a, Uri.parse("market://details?id=" + this.f20810b)), this.f20811c, true);
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObjectF = ij5.f();
                Thread.sleep(jSONObjectF.optInt("m2_delay_millis", 1000));
                t95.c().f(this.f20809a, true);
                xt xtVar = new xt();
                xtVar.f17782a = 1;
                xtVar.f17783b = 0;
                String strB = iz4.b(jSONObjectF.optString("v"), jSONObjectF.optString("s"));
                xtVar.f17784c = String.format(strB, this.f20810b);
                t95.c().d(xtVar, null);
                t95.c().h();
                fh5.Q(this.f20811c, jSONObject, -1, 2, String.format(strB, this.f20810b));
            } catch (Throwable th) {
                vl.j(th);
                fh5.Q(this.f20811c, jSONObject, 1, 2, "market://details?id=" + this.f20810b);
            }
        }
    }

    static class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f20818b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ti5 f20819c;

        class a implements eh5 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ JSONObject f20820a;

            a(JSONObject jSONObject) {
                this.f20820a = jSONObject;
            }

            @Override // defpackage.eh5
            public void j(String str) {
                g gVar = g.this;
                fh5.O(gVar.f20818b, gVar.f20817a, str, gVar.f20819c, this.f20820a);
            }

            @Override // defpackage.eh5
            public void j(Throwable th) {
                i95.a(fh5.h(g.this.f20818b, Uri.parse("market://details?id=" + g.this.f20817a)), g.this.f20819c, true);
                wa5.u(this.f20820a, "ttdownloader_message", th != null ? th.getMessage() : "null");
                fh5.Q(g.this.f20819c, this.f20820a, 7, 5, "market://details?id=" + g.this.f20817a);
            }
        }

        g(String str, Context context, ti5 ti5Var) {
            this.f20817a = str;
            this.f20818b = context;
            this.f20819c = ti5Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObjectF = ij5.f();
            String strOptString = jSONObjectF.optString("s");
            JSONObject jSONObject = new JSONObject();
            String strB = iz4.b(jSONObjectF.optString("x"), strOptString);
            JSONObject jSONObject2 = new JSONObject();
            wa5.u(jSONObject2, "t", "v");
            wa5.u(jSONObject2, "p", this.f20817a);
            byte[] bytes = jSONObject2.toString().getBytes();
            ij5.B().j(strB, ij5.H().j(bytes, bytes.length), "application/octet-stream;tt-data=a", 0, new a(jSONObject));
        }
    }

    private static boolean A(@NonNull Activity activity, @NonNull String str, @NonNull HashMap<String, String> map) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("market://details?id=" + str));
        intent.putExtra("start_only_for_android", true);
        intent.putExtra(RemoteMessageConst.MessageBody.PARAM, map);
        String strM = oi5.m();
        if (wa5.F(ij5.getContext(), strM)) {
            intent.setPackage(strM);
        }
        if (!wa5.w(ij5.getContext(), intent)) {
            return false;
        }
        try {
            activity.startActivity(intent);
            return true;
        } catch (Exception e2) {
            cz4.a().j(e2, "start v1");
            return false;
        }
    }

    public static boolean B(Context context, ti5 ti5Var, String str, JSONObject jSONObject, boolean z, int i) {
        wa5.u(jSONObject, "download_scene", Integer.valueOf(ti5Var.kt()));
        u95.a().x("market_click_open", jSONObject, ti5Var);
        yq4 yq4VarH = h(context, Uri.parse(str));
        String strQ = wa5.q(yq4VarH.b(), "open_market");
        int type = yq4VarH.getType();
        if (type == 5) {
            i95.d(strQ, jSONObject, ti5Var, true);
        } else {
            if (type == 6) {
                wa5.u(jSONObject, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(yq4VarH.a()));
                wa5.u(jSONObject, "download_scene", Integer.valueOf(ti5Var.kt()));
                u95.a().x("market_open_failed", jSONObject, ti5Var);
                return false;
            }
            if (type != 7) {
                return false;
            }
        }
        if (z) {
            u95.a().c(ti5Var.f26509a, i);
        }
        return true;
    }

    private static void C(Context context, ti5 ti5Var, String str) {
        mc5.c().d(new f(str, context, ti5Var));
    }

    private static yq4 D(@NonNull Context context, @NonNull String str) {
        try {
            Uri uri = Uri.parse("https://www.samsungapps.com/appquery/appDetail.as?appId=" + str);
            Intent intent = new Intent();
            intent.setClassName("com.sec.android.app.samsungapps", "com.sec.android.app.samsungapps.Main");
            intent.setData(uri);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            intent.putExtra("start_only_for_android", true);
            context.startActivity(intent);
            return new yq4(5);
        } catch (Exception unused) {
            return new yq4(6, 14);
        }
    }

    private static yq4 E(Context context, ti5 ti5Var, String str) {
        Intent intent = new Intent(context, (Class<?>) JumpKllkActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("dl", true);
        intent.putExtra("p", str);
        intent.putExtra("id", ti5Var.f26509a);
        if (Build.VERSION.SDK_INT >= 29) {
            intent.putExtra("bk", "com.heytap.browser");
        } else if (wa5.F(context, "com.android.browser")) {
            intent.putExtra("bk", "com.android.browser");
        } else {
            if (!wa5.F(context, "com.coloros.browser")) {
                return h(context, Uri.parse("market://details?id=" + str));
            }
            intent.putExtra("bk", "com.coloros.browser");
        }
        intent.putExtra("start_only_for_android", true);
        JSONObject jSONObject = new JSONObject();
        try {
            context.startActivity(intent);
            return new yq4(7, "am_kllk3");
        } catch (Throwable unused) {
            Q(ti5Var, jSONObject, 1, 3, "market://details?id=" + str);
            return h(context, Uri.parse("market://details?id=" + str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String F(String str) {
        List<String> pathSegments = Uri.parse(str).getPathSegments();
        if (pathSegments.size() > 0) {
            return pathSegments.get(pathSegments.size() - 1);
        }
        return null;
    }

    private static void G(Context context, ti5 ti5Var, String str) {
        mc5.c().d(new g(str, context, ti5Var));
    }

    private static void H(Context context, ti5 ti5Var, String str) {
        mc5.c().d(new e(context, str, ti5Var));
    }

    static yq4 I(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return new yq4(4, 11);
        }
        if (context == null) {
            context = ij5.getContext();
        }
        Intent intentA = wa5.a(context, str);
        if (intentA == null) {
            return new yq4(4, 22);
        }
        intentA.putExtra("start_only_for_android", true);
        try {
            context.startActivity(intentA);
            return new yq4(3);
        } catch (Exception unused) {
            return new yq4(4, 23);
        }
    }

    private static yq4 J(Context context, ti5 ti5Var, String str) {
        Intent intent = new Intent(context, (Class<?>) JumpKllkActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("p", str);
        intent.putExtra("id", ti5Var.f26509a);
        intent.putExtra("start_only_for_android", true);
        JSONObject jSONObject = new JSONObject();
        try {
            context.startActivity(intent);
            return new yq4(7, "am_kllk2");
        } catch (Throwable unused) {
            Q(ti5Var, jSONObject, 1, 3, "market://details?id=" + str);
            return h(context, Uri.parse("market://details?id=" + str));
        }
    }

    static yq4 K(String str, na5 na5Var) {
        if (TextUtils.isEmpty(str)) {
            return new yq4(2, 21);
        }
        Context context = ij5.getContext();
        String strS = na5Var.tj().s();
        if (!TextUtils.isEmpty(strS)) {
            kj5.a().b(f20804a, "tryOpenByUrl", "获取到跳转中转Activity的intent");
            Intent intentP = p(context, na5Var, strS, 2, str);
            if (intentP != null) {
                yq4 yq4VarG = g(context, intentP, na5Var, true, str);
                if (yq4VarG.getType() == 1) {
                    return yq4VarG;
                }
            }
        }
        Uri uri = Uri.parse(str);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.addFlags(268435456);
        intent.putExtra("open_url", str);
        intent.putExtra("start_only_for_android", true);
        if (j.cw().j("fix_app_link_flag")) {
            intent.addFlags(TTAdConstant.KEY_CLICK_AREA);
        }
        return g(context, intent, na5Var, false, str);
    }

    public static void M(@NonNull Activity activity, String str, long j) {
        ti5 ti5VarR = lc5.e().r(j);
        JSONObject jSONObject = new JSONObject();
        boolean zB = ((ma5) ti5VarR.d).b();
        HashMap map = new HashMap();
        map.put("is_button", Boolean.valueOf(zB));
        wa5.u(jSONObject, "is_button", Boolean.valueOf(zB));
        Map<String, Object> mapJ = ((ma5) ti5VarR.d).h().j(map);
        if (mapJ != null && mapJ.get("convert_result") != null && Boolean.parseBoolean(mapJ.get("convert_result").toString())) {
            Q(ti5VarR, jSONObject, -1, 11, "market://details?id=" + str);
            i95.d("am_kllk4", jSONObject, ti5VarR, true);
            return;
        }
        Q(ti5VarR, jSONObject, 15, 11, "market://details?id=" + str);
        i95.a(h(activity, Uri.parse("market://details?id=" + str)), ti5VarR, true);
    }

    public static void N(@NonNull Activity activity, String str, long j, String str2) {
        ti5 ti5VarR = lc5.e().r(j);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectF = ij5.f();
        String strOptString = jSONObjectF.optString("s");
        String strB = iz4.b(jSONObjectF.optString("bz"), strOptString);
        String strB2 = iz4.b(jSONObjectF.optString(ConstantHelper.LOG_CATE), strOptString);
        String strB3 = iz4.b(jSONObjectF.optString("cb"), strOptString);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("hiapplink").authority(PackageConstants.SERVICES_PACKAGE_APPMARKET);
        if (!TextUtils.isEmpty(strB)) {
            builder.appendQueryParameter(strB, str2);
        }
        if (!TextUtils.isEmpty(strB2) && !TextUtils.isEmpty(strB3)) {
            builder.appendQueryParameter(strB2, strB3);
        }
        if (R(activity, builder.build())) {
            Q(ti5VarR, jSONObject, -1, 9, "market://details?id=" + str);
            i95.d("am_hr", jSONObject, ti5VarR, true);
            return;
        }
        Q(ti5VarR, jSONObject, 2, 9, "market://details?id=" + str);
        i95.a(h(activity, Uri.parse("market://details?id=" + str)), ti5VarR, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void O(Context context, String str, String str2, @NonNull ti5 ti5Var, @NonNull JSONObject jSONObject) {
        wa5.u(jSONObject, "ttdownloader_type", 5);
        try {
            String strA = iz4.a(new JSONObject(str2).optString(bt.at));
            if (!TextUtils.isEmpty(strA)) {
                TTDelegateActivity.q(str, ti5Var.f26509a, strA, jSONObject);
                return;
            }
            i95.a(h(context, Uri.parse("market://details?id=" + str)), ti5Var, true);
            Q(ti5Var, jSONObject, 5, 5, "market://details?id=" + str);
        } catch (Exception unused) {
            i95.a(h(context, Uri.parse("market://details?id=" + str)), ti5Var, true);
            Q(ti5Var, jSONObject, 6, 5, "market://details?id=" + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void P(Context context, @NonNull ti5 ti5Var, @NonNull String str, @NonNull String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            TTDelegateActivity.z(str, ti5Var.f26509a, str2);
        } catch (Exception unused) {
            i95.a(h(context, Uri.parse("market://details?id=" + str)), ti5Var, true);
            Q(ti5Var, jSONObject, 12, 9, "market://details?id=" + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Q(ti5 ti5Var, JSONObject jSONObject, int i, int i2, String str) {
        wa5.u(jSONObject, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(i));
        wa5.u(jSONObject, "ttdownloader_type", Integer.valueOf(i2));
        wa5.u(jSONObject, "rmu", str);
        wa5.u(jSONObject, oi5.m(), Integer.valueOf(wa5.G(ij5.getContext(), oi5.m())));
        u95.a().x("am_result", jSONObject, ti5Var);
    }

    public static boolean R(@NonNull Activity activity, Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.putExtra("start_only_for_android", true);
        String strM = oi5.m();
        if (wa5.F(ij5.getContext(), strM)) {
            intent.setPackage(strM);
        }
        if (!wa5.w(ij5.getContext(), intent)) {
            return false;
        }
        try {
            activity.startActivity(intent);
            return true;
        } catch (Exception e2) {
            cz4.a().j(e2, "start HM1");
            return false;
        }
    }

    private static void a(Context context, ti5 ti5Var, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            TTDelegateActivity.o(str, ti5Var.f26509a);
        } catch (Exception unused) {
            i95.a(h(context, Uri.parse("market://details?id=" + str)), ti5Var, true);
            Q(ti5Var, jSONObject, 13, 10, "market://details?id=" + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(String str) {
        Matcher matcher = Pattern.compile("<input[\\s\\S]*>\\n").matcher(str);
        String strGroup = matcher.find() ? matcher.group() : "";
        if (!strGroup.equals(null) && strGroup.length() > 0) {
            for (String str2 : strGroup.split("\\n")) {
                if (str2.startsWith("<input")) {
                    for (String str3 : str2.split("\\s")) {
                        if (str3.startsWith("value")) {
                            return str3.substring(7, str3.length() - 1);
                        }
                    }
                }
            }
        }
        return null;
    }

    private static void c(Context context, ti5 ti5Var, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            TTDelegateActivity.g(context, str, ti5Var.f26509a);
        } catch (Exception unused) {
            i95.a(h(context, Uri.parse("market://details?id=" + str)), ti5Var, true);
            Q(ti5Var, jSONObject, 14, 11, "market://details?id=" + str);
        }
    }

    public static boolean d(@NonNull Activity activity, Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.putExtra("start_only_for_android", true);
        String strM = oi5.m();
        if (wa5.F(ij5.getContext(), strM)) {
            intent.setPackage(strM);
        }
        if (!wa5.w(ij5.getContext(), intent)) {
            return false;
        }
        try {
            activity.startActivity(intent);
            return true;
        } catch (Exception e2) {
            cz4.a().j(e2, "start HM2");
            return false;
        }
    }

    static boolean e(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            intent.putExtra("open_url", str);
            intent.putExtra("start_only_for_android", true);
            context.startActivity(intent);
            return true;
        } catch (Throwable th) {
            vl.j(th);
            return false;
        }
    }

    private static void f(Context context, ti5 ti5Var, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            TTDelegateActivity.p(str, ti5Var.f26509a, "need_comment");
        } catch (Exception unused) {
            i95.a(h(context, Uri.parse("market://details?id=" + str)), ti5Var, true);
            Q(ti5Var, jSONObject, 9, 8, "market://details?id=" + str);
        }
    }

    private static yq4 g(Context context, Intent intent, na5 na5Var, boolean z, String str) {
        if (context == null) {
            context = ij5.getContext();
        }
        if (!wa5.K(context, intent)) {
            return new yq4(2, 24);
        }
        if (ij5.f().optInt("open_url_mode") == 0 && ij5.G() != null && ij5.G().j() && Build.VERSION.SDK_INT >= 26 && na5Var.i() && !z) {
            TTDelegateActivity.r(str, na5Var);
            return new yq4(1);
        }
        try {
            context.startActivity(intent);
            return new yq4(1);
        } catch (Exception e2) {
            if (z) {
                kj5.a().c(f20804a, "realTryOpenByUrl", "商店直投注入clickId优化url调起场景，抛出异常，没接转化SDK，回退普通调起" + e2.getMessage());
                return new yq4(9);
            }
            kj5.a().c(f20804a, "realTryOpenByUrl", "url调起失败了，抛出异常" + e2.getMessage());
            return new yq4(2);
        }
    }

    public static yq4 h(Context context, Uri uri) {
        Intent intent;
        if (!oi5.e() && (context == null || uri == null || !"market".equals(uri.getScheme()))) {
            return new yq4(6, 12);
        }
        try {
            String strM = oi5.m();
            if (!oi5.g() || (!TextUtils.isEmpty(strM) && wa5.F(context, strM))) {
                intent = new Intent("android.intent.action.VIEW", uri);
            } else {
                strM = PackageConstants.SERVICES_PACKAGE_APPMARKET;
                Uri.Builder builderBuildUpon = uri.buildUpon();
                builderBuildUpon.scheme("market");
                intent = new Intent("android.intent.action.VIEW", builderBuildUpon.build());
            }
            if (!wa5.w(context, intent)) {
                return new yq4(6, 13);
            }
            if (wa5.F(context, strM) && !oi5.a()) {
                intent.setPackage(strM);
            }
            if (j.cw().j("fix_jump_market")) {
                intent.addFlags(335544320);
            } else if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            if (j.cw().xt("test_jump_market_failed") == 1) {
                cz4.a().d(false, "jump market error");
                return new yq4(6, 25);
            }
            intent.putExtra("start_only_for_android", true);
            context.startActivity(intent);
            return new yq4(5);
        } catch (Exception unused) {
            return new yq4(6, 14);
        }
    }

    public static yq4 i(Context context, Uri uri, ti5 ti5Var) {
        ml5 ml5Var;
        if (context == null || !ce5.a(uri)) {
            return new yq4(6, 12);
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            if (!wa5.w(context, intent)) {
                return new yq4(6, 13);
            }
            String strM = oi5.m();
            if (wa5.F(context, strM)) {
                intent.setPackage(strM);
            }
            intent.addFlags(335544320);
            if (j.cw().xt("test_jump_market_failed") == 1 && "local_test".equals(ij5.z().f1220c)) {
                cz4.a().d(false, "jump market error");
                return new yq4(6, 25);
            }
            intent.putExtra("start_only_for_android", true);
            long jOptLong = ij5.f().optLong("market_jump_delay", 1000L);
            if (jOptLong > 0 && ti5Var != null && (ml5Var = ti5Var.e) != null && !ml5Var.Q()) {
                b65.c().s().post(new a());
            }
            mc5.c().e(new b(context, intent), jOptLong);
            return new yq4(5);
        } catch (Exception unused) {
            return new yq4(6, 14);
        }
    }

    public static yq4 j(Context context, String str) {
        return (context == null || TextUtils.isEmpty(str)) ? new yq4(6, 11) : (oi5.a() && wa5.F(context, "com.sec.android.app.samsungapps")) ? D(context, str) : h(context, y95.a(context, str));
    }

    static yq4 k(Context context, String str, na5 na5Var) {
        Intent intentP = p(context, na5Var, str, 1, null);
        if (intentP != null) {
            kj5.a().b(f20804a, "tryOpenByPackage", "成功构造了跳转中转Activity的intent");
            yq4 yq4VarM = m(intentP, true, context, str, na5Var);
            if (yq4VarM.getType() == 3) {
                return yq4VarM;
            }
        }
        Intent intentA = wa5.a(context, str);
        return intentA == null ? new yq4(4, 22) : m(intentA, false, context, str, na5Var);
    }

    public static yq4 l(Context context, ti5 ti5Var, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return new yq4(6, 11);
        }
        if (oi5.a() && wa5.F(context, "com.sec.android.app.samsungapps")) {
            return D(context, str);
        }
        if (!ti5Var.f26510b.x() || !ti5Var.d.av()) {
            return h(context, Uri.parse("market://details?id=" + str));
        }
        JSONArray jSONArrayOptJSONArray = ij5.f().optJSONArray("am_plans");
        if (oi5.r() && fa5.d(jSONArrayOptJSONArray, "am_3")) {
            return J(context, ti5Var, str);
        }
        if (oi5.k() && fa5.d(jSONArrayOptJSONArray, "am_2")) {
            H(context, ti5Var, str);
            return new yq4(7, "am_m2");
        }
        if (oi5.p() && fa5.d(jSONArrayOptJSONArray, "am_5")) {
            G(context, ti5Var, str);
            return new yq4(7, "am_v1");
        }
        if (oi5.r() && fa5.d(jSONArrayOptJSONArray, "am_7")) {
            w95 w95Var = ti5Var.d;
            if ((w95Var instanceof ma5) && ((ma5) w95Var).b()) {
                return E(context, ti5Var, str);
            }
        }
        if (oi5.p() && fa5.d(jSONArrayOptJSONArray, "am_8") && wa5.g(wa5.b(context, "com.bbk.appstore"), "8.7.2.0") >= 0) {
            f(context, ti5Var, str);
            return new yq4(7, "am_v2");
        }
        if ((oi5.h() || oi5.w()) && fa5.d(jSONArrayOptJSONArray, "am_9")) {
            C(context, ti5Var, str);
            return new yq4(7, "am_hr");
        }
        if ((oi5.h() || oi5.w()) && fa5.d(jSONArrayOptJSONArray, "am_10")) {
            a(context, ti5Var, str);
            return new yq4(7, "am_hr2");
        }
        w95 w95Var2 = ti5Var.d;
        if (!(w95Var2 instanceof ma5) || !((ma5) w95Var2).b() || ((ma5) ti5Var.d).h() == null || ti5Var.f26510b.w().optInt("is_use_obm_convert", 0) != 1) {
            return h(context, y95.a(context, str));
        }
        c(context, ti5Var, str);
        return new yq4(7, "am_kllk4");
    }

    private static yq4 m(Intent intent, boolean z, Context context, String str, na5 na5Var) {
        if (Build.VERSION.SDK_INT >= 26 && ij5.f().optInt("open_package_mode") == 1 && ij5.G() != null && ij5.G().j() && na5Var.i() && !z) {
            TTDelegateActivity.A(str, na5Var);
            return new yq4(3);
        }
        intent.putExtra("start_only_for_android", true);
        try {
            context.startActivity(intent);
            return new yq4(3);
        } catch (Exception e2) {
            if (z) {
                kj5.a().c(f20804a, "realTryOpenByPackage", "调起中转Activity出现异常，可能是没接转化SDK，回退普通调起" + e2.getMessage());
                return new yq4(8, 23);
            }
            kj5.a().c(f20804a, "realTryOpenByPackage", "包名调起失败了，抛出异常" + e2.getMessage());
            return new yq4(4, 23);
        }
    }

    static yq4 n(String str, na5 na5Var) {
        return k(ij5.getContext(), str, na5Var);
    }

    static yq4 o(@NonNull ml5 ml5Var, String str, String str2) {
        yq4 yq4VarK = K(str, ml5Var);
        return (ic5.f(ml5Var) && yq4VarK.getType() == 2) ? n(str2, ml5Var) : yq4VarK;
    }

    private static Intent p(Context context, na5 na5Var, String str, int i, String str2) {
        if (!na5Var.cw() || na5Var.v() == null || na5Var.v().xt() != 2 || na5Var.tj() == null || ui5.k(na5Var).j("app_link_market_open_add_info", 0) != 1) {
            return null;
        }
        String strA = r65.a(na5Var.tj());
        String strI = r65.i(na5Var.tj());
        Intent intent = new Intent();
        intent.setClassName(str, "com.bytedance.ads.convert.BDBridgeActivity");
        ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 0);
        if (TextUtils.isEmpty(strA) || resolveInfoResolveActivity == null) {
            return null;
        }
        intent.putExtra("click_id", strA);
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        if (!TextUtils.isEmpty(strI)) {
            intent.putExtra("intent_extra", strI);
        }
        if (i == 2 && !TextUtils.isEmpty(str2)) {
            intent.putExtra("open_url", str2);
        }
        return intent;
    }

    public static void r(@NonNull Activity activity, String str, long j) {
        ti5 ti5VarR = lc5.e().r(j);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectF = ij5.f();
        String strOptString = jSONObjectF.optString("s");
        String strB = iz4.b(jSONObjectF.optString(ConstantHelper.LOG_CATE), strOptString);
        String strB2 = iz4.b(jSONObjectF.optString("cc"), strOptString);
        StringBuilder sb = new StringBuilder("market://details?id=");
        if (!TextUtils.isEmpty(strB) && !TextUtils.isEmpty(strB2)) {
            sb.append(str);
            sb.append("&");
            sb.append(strB);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(strB2);
        }
        if (d(activity, Uri.parse(sb.toString()))) {
            Q(ti5VarR, jSONObject, -1, 10, "market://details?id=" + str);
            i95.d("am_hr2", jSONObject, ti5VarR, true);
            return;
        }
        Q(ti5VarR, jSONObject, 2, 10, "market://details?id=" + str);
        i95.a(h(activity, Uri.parse("market://details?id=" + str)), ti5VarR, true);
    }

    public static void s(@NonNull Activity activity, String str, long j, String str2) {
        ti5 ti5VarR = lc5.e().r(j);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectF = ij5.f();
        String strB = iz4.b(jSONObjectF.optString("bv"), jSONObjectF.optString("s"));
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("market").authority("details").appendQueryParameter("id", str);
        if (!TextUtils.isEmpty(strB)) {
            builder.appendQueryParameter(strB, str2);
        }
        if (z(activity, builder.build())) {
            Q(ti5VarR, jSONObject, -1, 8, "market://details?id=" + str);
            i95.d("am_v2", jSONObject, ti5VarR, true);
            return;
        }
        Q(ti5VarR, jSONObject, 2, 8, "market://details?id=" + str);
        i95.a(h(activity, Uri.parse("market://details?id=" + str)), ti5VarR, true);
    }

    public static void t(@NonNull Activity activity, String str, long j, String str2, String str3) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str3);
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
        }
        ti5 ti5VarR = lc5.e().r(j);
        try {
            JSONObject jSONObjectF = ij5.f();
            boolean zG = fa5.g(jSONObjectF, activity, iz4.b(jSONObjectF.optString("bg"), jSONObjectF.optString("s")));
            HashMap<String, String> mapI = wa5.I(new JSONObject(str2));
            if (zG && !mapI.isEmpty() && A(activity, str, mapI)) {
                Q(ti5VarR, jSONObject, -1, 5, "market://details?id=" + str);
                i95.d("am_v1", jSONObject, ti5VarR, true);
                return;
            }
            Q(ti5VarR, jSONObject, zG ? mapI.isEmpty() ? 1 : 2 : 3, 5, "market://details?id=" + str);
            i95.a(h(activity, Uri.parse("market://details?id=" + str)), ti5VarR, true);
        } catch (Exception unused2) {
            i95.a(h(ij5.getContext(), Uri.parse("market://details?id=" + str)), ti5VarR, true);
            Q(ti5VarR, jSONObject, 4, 5, "market://details?id=" + str);
        }
    }

    public static void u(Context context, String str, long j, String str2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        ti5 ti5VarR = lc5.e().r(j);
        try {
            JSONObject jSONObjectF = ij5.f();
            String strOptString = jSONObjectF.optString("s");
            String strB = iz4.b(jSONObjectF.optString("br"), strOptString);
            String strB2 = iz4.b(jSONObjectF.optString("bs_1"), strOptString);
            String strB3 = iz4.b(jSONObjectF.optString("bs_2"), strOptString);
            String strB4 = iz4.b(jSONObjectF.optString("bs_3"), strOptString);
            String strB5 = iz4.b(jSONObjectF.optString("bt"), strOptString);
            String strB6 = iz4.b(jSONObjectF.optString("bu"), strOptString);
            StringBuilder sb = new StringBuilder(String.format("https://", new Object[0]));
            sb.append(strB);
            sb.append(strB2);
            sb.append(strB3);
            sb.append(strB4);
            sb.append(strB5);
            sb.append(strB6);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setPackage(str2);
            if (z) {
                sb.append("pkg=" + str);
                sb.append("&dl=true");
            } else {
                intent.addFlags(335544320);
            }
            wa5.u(jSONObject, "dl", Boolean.valueOf(z));
            intent.setData(Uri.parse(sb.toString()));
            intent.putExtra("start_only_for_android", true);
            long jOptLong = ij5.f().optLong("oppo_browser_jump_delay", 1000L);
            if (jOptLong > 0) {
                b65.c().s().post(new c());
            }
            mc5.c().e(new d(context, intent), jOptLong);
            ml5 ml5Var = ti5VarR.e;
            if (ml5Var != null) {
                ml5Var.u(true);
            }
            i95.d("am_kllk3", jSONObject, ti5VarR, true);
            Q(ti5VarR, jSONObject, -1, 7, sb.toString());
        } catch (Exception unused) {
            ml5 ml5Var2 = ti5VarR.e;
            if (ml5Var2 != null) {
                ml5Var2.u(false);
            }
            i95.a(i(ij5.getContext(), Uri.parse("market://details?id=" + str), ti5VarR), ti5VarR, true);
            Q(ti5VarR, jSONObject, 2, 7, "market://details?id=" + str);
        }
    }

    public static void v(Context context, String str, long j, boolean z) {
        JSONObject jSONObject = new JSONObject();
        ti5 ti5VarR = lc5.e().r(j);
        try {
            JSONObject jSONObjectF = ij5.f();
            String strOptString = jSONObjectF.optString("s");
            String strB = iz4.b(jSONObjectF.optString("aa"), strOptString);
            String strB2 = iz4.b(jSONObjectF.optString("ac"), strOptString);
            String strB3 = iz4.b(jSONObjectF.optString("af"), strOptString);
            boolean zG = fa5.g(jSONObjectF, context, strB2);
            StringBuilder sb = new StringBuilder(String.format(strB, str, strB3, strB2));
            Intent intent = new Intent("android.intent.action.VIEW");
            String strM = oi5.m();
            if (wa5.F(context, strM)) {
                intent.setPackage(strM);
            }
            if (z) {
                sb.append(iz4.b(jSONObjectF.optString("ae"), strOptString));
            } else {
                intent.addFlags(335544320);
            }
            wa5.u(jSONObject, "mf", Boolean.valueOf(zG));
            wa5.u(jSONObject, "if", Boolean.valueOf(z));
            intent.setData(Uri.parse(sb.toString()));
            intent.putExtra("start_only_for_android", true);
            context.startActivity(intent);
            i95.d("am_kllk2", jSONObject, ti5VarR, true);
            if (zG) {
                Q(ti5VarR, jSONObject, -1, 3, sb.toString());
            } else {
                Q(ti5VarR, jSONObject, 3, 3, sb.toString());
            }
        } catch (Exception unused) {
            i95.a(h(ij5.getContext(), Uri.parse("market://details?id=" + str)), ti5VarR, true);
            Q(ti5VarR, jSONObject, 2, 3, "market://details?id=" + str);
        }
    }

    public static boolean z(@NonNull Activity activity, Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.putExtra("start_only_for_android", true);
        String strM = oi5.m();
        if (wa5.F(ij5.getContext(), strM)) {
            intent.setPackage(strM);
        }
        if (!wa5.w(ij5.getContext(), intent)) {
            return false;
        }
        try {
            activity.startActivity(intent);
            return true;
        } catch (Exception e2) {
            cz4.a().j(e2, "start v2");
            return false;
        }
    }

    static class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f20813b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ti5 f20814c;

        f(String str, Context context, ti5 ti5Var) {
            this.f20812a = str;
            this.f20813b = context;
            this.f20814c = ti5Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObjectF = ij5.f();
            JSONObject jSONObject = new JSONObject();
            try {
                String strOptString = jSONObjectF.optString("s");
                String strB = iz4.b(jSONObjectF.optString("bw"), strOptString);
                String strB2 = iz4.b(jSONObjectF.optString("bx"), strOptString);
                String strB3 = iz4.b(jSONObjectF.optString("by"), strOptString);
                Uri.Builder builder = new Uri.Builder();
                builder.scheme("https").authority(strB).appendPath(strB2).appendQueryParameter(strB3, this.f20812a);
                ij5.B().j("GET", builder.build().toString(), null, new a(jSONObject));
            } catch (Exception e) {
                vl.j(e);
                fh5.Q(this.f20814c, jSONObject, 4, 9, "market://details?id=" + this.f20812a);
            }
        }

        class a implements eh5 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ JSONObject f20815a;

            a(JSONObject jSONObject) {
                this.f20815a = jSONObject;
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
            @Override // defpackage.eh5
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void j(java.lang.String r5) {
                /*
                    r4 = this;
                    boolean r0 = android.text.TextUtils.isEmpty(r5)
                    r1 = 1
                    if (r0 != 0) goto L28
                    java.lang.String r5 = defpackage.fh5.q(r5)
                    boolean r0 = android.text.TextUtils.isEmpty(r5)
                    if (r0 != 0) goto L28
                    java.lang.String r5 = defpackage.fh5.L(r5)
                    boolean r0 = android.text.TextUtils.isEmpty(r5)
                    if (r0 != 0) goto L28
                    fh5$f r0 = fh5.f.this
                    android.content.Context r2 = r0.f20813b
                    ti5 r3 = r0.f20814c
                    java.lang.String r0 = r0.f20812a
                    defpackage.fh5.x(r2, r3, r0, r5)
                    r5 = 1
                    goto L29
                L28:
                    r5 = 0
                L29:
                    if (r5 != 0) goto L6d
                    fh5$f r5 = fh5.f.this
                    android.content.Context r5 = r5.f20813b
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r2 = "market://details?id="
                    r0.<init>(r2)
                    fh5$f r3 = fh5.f.this
                    java.lang.String r3 = r3.f20812a
                    r0.append(r3)
                    java.lang.String r0 = r0.toString()
                    android.net.Uri r0 = android.net.Uri.parse(r0)
                    yq4 r5 = defpackage.fh5.h(r5, r0)
                    fh5$f r0 = fh5.f.this
                    ti5 r0 = r0.f20814c
                    defpackage.i95.a(r5, r0, r1)
                    fh5$f r5 = fh5.f.this
                    ti5 r5 = r5.f20814c
                    org.json.JSONObject r0 = r4.f20815a
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    r1.<init>(r2)
                    fh5$f r2 = fh5.f.this
                    java.lang.String r2 = r2.f20812a
                    r1.append(r2)
                    java.lang.String r1 = r1.toString()
                    r2 = 10
                    r3 = 9
                    defpackage.fh5.y(r5, r0, r2, r3, r1)
                L6d:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: fh5.f.a.j(java.lang.String):void");
            }

            @Override // defpackage.eh5
            public void j(Throwable th) {
                i95.a(fh5.h(f.this.f20813b, Uri.parse("market://details?id=" + f.this.f20812a)), f.this.f20814c, true);
                wa5.u(this.f20815a, "ttdownloader_message", th != null ? th.getMessage() : "null");
                fh5.Q(f.this.f20814c, this.f20815a, 11, 9, "market://details?id=" + f.this.f20812a);
            }
        }
    }
}
