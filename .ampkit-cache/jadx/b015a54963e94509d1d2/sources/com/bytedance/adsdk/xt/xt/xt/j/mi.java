package com.bytedance.adsdk.xt.xt.xt.j;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class mi implements com.bytedance.adsdk.xt.xt.xt.xt {
    private com.bytedance.adsdk.xt.xt.xt.j cw;
    private com.bytedance.adsdk.xt.xt.xt.j j;
    private com.bytedance.adsdk.xt.xt.xt.j xt;

    @Override // com.bytedance.adsdk.xt.xt.xt.xt
    public void cw(com.bytedance.adsdk.xt.xt.xt.j jVar) {
        this.cw = jVar;
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.j
    public Object j(Map<String, JSONObject> map) {
        Object objJ = this.j.j(map);
        if (objJ == null) {
            return null;
        }
        return ((Boolean) objJ).booleanValue() ? this.xt.j(map) : this.cw.j(map);
    }

    public String toString() {
        return xt();
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.xt
    public void xt(com.bytedance.adsdk.xt.xt.xt.j jVar) {
        this.xt = jVar;
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.j
    public String xt() {
        return this.j.xt() + "?" + this.xt.xt() + Constants.COLON_SEPARATOR + this.cw.xt();
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.j
    public com.bytedance.adsdk.xt.xt.r.up j() {
        return com.bytedance.adsdk.xt.xt.r.m.OPERATOR_RESULT;
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.xt
    public void j(com.bytedance.adsdk.xt.xt.xt.j jVar) {
        this.j = jVar;
    }
}
