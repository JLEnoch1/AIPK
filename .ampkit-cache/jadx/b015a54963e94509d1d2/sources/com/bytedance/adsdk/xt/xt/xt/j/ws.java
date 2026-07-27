package com.bytedance.adsdk.xt.xt.xt.j;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ws extends i {
    public ws() {
        super(com.bytedance.adsdk.xt.xt.r.cw.NOT_EQ);
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.j
    public Object j(Map<String, JSONObject> map) {
        Object objJ = this.j.j(map);
        Object objJ2 = this.xt.j(map);
        return (objJ == null && objJ2 == null) ? Boolean.FALSE : (objJ != null || objJ2 == null) ? (objJ == null || objJ2 != null) ? ((objJ instanceof Number) && (objJ2 instanceof Number)) ? Boolean.valueOf(!com.bytedance.adsdk.xt.xt.up.j.xt.j((Number) objJ, (Number) objJ2)) : Boolean.valueOf(!objJ.equals(objJ2)) : Boolean.TRUE : Boolean.TRUE;
    }
}
