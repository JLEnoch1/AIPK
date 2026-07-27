package com.bytedance.sdk.openadsdk.core.ugeno;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.bytedance.adsdk.ugeno.cw.az;
import com.bytedance.adsdk.ugeno.cw.w;
import com.bytedance.adsdk.ugeno.cw.ws;
import com.bytedance.adsdk.ugeno.up.m;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.rn;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.widget.ae;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j implements w, l.j, xt {
    private com.bytedance.sdk.openadsdk.core.ugeno.ae.ae ae;
    private ae.j cw;
    private com.bytedance.adsdk.ugeno.xt.cw<View> j;
    private rn r;
    private n up;
    private Context xt;
    private AtomicBoolean tl = new AtomicBoolean(false);
    private final l m = new l(Looper.getMainLooper(), this);

    public j(Context context, n nVar) {
        this.xt = context;
        this.up = nVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(JSONObject jSONObject, JSONObject jSONObject2, com.bytedance.sdk.openadsdk.core.ugeno.ae.ae aeVar) {
        this.ae = aeVar;
        az azVar = new az(this.xt);
        ws wsVar = new ws();
        wsVar.j(this.xt);
        HashMap map = new HashMap();
        rn rnVar = new rn(this.xt);
        this.r = rnVar;
        rnVar.j(this.cw);
        this.r.j(this);
        this.r.xt(j(jSONObject2));
        String strXt = uf.xt(this.up);
        this.r.cw(uf.xt(strXt));
        this.r.j(strXt);
        map.put("key_js_object", this.r);
        map.put("key_material", this.up);
        wsVar.xt(jSONObject2);
        wsVar.j(map);
        azVar.j("easy_dl_dialog", wsVar);
        com.bytedance.adsdk.ugeno.xt.cw<View> cwVarJ = azVar.j(jSONObject);
        this.j = cwVarJ;
        if (cwVarJ == null) {
            com.bytedance.sdk.openadsdk.core.ugeno.ae.ae aeVar2 = this.ae;
            if (aeVar2 != null) {
                aeVar2.j(-1, "UGenWidget is null");
                return;
            }
            return;
        }
        azVar.j(this);
        azVar.xt(jSONObject2);
        l lVar = this.m;
        if (lVar != null) {
            lVar.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.cw.w
    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar, String str, m.j jVar) {
    }

    public void j(ae.j jVar) {
        this.cw = jVar;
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
            com.bytedance.sdk.openadsdk.core.widget.ae$j r3 = r1.cw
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
            com.bytedance.sdk.openadsdk.core.widget.ae$j r3 = r1.cw
            r3.r(r2)
            return
        L68:
            com.bytedance.sdk.openadsdk.core.widget.ae$j r3 = r1.cw
            r3.j(r2)
            return
        L6e:
            com.bytedance.sdk.openadsdk.core.widget.ae$j r3 = r1.cw
            r3.cw(r2)
            goto L7f
        L74:
            com.bytedance.sdk.openadsdk.core.widget.ae$j r2 = r1.cw
            r2.j()
            return
        L7a:
            com.bytedance.sdk.openadsdk.core.widget.ae$j r3 = r1.cw
            r3.xt(r2)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ugeno.j.j(com.bytedance.adsdk.ugeno.cw.av, com.bytedance.adsdk.ugeno.cw.w$xt, com.bytedance.adsdk.ugeno.cw.w$j):void");
    }

    public void j(final JSONObject jSONObject, final JSONObject jSONObject2, final com.bytedance.sdk.openadsdk.core.ugeno.ae.ae aeVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            xt(jSONObject, jSONObject2, aeVar);
        } else {
            tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.j.1
                @Override // java.lang.Runnable
                public void run() {
                    j.this.xt(jSONObject, jSONObject2, aeVar);
                }
            });
        }
    }

    private JSONObject j(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("easy_dl_dialog")) == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject2.put(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, jSONObjectOptJSONObject.opt(NativeUnifiedADAppInfoImpl.Keys.APP_NAME));
            jSONObject2.put("app_version", jSONObjectOptJSONObject.opt("app_version"));
            jSONObject2.put("developer_name", jSONObjectOptJSONObject.opt("developer_name"));
            jSONObject2.put("package_name", jSONObjectOptJSONObject.opt("package_name"));
            jSONObject2.put("score", jSONObjectOptJSONObject.opt("score"));
            jSONObject2.put("icon_url", jSONObjectOptJSONObject.opt("icon_url"));
            jSONObject2.put("description", jSONObjectOptJSONObject.opt("description"));
            jSONObject2.put("creative_tags", jSONObjectOptJSONObject.opt("creative_tags"));
            jSONObject2.put("easy_pl_material", jSONObjectOptJSONObject.opt("easy_pl_material"));
            jSONObject3.put("ugen_download_dialog", jSONObject2);
            return jSONObject3;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    private void xt() {
        l lVar = this.m;
        if (lVar == null) {
            return;
        }
        lVar.removeMessages(1);
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        if (message == null || message.what != 1 || this.tl.get()) {
            return;
        }
        if (this.ae != null) {
            this.tl.set(true);
            this.ae.j(10, "load time out");
        }
        xt();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.xt
    public void j() {
        xt();
        if (this.tl.get() || this.ae == null) {
            return;
        }
        this.tl.set(true);
        this.ae.j(this.j);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.xt
    public void j(int i, String str) {
        xt();
        if (this.tl.get() || this.ae == null) {
            return;
        }
        this.tl.set(true);
        this.ae.j(i, str);
    }
}
