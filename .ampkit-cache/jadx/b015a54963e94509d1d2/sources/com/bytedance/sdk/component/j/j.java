package com.bytedance.sdk.component.j;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.component.sdk.annotation.AnyThread;
import com.bytedance.component.sdk.annotation.MainThread;
import com.bytedance.sdk.component.j.ae;
import com.sun.jna.Callback;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    ae ae;
    protected tl cw;
    protected Context j;
    protected String up;
    protected jy xt;
    protected Handler r = new Handler(Looper.getMainLooper());
    protected volatile boolean m = false;
    private final Map<String, ae> tl = new HashMap();

    protected j() {
    }

    protected abstract Context getContext(oq oqVar);

    protected void invokeMethod(final String str) {
        if (this.m) {
            return;
        }
        g.j("Received call: ".concat(String.valueOf(str)));
        this.r.post(new Runnable() { // from class: com.bytedance.sdk.component.j.j.1
            @Override // java.lang.Runnable
            public void run() {
                av avVarJ;
                if (j.this.m) {
                    return;
                }
                try {
                    avVarJ = j.this.j(new JSONObject(str));
                } catch (Exception e) {
                    g.xt("Exception thrown while parsing function.", e);
                    avVarJ = null;
                }
                if (!av.j(avVarJ)) {
                    j.this.j(avVarJ);
                    return;
                }
                g.j("By pass invalid call: ".concat(String.valueOf(avVarJ)));
                if (avVarJ != null) {
                    j.this.xt(x.j(new w(avVarJ.j, "Failed to parse invocation.")), avVarJ);
                }
            }
        });
    }

    protected abstract String j();

    protected abstract void j(oq oqVar);

    @AnyThread
    protected abstract void j(String str);

    protected void xt() {
        this.ae.j();
        Iterator<ae> it = this.tl.values().iterator();
        while (it.hasNext()) {
            it.next().j();
        }
        this.r.removeCallbacksAndMessages(null);
        this.m = true;
    }

    protected void j(String str, av avVar) {
        j(str);
    }

    @MainThread
    protected final void j(av avVar) {
        String strJ;
        if (this.m || (strJ = j()) == null) {
            return;
        }
        ae aeVarXt = xt(avVar.ae);
        if (aeVarXt == null) {
            g.xt("Received call with unknown namespace, ".concat(String.valueOf(avVar)));
            if (this.xt != null) {
                j();
            }
            xt(x.j(new w(-4, "Namespace " + avVar.ae + " unknown.")), avVar);
            return;
        }
        m mVar = new m();
        mVar.xt = strJ;
        mVar.j = this.j;
        mVar.cw = aeVarXt;
        try {
            ae.j jVarJ = aeVarXt.j(avVar, mVar);
            if (jVarJ == null) {
                g.xt("Received call but not registered, ".concat(String.valueOf(avVar)));
                if (this.xt != null) {
                    j();
                }
                xt(x.j(new w(-2, "Function " + avVar.r + " is not registered.")), avVar);
                return;
            }
            if (jVarJ.j) {
                xt(jVarJ.xt, avVar);
            }
            if (this.xt != null) {
                j();
            }
        } catch (Exception e) {
            g.j("call finished with error, ".concat(String.valueOf(avVar)), e);
            xt(x.j(e), avVar);
        }
    }

    final void xt(String str, av avVar) {
        JSONObject jSONObject;
        if (this.m) {
            return;
        }
        if (TextUtils.isEmpty(avVar.m)) {
            g.j("By passing js callback due to empty callback: ".concat(String.valueOf(str)));
            return;
        }
        if (!str.startsWith("{") || !str.endsWith("}")) {
            g.j(new IllegalArgumentException("Illegal callback data: ".concat(str)));
        }
        g.j("Invoking js callback: " + avVar.m);
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        j(az.j().j("__msg_type", Callback.METHOD_NAME).j("__callback_id", avVar.m).j("__params", jSONObject).xt(), avVar);
    }

    private ae xt(String str) {
        if (!TextUtils.equals(str, this.up) && !TextUtils.isEmpty(str)) {
            return this.tl.get(str);
        }
        return this.ae;
    }

    final void j(oq oqVar, tj tjVar) {
        this.j = getContext(oqVar);
        this.cw = oqVar.r;
        this.xt = oqVar.g;
        this.ae = new ae(oqVar, this, tjVar);
        this.up = oqVar.qv;
        j(oqVar);
    }

    final <T> void j(String str, T t) {
        if (this.m) {
            return;
        }
        String strJ = this.cw.j(t);
        g.j("Sending js event: ".concat(String.valueOf(str)));
        j("{\"__msg_type\":\"event\",\"__event_id\":\"" + str + "\",\"__params\":" + strJ + "}");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public av j(JSONObject jSONObject) {
        String strOptString;
        if (this.m) {
            return null;
        }
        String strOptString2 = jSONObject.optString("__callback_id");
        String strOptString3 = jSONObject.optString("func");
        if (j() == null) {
            return null;
        }
        try {
            String string = jSONObject.getString("__msg_type");
            String strValueOf = "";
            try {
                Object objOpt = jSONObject.opt("params");
                if (objOpt == null) {
                    strOptString = strValueOf;
                } else if (objOpt instanceof JSONObject) {
                    strOptString = String.valueOf((JSONObject) objOpt);
                } else {
                    if (objOpt instanceof String) {
                        strValueOf = (String) objOpt;
                    } else {
                        strValueOf = String.valueOf(objOpt);
                    }
                    strOptString = strValueOf;
                }
            } catch (Throwable unused) {
                strOptString = jSONObject.optString("params");
            }
            String string2 = jSONObject.getString("JSSDK");
            String strOptString4 = jSONObject.optString("namespace");
            return av.j().j(string2).xt(string).cw(strOptString3).r(strOptString).up(strOptString2).m(strOptString4).ae(jSONObject.optString("__iframe_url")).j();
        } catch (JSONException e) {
            g.xt("Failed to create call.", e);
            return av.j(strOptString2, -1);
        }
    }
}
