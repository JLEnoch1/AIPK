package com.bytedance.sdk.openadsdk.api.plugin;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class tl implements Runnable {
    private String cw;
    private final Context j;
    private final Map<String, String> r = m.xt();
    private String xt;

    static final class j {
        public int ae;
        public String cw;
        public String g;
        public String j;
        public int m;
        public boolean oq;
        public String r;
        public int tl;
        public String up;
        public int xt;

        j() {
        }

        public String toString() {
            try {
                return new JSONObject().put("package_name", this.j).put("version_code", this.xt).put("sign", this.r).put("max_version", this.ae).put("min_version", this.m).put("is_revert", this.oq).put(FileAttachment.KEY_MD5, this.up).put("plugin_file", this.g).toString();
            } catch (JSONException unused) {
                return "";
            }
        }
    }

    tl(Context context) {
        this.j = context;
    }

    private JSONObject cw() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("app_id", this.r.get("appid"));
        jSONObject2.put(PluginConstants.KEY_PLUGIN_VERSION, "7.0.1.2");
        jSONObject2.put("sdk_version", "7.0.1.2");
        jSONObject2.put("plugin_update_network", "2");
        jSONObject.put("com.byted.pangle", jSONObject2);
        return jSONObject;
    }

    private String r() {
        Context context;
        if (TextUtils.isEmpty(this.xt) && (context = this.j) != null) {
            try {
                this.cw = context.getPackageName();
                this.xt = this.j.getPackageManager().getPackageInfo(this.cw, 0).versionName;
            } catch (Throwable unused) {
            }
        }
        return this.xt;
    }

    private JSONObject xt() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.KEY_CONN_TYPE, com.bytedance.sdk.openadsdk.api.plugin.cw.up.xt(this.j));
            jSONObject.put("os", 1);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("sdk_version", "7.0.1.2");
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.0.1.2");
            jSONObject.put("app_version", r());
            jSONObject.put("package_name", this.cw);
            jSONObject.put("vendor", Build.MANUFACTURER);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String str = this.r.get("appid");
            jSONObject.put("ts", jCurrentTimeMillis);
            jSONObject.put("app_id", str);
            jSONObject.put("req_sign", com.bytedance.sdk.openadsdk.api.plugin.cw.r.j(str != null ? str.concat(String.valueOf(jCurrentTimeMillis)).concat("7.0.1.2") : ""));
            jSONObject.put("channel", "main");
            jSONObject.put(Constants.KEY_IMEI, this.r.get(Constants.KEY_IMEI));
            jSONObject.put("source", 0);
            jSONObject.put("device_abi", Build.SUPPORTED_ABIS[0]);
            jSONObject.put("plugins", cw());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public void j() {
        if (com.bytedance.sdk.openadsdk.api.plugin.cw.up.j(this.j)) {
            run();
        }
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        up.j("plugin_download", "start run");
        String strJ = com.bytedance.sdk.openadsdk.api.plugin.xt.cw.j().j(true, "https://api-access.pangolin-sdk-toutiao.com/api/ad/union/sdk/settings/plugins", com.bytedance.sdk.openadsdk.api.plugin.cw.xt.j(xt()).toString().getBytes());
        if (strJ == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strJ);
            if (jSONObject.optInt("cypher") == 3) {
                String strXt = com.bytedance.sdk.openadsdk.api.plugin.cw.xt.xt(jSONObject.optString("message"));
                if (TextUtils.isEmpty(strXt)) {
                    return;
                }
                cw.j(this.j).j(j(new JSONObject(strXt).optJSONArray("plugins")));
            }
        } catch (JSONException e) {
            up.j("plugin_download", "failed:".concat(String.valueOf(e)));
        }
    }

    private List<j> j(JSONArray jSONArray) {
        up.j("plugin_download", "parse start");
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                j jVar = new j();
                jVar.j = jSONObjectOptJSONObject.optString("package_name");
                jVar.xt = jSONObjectOptJSONObject.optInt("version_code");
                jVar.cw = jSONObjectOptJSONObject.optString("download_url");
                jVar.r = jSONObjectOptJSONObject.optString("sign");
                jVar.m = j(jSONObjectOptJSONObject.optString("min_version"));
                jVar.ae = j(jSONObjectOptJSONObject.optString("max_version"));
                jVar.tl = jSONObjectOptJSONObject.optInt("plugin_update_network");
                arrayList.add(jVar);
                up.j("plugin_download", "parse " + i + " : " + jVar);
            }
        }
        return arrayList;
    }

    private int j(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return Integer.parseInt(str.replace(".", ""));
            }
        } catch (NumberFormatException unused) {
        }
        return 0;
    }
}
