package com.bytedance.msdk.up.j;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.msdk.core.tl.g;
import com.bytedance.msdk.tl.l;
import com.bytedance.sdk.component.utils.vl;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class r implements cw<g> {
    private Context j;

    public r(Context context) {
        if (context != null) {
            this.j = context.getApplicationContext();
        }
    }

    @Override // com.bytedance.msdk.up.j.up
    public synchronized void delete(String str) {
        if (str.contains(HXBridgeUtil.UNDERLINE_STR)) {
            throw new RuntimeException(" has slotId");
        }
        if (this.j != null && !TextUtils.isEmpty(str)) {
            l.j("pacing_".concat(str), this.j).m(str);
        }
    }

    @Override // com.bytedance.msdk.up.j.up
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public synchronized void xt(g gVar) {
        if (this.j != null && gVar != null) {
            l lVarJ = l.j("pacing_" + gVar.xt(), this.j);
            String strR = gVar.r();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("unity_id", gVar.r());
                if (!gVar.j()) {
                    jSONObject.put("waterfall_show_rules_version", gVar.up());
                    jSONObject.put("adn_rit_show_rules_version", gVar.m());
                }
                jSONObject.put("timing_mode", gVar.ae());
                StringBuilder sb = new StringBuilder();
                sb.append(gVar.g());
                jSONObject.put("show_pacing", sb.toString());
                jSONObject.put("show_pacing_rule_id", gVar.oq());
                StringBuilder sb2 = new StringBuilder();
                sb2.append(gVar.qv());
                jSONObject.put("show_time", sb2.toString());
                lVarJ.j(strR, jSONObject.toString());
            } catch (JSONException e) {
                vl.j(e);
            }
        }
    }

    @Override // com.bytedance.msdk.up.j.up
    public synchronized g query(String str) {
        if (!str.contains(HXBridgeUtil.UNDERLINE_STR)) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return j(l.j("pacing_".concat(str), this.j).xt(str, ""), false);
        }
        throw new RuntimeException(" has slotId");
    }

    @Override // com.bytedance.msdk.up.j.up
    public synchronized void delete(String str, String str2) {
        if (!str.contains(HXBridgeUtil.UNDERLINE_STR)) {
            if (this.j != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                l.j("pacing_".concat(str), this.j).m(str + HXBridgeUtil.UNDERLINE_STR + str2);
            }
        } else {
            throw new RuntimeException(" has slotId");
        }
    }

    @Override // com.bytedance.msdk.up.j.up
    public synchronized g query(String str, String str2) {
        if (!str.contains(HXBridgeUtil.UNDERLINE_STR)) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return j(l.j("pacing_".concat(str), this.j).xt(str + HXBridgeUtil.UNDERLINE_STR + str2, ""), true);
        }
        throw new RuntimeException(" has slotId");
    }

    private g j(String str, boolean z) {
        String str2;
        String string;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String[] strArrSplit = jSONObject.getString("unity_id").split(HXBridgeUtil.UNDERLINE_STR);
            String str3 = strArrSplit.length > 0 ? strArrSplit[0] : "";
            String str4 = strArrSplit.length > 1 ? strArrSplit[1] : "";
            if (z) {
                str2 = "";
                string = str2;
            } else {
                String string2 = jSONObject.getString("waterfall_show_rules_version");
                string = jSONObject.getString("adn_rit_show_rules_version");
                str2 = string2;
            }
            return new g(str3, str4, str2, string, jSONObject.getInt("timing_mode"), jSONObject.getString("show_pacing"), jSONObject.getString("show_pacing_rule_id"), jSONObject.getString("show_time"));
        } catch (JSONException e) {
            vl.j(e);
            return null;
        }
    }

    @Override // com.bytedance.msdk.up.j.cw
    public synchronized void j(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        g gVarQuery = query(str);
        if (gVarQuery != null) {
            gVarQuery.j(j);
            xt(gVarQuery);
        }
    }

    @Override // com.bytedance.msdk.up.j.cw
    public synchronized void j(String str, String str2, long j) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            g gVarQuery = query(str, str2);
            if (gVarQuery != null) {
                gVarQuery.j(j);
                xt(gVarQuery);
            }
        }
    }
}
