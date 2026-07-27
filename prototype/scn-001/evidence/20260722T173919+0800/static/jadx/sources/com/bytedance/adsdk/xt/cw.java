package com.bytedance.adsdk.xt;

import com.bytedance.adsdk.ugeno.r.j;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements com.bytedance.adsdk.ugeno.r.j {

    static class j implements j.InterfaceC0201j {
        private com.bytedance.adsdk.xt.xt.j j;
        private String xt;

        private j(String str) {
            this.xt = str;
            this.j = com.bytedance.adsdk.xt.xt.j.j(str);
        }

        public static j j(String str) {
            return new j(str);
        }

        @Override // com.bytedance.adsdk.ugeno.r.j.InterfaceC0201j
        public Object j(JSONObject jSONObject) {
            com.bytedance.adsdk.xt.xt.j jVar = this.j;
            if (jVar == null) {
                return this.xt;
            }
            Object objJ = jVar.j(jSONObject);
            return objJ instanceof String ? objJ : objJ instanceof com.bytedance.adsdk.xt.xt.j.j ? String.valueOf(qv.j((com.bytedance.adsdk.xt.xt.j.j) objJ)) : String.valueOf(objJ);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.r.j
    public j.InterfaceC0201j j(String str) {
        return j.j(str);
    }
}
