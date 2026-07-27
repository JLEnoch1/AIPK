package com.bytedance.sdk.component.tl.xt.m;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class r {
    private boolean cw;
    private String j;
    private int m;
    private int r;
    private JSONObject up;
    private String xt;

    r(String str, String str2, boolean z, int i, JSONObject jSONObject, int i2) {
        this.j = str;
        this.xt = str2;
        this.cw = z;
        this.r = i;
        this.up = jSONObject;
        this.m = i2;
    }

    public String cw() {
        return this.xt;
    }

    public JSONObject j() {
        if (this.up == null) {
            this.up = new JSONObject();
        }
        return this.up;
    }

    public boolean r() {
        return this.cw;
    }

    public int up() {
        return this.r;
    }

    public String xt() {
        return this.j;
    }

    public void j(int i) {
        this.r = i;
    }
}
