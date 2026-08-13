package com.bytedance.sdk.openadsdk.core.nativeexpress;

import com.bytedance.sdk.openadsdk.core.tj.n;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class oq implements com.bytedance.adsdk.ugeno.cw.f, com.bytedance.sdk.component.adexpress.xt.g {
    private com.bytedance.sdk.openadsdk.az.tl ae;
    private n cw;
    private com.bytedance.sdk.openadsdk.m.j j;
    private long m;
    private String r;
    private long up;
    private String xt;

    public oq(com.bytedance.sdk.openadsdk.m.j jVar, String str, n nVar, String str2) {
        this.j = jVar;
        this.xt = str;
        this.r = str2;
        this.cw = nVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.g
    public void ae() throws JSONException {
        com.bytedance.sdk.openadsdk.az.tl tlVar = this.ae;
        if (tlVar == null) {
            return;
        }
        tlVar.m(s.j(this.cw));
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.g
    public void g() {
        this.j.cw();
    }

    @Override // com.bytedance.adsdk.ugeno.cw.f
    public void j(boolean z) {
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.g
    public void jy() {
        this.j.xt();
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.g
    public void m() {
        this.j.j();
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.g
    public void oq() {
        this.j.j(true);
        this.j.up();
        com.bytedance.sdk.component.oq.ae.cw(new com.bytedance.sdk.component.oq.g("native_success") { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.oq.2
            @Override // java.lang.Runnable
            public void run() {
                g.j(oq.this.xt, oq.this.r, oq.this.cw);
                com.bytedance.sdk.openadsdk.core.jy.cw.ae(oq.this.cw, oq.this.xt, "dynamic_backup_render", null);
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.g
    public void qv() {
        this.j.j(true);
        this.j.jy();
    }

    @Override // com.bytedance.adsdk.ugeno.cw.f
    public void r() {
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.g
    public void r(int i) {
        if (i == 3) {
            this.j.xt("dynamic_sub_render2_start");
        } else {
            this.j.xt("dynamic_sub_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.g
    public void tl() throws JSONException {
        this.j.xt();
        com.bytedance.sdk.openadsdk.az.tl tlVar = this.ae;
        if (tlVar == null) {
            return;
        }
        tlVar.ae(s.j(this.cw));
    }

    @Override // com.bytedance.adsdk.ugeno.cw.f
    public void up() {
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.g
    public void up(int i) {
        if (i == 3) {
            this.j.xt("dynamic_sub_render2_end");
        } else {
            this.j.xt("dynamic_sub_render_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.g
    public void vl() {
        this.j.ws();
    }

    public void ws() {
        this.j.az();
        this.j.av();
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.g
    public void cw(int i) {
        if (i == 3) {
            this.j.xt("dynamic_sub_analysis2_end");
        } else {
            this.j.xt("dynamic_sub_analysis_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.g
    public void j(int i, String str) throws JSONException {
        this.j.j(i, str);
        g.j(i, this.xt, this.r, this.cw);
        com.bytedance.sdk.openadsdk.az.tl tlVar = this.ae;
        if (tlVar == null) {
            return;
        }
        tlVar.j(true, s.j(this.cw), 105);
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.g
    public void m(int i) {
        final String str;
        this.m = System.currentTimeMillis();
        if (i == 3) {
            this.j.cw("dynamic_render2_success");
            str = "dynamic2_render";
        } else {
            this.j.cw("dynamic_render_success");
            str = "dynamic_backup_native_render";
        }
        this.j.j(true);
        com.bytedance.sdk.component.oq.ae.cw(new com.bytedance.sdk.component.oq.g("dynamic_success") { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.oq.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.core.jy.cw.ae(oq.this.cw, oq.this.xt, str, null);
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.g
    public void xt(boolean z) {
        this.j.j(z ? 1 : 0);
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.g
    public void xt(int i) {
        if (i == 3) {
            this.j.xt("dynamic_sub_analysis2_start");
        } else {
            this.j.xt("dynamic_sub_analysis_start");
        }
    }

    @Override // com.bytedance.adsdk.ugeno.cw.f
    public void cw() {
        this.j.r("ugen_sub_render_start");
    }

    @Override // com.bytedance.adsdk.ugeno.cw.f
    public void xt() {
        this.j.r("ugen_sub_analysis_end");
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.g
    public void j(int i) {
        this.up = System.currentTimeMillis();
        if (i == 3) {
            this.j.j("dynamic_render2_start");
        } else {
            this.j.j("dynamic_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.g
    public void j(int i, int i2, String str, boolean z) {
        this.j.j(true);
        if (i == 3) {
            this.j.xt(i2, "dynamic_render2_error");
        } else {
            this.j.xt(i2, "dynamic_render_error");
        }
        g.j(i2, this.xt, this.r, this.cw);
    }

    public void j(com.bytedance.sdk.openadsdk.az.tl tlVar) {
        this.ae = tlVar;
    }

    @Override // com.bytedance.adsdk.ugeno.cw.f
    public void j() {
        this.j.r("ugen_render_start");
        this.j.r("ugen_sub_analysis_start");
    }

    @Override // com.bytedance.adsdk.ugeno.cw.f
    public void j(com.bytedance.adsdk.ugeno.cw.tj tjVar) {
        if (tjVar.j() == 0) {
            this.j.r("ugen_sub_render_end");
            this.j.up("ugen_render_success");
        } else {
            this.j.cw(tjVar.j(), "ugen_render_error");
        }
        this.j.j(true);
    }

    @Override // com.bytedance.adsdk.ugeno.cw.f
    public void j(JSONObject jSONObject) {
        this.j.j(jSONObject);
    }
}
