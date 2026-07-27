package com.bytedance.adsdk.xt.xt.xt.j;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class jy extends i {
    public jy() {
        super(com.bytedance.adsdk.xt.xt.r.cw.MULTI);
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.j
    public Object j(Map<String, JSONObject> map) {
        Object objJ;
        Object objJ2 = this.j.j(map);
        if (objJ2 == null || (objJ = this.xt.j(map)) == null) {
            return null;
        }
        return com.bytedance.adsdk.xt.xt.up.j.ae.j((Number) objJ2, (Number) objJ);
    }
}
