package com.bytedance.sdk.openadsdk.core.g.j.xt;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.umeng.analytics.pro.f;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@com.bytedance.sdk.component.qv.xt.xt
public class jy implements com.bytedance.sdk.component.qv.j.j.cw {

    @com.bytedance.sdk.component.qv.xt.j(j = "convert_from_downloader")
    private boolean ae;

    @com.bytedance.sdk.component.qv.xt.j(j = "event_tag")
    private String cw;

    @com.bytedance.sdk.component.qv.xt.j(j = "download_adapter")
    private com.bytedance.sdk.openadsdk.core.qv.xt.cw g;

    @com.bytedance.sdk.component.qv.xt.j(j = "material_meta")
    private n j;

    @com.bytedance.sdk.component.qv.xt.j(j = "convert_from_landing_page")
    private boolean m;

    @com.bytedance.sdk.component.qv.xt.j(j = "convert_tag")
    private String oq;

    @com.bytedance.sdk.component.qv.xt.j(j = "pip_controller")
    private com.bytedance.sdk.openadsdk.core.video.xt.xt qv;

    @com.bytedance.sdk.component.qv.xt.j(j = "deep_link")
    private JSONObject r;

    @com.bytedance.sdk.component.qv.xt.j(j = "is_market_covert")
    private boolean tl;

    @com.bytedance.sdk.component.qv.xt.j(j = "app_info")
    private JSONObject up;

    @com.bytedance.sdk.component.qv.xt.j(j = f.X)
    private Context xt;

    @Override // com.bytedance.sdk.component.qv.j.j.cw
    public boolean j(Map<String, Object> map, Map<String, Object> map2, com.bytedance.sdk.component.qv.j.j jVar) {
        com.bytedance.sdk.openadsdk.core.g.j.j.j.ae aeVar = new com.bytedance.sdk.openadsdk.core.g.j.j.j.ae(com.bytedance.sdk.openadsdk.core.j.xt(this.up), this.xt);
        aeVar.j(this.j);
        aeVar.j(this.cw);
        com.bytedance.sdk.openadsdk.core.g.j.j.j.cw cwVar = new com.bytedance.sdk.openadsdk.core.g.j.j.j.cw(aeVar, this.j, this.cw, new com.bytedance.sdk.openadsdk.core.tj.i(this.r), this.xt);
        cwVar.xt(this.ae);
        cwVar.j(this.m);
        cwVar.cw(this.tl);
        cwVar.j(this.g);
        cwVar.j(this.oq);
        cwVar.j(this.qv);
        if (cwVar.j(map2)) {
            jVar.j(map2);
            return true;
        }
        jVar.xt(map2);
        return true;
    }
}
