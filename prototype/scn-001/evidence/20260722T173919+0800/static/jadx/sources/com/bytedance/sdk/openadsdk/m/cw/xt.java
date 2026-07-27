package com.bytedance.sdk.openadsdk.m.cw;

import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.m.cw.r;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt<T extends r> {
    private JSONObject cw;
    private n j;
    private T r;
    private boolean up = false;
    private String xt;

    public xt(n nVar, String str, JSONObject jSONObject, T t) {
        this.j = nVar;
        this.xt = str;
        this.cw = jSONObject;
        this.r = t;
    }

    public JSONObject cw() {
        if (this.cw == null) {
            this.cw = new JSONObject();
        }
        return this.cw;
    }

    public n j() {
        return this.j;
    }

    public T r() {
        return this.r;
    }

    public boolean up() {
        return this.up;
    }

    public String xt() {
        return this.xt;
    }

    public void j(boolean z) {
        this.up = z;
    }
}
