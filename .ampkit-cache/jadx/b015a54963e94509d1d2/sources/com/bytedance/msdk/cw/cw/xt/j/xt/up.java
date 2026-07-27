package com.bytedance.msdk.cw.cw.xt.j.xt;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.gq;
import com.bytedance.sdk.openadsdk.i.cw.cw.xt;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class up extends xt {
    private com.bytedance.msdk.cw.m.xt.xt cw;
    private com.bytedance.msdk.api.j.xt xt;

    public up(com.bytedance.msdk.cw.j.xt xtVar) {
        super(xtVar);
    }

    private void j(gq gqVar, xt.j jVar) {
        if (this.xt.az() > 0.0f) {
            jVar.j(this.xt.ws()).xt(this.xt.az());
        } else {
            jVar.j(this.xt.ws()).xt(0.0f);
        }
        new r().j(this.cw.j(), gqVar, jVar.j(), this);
    }

    @Override // com.bytedance.msdk.cw.cw.xt.j.xt
    public void xt(Context context, com.bytedance.msdk.cw.m.xt.xt xtVar, com.bytedance.msdk.api.j.xt xtVar2, Map<String, Object> map) {
        gq gqVarJ;
        this.cw = xtVar;
        this.xt = xtVar2;
        if (xtVar2 == null) {
            j(new com.bytedance.msdk.api.j("load ad fail adSlot is null"));
            return;
        }
        if (map == null || (gqVarJ = j(context.getApplicationContext())) == null) {
            return;
        }
        xt.j jVarJ = com.bytedance.msdk.j.cw.xt.j(this.xt, this.cw, false);
        int iCh = this.xt.ch();
        int iS = this.xt.s();
        if (iCh > 0 && iS > 0) {
            jVarJ.j(iCh).xt(iS);
        }
        Object obj = map.get("tt_ad_origin_type");
        if (obj == null) {
            j(new com.bytedance.msdk.api.j("渲染类型错误"));
            return;
        }
        int iIntValue = ((Integer) obj).intValue();
        if (iIntValue == 1) {
            j(gqVarJ, jVarJ);
        } else if (iIntValue == 2) {
            xt(gqVarJ, jVarJ);
        } else {
            j(new com.bytedance.msdk.api.j("渲染类型错误"));
        }
    }

    private void xt(gq gqVar, xt.j jVar) {
        new cw().j(this.cw.j(), gqVar, jVar.j(), this);
    }
}
