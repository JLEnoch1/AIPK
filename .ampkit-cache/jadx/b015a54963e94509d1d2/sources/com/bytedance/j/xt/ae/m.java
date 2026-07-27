package com.bytedance.j.xt.ae;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private JSONObject cw;
    private final int j;
    private String xt;

    public m(int i) {
        this.j = i;
    }

    public boolean j() {
        return this.j == 0;
    }

    public m(int i, Throwable th) {
        this.j = i;
        if (th != null) {
            this.xt = th.getMessage();
        }
    }

    public m(int i, String str) {
        this.j = i;
        this.xt = str;
    }

    public m(int i, JSONObject jSONObject) {
        this.j = i;
        this.cw = jSONObject;
    }
}
