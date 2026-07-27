package com.bytedance.sdk.openadsdk.core.component.reward.cw;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.core.component.reward.cw.xt;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qa;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class jy extends j {
    j i;

    public jy(Activity activity, n nVar) {
        super(activity, nVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public String j() {
        j jVar = this.i;
        if (jVar == null) {
            return null;
        }
        String strJ = jVar.j();
        try {
            JSONObject jSONObject = new JSONObject(strJ);
            jSONObject.put("is_need_click", this.up);
            return jSONObject.toString();
        } catch (JSONException unused) {
            return strJ;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.j, com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public xt.j xt(oq oqVar) {
        ArrayList<qa> arrayListKt = e.kt(this.ae);
        if (arrayListKt == null) {
            return new xt.j(false, 0, "");
        }
        for (qa qaVar : arrayListKt) {
            switch (qaVar.cw()) {
                case 1:
                    this.i = new vl(this.tl, this.ae, qaVar);
                    break;
                case 2:
                    this.i = new qv(this.tl, this.ae, qaVar);
                    break;
                case 3:
                    this.i = new m(this.tl, this.ae, qaVar);
                    break;
                case 4:
                    this.i = new ae(this.tl, this.ae, qaVar);
                    break;
                case 5:
                    this.i = new g(this.tl, this.ae, qaVar);
                    break;
                case 6:
                    this.i = new r(this.tl, this.ae, qaVar);
                    break;
            }
            j jVar = this.i;
            if (jVar != null) {
                jVar.j(this.cw);
                this.i.j(this.j);
                this.i.xt(this.xt);
                this.i.xt(this.r);
                this.i.cw(this.vl);
                this.i.r(this.qv);
                this.i.cw(this.m);
                this.i.r(this.up);
                this.i.j(this.av);
                this.i.xt(g());
                xt.j jVarXt = this.i.xt(oqVar);
                if (jVarXt.cw()) {
                    return jVarXt;
                }
            }
        }
        return new xt.j(false, 0, "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public void xt(String str) {
        super.xt(str);
        j jVar = this.i;
        if (jVar == null) {
            return;
        }
        jVar.xt(str);
    }
}
