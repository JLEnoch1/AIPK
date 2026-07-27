package com.bytedance.sdk.component.qv.j;

import android.text.TextUtils;
import com.bytedance.sdk.component.qv.r.cw;
import com.bytedance.sdk.component.qv.r.r;
import com.bytedance.sdk.component.qv.r.up;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements r {
    private Map<String, Object> cw;
    private String j;
    private int m;
    private cw r;
    private com.bytedance.sdk.component.qv.j.j up;
    private JSONObject xt;

    public static class j {
        private JSONObject ae;
        private StringBuilder cw;
        private int j = 1;
        private cw m;
        private JSONObject r;
        private Map<String, Object> up;
        private String xt;

        public j(String str) {
            this.xt = str;
        }

        public j j(JSONObject jSONObject) {
            this.r = jSONObject;
            return this;
        }

        public j xt(JSONObject jSONObject) {
            this.ae = jSONObject;
            return this;
        }

        public j j(Map<String, Object> map) {
            this.up = map;
            return this;
        }

        public j j(cw cwVar) {
            this.m = cwVar;
            return this;
        }

        public xt j() {
            return new xt(this);
        }
    }

    @Override // com.bytedance.sdk.component.qv.r.r
    public up xt() {
        return new up() { // from class: com.bytedance.sdk.component.qv.j.xt.1
            @Override // com.bytedance.sdk.component.qv.r.up
            public void j(com.bytedance.sdk.component.qv.j.j jVar, Map<String, Object> map) {
                Iterator<com.bytedance.sdk.component.qv.cw.j> it = com.bytedance.sdk.component.qv.cw.xt.INSTANCE.j(xt.this.j).j(jVar.ae(), jVar.cw(), map).iterator();
                while (it.hasNext()) {
                    xt.this.j(it.next(), map);
                }
            }

            @Override // com.bytedance.sdk.component.qv.r.up
            public void xt(com.bytedance.sdk.component.qv.j.j jVar, Map<String, Object> map) {
                Iterator<com.bytedance.sdk.component.qv.cw.j> it = com.bytedance.sdk.component.qv.cw.xt.INSTANCE.j(xt.this.j).xt(jVar.ae(), jVar.cw(), map).iterator();
                while (it.hasNext()) {
                    xt.this.j(it.next(), map);
                }
            }
        };
    }

    private xt(j jVar) {
        this.m = 1;
        this.m = jVar.j;
        if (jVar.j == 2) {
            this.up = new com.bytedance.sdk.component.qv.j.j(jVar.cw, jVar.r, (Map<String, Object>) jVar.up);
            this.m = 2;
        } else {
            this.j = jVar.xt;
            if (jVar.ae != null) {
                com.bytedance.sdk.component.qv.cw.xt.INSTANCE.j(jVar.ae);
            }
        }
        this.xt = jVar.r;
        this.cw = jVar.up;
        this.r = jVar.m;
    }

    public void j() {
        com.bytedance.sdk.component.qv.cw.cw cwVarJ;
        if (this.m == 2) {
            cw cwVar = this.r;
            if (cwVar != null) {
                cwVar.j(this.up);
            }
            this.up.m();
            return;
        }
        if (TextUtils.isEmpty(this.j) || (cwVarJ = com.bytedance.sdk.component.qv.cw.xt.INSTANCE.j(this.j)) == null) {
            return;
        }
        j(cwVarJ.j(), this.cw);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.component.qv.cw.j jVar, Map<String, Object> map) {
        if (jVar == null) {
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        com.bytedance.sdk.component.qv.j.j jVar2 = new com.bytedance.sdk.component.qv.j.j(jVar, this.xt, map);
        jVar2.j(this.j);
        jVar2.j(this);
        cw cwVar = this.r;
        if (cwVar != null) {
            cwVar.j(jVar2);
        }
        jVar2.m();
        for (com.bytedance.sdk.component.qv.cw.j jVar3 : com.bytedance.sdk.component.qv.cw.xt.INSTANCE.j(this.j).cw(jVar, jVar2.cw(), map)) {
            if (jVar3 != null) {
                j(jVar3, map);
            }
        }
    }
}
