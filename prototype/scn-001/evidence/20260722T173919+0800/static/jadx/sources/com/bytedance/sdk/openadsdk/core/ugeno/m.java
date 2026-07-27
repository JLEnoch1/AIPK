package com.bytedance.sdk.openadsdk.core.ugeno;

import android.content.Context;
import com.bytedance.adsdk.ugeno.cw.xt.r;
import com.bytedance.sdk.component.utils.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class m implements r.j {
    private f j;
    private com.bytedance.adsdk.ugeno.xt.cw xt;

    public m(Context context, com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        this.j = new f(context, 1, com.bytedance.sdk.openadsdk.core.oq.i().up());
        this.xt = cwVar;
    }

    private int cw() {
        JSONObject jSONObjectOq;
        com.bytedance.adsdk.ugeno.xt.cw cwVar = this.xt;
        if (cwVar == null || (jSONObjectOq = cwVar.oq()) == null) {
            return 0;
        }
        return jSONObjectOq.optInt("meta_hashcode", 0);
    }

    @Override // com.bytedance.adsdk.ugeno.cw.xt.r.j
    public void j() {
        f fVar = this.j;
        if (fVar != null) {
            fVar.j(cw());
        }
    }

    @Override // com.bytedance.adsdk.ugeno.cw.xt.r.j
    public void xt() {
        f fVar = this.j;
        if (fVar != null) {
            fVar.xt(cw());
        }
    }

    @Override // com.bytedance.adsdk.ugeno.cw.xt.r.j
    public void j(float f) {
        f fVar = this.j;
        if (fVar != null) {
            fVar.j(f);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.cw.xt.r.j
    public void j(final r.xt xtVar) {
        f fVar = this.j;
        if (fVar != null) {
            fVar.j(new f.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.m.1
                @Override // com.bytedance.sdk.component.utils.f.j
                public void j(int i) {
                    r.xt xtVar2 = xtVar;
                    if (xtVar2 != null) {
                        xtVar2.j(i);
                    }
                }
            });
        }
    }
}
