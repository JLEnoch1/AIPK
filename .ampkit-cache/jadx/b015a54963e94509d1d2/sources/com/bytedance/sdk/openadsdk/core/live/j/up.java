package com.bytedance.sdk.openadsdk.core.live.j;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.i;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.accs.common.Constants;
import java.util.HashMap;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes3.dex */
public class up extends j {
    private String xt(n nVar, Map<String, Object> map) {
        if (nVar == null) {
            return "";
        }
        try {
            Uri uriJ = com.bytedance.sdk.openadsdk.core.live.cw.j(Uri.parse("sslocal://webcast_room"), j(nVar, map));
            vl.j("TTLiveSDkBridge", "link: " + uriJ.toString());
            return uriJ.toString();
        } catch (Throwable th) {
            vl.j(th);
            vl.r("TTLiveSDkBridge", "link: null");
            return "";
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public String ae() {
        if (this.j == null) {
            return null;
        }
        try {
            Object objApply = this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(3).j(Object.class).j(0, 4).xt());
            if (objApply instanceof String) {
                return (String) objApply;
            }
            return null;
        } catch (Throwable th) {
            vl.xt("TTLiveSDkBridge", th);
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public int b_(n nVar) {
        if (this.j != null) {
            long jXt = xt(nVar);
            if (jXt == 0) {
                return 1;
            }
            try {
                Bundle bundle = new Bundle();
                bundle.putLong("room_id", jXt);
                Object objApply = this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(3).j(Object.class).j(0, 2).j(1, bundle).xt());
                if (objApply instanceof Integer) {
                    return ((Integer) objApply).intValue();
                }
            } catch (Throwable th) {
                vl.xt("TTLiveSDkBridge", th);
            }
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public int j(com.bytedance.sdk.openadsdk.core.live.xt.xt xtVar, boolean z) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public void j(com.bytedance.sdk.openadsdk.av.r rVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public void j(String str, boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public boolean m() {
        return xt() == 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public void r() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public JSONObject tl() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public int up() {
        boolean zBooleanValue = false;
        if (this.j != null) {
            try {
                Object objApply = this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(3).j(Object.class).j(0, 3).xt());
                if (objApply instanceof Boolean) {
                    zBooleanValue = ((Boolean) objApply).booleanValue();
                }
            } catch (Throwable th) {
                vl.xt("TTLiveSDkBridge", th);
            }
        }
        return zBooleanValue ? 2 : 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.j
    protected boolean x_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public int xt(Context context, n nVar, Map<String, Object> map) {
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0093  */
    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int j(Context context, n nVar, Map<String, Object> map) {
        int i;
        String str;
        if (context == null || nVar == null) {
            return -1;
        }
        if (!a_(nVar)) {
            vl.j("TTLiveSDkBridge", "mata has not le property");
            return -1;
        }
        String str2 = map != null ? (String) map.get("event_tag") : "";
        int iWw = nVar.ww();
        int iIntValue = 1;
        if (!m()) {
            j(nVar, str2, iWw, 1, iWw == 7 ? 1 : 2);
            return 1;
        }
        if (this.j != null) {
            int iCw = 0;
            Object objApply = this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(0).j(Integer.class).j(0, xt(nVar, map)).xt());
            iIntValue = objApply != null ? ((Integer) objApply).intValue() : 0;
            if (iIntValue == 0) {
                if (j(nVar, 0) && (iCw = cw(nVar)) == 0) {
                    try {
                        new com.bytedance.sdk.openadsdk.core.live.cw.j().j(str2).j(context, nVar);
                    } catch (Exception e) {
                        vl.j(e);
                        iCw = 3;
                    }
                }
                if (iIntValue != 0) {
                    str = "le openliv succ";
                } else {
                    str = "callR: " + iIntValue;
                }
                vl.j("TTLiveSDkBridge", str);
                i = iCw;
            } else {
                iCw = 3;
                if (iIntValue != 0) {
                }
                vl.j("TTLiveSDkBridge", str);
                i = iCw;
            }
        } else {
            i = 1;
        }
        j(nVar, str2, iWw, iWw, i);
        return iIntValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(String str, n nVar, long j) {
        try {
            if (this.j == null) {
                return;
            }
            Map<String, String> mapJ = j(nVar, (Map<String, Object>) null);
            Map<String, String> mapJ2 = com.bytedance.sdk.openadsdk.core.video.cw.j.j(v.getContext());
            mapJ2.put("room_id", mapJ.get("room_id"));
            mapJ2.put("anchor_id", mapJ.get("owner_open_id"));
            mapJ2.put("enter_from_merge", mapJ.get("enter_from_merge"));
            mapJ2.put("enter_method", mapJ.get("enter_method"));
            mapJ2.put(AgooConstants.ACTION_TYPE, AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK);
            mapJ2.put("request_id", mapJ.get("request_id"));
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            mapJ2.put("duration", sb.toString());
            mapJ2.put("is_other_channel", "union_ad");
            mapJ2.put("IESLiveEffectAdTrackExtraServiceKey", mapJ.get("IESLiveEffectAdTrackExtraServiceKey"));
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : mapJ2.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(4).j(Void.class).j(0, str).j(1, jSONObject).xt());
        } catch (Throwable th) {
            if (vl.cw()) {
                vl.cw("TTInnerLiveHelper", "Throwable : ", th);
            }
        }
    }

    public Map<String, String> j(n nVar, Map<String, Object> map) {
        HashMap map2 = new HashMap();
        if (nVar == null) {
            return map2;
        }
        map2.put("room_id", nVar.re());
        if (this.j != null) {
            int iTl = uf.tl(nVar);
            String str = (String) this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(1).j(String.class).j(0, Integer.valueOf(iTl)).xt());
            String str2 = (String) this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(2).j(String.class).j(0, Integer.valueOf(iTl)).j(1, Boolean.valueOf(com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVar))).xt());
            map2.put("enter_from_merge", str);
            map2.put("enter_method", str2);
        }
        map2.put(Constants.KEY_HOST, "aweme");
        map2.put("is_other_channel", "union_ad");
        String strJ = j(nVar, nVar.kb(), map);
        if (!TextUtils.isEmpty(strJ)) {
            map2.put("ecom_live_params", strJ);
        }
        i iVarM125if = nVar.m125if();
        if (iVarM125if != null && !TextUtils.isEmpty(iVarM125if.xt())) {
            try {
                Uri uri = Uri.parse(iVarM125if.xt());
                JSONObject jSONObject = new JSONObject(uri.getQueryParameter("ad_data_params"));
                String strOptString = jSONObject.optString(MediationConstant.EXTRA_LOG_EXTRA);
                JSONObject jSONObject2 = new JSONObject();
                if (!TextUtils.isEmpty(strOptString)) {
                    JSONObject jSONObject3 = new JSONObject(strOptString);
                    jSONObject3.put("ad_event_aid", jSONObject.optString("aid"));
                    jSONObject3.put("ad_event_source", com.bytedance.sdk.openadsdk.core.live.cw.j(uri, "source"));
                    jSONObject3.put("ad_event_gd_label", com.bytedance.sdk.openadsdk.core.live.cw.j(uri, "gd_label"));
                    jSONObject3.put("ad_event_union_user_id", com.bytedance.sdk.openadsdk.core.live.cw.j(uri, "union_user_id"));
                    jSONObject3.put("ad_event_app_siteid", oq.i().f());
                    jSONObject3.put("ad_event_live_type", "1");
                    map2.put(MediationConstant.EXTRA_LOG_EXTRA, jSONObject3.toString());
                    jSONObject2.put(MediationConstant.EXTRA_LOG_EXTRA, jSONObject3.toString());
                }
                String strOptString2 = jSONObject.optString("cid");
                jSONObject2.put("creativeID", strOptString2);
                map2.put("creative_id", strOptString2);
                map2.put("IESLiveEffectAdTrackExtraServiceKey", jSONObject2.toString());
                String strJ2 = com.bytedance.sdk.openadsdk.core.live.cw.j(uri, "owner_open_id");
                if (TextUtils.isEmpty(strJ2)) {
                    strJ2 = com.bytedance.sdk.openadsdk.core.live.cw.j(uri, "user_id");
                }
                map2.put("owner_open_id", strJ2);
                String strJ3 = com.bytedance.sdk.openadsdk.core.live.cw.j(uri, "pangle_live_room_data");
                if (!TextUtils.isEmpty(strJ3)) {
                    map2.put("pangle_live_room_data", strJ3);
                }
                map2.put("request_id", com.bytedance.sdk.openadsdk.core.live.cw.j(uri, "request_id"));
            } catch (Exception e) {
                vl.j(e);
            }
        }
        return map2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public int xt() {
        if (this.j != null) {
            try {
                Object objApply = this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(3).j(Object.class).j(0, 1).xt());
                if (objApply instanceof Integer) {
                    return ((Integer) objApply).intValue();
                }
            } catch (Throwable th) {
                vl.xt("TTLiveSDkBridge", th);
            }
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public boolean j(n nVar) {
        return a_(nVar) && this.j != null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.j, com.bytedance.sdk.openadsdk.core.live.j.r
    public void j(final String str, final n nVar, final long j) {
        com.bytedance.sdk.openadsdk.l.ae.xt(new g("csj_live_log_event_v2") { // from class: com.bytedance.sdk.openadsdk.core.live.j.up.1
            @Override // java.lang.Runnable
            public void run() {
                up.this.xt(str, nVar, j);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public int j(n nVar, cw cwVar, String str) {
        if (nVar == null || TextUtils.isEmpty(nVar.qb()) || this.j == null) {
            return -1;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("schema", nVar.qb());
            Object objApply = this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(3).j(Object.class).j(0, 5).j(1, bundle).xt());
            if (objApply == null) {
                return 4;
            }
            if (objApply instanceof Integer) {
                return ((Integer) objApply).intValue();
            }
        } catch (Throwable unused) {
        }
        return -1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public int j(String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("schema", str);
            Object objApply = this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(3).j(Object.class).j(0, 6).j(1, bundle).xt());
            if (objApply instanceof Integer) {
                return ((Integer) objApply).intValue();
            }
        } catch (Throwable unused) {
        }
        return 0;
    }
}
