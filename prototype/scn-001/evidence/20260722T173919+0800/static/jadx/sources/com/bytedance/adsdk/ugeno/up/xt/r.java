package com.bytedance.adsdk.ugeno.up.xt;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.up.m;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class r extends j {
    public r(com.bytedance.adsdk.ugeno.xt.cw cwVar, String str, m.j jVar) {
        super(cwVar, str, jVar);
    }

    @Override // com.bytedance.adsdk.ugeno.up.xt.j
    public void j() {
        com.bytedance.adsdk.ugeno.xt.cw cwVar;
        com.bytedance.adsdk.ugeno.xt.cw cwVarXt;
        com.bytedance.adsdk.ugeno.j.j jVarOq;
        Map<String, String> map = this.m;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.m.get("name");
        if (TextUtils.isEmpty(str) || (cwVarXt = (cwVar = this.cw).xt(cwVar)) == null || (jVarOq = cwVarXt.m(str).oq(str)) == null) {
            return;
        }
        jVarOq.xt();
        jVarOq.j(new com.bytedance.adsdk.ugeno.j.xt() { // from class: com.bytedance.adsdk.ugeno.up.xt.r.1
            @Override // com.bytedance.adsdk.ugeno.j.xt
            public void j() {
            }

            @Override // com.bytedance.adsdk.ugeno.j.xt
            public void xt() {
                r.this.cw();
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.up.xt.j
    public void xt() {
    }
}
