package com.bytedance.sdk.openadsdk.core.g.j.xt;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.umeng.analytics.pro.f;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@com.bytedance.sdk.component.qv.xt.xt
public class tl implements com.bytedance.sdk.component.qv.j.j.cw {

    @com.bytedance.sdk.component.qv.xt.j(j = "download_url")
    private String ae;

    @com.bytedance.sdk.component.qv.xt.j(j = "material_meta")
    private n cw;

    @com.bytedance.sdk.component.qv.xt.j(j = "is_show_download_dialog")
    private boolean g = true;

    @com.bytedance.sdk.component.qv.xt.j(j = "convert_from_landing_page")
    protected boolean j;

    @com.bytedance.sdk.component.qv.xt.j(j = "download_dialog_listener")
    private com.bytedance.sdk.openadsdk.core.qv.cw.j.j jy;

    @com.bytedance.sdk.component.qv.xt.j(j = "event_tag")
    private String m;

    @com.bytedance.sdk.component.qv.xt.j(j = "is_from_new_click_event")
    private boolean oq;

    @com.bytedance.sdk.component.qv.xt.j(j = "dynamic_download_dialog_type")
    private int qv;

    @com.bytedance.sdk.component.qv.xt.j(j = "is_app_market_convert")
    private boolean r;

    @com.bytedance.sdk.component.qv.xt.j(j = "start_download_listener")
    private com.bytedance.sdk.openadsdk.core.qv.cw.j.xt tl;

    @com.bytedance.sdk.component.qv.xt.j(j = "app_manage_model")
    private com.bytedance.sdk.openadsdk.core.tj.r up;

    @com.bytedance.sdk.component.qv.xt.j(j = "is_direct_download")
    private boolean vl;

    @com.bytedance.sdk.component.qv.xt.j(j = f.X)
    private Context xt;

    @Override // com.bytedance.sdk.component.qv.j.j.cw
    public boolean j(Map<String, Object> map, Map<String, Object> map2, com.bytedance.sdk.component.qv.j.j jVar) {
        com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw cwVar = new com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw(this.xt, this.cw);
        cwVar.cw(this.vl);
        cwVar.j(this.g);
        cwVar.j(this.qv);
        cwVar.xt(this.oq);
        cwVar.j(this.jy);
        cwVar.j(j());
        if (!cwVar.r(false)) {
            jVar.xt(map2);
            return true;
        }
        cwVar.j(this.up, this.m, this.ae, this.tl);
        jVar.j(map2);
        return true;
    }

    private com.bytedance.sdk.openadsdk.core.qv.cw.cw.j j() {
        if (this.r) {
            return new com.bytedance.sdk.openadsdk.core.qv.cw.cw.up();
        }
        if (this.j) {
            return new com.bytedance.sdk.openadsdk.core.qv.cw.cw.r();
        }
        return new com.bytedance.sdk.openadsdk.core.qv.cw.cw.xt();
    }
}
