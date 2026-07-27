package com.bytedance.sdk.openadsdk.core.ugeno;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import com.bytedance.adsdk.ugeno.cw.av;
import com.bytedance.adsdk.ugeno.cw.az;
import com.bytedance.adsdk.ugeno.cw.w;
import com.bytedance.adsdk.ugeno.cw.ws;
import com.bytedance.adsdk.ugeno.up.m;
import com.bytedance.sdk.openadsdk.core.tj;
import com.bytedance.sdk.openadsdk.core.widget.cw;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class tl implements w {
    private cw.j cw;
    private Context j;
    private com.bytedance.adsdk.ugeno.xt.cw<View> xt;

    public tl(Context context) {
        this.j = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(JSONObject jSONObject, JSONObject jSONObject2, com.bytedance.sdk.openadsdk.core.ugeno.ae.ae aeVar) {
        az azVar = new az(this.j);
        ws wsVar = new ws();
        wsVar.j(this.j);
        azVar.j("ugen_download_dialog", wsVar);
        com.bytedance.adsdk.ugeno.xt.cw<View> cwVarJ = azVar.j(jSONObject);
        this.xt = cwVarJ;
        if (cwVarJ != null) {
            azVar.j(this);
            azVar.xt(jSONObject2);
        }
        if (aeVar == null) {
            return;
        }
        com.bytedance.adsdk.ugeno.xt.cw<View> cwVar = this.xt;
        if (cwVar == null) {
            aeVar.j(-1, "UGenWidget is null");
        } else {
            aeVar.j(cwVar);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.cw.w
    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar, String str, m.j jVar) {
    }

    public void j(cw.j jVar) {
        this.cw = jVar;
    }

    public void j(final JSONObject jSONObject, final JSONObject jSONObject2, final com.bytedance.sdk.openadsdk.core.ugeno.ae.ae aeVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            xt(jSONObject, jSONObject2, aeVar);
        } else {
            tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.tl.1
                @Override // java.lang.Runnable
                public void run() {
                    tl.this.xt(jSONObject, jSONObject2, aeVar);
                }
            });
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    @Override // com.bytedance.adsdk.ugeno.cw.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(av avVar, w.xt xtVar, w.j jVar) {
        JSONObject jSONObjectCw;
        if (avVar == null || this.cw == null) {
            return;
        }
        if (avVar.xt() != 1 || (jSONObjectCw = avVar.cw()) == null) {
        }
        String strOptString = jSONObjectCw.optString("type");
        strOptString.hashCode();
        switch (strOptString) {
            case "openAppPermission":
                this.cw.xt(null);
                break;
            case "openAppFunctionDesc":
                this.cw.up(null);
                break;
            case "closeDialog":
                this.cw.cw(null);
                break;
            case "downloadEvent":
                this.cw.j(null);
                break;
            case "openAppPolicy":
                this.cw.r(null);
                break;
        }
    }
}
