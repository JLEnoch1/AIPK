package com.bytedance.adsdk.xt.xt.xt.j;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class tl extends i {
    public tl() {
        super(com.bytedance.adsdk.xt.xt.r.cw.LT_EQ);
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.j
    public Object j(Map<String, JSONObject> map) {
        Object objJ;
        if (this.j.j(map) == null || (objJ = this.xt.j(map)) == null) {
            return null;
        }
        return Boolean.valueOf(!((Boolean) com.bytedance.adsdk.xt.xt.up.j.cw.j(r0, (Number) objJ)).booleanValue());
    }
}
