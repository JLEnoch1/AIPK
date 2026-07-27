package com.bytedance.sdk.openadsdk.core.s.j;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.g.xt.r;
import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.up;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.kt;
import com.bytedance.sdk.openadsdk.core.m;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.f;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.v;
import com.taobao.accs.common.Constants;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j extends g {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.s.j.j$j, reason: collision with other inner class name */
    private static class C0351j {
        private static final j j = new j();
    }

    private JSONObject cw() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("oaid", f.j(false));
            jSONObject.put(Constants.KEY_CONN_TYPE, ws.xt(v.getContext()));
            jSONObject.put("os", 1);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("sdk_version", h.cw);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.0.1.2");
            jSONObject.put("package_name", uf.g());
            jSONObject.put("app_version", uf.qv());
            jSONObject.put("app_code", uf.oq());
            jSONObject.put("vendor", Build.MANUFACTURER);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String strF = oq.i().f();
            jSONObject.put("ts", jCurrentTimeMillis);
            jSONObject.put("app_id", strF);
            jSONObject.put("req_sign", up.xt(strF != null ? strF.concat(String.valueOf(jCurrentTimeMillis)).concat(h.cw) : ""));
            jSONObject.put("channel", h.m);
            jSONObject.put("applog_did", m.j().cw());
            jSONObject.put(Constants.KEY_IMEI, kt.ae());
            jSONObject.put("source", 1);
            jSONObject.put("device_abi", Build.SUPPORTED_ABIS[0]);
            jSONObject.put("plugins", r());
            jSONObject.put("csj_type", oq.i().nd() ? 1 : 0);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public static j j() {
        return C0351j.j;
    }

    private JSONObject r() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectRn = oq.i().rn();
        boolean zQg = v.xt().qg();
        if (jSONObjectRn != null) {
            Iterator<String> itKeys = jSONObjectRn.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!TextUtils.isEmpty(next)) {
                    JSONObject jSONObjectOptJSONObject = jSONObjectRn.optJSONObject(next);
                    if (jSONObjectOptJSONObject != null) {
                        jSONObjectOptJSONObject.put("plugin_update_network", oq.i().s().j(next));
                    }
                    if (zQg && next.equals("com.byted.live.lite")) {
                        jSONObject.putOpt(xt.xt(), jSONObjectOptJSONObject);
                    } else {
                        jSONObject.putOpt(next, jSONObjectOptJSONObject);
                    }
                }
            }
        }
        return jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.bytedance.sdk.component.g.xt.up upVarXt = com.bytedance.sdk.openadsdk.core.v.up.j().xt().xt();
        upVarXt.j(uf.tl("/api/ad/union/sdk/settings/plugins"));
        upVarXt.xt("User-Agent", uf.ae());
        upVarXt.j(com.bytedance.sdk.component.utils.j.j(cw()));
        upVarXt.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.s.j.j.1
            @Override // com.bytedance.sdk.component.g.j.j
            public void j(r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                if (xtVar == null || !xtVar.tl() || TextUtils.isEmpty(xtVar.r())) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(xtVar.r());
                    if (jSONObject.optInt("cypher") == 3) {
                        String strCw = com.bytedance.sdk.component.utils.j.cw(jSONObject.optString("message"));
                        if (TextUtils.isEmpty(strCw)) {
                            return;
                        }
                        xt.j().j(new JSONObject(strCw).optJSONArray("plugins"));
                    }
                } catch (JSONException unused) {
                }
            }

            @Override // com.bytedance.sdk.component.g.j.j
            public void j(r rVar, IOException iOException) {
                try {
                    Iterator<String> itKeys = oq.i().rn().keys();
                    while (itKeys.hasNext()) {
                        xt.j().j(itKeys.next(), 1007);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void xt() {
        if (ws.j(v.getContext())) {
            ae.xt(this);
        }
    }

    private j() {
        super("PluginSettingsFetchTask");
    }
}
