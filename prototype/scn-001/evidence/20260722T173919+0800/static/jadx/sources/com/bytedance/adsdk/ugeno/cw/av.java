package com.bytedance.adsdk.ugeno.cw;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class av {
    private JSONObject cw;
    private com.bytedance.adsdk.ugeno.xt.cw j;
    private av r;
    private av up;
    private int xt;

    public JSONObject cw() {
        return this.cw;
    }

    public com.bytedance.adsdk.ugeno.xt.cw j() {
        return this.j;
    }

    public av r() {
        return this.r;
    }

    public String toString() {
        return "UGenEvent{mWidget=" + this.j + ", mEventType=" + this.xt + ", mEvent=" + this.cw + '}';
    }

    public int xt() {
        return this.xt;
    }

    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        this.j = cwVar;
    }

    public void xt(av avVar) {
        this.up = avVar;
    }

    public void j(int i) {
        this.xt = i;
    }

    public void j(JSONObject jSONObject) {
        this.cw = jSONObject;
    }

    public void j(av avVar) {
        this.r = avVar;
    }
}
