package com.bytedance.sdk.openadsdk.core.ugeno;

import android.content.Context;
import android.os.Looper;
import android.view.View;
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
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(com.bytedance.adsdk.ugeno.cw.av r2, com.bytedance.adsdk.ugeno.cw.w.xt r3, com.bytedance.adsdk.ugeno.cw.w.j r4) {
        /*
            r1 = this;
            if (r2 == 0) goto L7f
            com.bytedance.sdk.openadsdk.core.widget.cw$j r3 = r1.cw
            if (r3 != 0) goto L8
            goto L7f
        L8:
            int r3 = r2.xt()
            r4 = 1
            if (r3 != r4) goto L7f
            org.json.JSONObject r2 = r2.cw()
            if (r2 != 0) goto L16
            return
        L16:
            java.lang.String r3 = "type"
            java.lang.String r2 = r2.optString(r3)
            r2.hashCode()
            int r3 = r2.hashCode()
            r0 = -1
            switch(r3) {
                case -1822902106: goto L53;
                case -459025504: goto L4a;
                case -267096736: goto L3f;
                case 7917298: goto L34;
                case 1237425033: goto L29;
                default: goto L27;
            }
        L27:
            r4 = -1
            goto L5d
        L29:
            java.lang.String r3 = "openAppPolicy"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L32
            goto L27
        L32:
            r4 = 4
            goto L5d
        L34:
            java.lang.String r3 = "downloadEvent"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L3d
            goto L27
        L3d:
            r4 = 3
            goto L5d
        L3f:
            java.lang.String r3 = "closeDialog"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L48
            goto L27
        L48:
            r4 = 2
            goto L5d
        L4a:
            java.lang.String r3 = "openAppFunctionDesc"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L5d
            goto L27
        L53:
            java.lang.String r3 = "openAppPermission"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L5c
            goto L27
        L5c:
            r4 = 0
        L5d:
            r2 = 0
            switch(r4) {
                case 0: goto L7a;
                case 1: goto L74;
                case 2: goto L6e;
                case 3: goto L68;
                case 4: goto L62;
                default: goto L61;
            }
        L61:
            goto L7f
        L62:
            com.bytedance.sdk.openadsdk.core.widget.cw$j r3 = r1.cw
            r3.r(r2)
            return
        L68:
            com.bytedance.sdk.openadsdk.core.widget.cw$j r3 = r1.cw
            r3.j(r2)
            return
        L6e:
            com.bytedance.sdk.openadsdk.core.widget.cw$j r3 = r1.cw
            r3.cw(r2)
            goto L7f
        L74:
            com.bytedance.sdk.openadsdk.core.widget.cw$j r3 = r1.cw
            r3.up(r2)
            return
        L7a:
            com.bytedance.sdk.openadsdk.core.widget.cw$j r3 = r1.cw
            r3.xt(r2)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ugeno.tl.j(com.bytedance.adsdk.ugeno.cw.av, com.bytedance.adsdk.ugeno.cw.w$xt, com.bytedance.adsdk.ugeno.cw.w$j):void");
    }
}
