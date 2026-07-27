package com.bytedance.sdk.openadsdk.core.f;

import android.content.Context;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.tj.a;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.ugeno.component.interact.oq;
import com.bytedance.sdk.openadsdk.core.v;
import com.taobao.agoo.a.a.b;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private cw cw;
    private com.bytedance.sdk.openadsdk.ch.j.xt.j.xt j;
    private final Context r = v.getContext();
    private n up;
    private JSONObject xt;

    public xt(n nVar) {
        this.up = nVar;
    }

    public void cw() {
        if (a.j()) {
            vl.j("xeasy", "oc");
            com.bytedance.sdk.openadsdk.ch.j.xt.j.xt xtVar = this.j;
            if (xtVar != null) {
                xtVar.xt();
            }
        }
    }

    public Context getContext() {
        return this.r;
    }

    public void j(com.bytedance.sdk.openadsdk.ch.j.xt.j.xt xtVar) {
        this.j = xtVar;
    }

    public JSONObject xt() {
        JSONObject jSONObject = new JSONObject();
        if (!a.j()) {
            return jSONObject;
        }
        try {
            com.bytedance.sdk.openadsdk.ch.j.xt.j.xt xtVar = this.j;
            if (xtVar != null) {
                JSONObject jSONObjectJ = xtVar.j();
                this.xt = jSONObjectJ;
                return jSONObjectJ;
            }
        } catch (Exception e) {
            vl.xt("xeasy", e.getMessage());
        }
        return jSONObject;
    }

    public void j(cw cwVar) {
        this.cw = cwVar;
    }

    public n j() {
        return this.up;
    }

    public void j(n nVar) {
        if (this.j != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("style_category", String.valueOf(a.r(nVar)));
            } catch (JSONException e) {
                vl.j(e);
            }
            this.j.j(jSONObject);
        }
    }

    public void j(boolean z, JSONObject jSONObject) {
        if (a.j()) {
            vl.j("xeasy", "er:".concat(String.valueOf(z)));
            com.bytedance.sdk.openadsdk.ch.j.xt.j.xt xtVar = this.j;
            if (xtVar != null) {
                if (z) {
                    xtVar.xt(jSONObject);
                    return;
                }
                HashMap map = new HashMap();
                map.put(b.JSON_SUCCESS, 0);
                map.put("estimatedArea", this.xt);
                map.put("realArea", this.cw.getMaxRectJson());
                map.put("exceedAreaRate", Double.valueOf(this.cw.getExceedAreaRate()));
                map.put("widgetArea", this.cw.getActualRectJson());
                oq.j(this.up, false, a.cw(this.up), 2, (Map<String, Object>) map);
                this.j.cw(jSONObject);
            }
        }
    }

    public static void j(n nVar, float f, float f2, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("convert", 0);
            jSONObject.put("down_x", f);
            jSONObject.put("down_y", f2);
        } catch (Exception e) {
            vl.j("xeasy", "e:" + e.getMessage());
        }
        oq.j(nVar, false, a.cw(nVar), i, jSONObject);
    }
}
