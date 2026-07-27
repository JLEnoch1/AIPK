package com.bytedance.adsdk.ugeno.cw;

import android.content.Context;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ws {
    private JSONObject cw;
    private Context j;
    private Map<String, Object> r;
    private JSONObject xt;

    public Context getContext() {
        return this.j;
    }

    public void j(Context context) {
        this.j = context;
    }

    public void xt(JSONObject jSONObject) {
        this.cw = jSONObject;
    }

    public void j(JSONObject jSONObject) {
        this.xt = jSONObject;
    }

    public Map<String, Object> xt() {
        return this.r;
    }

    public JSONObject j() {
        return this.cw;
    }

    public void j(Map<String, Object> map) {
        this.r = map;
    }
}
