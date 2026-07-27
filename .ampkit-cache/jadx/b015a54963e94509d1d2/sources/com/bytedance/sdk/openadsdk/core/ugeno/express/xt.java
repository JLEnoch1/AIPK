package com.bytedance.sdk.openadsdk.core.ugeno.express;

import com.bytedance.adsdk.ugeno.cw.f;
import com.bytedance.sdk.component.adexpress.xt.jy;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends jy {
    private float cw;
    private JSONObject j;
    private float r;
    private boolean up;
    private f xt;

    public static class j extends jy.j {
        private float cw;
        private JSONObject j;
        private float r;
        private boolean up;
        private f xt;

        public j r(boolean z) {
            this.up = z;
            return this;
        }

        public j up(JSONObject jSONObject) {
            this.j = jSONObject;
            return this;
        }

        public j xt(float f) {
            this.r = f;
            return this;
        }

        public j j(f fVar) {
            this.xt = fVar;
            return this;
        }

        @Override // com.bytedance.sdk.component.adexpress.xt.jy.j
        /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
        public xt j() {
            return new xt(this);
        }

        public j j(float f) {
            this.cw = f;
            return this;
        }
    }

    public xt(j jVar) {
        super(jVar);
        this.j = jVar.j;
        this.xt = jVar.xt;
        this.cw = jVar.cw;
        this.r = jVar.r;
        this.up = jVar.up;
    }

    public JSONObject gq() {
        return this.j;
    }

    public float h() {
        return this.cw;
    }

    public float la() {
        return this.r;
    }

    public f rn() {
        return this.xt;
    }

    public boolean wq() {
        return this.up;
    }
}
