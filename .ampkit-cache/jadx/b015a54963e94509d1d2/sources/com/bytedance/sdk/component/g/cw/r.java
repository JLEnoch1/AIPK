package com.bytedance.sdk.component.g.cw;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    private static final Object r = new Object();
    private boolean cw;
    private Context j;
    private int up;
    private cw xt = new cw();

    public r(Context context, boolean z, int i) {
        this.j = context;
        this.cw = z;
        this.up = i;
    }

    public cw cw() {
        return this.xt;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (!this.cw) {
            com.bytedance.sdk.component.g.r.cw.xt("TNCConfigHandler", "handleConfigChanged: no mainProc");
            return;
        }
        ae.j().j(this.up).up();
        try {
            boolean z = jSONObject.optInt("ttnet_url_dispatcher_enabled", 0) > 0;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ttnet_dispatch_actions");
            if (ae.j().j(this.up).cw() && z && jSONArrayOptJSONArray != null) {
                ArrayList<JSONObject> arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObject3 = ((JSONObject) jSONArrayOptJSONArray.get(i)).getJSONObject(RemoteMessageConst.MessageBody.PARAM);
                    if (jSONObject3.optString("service_name", "").equals("idc_selection")) {
                        arrayList.add(jSONObject3.getJSONObject("strategy_info"));
                    }
                }
                if (!arrayList.isEmpty()) {
                    jSONObject2 = new JSONObject();
                    for (JSONObject jSONObject4 : arrayList) {
                        Iterator<String> itKeys = jSONObject4.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject2.put(next, jSONObject4.getString(next));
                        }
                    }
                }
            } else {
                jSONObject2 = null;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("tnc_config");
            if (jSONObjectOptJSONObject == null && jSONObject2 == null) {
                com.bytedance.sdk.component.g.r.cw.j("TNCConfigHandler", " tnc host_replace_map config is null");
            } else if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
                jSONObjectOptJSONObject.put("host_replace_map", jSONObject2);
            } else if (jSONObject2 != null) {
                jSONObjectOptJSONObject.put("host_replace_map", jSONObject2);
            }
            cw cwVarXt = xt(jSONObjectOptJSONObject);
            StringBuilder sb = new StringBuilder("handleConfigChanged, newConfig: ");
            sb.append(cwVarXt == null ? "null" : cwVarXt.toString());
            com.bytedance.sdk.component.g.r.cw.xt("TNCConfigHandler", sb.toString());
            if (cwVarXt == null) {
                synchronized (r) {
                    com.bytedance.sdk.openadsdk.api.plugin.xt.xt(this.j, ae.j().j(this.up).j(), 0).edit().putString("tnc_config_str", "").apply();
                    com.bytedance.sdk.component.g.r.r.j(this.j, 1, "", this.up);
                }
            } else {
                this.xt = cwVarXt;
                String string = jSONObjectOptJSONObject.toString();
                synchronized (r) {
                    com.bytedance.sdk.openadsdk.api.plugin.xt.xt(this.j, ae.j().j(this.up).j(), 0).edit().putString("tnc_config_str", string).apply();
                    com.bytedance.sdk.component.g.r.r.j(this.j, 1, string, this.up);
                }
            }
        } catch (Throwable th) {
            try {
                vl.j(th);
                this.xt = new cw();
                synchronized (r) {
                    com.bytedance.sdk.openadsdk.api.plugin.xt.xt(this.j, ae.j().j(this.up).j(), 0).edit().putString("tnc_config_str", "").apply();
                    com.bytedance.sdk.component.g.r.r.j(this.j, 1, "", this.up);
                }
            } catch (Throwable th2) {
                synchronized (r) {
                    com.bytedance.sdk.openadsdk.api.plugin.xt.xt(this.j, ae.j().j(this.up).j(), 0).edit().putString("tnc_config_str", "").apply();
                    com.bytedance.sdk.component.g.r.r.j(this.j, 1, "", this.up);
                    throw th2;
                }
            }
        }
    }

    public void xt() {
        try {
            String strJ = com.bytedance.sdk.component.g.r.r.j(this.j, 1, this.up);
            if (TextUtils.isEmpty(strJ)) {
                com.bytedance.sdk.component.g.r.cw.xt("TNCConfigHandler", "loadLocalConfigForOtherProcess, data empty");
                return;
            }
            cw cwVarXt = xt(new JSONObject(strJ));
            StringBuilder sb = new StringBuilder("loadLocalConfigForOtherProcess, config: ");
            sb.append(cwVarXt == null ? "null" : cwVarXt.toString());
            com.bytedance.sdk.component.g.r.cw.xt("TNCConfigHandler", sb.toString());
            if (cwVarXt != null) {
                this.xt = cwVarXt;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.g.r.cw.xt("TNCConfigHandler", "loadLocalConfigForOtherProcess, except: " + th.getMessage());
        }
    }

    private cw xt(JSONObject jSONObject) {
        try {
            cw cwVar = new cw();
            if (jSONObject.has("local_enable")) {
                cwVar.j = jSONObject.getInt("local_enable") != 0;
            }
            if (jSONObject.has("probe_enable")) {
                cwVar.xt = jSONObject.getInt("probe_enable") != 0;
            }
            if (jSONObject.has("local_host_filter")) {
                JSONArray jSONArray = jSONObject.getJSONArray("local_host_filter");
                HashMap map = new HashMap();
                if (jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String string = jSONArray.getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            map.put(string, 0);
                        }
                    }
                }
                cwVar.cw = map;
            } else {
                cwVar.cw = null;
            }
            if (jSONObject.has("host_replace_map")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("host_replace_map");
                HashMap map2 = new HashMap();
                if (jSONObject2.length() > 0) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String string2 = jSONObject2.getString(next);
                        if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string2)) {
                            map2.put(next, string2);
                        }
                    }
                }
                cwVar.r = map2;
            } else {
                cwVar.r = null;
            }
            cwVar.up = jSONObject.optInt("req_to_cnt", cwVar.up);
            cwVar.m = jSONObject.optInt("req_to_api_cnt", cwVar.m);
            cwVar.ae = jSONObject.optInt("req_to_ip_cnt", cwVar.ae);
            cwVar.tl = jSONObject.optInt("req_err_cnt", cwVar.tl);
            cwVar.g = jSONObject.optInt("req_err_api_cnt", cwVar.g);
            cwVar.oq = jSONObject.optInt("req_err_ip_cnt", cwVar.oq);
            cwVar.qv = jSONObject.optInt("update_interval", cwVar.qv);
            cwVar.vl = jSONObject.optInt("update_random_range", cwVar.vl);
            cwVar.jy = jSONObject.optString("http_code_black", cwVar.jy);
            return cwVar;
        } catch (Throwable th) {
            vl.j(th);
            return null;
        }
    }

    public void j() {
        if (this.cw) {
            String string = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(this.j, ae.j().j(this.up).j(), 0).getString("tnc_config_str", null);
            if (TextUtils.isEmpty(string)) {
                com.bytedance.sdk.component.g.r.cw.xt("TNCConfigHandler", "loadLocalConfig: no existed");
                return;
            }
            try {
                cw cwVarXt = xt(new JSONObject(string));
                if (cwVarXt != null) {
                    this.xt = cwVarXt;
                }
                StringBuilder sb = new StringBuilder("loadLocalConfig: ");
                sb.append(cwVarXt == null ? "null" : cwVarXt.toString());
                com.bytedance.sdk.component.g.r.cw.xt("TNCConfigHandler", sb.toString());
            } catch (Throwable th) {
                vl.j(th);
                com.bytedance.sdk.component.g.r.cw.xt("TNCConfigHandler", "loadLocalConfig: except: " + th.getMessage());
            }
        }
    }
}
