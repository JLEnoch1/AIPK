package com.bytedance.sdk.openadsdk.upie;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private JSONObject ae;
    private String cw;
    private String j;
    private long m;
    private int r;
    private int up;
    private String xt;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.upie.j$j, reason: collision with other inner class name */
    public static class C0383j {
        private JSONObject ae;
        private String cw;
        private String j;
        private long m;
        private int r;
        private int up;
        private String xt;

        public C0383j cw(String str) {
            this.cw = str;
            return this;
        }

        public C0383j j(String str) {
            this.j = str;
            return this;
        }

        public C0383j xt(String str) {
            this.xt = str;
            return this;
        }

        public C0383j j(int i) {
            this.r = i;
            return this;
        }

        public C0383j xt(int i) {
            this.up = i;
            return this;
        }

        public C0383j j(long j) {
            this.m = j;
            return this;
        }

        public C0383j j(JSONObject jSONObject) {
            this.ae = jSONObject;
            return this;
        }

        public j j() {
            j jVar = new j();
            jVar.j = this.j;
            jVar.xt = this.xt;
            jVar.cw = this.cw;
            jVar.r = this.r;
            jVar.up = this.up;
            jVar.m = this.m;
            jVar.ae = this.ae;
            return jVar;
        }
    }

    public JSONObject ae() {
        return this.ae;
    }

    public long m() {
        return this.m;
    }

    public int r() {
        return this.r;
    }

    public int up() {
        return this.up;
    }

    public String cw() {
        return this.cw;
    }

    public String xt() {
        return this.xt;
    }

    public String j() {
        return this.j;
    }
}
