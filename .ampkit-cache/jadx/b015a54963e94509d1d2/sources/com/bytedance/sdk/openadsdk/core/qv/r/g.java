package com.bytedance.sdk.openadsdk.core.qv.r;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.rn.la;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.tj;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes3.dex */
public class g {

    public static class j extends com.bytedance.sdk.component.oq.g {
        private n cw;
        private tl j;
        private boolean r;
        private Function<SparseArray<Object>, Object> up;
        private com.bytedance.sdk.openadsdk.core.qv.cw.xt.j xt;

        private j(tl tlVar, boolean z) {
            JSONObject jSONObjectR;
            JSONObject jSONObjectUp;
            n nVar;
            super("LogTask");
            this.j = tlVar;
            this.r = z;
            this.up = com.bytedance.sdk.openadsdk.core.oq.i().gx();
            tl tlVar2 = this.j;
            if (tlVar2 == null || tlVar2.r() == null || (jSONObjectR = this.j.r()) == null) {
                return;
            }
            String strOptString = jSONObjectR.optString("ad_extra_data");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strOptString).optJSONObject(com.bytedance.sdk.openadsdk.core.qv.j.oq.EXTRA_DOWN_INFO_KEY);
                com.bytedance.sdk.openadsdk.core.qv.cw.xt.j jVarJ = com.bytedance.sdk.openadsdk.core.qv.cw.xt.j.j(jSONObjectOptJSONObject);
                this.xt = jVarJ;
                if (jVarJ == null) {
                    return;
                }
                jVarJ.j(tlVar.xt());
                this.xt.xt(this.j.cw());
                this.cw = this.xt.j;
                if (h.xt < 4400 || (jSONObjectUp = tlVar.up()) == null || (nVar = this.cw) == null || j(jSONObjectUp, nVar.ot())) {
                    return;
                }
                this.cw.tj(jSONObjectUp.toString());
                this.cw.kt(String.valueOf(jSONObjectUp.optLong("creative_id")));
                JSONObject jSONObjectTv = this.cw.tv();
                jSONObjectOptJSONObject.put("material_meta", jSONObjectTv);
                com.bytedance.sdk.openadsdk.core.qv.cw.xt.j jVarJ2 = com.bytedance.sdk.openadsdk.core.qv.cw.xt.j.j(jSONObjectOptJSONObject);
                if (jVarJ2 == null) {
                    return;
                }
                this.xt = jVarJ2;
                jVarJ2.xt(tlVar.cw());
                this.j = tl.j().j(tlVar.xt()).xt(tlVar.cw()).j(jSONObjectTv).xt(jSONObjectR);
                this.cw = this.xt.j;
            } catch (Exception unused) {
            }
        }

        private Context getContext() {
            return v.getContext();
        }

        public static j j(tl tlVar, boolean z) {
            return new j(tlVar, z);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                tl tlVar = this.j;
                if (tlVar == null) {
                    return;
                }
                String strXt = tlVar.xt();
                com.bytedance.sdk.component.utils.vl.j("pl_LibEventLogger", "label: " + this.j.cw() + " tag: " + strXt);
                com.bytedance.sdk.openadsdk.core.qv.cw.xt.j jVar = this.xt;
                if (jVar != null && !TextUtils.isEmpty(jVar.xt)) {
                    strXt = this.xt.xt;
                }
                if (this.up != null) {
                    Object objApply = this.up.apply(com.bytedance.sdk.openadsdk.i.r.j().j(2).j(Boolean.class).j(0, new la().j("tagIntercept", strXt).j("label", this.j.cw()).j("meta", this.cw.tv().toString())).xt());
                    if (objApply != null && ((Boolean) objApply).booleanValue()) {
                        return;
                    }
                }
                if (this.xt != null && this.cw != null && !TextUtils.isEmpty(this.j.xt()) && !TextUtils.isEmpty(this.j.cw())) {
                    JSONObject jSONObjectJ = g.j(this.j.r());
                    String str = this.xt.xt;
                    if (!j(this.j.xt()) || AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK.equals(this.j.cw())) {
                        return;
                    }
                    jSONObjectJ.remove(com.bytedance.sdk.openadsdk.core.qv.j.oq.EXTRA_DOWN_INFO_KEY);
                    jSONObjectJ.putOpt("obm_convert", tj.cw(this.cw));
                    com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.cw, str, this.j.cw(), jSONObjectJ);
                }
            } catch (Throwable unused) {
            }
        }

        private boolean j(JSONObject jSONObject, JSONObject jSONObject2) {
            if (jSONObject != null && jSONObject2 != null) {
                long jOptLong = jSONObject.optLong(MediationConstant.EXTRA_ADID);
                long jOptLong2 = jSONObject2.optLong(MediationConstant.EXTRA_ADID);
                String strOptString = jSONObject.optString("req_id");
                String strOptString2 = jSONObject2.optString("req_id");
                long jOptLong3 = jSONObject.optLong("creative_id");
                long jOptLong4 = jSONObject2.optLong("creative_id");
                String strOptString3 = jSONObject.optString("origin_req_id");
                String strOptString4 = jSONObject2.optString("origin_req_id");
                if (jOptLong != 0 && jOptLong == jOptLong2 && jOptLong3 != 0 && jOptLong3 == jOptLong4) {
                    return (TextUtils.isEmpty(strOptString3) || TextUtils.isEmpty(strOptString4)) ? TextUtils.equals(strOptString, strOptString2) : TextUtils.equals(strOptString3, strOptString4);
                }
            }
            return false;
        }

        private boolean j(String str) {
            return this.r || g.cw(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean cw(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return "embeded_ad".equals(str) || "draw_ad".equals(str) || "draw_ad_landingpage".equals(str) || "banner_ad".equals(str) || "banner_call".equals(str) || "banner_ad_landingpage".equals(str) || "feed_call".equals(str) || "embeded_ad_landingpage".equals(str) || "interaction".equals(str) || "interaction_call".equals(str) || "interaction_landingpage".equals(str) || "slide_banner_ad".equals(str) || "splash_ad".equals(str) || "fullscreen_interstitial_ad".equals(str) || "splash_ad_landingpage".equals(str) || "rewarded_video".equals(str) || "rewarded_video_landingpage".equals(str) || "openad_sdk_download_complete_tag".equals(str) || "fullscreen_interstitial_ad_landingpage".equals(str) || "stream".equals(str);
    }

    public static JSONObject j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("ad_extra_data");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        try {
            return new JSONObject(strOptString);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return null;
        }
    }

    public static boolean j(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains(com.bytedance.sdk.openadsdk.core.qv.j.oq.EXTRA_DOWN_INFO_KEY);
    }
}
