package com.bytedance.sdk.openadsdk.core.component.reward.cw;

import android.app.Activity;
import android.view.View;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.openadsdk.core.component.reward.cw.xt;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.widget.m;

/* JADX INFO: loaded from: classes3.dex */
public class up extends j {
    private com.bytedance.sdk.openadsdk.core.widget.m i;

    public up(Activity activity, n nVar) {
        super(activity, nVar);
        this.i = null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public void cw() {
        com.bytedance.sdk.openadsdk.core.widget.m mVar = this.i;
        if (mVar != null) {
            mVar.dismiss();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public String j() {
        return "继续观看" + this.j + "秒可获得奖励\n确定要退出吗？";
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.j, com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public xt.j xt(final oq oqVar) {
        final com.bytedance.sdk.openadsdk.core.widget.m mVar = new com.bytedance.sdk.openadsdk.core.widget.m(this.tl);
        this.i = mVar;
        mVar.j(kt.cw(this.tl, "tt_retain_gift")).j(g()).cw("继续观看").r("坚持退出");
        mVar.j(com.bytedance.sdk.openadsdk.res.up.vl(this.tl));
        this.i.j(new m.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.cw.up.1
            @Override // com.bytedance.sdk.openadsdk.core.widget.m.j
            public void j() {
                mVar.dismiss();
                oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.j();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.m.j
            public void xt() {
                mVar.dismiss();
                oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.xt();
                }
            }
        });
        this.i.j(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.cw.up.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                mVar.dismiss();
                oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.cw();
                }
            }
        });
        this.i.show();
        return new xt.j(true, 0, "", this.i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public boolean xt() {
        com.bytedance.sdk.openadsdk.core.widget.m mVar = this.i;
        return mVar != null && mVar.isShowing();
    }
}
