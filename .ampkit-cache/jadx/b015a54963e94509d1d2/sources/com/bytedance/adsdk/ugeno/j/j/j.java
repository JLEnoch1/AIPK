package com.bytedance.adsdk.ugeno.j.j;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    private String cw;
    protected JSONObject j;
    protected com.bytedance.adsdk.ugeno.xt.cw xt;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.j.j.j$j, reason: collision with other inner class name */
    public static class C0199j {
        public static j j(com.bytedance.adsdk.ugeno.xt.cw cwVar, JSONObject jSONObject) {
            if (cwVar == null || jSONObject == null) {
                return null;
            }
            String strOptString = jSONObject.optString("type");
            strOptString.hashCode();
            switch (strOptString) {
                case "stretch":
                    return new up(cwVar, jSONObject);
                case "ripple":
                    return new xt(cwVar, jSONObject);
                case "rub_in":
                    return new cw(cwVar, jSONObject);
                case "shine":
                    return new r(cwVar, jSONObject);
                default:
                    return null;
            }
        }
    }

    public j(com.bytedance.adsdk.ugeno.xt.cw cwVar, JSONObject jSONObject) {
        this.j = jSONObject;
        this.xt = cwVar;
        j();
    }

    public abstract List<PropertyValuesHolder> cw();

    public void j() {
        this.cw = this.j.optString("type");
        xt();
    }

    public abstract void j(int i, int i2);

    public abstract void j(Canvas canvas);

    public String r() {
        return this.cw;
    }

    public abstract void xt();
}
