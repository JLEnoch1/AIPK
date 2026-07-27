package com.bytedance.sdk.openadsdk.core.ugeno;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.bytedance.adsdk.ugeno.cw.av;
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
                this.cw.j();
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
