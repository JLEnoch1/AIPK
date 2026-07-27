package com.bytedance.msdk.up;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.baidu.location.LocationConst;
import com.baidu.mapapi.SDKInitializer;
import com.bytedance.msdk.tl.l;
import com.bytedance.msdk.tl.rn;
import com.bytedance.msdk.tl.v;
import com.bytedance.msdk.tl.x;
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.bt;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j implements com.bytedance.sdk.component.tl.xt.r.j.xt {
    public static final String cw = UUID.randomUUID().toString();
    public final String j;
    public final JSONObject xt;

    public j(String str, JSONObject jSONObject) {
        this.j = str;
        this.xt = jSONObject;
    }

    private static void cw(JSONObject jSONObject, r rVar) throws JSONException {
        if (jSONObject == null || rVar == null) {
            return;
        }
        if ("media_fill_fail".equals(rVar.j) || "media_fill".equals(rVar.j) || "bidding_adm_load".equals(rVar.j) || "bidding_adm_load_fail".equals(rVar.j) || "mediation_fill".equals(rVar.j) || "mediation_request_end".equals(rVar.j) || "mediation_video_cached".equals(rVar.j) || "get_config_final".equals(rVar.j) || "sdk_init_end".equals(rVar.j) || "sdk_backstage".equals(rVar.j) || "mediation_request".equals(rVar.j) || "rit_map_query".equals(rVar.j) || "return_bidding_result".equals(rVar.j)) {
            jSONObject.putOpt("duration", Long.valueOf(rVar.w));
        }
    }

    @Override // com.bytedance.sdk.component.tl.xt.r.j.xt
    public JSONObject j(String str) {
        return this.xt;
    }

    public String toString() {
        return "AdEvent{localId='" + this.j + "', event=" + this.xt + '}';
    }

    @Override // com.bytedance.sdk.component.tl.xt.r.j.xt
    public long xt() {
        JSONObject jSONObject = this.xt;
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.has("params") ? this.xt.optJSONObject("params") : this.xt;
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("event_extra");
                if (!TextUtils.isEmpty(strOptString)) {
                    try {
                        return new JSONObject(strOptString).optLong("eventIndex");
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        return 0L;
    }

    @Override // com.bytedance.sdk.component.tl.xt.r.j.xt
    public long j() {
        JSONObject jSONObject = this.xt;
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.has("params") ? this.xt.optJSONObject("params") : this.xt;
            if (jSONObjectOptJSONObject != null) {
                return jSONObjectOptJSONObject.optLong("timestamp");
            }
        }
        return 0L;
    }

    public static JSONObject j(r rVar, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("device_info", v.j());
            if (rVar != null) {
                jSONObject2.putOpt("type", rVar.j);
                jSONObject2.putOpt(LocationConst.HDYawConst.KEY_HD_YAW_LINK_ID, rVar.xt);
                jSONObject2.putOpt(MediationConstant.EXTRA_ADN_NAME, rVar.cw);
                jSONObject2.putOpt("ad_sdk_version", rVar.r);
                jSONObject2.putOpt("rit_cpm", rVar.ae);
                jSONObject2.putOpt("mediation_rit", rVar.m);
                jSONObject2.putOpt("adtype", Integer.valueOf(rVar.i));
                jSONObject2.putOpt("error_msg", rVar.qv);
                jSONObject2.putOpt(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(rVar.ws));
                jSONObject2.putOpt("creative_id", rVar.vl);
                jSONObject2.putOpt("exchange_rate", rVar.tj);
                jSONObject2.putOpt("msdk_session_id", cw);
                jSONObject2.putOpt("is_trusteeship_monetize", Integer.valueOf(com.bytedance.msdk.core.xt.xt().j()));
                String strXt = com.bytedance.msdk.core.qv.j.j().xt(com.bytedance.msdk.core.xt.xt().jy());
                if (strXt != null) {
                    jSONObject2.putOpt("app_abtest", strXt);
                }
                j(jSONObject2, rVar);
                cw(jSONObject2, rVar);
                xt(rVar, jSONObject);
                if (!"total_load_fail".equalsIgnoreCase(rVar.j) && !"adapter_request_fail".equalsIgnoreCase(rVar.j)) {
                    jSONObject2.putOpt("req_id", TextUtils.isEmpty(rVar.up) ? rVar.xt + HXBridgeUtil.UNDERLINE_STR + rVar.m : rVar.up);
                }
                jSONObject2.putOpt(bt.O, com.bytedance.msdk.core.xt.xt().tl());
                com.bytedance.msdk.core.oq.j jVarJ = com.bytedance.msdk.core.xt.xt().j(MediationConstant.ADN_PANGLE);
                if (jVarJ != null) {
                    jSONObject2.putOpt("app_id", jVarJ.j());
                } else {
                    jSONObject2.putOpt("app_id", com.bytedance.msdk.core.j.qv().vl());
                }
                long j = rVar.g;
                if (j != 0) {
                    jSONObject2.putOpt("waterfall_id", Long.valueOf(j));
                }
                if (!TextUtils.isEmpty(rVar.oq)) {
                    jSONObject2.putOpt("version", rVar.oq);
                }
                Map<String, Object> map = rVar.f;
                if (map != null && map.size() > 0) {
                    for (String str : rVar.f.keySet()) {
                        Object obj = rVar.f.get(str);
                        if (!TextUtils.isEmpty(str) && obj != null) {
                            jSONObject2.putOpt(str, obj);
                        }
                    }
                }
            }
            jSONObject2.putOpt("event_extra", jSONObject != null ? jSONObject.toString() : null);
            jSONObject2.putOpt("app_version", rn.cw());
            jSONObject2.putOpt(Constants.KEY_CONN_TYPE, Integer.valueOf(x.up()));
            xt(jSONObject2, rVar);
            jSONObject2.putOpt("mediation_sdk_version", com.bytedance.msdk.xt.xt.xt());
            jSONObject2.putOpt(PluginConstants.KEY_PLUGIN_VERSION, com.bytedance.msdk.xt.xt.r());
            try {
                jSONObject2.put("device_score", Double.parseDouble(com.bytedance.sdk.openadsdk.core.ch.j.j().j("DeviceRate", "bytebench_value")));
            } catch (NumberFormatException unused) {
                jSONObject2.put("device_score", -1);
            }
        } catch (Throwable th) {
            try {
                j(jSONObject2, th, rVar);
            } catch (Throwable unused2) {
            }
        }
        return jSONObject2;
    }

    private static void xt(JSONObject jSONObject, r rVar) throws JSONException {
        if (jSONObject != null && rVar != null) {
            if (TextUtils.equals(rVar.j, "sdk_init")) {
                jSONObject.putOpt("timestamp", Long.valueOf(com.bytedance.msdk.api.r.oq.xt()));
                return;
            }
            if (TextUtils.equals(rVar.j, "start_up")) {
                jSONObject.putOpt("timestamp", Long.valueOf(com.bytedance.msdk.api.r.oq.cw()));
                return;
            } else if (rVar.j() != -1) {
                jSONObject.putOpt("timestamp", Long.valueOf(rVar.j()));
                return;
            } else {
                jSONObject.putOpt("timestamp", Long.valueOf(System.currentTimeMillis()));
                return;
            }
        }
        jSONObject.putOpt("timestamp", Long.valueOf(System.currentTimeMillis()));
    }

    public String cw() {
        if (TextUtils.isEmpty(this.j) || this.xt == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("localId", this.j);
            jSONObject.putOpt(NotificationCompat.CATEGORY_EVENT, this.xt);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    private static void xt(r rVar, JSONObject jSONObject) {
        if (rVar != null) {
            if ("media_request".equals(rVar.j) || "media_fill".equals(rVar.j) || "media_fill_fail".equals(rVar.j) || "get_bidding_adm_to_adn".equals(rVar.j) || "bidding_adm_load".equals(rVar.j) || "bidding_adm_load_fail".equals(rVar.j) || "bidding_win_event".equals(rVar.j) || "media_show_is_ready".equals(rVar.j) || "media_will_show".equals(rVar.j) || "media_show".equals(rVar.j) || "media_show_fail".equals(rVar.j) || "media_show_listen".equals(rVar.j) || "media_show_fail_listen".equals(rVar.j) || "media_click_listen".equals(rVar.j) || "sdk_init".equals(rVar.j) || "sdk_init_end".equals(rVar.j) || "get_config_start".equals(rVar.j) || "get_config_final".equals(rVar.j) || "mediation_request".equals(rVar.j) || "mediation_fill".equals(rVar.j) || "mediation_request_end".equals(rVar.j) || "total_load_fail".equals(rVar.j)) {
                rVar.j("grouping_params", com.bytedance.msdk.core.ws.xt.xt());
                JSONObject jSONObjectCw = com.bytedance.msdk.core.ws.xt.cw();
                if (jSONObjectCw != null) {
                    rVar.j("user_defined_grouping_params", jSONObjectCw.toString());
                } else {
                    rVar.j("user_defined_grouping_params", null);
                }
                com.bytedance.msdk.core.g.r.j(rVar.tl, rVar.j, rVar.i, jSONObject);
            }
        }
    }

    private static void j(JSONObject jSONObject, r rVar) throws JSONException {
        if (jSONObject == null || rVar == null) {
            return;
        }
        int i = rVar.mi;
        if (i != -1) {
            jSONObject.putOpt("result", Integer.valueOf(i));
        }
        int i2 = rVar.kt;
        if (i2 != -1) {
            jSONObject.putOpt("status_code", Integer.valueOf(i2));
        }
        String str = rVar.av;
        if (str != null) {
            jSONObject.putOpt("show_sort", str);
        }
        String str2 = rVar.az;
        if (str2 != null) {
            jSONObject.putOpt("load_sort", str2);
        }
        String str3 = rVar.jy;
        if (str3 != null) {
            jSONObject.putOpt("req_bidding_type", str3);
        }
        jSONObject.putOpt(MediationConstant.KEY_GM_PRIME_RIT, rVar.tl);
    }

    private static void j(JSONObject jSONObject, Throwable th, r rVar) throws JSONException {
        if (jSONObject != null && th != null) {
            String strOptString = jSONObject.optString("event_extra");
            if (!TextUtils.isEmpty(strOptString)) {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                jSONObject2.putOpt("err_msg_comm", th.toString());
                jSONObject.putOpt("event_extra", jSONObject2.toString());
            }
        }
        if (rVar == null || th == null) {
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.putOpt("comm_eventId", rVar.f.get("event_id"));
        jSONObject3.putOpt("err_msg_comm", th.toString());
        l.j(jSONObject3);
    }
}
