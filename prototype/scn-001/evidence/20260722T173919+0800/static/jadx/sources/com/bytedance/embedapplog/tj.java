package com.bytedance.embedapplog;

import com.umeng.analytics.pro.bt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class tj extends kt {
    tj(f fVar) {
        super(fVar);
    }

    @Override // com.bytedance.embedapplog.kt
    public boolean cw() throws JSONException {
        JSONObject jSONObjectJ = this.j.up().j();
        if (this.j.up().qv() == 0 || jSONObjectJ == null || this.j.r().ae() + 21600000 > System.currentTimeMillis()) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("magic_tag", "ss_app_log");
        jSONObject.put("header", jSONObjectJ);
        jSONObject.put("_gen_time", System.currentTimeMillis());
        JSONObject jSONObjectXt = q.xt(q.j(qb.j(this.j.xt(), this.j.up().j(), this.j.tl().cw(), true, j.r()), q.cw), jSONObject);
        j.qv().j(!ri.j(jSONObjectXt, this.j.r().m()), jSONObjectXt);
        if (jSONObjectXt == null) {
            return false;
        }
        this.j.r().j(jSONObjectXt);
        return true;
    }

    @Override // com.bytedance.embedapplog.kt
    long j() {
        return this.j.r().ae() + 21600000;
    }

    @Override // com.bytedance.embedapplog.kt
    String r() {
        return bt.aD;
    }

    @Override // com.bytedance.embedapplog.kt
    long[] xt() {
        return v.cw;
    }
}
