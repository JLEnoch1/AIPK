package com.bytedance.adsdk.ugeno.up.cw;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.up.m;
import com.bytedance.adsdk.ugeno.up.oq;
import com.bytedance.adsdk.ugeno.up.qv;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xt {
    protected String ae;
    protected com.bytedance.adsdk.ugeno.up.m cw;
    protected String g;
    protected qv j;
    protected String m;
    protected Context oq;
    protected m.j r;
    protected String tl;
    protected Map<String, String> up;
    protected com.bytedance.adsdk.ugeno.xt.cw xt;

    public static class j {
        public static xt j(Context context, com.bytedance.adsdk.ugeno.xt.cw cwVar, JSONObject jSONObject, JSONObject jSONObject2) {
            com.bytedance.adsdk.ugeno.up.m mVarJ;
            m.j jVarJ;
            if (cwVar == null || jSONObject == null || (mVarJ = com.bytedance.adsdk.ugeno.up.m.j(jSONObject, jSONObject2)) == null || (jVarJ = mVarJ.j()) == null) {
                return null;
            }
            String strJ = jVarJ.j();
            if (TextUtils.equals(strJ, "custom")) {
                cw cwVar2 = new cw(context);
                cwVar2.j(cwVar);
                cwVar2.j(mVarJ);
                cwVar2.m();
                return cwVar2;
            }
            com.bytedance.adsdk.ugeno.up.ae aeVarJ = (TextUtils.isEmpty(strJ) || TextUtils.equals(strJ, "global")) ? oq.j(jVarJ.xt()) : oq.j(jVarJ.up());
            if (aeVarJ == null) {
                return null;
            }
            xt xtVarJ = aeVarJ.j(context);
            xtVarJ.j(cwVar);
            xtVarJ.j(mVarJ);
            xtVarJ.m();
            return xtVarJ;
        }
    }

    public xt(Context context) {
        this.oq = context;
    }

    public String ae() {
        return this.m;
    }

    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        this.xt = cwVar;
    }

    public abstract boolean j(Object... objArr);

    public void m() {
        this.r = this.cw.j();
        com.bytedance.adsdk.ugeno.up.m mVar = this.cw;
        if (mVar == null) {
            return;
        }
        m.j jVarJ = mVar.j();
        this.r = jVarJ;
        if (jVarJ == null) {
            return;
        }
        this.up = jVarJ.cw();
        this.m = this.r.xt();
        this.ae = this.r.j();
        this.tl = this.r.r();
        this.g = this.r.up();
    }

    public String tl() {
        return this.tl;
    }

    public void j(com.bytedance.adsdk.ugeno.up.m mVar) {
        this.cw = mVar;
    }

    public void j(qv qvVar) {
        this.j = qvVar;
    }
}
