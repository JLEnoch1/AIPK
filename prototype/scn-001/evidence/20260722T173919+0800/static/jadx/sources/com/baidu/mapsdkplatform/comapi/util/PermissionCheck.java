package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import com.baidu.mapapi.CommonInfo;
import com.baidu.mapsdkplatform.comapi.Initializer;
import com.baidu.mshield.x6.EngineImpl;
import com.taobao.accs.AccsState;
import com.umeng.analytics.pro.bt;
import java.util.Hashtable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class PermissionCheck {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5485a = "PermissionCheck";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f5486b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f5487c = null;
    private static Hashtable<String, String> d = null;
    private static LBSAuthManager e = null;
    private static LBSAuthManagerListener f = null;
    private static d g = null;
    private static int h = 601;
    private static boolean i = false;
    public static int j = 200;
    public static int k = 202;
    public static int l = 252;

    private static class b implements LBSAuthManagerListener {
        private b() {
        }

        @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
        public void onAuthResult(int i, String str) {
            if (str == null) {
                Log.e(PermissionCheck.f5485a, "The result is null");
                int iPermissionCheck = PermissionCheck.permissionCheck();
                Log.d(PermissionCheck.f5485a, "onAuthResult try permissionCheck result is: " + iPermissionCheck);
                return;
            }
            c cVar = new c();
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("status")) {
                    cVar.f5488a = jSONObject.optInt("status");
                }
                if (jSONObject.has("appid")) {
                    cVar.f5490c = jSONObject.optString("appid");
                }
                if (jSONObject.has("uid")) {
                    cVar.f5489b = jSONObject.optString("uid");
                }
                if (jSONObject.has("message")) {
                    cVar.d = jSONObject.optString("message");
                }
                if (jSONObject.has("token")) {
                    cVar.e = jSONObject.optString("token");
                }
                if (jSONObject.has("ak_permission")) {
                    cVar.f = jSONObject.optInt("ak_permission");
                }
                if (jSONObject.has("user_permission")) {
                    cVar.g = jSONObject.optInt("user_permission");
                }
                if (jSONObject.has("ap")) {
                    cVar.h = jSONObject.optInt("ap");
                }
                if (jSONObject.has("up")) {
                    cVar.i = jSONObject.optInt("up");
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            int unused = PermissionCheck.h = cVar.f5488a;
            if (PermissionCheck.g == null || !PermissionCheck.i) {
                return;
            }
            PermissionCheck.g.a(cVar);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5488a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f5489b = "-1";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f5490c = "-1";
        public String d = "";
        public String e;
        public int f;
        public int g;
        public int h;
        public int i;

        public String toString() {
            return String.format("=============================================\n----------------- 鉴权错误信息 ------------\nsha1;package:%s\nkey:%s\nerrorcode: %d uid: %s appid %s msg: %s\n请仔细核查 SHA1、package与key申请信息是否对应，key是否删除，平台是否匹配\n=============================================\n", com.baidu.mapsdkplatform.comapi.util.a.a(PermissionCheck.f5486b), PermissionCheck.f5487c, Integer.valueOf(this.f5488a), this.f5489b, this.f5490c, this.d);
        }
    }

    public interface d {
        void a(c cVar);
    }

    public static void destory() {
        g = null;
        f5486b = null;
        f = null;
    }

    public static String getApiKey() {
        return f5487c;
    }

    public static int getPermissionResult() {
        return h;
    }

    public static void init(Context context) {
        ApplicationInfo applicationInfo;
        String string;
        f5486b = context;
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(f5486b.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            applicationInfo = null;
        }
        if (applicationInfo != null && TextUtils.isEmpty(f5487c)) {
            f5487c = applicationInfo.metaData.getString("com.baidu.lbsapi.API_KEY");
        }
        if (d == null) {
            d = new Hashtable<>();
        }
        if (e == null) {
            e = LBSAuthManager.getInstance(f5486b);
        }
        if (f == null) {
            f = new b();
        }
        try {
            string = context.getPackageManager().getPackageInfo(f5486b.getPackageName(), 0).applicationInfo.loadLabel(f5486b.getPackageManager()).toString();
        } catch (Exception e3) {
            e3.printStackTrace();
            string = "";
        }
        try {
            JSONObject jSONObject = new JSONObject(f.r());
            d.put("mb", jSONObject.optString("mb"));
            d.put("os", jSONObject.optString("os"));
            d.put(AccsState.SDK_VERSION, jSONObject.optString(AccsState.SDK_VERSION));
            d.put("imt", "1");
            d.put("net", jSONObject.optString("net"));
            d.put(bt.w, jSONObject.optString(bt.w));
            d.put("glr", jSONObject.optString("glr"));
            d.put("glv", jSONObject.optString("glv"));
            d.put("resid", jSONObject.optString("resid"));
            d.put("appid", "-1");
            d.put("ver", "1");
            d.put("screen", String.format("(%d,%d)", Integer.valueOf(jSONObject.optInt("screen_x")), Integer.valueOf(jSONObject.optInt("screen_y"))));
            d.put("dpi", String.format("(%d,%d)", Integer.valueOf(jSONObject.optInt("dpi_x")), Integer.valueOf(jSONObject.optInt("dpi_y"))));
            d.put("pcn", jSONObject.optString("pcn"));
            d.put(EngineImpl.KEY_CUID, jSONObject.optString(EngineImpl.KEY_CUID));
            d.put("name", string);
        } catch (Exception unused) {
        }
    }

    public static synchronized int permissionCheck() {
        if (!i) {
            return 0;
        }
        LBSAuthManager lBSAuthManager = e;
        if (lBSAuthManager != null && f != null && f5486b != null) {
            lBSAuthManager.setKey(f5487c);
            CommonInfo commonInfo = Initializer.getCommonInfo();
            if (commonInfo != null) {
                String androidID = commonInfo.getAndroidID();
                if (!TextUtils.isEmpty(androidID)) {
                    e.setAndroidId(androidID);
                }
            }
            int iAuthenticate = e.authenticate(false, "lbs_androidsdk", d, f);
            if (iAuthenticate != 0) {
                Log.e(f5485a, "permission check result is: " + iAuthenticate);
            }
            return iAuthenticate;
        }
        Log.e(f5485a, "The authManager is: " + e + "; the authCallback is: " + f + "; the mContext is: " + f5486b);
        return 0;
    }

    public static void setApiKey(String str) {
        if (str == null || str.trim().length() <= 0) {
            return;
        }
        f5487c = str;
    }

    public static void setPermissionCheckResultListener(d dVar) {
        g = dVar;
    }

    public static void setPrivacyMode(boolean z) {
        i = z;
        if (z) {
            permissionCheck();
        } else {
            f.t();
        }
    }
}
