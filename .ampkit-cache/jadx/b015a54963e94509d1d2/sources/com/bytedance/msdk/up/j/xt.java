package com.bytedance.msdk.up.j;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.msdk.tl.l;
import com.bytedance.sdk.component.utils.vl;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements j<com.bytedance.msdk.core.tl.ae> {
    private Context j;

    public xt(Context context) {
        if (context != null) {
            this.j = context.getApplicationContext();
        }
    }

    private void cw(com.bytedance.msdk.core.tl.ae aeVar) {
        if (this.j == null || aeVar == null) {
            return;
        }
        l lVarJ = l.j("freqctl_" + aeVar.xt(), this.j);
        JSONObject jSONObjectJ = j(aeVar, false);
        if (jSONObjectJ != null) {
            lVarJ.j(aeVar.r(), jSONObjectJ.toString());
        }
    }

    @Override // com.bytedance.msdk.up.j.up
    public synchronized void delete(String str) {
        if (this.j != null && !TextUtils.isEmpty(str)) {
            l.j("freqctl_".concat(String.valueOf(str)), this.j).m(str);
        }
    }

    @Override // com.bytedance.msdk.up.j.up
    /* JADX INFO: renamed from: j, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public synchronized void xt(com.bytedance.msdk.core.tl.ae aeVar) {
        if (this.j != null && aeVar != null) {
            l lVarJ = l.j("freqctl_" + aeVar.xt(), this.j);
            String strR = aeVar.r();
            JSONObject jSONObjectJ = j(aeVar, true);
            if (jSONObjectJ != null) {
                lVarJ.j(strR, jSONObjectJ.toString());
            }
        }
    }

    @Override // com.bytedance.msdk.up.j.j
    /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
    public synchronized void j(com.bytedance.msdk.core.tl.ae aeVar) {
        if (aeVar != null) {
            cw(aeVar);
        }
    }

    @Override // com.bytedance.msdk.up.j.up
    public synchronized com.bytedance.msdk.core.tl.ae query(String str) {
        if (this.j == null) {
            return null;
        }
        return j(l.j("freqctl_".concat(String.valueOf(str)), this.j).xt(str, ""), false);
    }

    @Override // com.bytedance.msdk.up.j.up
    public synchronized void delete(String str, String str2) {
        if (this.j != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            l.j("freqctl_".concat(String.valueOf(str)), this.j).m(str + HXBridgeUtil.UNDERLINE_STR + str2);
        }
    }

    @Override // com.bytedance.msdk.up.j.up
    public synchronized com.bytedance.msdk.core.tl.ae query(String str, String str2) {
        if (this.j == null) {
            return null;
        }
        return j(l.j("freqctl_".concat(String.valueOf(str)), this.j).xt(str + HXBridgeUtil.UNDERLINE_STR + str2, ""), true);
    }

    private JSONObject j(com.bytedance.msdk.core.tl.ae aeVar, boolean z) {
        if (aeVar == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("unity_id", aeVar.r());
            if (aeVar.j()) {
                jSONObject.put("adn_rit_show_rules_version", aeVar.m());
            } else {
                jSONObject.put("waterfall_show_rules_version", aeVar.up());
            }
            jSONObject.put("timing_mode", aeVar.ae());
            jSONObject.put("show_freqctl_rules", z ? aeVar.g() : aeVar.oq());
            return jSONObject;
        } catch (JSONException e) {
            vl.j(e);
            return null;
        }
    }

    private com.bytedance.msdk.core.tl.ae j(String str, boolean z) {
        String string;
        String string2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String[] strArrSplit = jSONObject.getString("unity_id").split(HXBridgeUtil.UNDERLINE_STR);
            String str2 = strArrSplit.length > 0 ? strArrSplit[0] : "";
            String str3 = strArrSplit.length > 1 ? strArrSplit[1] : "";
            if (z) {
                string2 = jSONObject.getString("adn_rit_show_rules_version");
                string = "";
            } else {
                string = jSONObject.getString("waterfall_show_rules_version");
                string2 = "";
            }
            return new com.bytedance.msdk.core.tl.ae(str2, str3, string, string2, jSONObject.getInt("timing_mode"), jSONObject.getString("show_freqctl_rules"));
        } catch (JSONException e) {
            vl.j(e);
            return null;
        }
    }
}
