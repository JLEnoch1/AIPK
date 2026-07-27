package com.bytedance.sdk.openadsdk.core.g.j.xt;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import com.umeng.analytics.pro.f;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@com.bytedance.sdk.component.qv.xt.xt
public class j implements com.bytedance.sdk.component.qv.j.j.cw {

    @com.bytedance.sdk.component.qv.xt.j(j = f.X)
    private Context cw;

    @com.bytedance.sdk.component.qv.xt.j(j = "url")
    private String j;

    @com.bytedance.sdk.component.qv.xt.j(j = "title")
    private String xt;

    @Override // com.bytedance.sdk.component.qv.j.j.cw
    public boolean j(Map<String, Object> map, Map<String, Object> map2, com.bytedance.sdk.component.qv.j.j jVar) {
        TTDelegateActivity.r(this.cw, this.j, this.xt);
        jVar.j(map2);
        return true;
    }
}
