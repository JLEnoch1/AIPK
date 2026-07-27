package com.bytedance.sdk.openadsdk.core.g.j.xt;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.tj;
import com.umeng.analytics.pro.f;
import defpackage.eg5;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@com.bytedance.sdk.component.qv.xt.xt
public class ae implements com.bytedance.sdk.component.qv.j.j.cw {

    @com.bytedance.sdk.component.qv.xt.j(j = "is_click_button")
    private volatile boolean g;

    @com.bytedance.sdk.component.qv.xt.j(j = "material_meta")
    protected n j;

    @com.bytedance.sdk.component.qv.xt.j(j = "dialog_to_landing_page_convert")
    private com.bytedance.sdk.openadsdk.core.g.j.j.j jy;

    @com.bytedance.sdk.component.qv.xt.j(j = "download_popup_manager")
    protected com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw m;

    @com.bytedance.sdk.component.qv.xt.j(j = "download_url")
    private String oq;

    @com.bytedance.sdk.component.qv.xt.j(j = "download_conf")
    private JSONObject qv;

    @com.bytedance.sdk.component.qv.xt.j(j = "event_tag")
    protected String r;

    @com.bytedance.sdk.component.qv.xt.j(j = "is_open_oppo_market_auto_download")
    private volatile boolean tl;

    @com.bytedance.sdk.component.qv.xt.j(j = "download_status_listener")
    protected eg5 up;

    @com.bytedance.sdk.component.qv.xt.j(j = "app_info")
    private JSONObject vl;

    @com.bytedance.sdk.component.qv.xt.j(j = "pip_controller")
    private com.bytedance.sdk.openadsdk.core.video.xt.xt ws;

    @com.bytedance.sdk.component.qv.xt.j(j = f.X)
    protected Context xt;

    @com.bytedance.sdk.component.qv.xt.j(j = "convert_from_landing_page")
    protected volatile boolean cw = false;

    @com.bytedance.sdk.component.qv.xt.j(j = "need_check_compliance")
    private int ae = 0;

    @Override // com.bytedance.sdk.component.qv.j.j.cw
    public boolean j(Map<String, Object> map, Map<String, Object> map2, com.bytedance.sdk.component.qv.j.j jVar) {
        if (!j()) {
            jVar.xt(map2);
            return true;
        }
        int iCw = com.bytedance.sdk.openadsdk.core.g.j.j.j.j.cw(map2);
        com.bytedance.sdk.openadsdk.core.g.j.j.j.r rVar = new com.bytedance.sdk.openadsdk.core.g.j.j.j.r(this.j, this.xt, this.r, this.m, this.oq);
        rVar.xt(this.g);
        rVar.j(this.tl, iCw);
        rVar.j(this.up);
        rVar.j(this.cw);
        rVar.j(this.ae);
        rVar.j(this.jy);
        rVar.j(new tj(this.qv));
        if (new com.bytedance.sdk.openadsdk.core.g.j.j.xt.xt(rVar, this.ws).j(map2)) {
            jVar.j(map2);
        } else {
            jVar.xt(map2);
        }
        return true;
    }

    private boolean j() {
        if (this.j == null || this.xt == null) {
            return false;
        }
        if (!TextUtils.isEmpty(this.oq)) {
            return (TextUtils.isEmpty(this.r) || this.m == null) ? false : true;
        }
        com.bytedance.sdk.openadsdk.core.tj.up upVarXt = com.bytedance.sdk.openadsdk.core.j.xt(this.vl);
        if (upVarXt != null) {
            this.oq = upVarXt.xt();
        }
        return false;
    }
}
