package com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.core.component.reward.cw.oq;
import com.bytedance.sdk.openadsdk.core.component.reward.cw.xt;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qa;
import com.bytedance.sdk.openadsdk.core.tj.rh;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class r extends j {
    j xt;

    public r(Activity activity, n nVar) {
        super(activity, nVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j.j, com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public xt.j j(oq oqVar) {
        ArrayList<qa> arrayListUp = rh.up(this.ae);
        if (arrayListUp == null) {
            return new xt.j(false, 0, "");
        }
        for (qa qaVar : arrayListUp) {
            if (qaVar.cw() == 1) {
                this.xt = new cw(this.tl, this.ae, qaVar);
            }
            j jVar = this.xt;
            if (jVar != null) {
                jVar.cw(this.vl);
                this.xt.r(this.qv);
                this.xt.j(this.j);
                this.xt.xt(g());
                this.xt.j(this.av);
                xt.j jVarJ = this.xt.j(oqVar);
                if (jVarJ.cw()) {
                    return jVarJ;
                }
            }
        }
        return new xt.j(false, 0, "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public void xt(String str) {
        super.xt(str);
        j jVar = this.xt;
        if (jVar == null) {
            return;
        }
        jVar.xt(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public String j() {
        j jVar = this.xt;
        if (jVar == null) {
            return null;
        }
        return jVar.j();
    }
}
