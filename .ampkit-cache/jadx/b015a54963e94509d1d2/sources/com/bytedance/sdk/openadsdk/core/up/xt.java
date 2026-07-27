package com.bytedance.sdk.openadsdk.core.up;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.tj.tl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private static final HashMap<String, j> j = new HashMap<>();

    public static class j {
        private int r;
        private long j = 0;
        private int xt = 0;
        private int cw = 0;

        public j(tl.xt xtVar) {
            this.r = xtVar.qv();
        }

        public void j(tl.xt xtVar) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (xtVar.m() > 0) {
                if (jCurrentTimeMillis - this.j < xtVar.m()) {
                    this.xt++;
                    this.r += xtVar.ae();
                }
                this.j = jCurrentTimeMillis;
            }
            if (xtVar.tl() > 0) {
                int i = this.cw + 1;
                this.cw = i;
                if (i > xtVar.tl()) {
                    this.r += xtVar.g();
                }
            }
        }

        public void xt(tl.xt xtVar) {
            this.cw = 0;
            this.xt = 0;
            this.r += xtVar.oq();
            this.r = Math.min(xtVar.qv(), this.r);
        }

        public int j(int i, tl.xt xtVar) {
            int i2 = this.r - i;
            if (i2 < 0) {
                return 0;
            }
            LinkedHashMap<Integer, Integer> linkedHashMapVl = xtVar.vl();
            int i3 = -1;
            if (linkedHashMapVl == null) {
                return -1;
            }
            for (Map.Entry<Integer, Integer> entry : linkedHashMapVl.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                if (entry.getValue().intValue() + i2 <= 0 && iIntValue > i3) {
                    i3 = iIntValue;
                }
            }
            return i3;
        }

        public void j(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final tl.xt xtVar2, final String str, final String str2) {
            ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.up.xt.j.1
                @Override // com.bytedance.sdk.openadsdk.vl.j.j
                public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("slot_type", Integer.valueOf(xtVar.kt()));
                    jSONObject.putOpt("rit", xtVar.r());
                    jSONObject.putOpt(MediationConstant.KEY_REASON, str);
                    jSONObject.putOpt("reason_value", str2);
                    jSONObject.putOpt("freq_count", Integer.valueOf(j.this.xt));
                    jSONObject.putOpt("continuous_count", Integer.valueOf(j.this.cw));
                    jSONObject.putOpt("score", Integer.valueOf(j.this.r));
                    jSONObject.putOpt("score_threshold", Integer.valueOf(xtVar2.r()));
                    return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("load_score_cache").xt(jSONObject.toString());
                }
            }, "load_score_cache");
        }
    }

    public static j j(String str, tl.xt xtVar) {
        if (TextUtils.isEmpty(str)) {
            return new j(xtVar);
        }
        HashMap<String, j> map = j;
        j jVar = map.get(str);
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j(xtVar);
        map.put(str, jVar2);
        return jVar2;
    }
}
