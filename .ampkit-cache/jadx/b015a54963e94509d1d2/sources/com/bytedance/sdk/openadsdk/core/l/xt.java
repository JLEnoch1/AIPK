package com.bytedance.sdk.openadsdk.core.l;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private JSONObject cw;
    private byte[] j;
    private int r;
    private JSONObject up;
    private Map<String, String> xt;

    public byte[] cw() {
        return this.j;
    }

    public JSONObject j() {
        return this.up;
    }

    public JSONObject r() {
        return this.cw;
    }

    public Map<String, String> up() {
        return this.xt;
    }

    public int xt() {
        return this.r;
    }

    public void j(JSONObject jSONObject) {
        this.up = jSONObject;
    }

    public void xt(JSONObject jSONObject) {
        this.cw = jSONObject;
    }

    public void j(int i) {
        this.r = i;
    }

    public void j(byte[] bArr) {
        this.j = bArr;
    }

    public void j(Map<String, String> map) {
        this.xt = map;
    }
}
