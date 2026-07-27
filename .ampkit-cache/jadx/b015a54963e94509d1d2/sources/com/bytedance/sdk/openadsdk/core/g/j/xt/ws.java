package com.bytedance.sdk.openadsdk.core.g.j.xt;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.umeng.analytics.pro.f;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@com.bytedance.sdk.component.qv.xt.xt
public class ws implements com.bytedance.sdk.component.qv.j.j.cw {

    @com.bytedance.sdk.component.qv.xt.j(j = "material_meta")
    private n j;

    @com.bytedance.sdk.component.qv.xt.j(j = f.X)
    private Context xt;

    @Override // com.bytedance.sdk.component.qv.j.j.cw
    public boolean j(Map<String, Object> map, Map<String, Object> map2, com.bytedance.sdk.component.qv.j.j jVar) {
        Context context;
        n nVar = this.j;
        if (nVar == null || (context = this.xt) == null) {
            jVar.xt(map2);
            return true;
        }
        com.bytedance.sdk.openadsdk.core.rn.m.j(context, nVar);
        jVar.j(map2);
        return true;
    }
}
