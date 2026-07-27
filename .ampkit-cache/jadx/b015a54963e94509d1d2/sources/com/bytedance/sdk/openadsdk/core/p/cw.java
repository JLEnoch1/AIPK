package com.bytedance.sdk.openadsdk.core.p;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.core.kt;
import com.bytedance.sdk.openadsdk.core.rn.ch;
import com.bytedance.sdk.openadsdk.core.rn.f;
import com.bytedance.sdk.openadsdk.core.rn.gx;
import com.bytedance.sdk.openadsdk.core.rn.h;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.v;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.umeng.analytics.pro.bt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends com.bytedance.sdk.component.oq.g {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile cw j;
    private Comparator<JSONObject> ae;
    private final j cw;
    private volatile AtomicBoolean m;
    private AtomicBoolean r;
    private boolean up;
    private final Context xt;

    private static class xt {
        static String j(String str) {
            byte[] bytes = str.getBytes();
            for (int i = 0; i < bytes.length; i++) {
                bytes[i] = (byte) (bytes[i] - 3);
            }
            return new String(bytes);
        }
    }

    private cw() {
        super("ApplistHelper");
        this.r = new AtomicBoolean(false);
        this.up = false;
        this.m = new AtomicBoolean(true);
        this.ae = new Comparator<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.p.cw.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public int compare(JSONObject jSONObject, JSONObject jSONObject2) {
                return jSONObject.optString("package_name").compareTo(jSONObject2.optString("package_name"));
            }
        };
        Context context = v.getContext();
        this.xt = context;
        this.cw = new j(context);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!ws.j(this.xt)) {
            this.r.set(false);
            return;
        }
        try {
            boolean zCw = this.cw.cw();
            this.m.set(false);
            if (zCw) {
                xt(xt(this.xt));
            } else {
                this.r.set(false);
            }
        } catch (Throwable th) {
            this.r.set(false);
            vl.xt("ApplistHelper", "upload sdk runnable error: ", th);
        }
    }

    class j {
        private com.bytedance.sdk.component.r.j.xt xt;

        j(Context context) {
            try {
                this.xt = j(context);
            } catch (Throwable unused) {
            }
        }

        private com.bytedance.sdk.component.r.j.xt j(Context context) {
            try {
                return h.j("tt_sp_app_list");
            } catch (Exception e) {
                vl.j(e);
                return null;
            }
        }

        boolean cw() {
            com.bytedance.sdk.component.r.j.xt xtVar = this.xt;
            return !uf.j(xtVar != null ? xtVar.xt("day_update_time", 0L) : 0L, System.currentTimeMillis());
        }

        String xt() {
            com.bytedance.sdk.component.r.j.xt xtVar = this.xt;
            return xtVar == null ? "" : xtVar.xt("old_app_list", "");
        }

        void j(String str) {
            com.bytedance.sdk.component.r.j.xt xtVar;
            if (TextUtils.isEmpty(str) || (xtVar = this.xt) == null) {
                return;
            }
            xtVar.j("old_app_list", str);
        }

        void j() {
            com.bytedance.sdk.component.r.j.xt xtVar = this.xt;
            if (xtVar == null) {
                return;
            }
            xtVar.j("day_update_time", System.currentTimeMillis());
        }
    }

    public static cw j() {
        if (j == null) {
            synchronized (cw.class) {
                if (j == null) {
                    j = new cw();
                }
            }
        }
        return j;
    }

    public void xt() {
        if (uf.xt()) {
            this.up = v.xt().om() && com.bytedance.sdk.openadsdk.core.oq.i().w().xt();
            if (tl.r() && this.m.get() && !this.r.get()) {
                this.r.set(true);
                try {
                    com.bytedance.sdk.component.oq.ae.j(this, 1);
                } catch (Throwable unused) {
                    this.r.set(false);
                }
            }
        }
    }

    public List<String> j(Context context) {
        List list;
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(com.bytedance.sdk.component.utils.j.cw(xt.j("6;37988e9g6h::3<4f9;g437;iei3:d66i5fd<9dde7;f579fUPZmGK\\lXZ2Szig5dHFs58}Sis:eU4fg3JFRho|eROK9Y8U2tY2yOyLKL7yl7YtV}meo.{v;:Oxm#h|Wyszi:Petp;UwqLh9NQq;XiZe3w9]dTjf|jsp}3X5\\dhKrjlho|4Wh4.\\o;vipTtn5oi[i8<tR#H{T7S.\\u5nNpQJV|7khNsW8iH[iLhey;PfqgLhff")));
            Object objInvoke = s.j(jSONObject.optString("pn"), jSONObject.optString("m2"), Integer.TYPE).invoke(s.j(jSONObject.optString("cn"), jSONObject.optString("m1"), new Class[0]).invoke(context, new Object[0]), Integer.valueOf(jSONObject.optInt("f")));
            if ((objInvoke instanceof List) && (list = (List) objInvoke) != null && !list.isEmpty()) {
                for (Object obj : list) {
                    if (obj instanceof PackageInfo) {
                        PackageInfo packageInfo = (PackageInfo) obj;
                        if (j(packageInfo) != 1) {
                            arrayList.add("unknown" + Constants.COLON_SEPARATOR + packageInfo.packageName);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    private List<JSONObject> xt(Context context) {
        List list;
        ArrayList arrayList = new ArrayList();
        if (context == null || !this.up || (ch.f() && Build.VERSION.SDK_INT >= 29)) {
            return arrayList;
        }
        try {
            JSONObject jSONObject = new JSONObject(com.bytedance.sdk.component.utils.j.cw(xt.j("6;37988e9g6h::3<4f9;g437;iei3:d66i5fd<9dde7;f579fUPZmGK\\lXZ2Szig5dHFs58}Sis:eU4fg3JFRho|eROK9Y8U2tY2yOyLKL7yl7YtV}meo.{v;:Oxm#h|Wyszi:Petp;UwqLh9NQq;XiZe3w9]dTjf|jsp}3X5\\dhKrjlho|4Wh4.\\o;vipTtn5oi[i8<tR#H{T7S.\\u5nNpQJV|7khNsW8iH[iLhey;PfqgLhff")));
            Object objInvoke = s.j(jSONObject.optString("pn"), jSONObject.optString("m2"), Integer.TYPE).invoke(s.j(jSONObject.optString("cn"), jSONObject.optString("m1"), new Class[0]).invoke(context, new Object[0]), Integer.valueOf(jSONObject.optInt("f")));
            if ((objInvoke instanceof List) && (list = (List) objInvoke) != null && !list.isEmpty()) {
                for (Object obj : list) {
                    if (obj instanceof PackageInfo) {
                        PackageInfo packageInfo = (PackageInfo) obj;
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("package_name", packageInfo.packageName);
                        jSONObject2.put("first_install_time", packageInfo.firstInstallTime);
                        jSONObject2.put("last_update_time", packageInfo.lastUpdateTime);
                        jSONObject2.put(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME, packageInfo.versionName);
                        jSONObject2.put("version_code", packageInfo.versionCode);
                        jSONObject2.put(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, "unknown");
                        jSONObject2.put("app_type", j(packageInfo));
                        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                        jSONObject2.put("apk_dir", applicationInfo != null ? applicationInfo.sourceDir : "unknown");
                        arrayList.add(jSONObject2);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    private int j(PackageInfo packageInfo) {
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if (applicationInfo == null || (applicationInfo.flags & 1) == 1) {
            return 1;
        }
        if (String.valueOf(packageInfo.firstInstallTime).endsWith("000")) {
            return 2;
        }
        return 1 & packageInfo.applicationInfo.flags;
    }

    private boolean j(List<JSONObject> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Collections.sort(list, this.ae);
        String strCw = com.bytedance.sdk.component.utils.j.cw(this.cw.xt());
        if (TextUtils.isEmpty(strCw)) {
            return true;
        }
        try {
            JSONArray jSONArray = new JSONArray(strCw);
            int length = jSONArray.length();
            if (length != list.size()) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArray.getJSONObject(i));
            }
            Collections.sort(arrayList, this.ae);
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject = list.get(i2);
                JSONObject jSONObject2 = (JSONObject) arrayList.get(i2);
                String strOptString = jSONObject.optString("package_name");
                String strOptString2 = jSONObject.optString("last_update_time");
                if (strOptString == null || strOptString2 == null || !strOptString.equals(jSONObject2.optString("package_name")) || !strOptString2.equals(jSONObject2.optString("last_update_time"))) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            vl.cw("ApplistHelper", "is app change error: ", th);
            return true;
        }
    }

    private void xt(final List<JSONObject> list) {
        boolean zJ = j(list);
        JSONObject jSONObjectJ = j(zJ ? list : new ArrayList<>(), v.xt().na(), v.xt().ov());
        if (list != null) {
            list.size();
        }
        gx gxVar = new gx(com.bytedance.sdk.openadsdk.core.v.up.j().xt().m());
        gxVar.j(uf.tl("/api/ad/union/sdk/upload/app_info/"));
        gxVar.cw(jSONObjectJ, "applist");
        gxVar.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.p.cw.2
            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                if (xtVar == null || !xtVar.tl() || TextUtils.isEmpty(xtVar.r())) {
                    cw.this.m.set(true);
                } else {
                    try {
                        if ("20000".equals(new JSONObject(xtVar.r()).optString("status"))) {
                            cw.this.cw.j();
                            cw.this.cw.j(com.bytedance.sdk.component.utils.j.xt(new JSONArray((Collection) list).toString()));
                        }
                    } catch (JSONException e) {
                        vl.j(e);
                    }
                }
                cw.this.r.set(false);
            }

            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                cw.this.r.set(false);
                cw.this.m.set(true);
            }
        });
    }

    private JSONObject j(List<JSONObject> list, List<String> list2, List<String> list3) {
        int i;
        Object obj;
        JSONObject jSONObject = new JSONObject();
        try {
            String strAe = kt.ae();
            Object obj2 = "";
            if (TextUtils.isEmpty(strAe)) {
                strAe = "";
            }
            if (TextUtils.isEmpty(strAe)) {
                i = -1;
                obj = "";
            } else {
                obj = strAe;
                i = 1;
            }
            int i2 = 0;
            String strJ = f.j(false);
            if (TextUtils.isEmpty(strJ)) {
                strJ = "";
            }
            if (i < 0 && !TextUtils.isEmpty(strJ)) {
                i = 4;
                obj = strJ;
            }
            String strM = kt.m();
            if (TextUtils.isEmpty(strM)) {
                strM = "";
            }
            String strCw = com.bytedance.sdk.openadsdk.core.m.j().cw();
            if (!TextUtils.isEmpty(strCw)) {
                obj2 = strCw;
            }
            if (i < 0) {
                i = 3;
                obj = strM;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<JSONObject> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().optString("package_name"));
            }
            jSONObject.put("app_list", jSONArray);
            jSONObject.put("app_info", new JSONArray((Collection) list));
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("device_id", obj);
            jSONObject.put("did", kt.cw());
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put(bt.y, Build.VERSION.RELEASE);
            jSONObject.put("device_platform", "android");
            jSONObject.put("device_model", kt.v());
            jSONObject.put("app_id", com.bytedance.sdk.openadsdk.core.oq.i().f());
            jSONObject.put("app_list_type", 1);
            jSONObject.put("sdk_version", com.bytedance.sdk.openadsdk.core.h.cw);
            jSONObject.put("device_id_type", i);
            jSONObject.put(com.taobao.accs.common.Constants.KEY_IMEI, strAe);
            jSONObject.put("oaid", strJ);
            jSONObject.put("applog_did", obj2);
            jSONObject.put("android_id", strM);
            if (list2 != null && !list2.isEmpty()) {
                JSONArray jSONArray2 = new JSONArray();
                JSONArray jSONArray3 = new JSONArray();
                for (String str : list2) {
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            if (uf.cw(v.getContext(), str)) {
                                jSONArray2.put(str);
                            } else {
                                jSONArray3.put(str);
                            }
                        } catch (Throwable unused) {
                            jSONArray3.put(str);
                        }
                    }
                }
                jSONObject.put("have_applist", jSONArray2);
                jSONObject.put("no_applist", jSONArray3);
            }
            boolean zU = v.xt().u();
            if (!zU) {
                i2 = 1;
            }
            jSONObject.put("scheme_get_type", i2);
            if (list3 != null && !list3.isEmpty() && zU) {
                for (String str2 : list3) {
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            Uri uri = Uri.parse(str2);
                            Intent intent = new Intent("android.intent.action.VIEW");
                            intent.setData(uri);
                            uf.j(v.getContext(), intent, true);
                        } catch (Throwable unused2) {
                        }
                    }
                }
            }
            Map<String, Boolean> mapJ = com.bytedance.sdk.openadsdk.core.rn.s.j(259200000L);
            if (mapJ != null && mapJ.size() > 0) {
                JSONArray jSONArray4 = new JSONArray();
                JSONArray jSONArray5 = new JSONArray();
                for (Map.Entry<String, Boolean> entry : mapJ.entrySet()) {
                    if (entry.getValue().booleanValue()) {
                        jSONArray4.put(entry.getKey());
                    } else {
                        jSONArray5.put(entry.getKey());
                    }
                }
                jSONObject.put("scheme_success_list", jSONArray4);
                jSONObject.put("scheme_fail_list", jSONArray5);
            }
            List<String> listJ = uf.j();
            if (listJ.size() > 0) {
                jSONObject.put("query_all_package", listJ);
            }
        } catch (Exception unused3) {
        }
        return jSONObject;
    }
}
