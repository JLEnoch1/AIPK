package com.bytedance.sdk.openadsdk.core.ugeno;

import com.bytedance.adsdk.ugeno.cw.av;
import com.bytedance.adsdk.ugeno.cw.w;
import com.bytedance.sdk.component.qv.j.xt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class g extends com.bytedance.adsdk.ugeno.cw.j.xt {
    private volatile j m;

    class j implements com.bytedance.sdk.component.qv.r.xt {
        private av cw;
        w.j j;
        private w.xt r;

        j() {
        }

        public void j(av avVar) {
            this.cw = avVar;
        }

        public void j(w.xt xtVar) {
            this.r = xtVar;
        }

        public void j(w.j jVar) {
            this.j = jVar;
        }

        @Override // com.bytedance.sdk.component.qv.r.xt
        public void j() {
            g.this.xt(this.cw, this.r, this.j);
        }
    }

    public g(w wVar) {
        super(wVar);
    }

    private j xt() {
        if (this.m != null) {
            return this.m;
        }
        synchronized (j.class) {
            if (this.m != null) {
                return this.m;
            }
            this.m = new j();
            return this.m;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.cw.j.xt
    public void cw(av avVar, w.xt xtVar, w.j jVar) {
        if (this.m == null) {
            this.m = xt();
        }
        this.m.j(avVar);
        this.m.j(xtVar);
        this.m.j(jVar);
        JSONObject jSONObjectCw = avVar.cw();
        if (jSONObjectCw == null) {
            return;
        }
        new xt.j(jSONObjectCw.optString("type")).xt(this.r).j(new com.bytedance.sdk.component.qv.r.cw() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.g.1
            @Override // com.bytedance.sdk.component.qv.r.cw
            public void j(com.bytedance.sdk.component.qv.j.j jVar2) {
                g.this.j(jVar2);
            }
        }).j().j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.component.qv.j.j jVar) {
        if (this.up) {
            return;
        }
        j jVarXt = xt();
        jVarXt.j(j(jVarXt.cw, jVar));
        jVar.j(jVarXt);
    }

    protected av j(av avVar, com.bytedance.sdk.component.qv.j.j jVar) {
        com.bytedance.sdk.component.qv.cw.j jVar2;
        if (avVar == null || jVar == null) {
            return avVar;
        }
        av avVar2 = new av();
        com.bytedance.adsdk.ugeno.xt.cw cwVarJ = avVar.j();
        if (cwVarJ == null) {
            return avVar;
        }
        avVar2.j(avVar.xt());
        com.bytedance.sdk.component.qv.cw.j jVarAe = jVar.ae();
        JSONObject jSONObjectJ = j(cwVarJ, avVar2, jVarAe);
        com.bytedance.sdk.component.qv.cw.cw cwVarJ2 = com.bytedance.sdk.component.qv.cw.xt.INSTANCE.j(jVar.r());
        List<com.bytedance.sdk.component.qv.cw.j> listJ = cwVarJ2.j(jVarAe, cwVarJ.oq(), new HashMap());
        avVar2.j(jSONObjectJ);
        if (!listJ.isEmpty()) {
            com.bytedance.sdk.component.qv.cw.j jVar3 = listJ.get(0);
            if (jVar3 == null) {
                return avVar2;
            }
            av avVar3 = new av();
            avVar3.j(j(cwVarJ, avVar3, jVar3));
            avVar3.j(cwVarJ);
            avVar2.j(avVar3);
        }
        List<com.bytedance.sdk.component.qv.cw.j> listXt = cwVarJ2.xt(jVarAe, cwVarJ.oq(), new HashMap());
        if (listXt.isEmpty() || (jVar2 = listXt.get(0)) == null) {
            return avVar2;
        }
        av avVar4 = new av();
        avVar4.j(j(cwVarJ, avVar4, jVar2));
        avVar4.j(cwVarJ);
        avVar2.xt(avVar4);
        return avVar2;
    }

    private JSONObject j(com.bytedance.adsdk.ugeno.xt.cw cwVar, av avVar, com.bytedance.sdk.component.qv.cw.j jVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (jVar == null) {
                return jSONObject;
            }
            Map<String, String> mapCw = jVar.cw();
            String strJ = jVar.j();
            avVar.j(cwVar);
            jSONObject.put("type", strJ);
            if (mapCw != null && !mapCw.isEmpty()) {
                for (Map.Entry<String, String> entry : mapCw.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            return jSONObject;
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }
}
