package com.bytedance.embedapplog;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class mi extends kt {
    private long xt;

    mi(f fVar) {
        super(fVar);
    }

    @Override // com.bytedance.embedapplog.kt
    boolean cw() throws JSONException {
        JSONObject jSONObjectJ = this.j.up().j();
        if (this.j.up().qv() == 0 || jSONObjectJ == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("header", this.j.up().j());
        jSONObject.put("magic_tag", "ss_app_log");
        jSONObject.put("_gen_time", jCurrentTimeMillis);
        JSONObject jSONObjectCw = q.cw(q.j(qb.j(this.j.xt(), this.j.up().j(), this.j.tl().r(), true, j.r()), q.cw), jSONObject);
        if (jSONObjectCw == null) {
            return false;
        }
        j.qv().xt(!ri.j(j.m(), jSONObjectCw), jSONObjectCw);
        if (uc.xt) {
            uc.j("getAbConfig ".concat(String.valueOf(jSONObjectCw)), null);
        }
        this.j.up().j(jSONObjectCw);
        this.xt = jCurrentTimeMillis;
        return true;
    }

    @Override // com.bytedance.embedapplog.kt
    long j() {
        long jW = this.j.r().w();
        if (jW < TTAdConstant.AD_MAX_EVENT_TIME) {
            jW = 600000;
        }
        return this.xt + jW;
    }

    @Override // com.bytedance.embedapplog.kt
    String r() {
        return "ab";
    }

    @Override // com.bytedance.embedapplog.kt
    long[] xt() {
        return v.cw;
    }
}
