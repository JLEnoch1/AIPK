package com.bytedance.sdk.openadsdk.core.g.j.xt;

import android.app.Dialog;
import android.content.Context;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.umeng.analytics.pro.f;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@com.bytedance.sdk.component.qv.xt.xt
public class m implements com.bytedance.sdk.component.qv.j.j.cw {

    @com.bytedance.sdk.component.qv.xt.j(j = f.X)
    private Context cw;

    @com.bytedance.sdk.component.qv.xt.j(j = "outer_dislike")
    private Dialog j;

    @com.bytedance.sdk.component.qv.xt.j(j = "material_meta")
    private n r;

    @com.bytedance.sdk.component.qv.xt.j(j = "ad_dislike")
    private com.bytedance.sdk.openadsdk.core.dislike.ui.j xt;

    @Override // com.bytedance.sdk.component.qv.j.j.cw
    public boolean j(Map<String, Object> map, Map<String, Object> map2, com.bytedance.sdk.component.qv.j.j jVar) {
        Dialog dialog = this.j;
        if (dialog != null) {
            dialog.show();
            jVar.j(map2);
            return true;
        }
        com.bytedance.sdk.openadsdk.core.dislike.ui.j jVar2 = this.xt;
        if (jVar2 != null) {
            jVar2.j();
            jVar.j(map2);
            return true;
        }
        TTDelegateActivity.j(this.cw, this.r);
        jVar.j(map2);
        return true;
    }
}
