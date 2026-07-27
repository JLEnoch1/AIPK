package com.bytedance.sdk.openadsdk.core.tj;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private String cw;
    private String j;
    private long m;
    private List<n> r = new ArrayList();
    private JSONObject up;
    private int xt;

    public JSONObject cw() {
        return this.up;
    }

    public void j(String str) {
        this.j = str;
    }

    public void xt(String str) {
        this.cw = str;
    }

    public int j() {
        return this.xt;
    }

    public List<n> xt() {
        return this.r;
    }

    public void j(int i) {
        this.xt = i;
    }

    public void j(n nVar) {
        this.r.add(nVar);
    }

    public void j(List<n> list) {
        this.r = list;
    }

    public void j(JSONObject jSONObject) {
        this.up = jSONObject;
    }

    public void j(long j) {
        this.m = j;
    }
}
