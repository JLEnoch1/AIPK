package com.bytedance.sdk.openadsdk.core.multipro.xt;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    public long ae;
    public boolean cw;
    public boolean j;
    public long m;
    public boolean r;
    public boolean tl;
    public long up;
    public boolean xt;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.multipro.xt.j$j, reason: collision with other inner class name */
    public interface InterfaceC0343j {
        j la();

        boolean p();
    }

    public j cw(boolean z) {
        this.j = z;
        return this;
    }

    public void j(boolean z) {
        this.tl = z;
    }

    public j r(boolean z) {
        this.xt = z;
        return this;
    }

    public j up(boolean z) {
        this.cw = z;
        return this;
    }

    public j xt(boolean z) {
        this.r = z;
        return this;
    }

    public j cw(long j) {
        this.ae = j;
        return this;
    }

    public j j(long j) {
        this.up = j;
        return this;
    }

    public j xt(long j) {
        this.m = j;
        return this;
    }

    public JSONObject j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isCompleted", this.j);
            jSONObject.put("isFromVideoDetailPage", this.xt);
            jSONObject.put("isFromDetailPage", this.cw);
            jSONObject.put("duration", this.up);
            jSONObject.put("totalPlayDuration", this.m);
            jSONObject.put("currentPlayPosition", this.ae);
            jSONObject.put("isAutoPlay", this.r);
            jSONObject.put("isMute", this.tl);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static j j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        j jVar = new j();
        jVar.cw(jSONObject.optBoolean("isCompleted"));
        jVar.r(jSONObject.optBoolean("isFromVideoDetailPage"));
        jVar.up(jSONObject.optBoolean("isFromDetailPage"));
        jVar.j(jSONObject.optLong("duration"));
        jVar.xt(jSONObject.optLong("totalPlayDuration"));
        jVar.cw(jSONObject.optLong("currentPlayPosition"));
        jVar.xt(jSONObject.optBoolean("isAutoPlay"));
        jVar.j(jSONObject.optBoolean("isMute"));
        return jVar;
    }
}
