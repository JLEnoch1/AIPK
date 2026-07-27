package com.bytedance.sdk.openadsdk.core.tj;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class jy extends com.bytedance.sdk.openadsdk.i.cw.xt.cw {
    private m j;

    public jy(n nVar) {
        if (nVar == null) {
            return;
        }
        this.j = nVar.et();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.cw
    public String ae() {
        m mVar = this.j;
        if (mVar == null) {
            return null;
        }
        return mVar.g();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.cw
    public String cw() {
        m mVar = this.j;
        return mVar == null ? "" : mVar.ae();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.cw
    public String g() {
        m mVar = this.j;
        if (mVar == null) {
            return null;
        }
        return mVar.oq();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.cw
    public String j() {
        m mVar = this.j;
        return mVar == null ? "" : mVar.ws();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.cw
    public String m() {
        m mVar = this.j;
        if (mVar == null) {
            return null;
        }
        return mVar.xt();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.cw
    public String r() {
        m mVar = this.j;
        return mVar == null ? "" : mVar.tl();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.cw
    public String tl() {
        m mVar = this.j;
        if (mVar == null) {
            return null;
        }
        return mVar.qv();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.cw
    public Map<String, String> up() {
        m mVar = this.j;
        if (mVar == null) {
            return null;
        }
        return mVar.j();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.cw
    public String xt() {
        m mVar = this.j;
        return mVar == null ? "" : mVar.up();
    }
}
