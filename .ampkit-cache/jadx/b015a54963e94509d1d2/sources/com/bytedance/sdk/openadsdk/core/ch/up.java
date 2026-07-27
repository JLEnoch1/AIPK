package com.bytedance.sdk.openadsdk.core.ch;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.core.view.PointerIconCompat;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.ats.ATS;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.rn.j;
import com.bytedance.sdk.openadsdk.core.v;
import com.taobao.agoo.a.a.b;
import com.umeng.analytics.pro.bt;
import defpackage.o95;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@ATS(single = true, value = {"pitaya"})
public class up implements cw, j.xt {
    private Function<SparseArray<Object>, Object> cw;
    private AtomicBoolean j = new AtomicBoolean(false);
    private AtomicBoolean xt = new AtomicBoolean(false);

    private Function<SparseArray<Object>, Object> ae() {
        Function<SparseArray<Object>, Object> functionJ = v.j(10003);
        if (functionJ != null && r()) {
            return functionJ;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        com.bytedance.sdk.openadsdk.core.rn.j jVarR = com.bytedance.sdk.openadsdk.core.oq.i().r();
        if (jVarR != null) {
            jVarR.j(this);
        }
    }

    private void tl() {
        if (this.cw == null) {
            this.cw = new ae() { // from class: com.bytedance.sdk.openadsdk.core.ch.up.2
                @Override // com.bytedance.sdk.openadsdk.core.ch.ae, com.bytedance.sdk.openadsdk.core.wq.r
                public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
                    com.bytedance.sdk.openadsdk.i.j jVar = new com.bytedance.sdk.openadsdk.i.j((SparseArray) pluginValueSet.objectValue(-99999979, SparseArray.class));
                    try {
                        if (i == 1) {
                            JSONObject jSONObject = (JSONObject) jVar.r().objectValue(10, JSONObject.class);
                            j.j().j(jSONObject.optString(bt.e), jSONObject.optString("key"), jSONObject.optString("value"));
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(b.JSON_SUCCESS, true);
                            return (T) com.bytedance.sdk.openadsdk.i.r.j().j(37, jSONObject2).xt();
                        }
                        if (i != 2) {
                            return (T) super.applyFunction(i, pluginValueSet, cls);
                        }
                        JSONObject jSONObject3 = (JSONObject) jVar.r().objectValue(10, JSONObject.class);
                        String strOptString = jSONObject3.optString(bt.e);
                        String strOptString2 = jSONObject3.optString("key");
                        String strJ = j.j().j(strOptString, strOptString2);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put(strOptString2, strJ);
                        return (T) com.bytedance.sdk.openadsdk.i.r.j().j(37, jSONObject4).xt();
                    } catch (JSONException e) {
                        com.bytedance.sdk.component.utils.vl.j(e);
                        return (T) com.bytedance.sdk.openadsdk.i.r.j().j(37, new JSONObject()).xt();
                    }
                }
            };
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.cw
    @ATSMethod(2)
    public boolean cw() {
        int i;
        if (!h.j() || h.xt < 5003 || (i = Build.VERSION.SDK_INT) < 28) {
            return false;
        }
        if (up() && i == 29) {
            return false;
        }
        return com.bytedance.sdk.openadsdk.core.mi.xt.xt(v.xt().la());
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.cw
    @ATSMethod(5)
    public void j(String str, com.bytedance.sdk.component.tl.j.xt xtVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.cw
    @ATSMethod(3)
    public boolean r() {
        return this.xt.get();
    }

    public boolean up() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase().contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_OPPO) || str.toLowerCase().contains("realme");
    }

    @Override // com.bytedance.sdk.openadsdk.core.rn.j.xt
    public void xt() {
        Function<SparseArray<Object>, Object> functionAe;
        try {
            if (com.bytedance.sdk.openadsdk.core.oq.i().la() || (functionAe = ae()) == null) {
                return;
            }
            functionAe.apply(com.bytedance.sdk.openadsdk.i.r.j().j(PointerIconCompat.TYPE_TEXT).j(Void.class).j(36, 1).xt());
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(long j, r rVar) {
        ws.j().j(j, rVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rn.j.xt
    public void j() {
        Function<SparseArray<Object>, Object> functionAe;
        try {
            if (com.bytedance.sdk.openadsdk.core.oq.i().la() || (functionAe = ae()) == null) {
                return;
            }
            functionAe.apply(com.bytedance.sdk.openadsdk.i.r.j().j(PointerIconCompat.TYPE_TEXT).j(Void.class).j(36, 0).xt());
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.cw
    @ATSMethod(4)
    public void j(String str, JSONObject jSONObject, Function<SparseArray<Object>, Object> function) {
        Function<SparseArray<Object>, Object> functionJ = v.j(10003);
        if (functionJ == null) {
            if (function != null) {
                function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8).j(Void.class).j(-99999979, com.bytedance.sdk.openadsdk.i.up.j().j(-6).j(false).j("predict bridge is null").j(com.bytedance.sdk.openadsdk.i.r.j().j(5, str).xt()).xt()).xt());
                return;
            }
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("run_package_start", System.currentTimeMillis());
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        functionJ.apply(com.bytedance.sdk.openadsdk.i.r.j().j(1003).j(Void.class).j(25, str).j(26, jSONObject).j(1, function).j(37, jSONObject2).xt());
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.cw
    @ATSMethod(1)
    public void j(Context context, final Function<SparseArray<Object>, Object> function) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (v.j(10003) == null) {
            if (function != null) {
                function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(-1).j(Void.class).xt());
                return;
            }
            return;
        }
        if (r()) {
            if (function != null) {
                function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(0).j(Void.class).xt());
                return;
            }
            return;
        }
        try {
            if (this.j.compareAndSet(false, true)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("aid", "1371");
                jSONObject.put("channel", h.m);
                jSONObject.put("core_api_version", h.cw);
                jSONObject.put("core_plugin_version", "7.0.1.2");
                jSONObject.put("debug", false);
                jSONObject.put("update", true);
                jSONObject.put("download_concurrency", 2);
                jSONObject.put("py_concurrency", 2);
                jSONObject.put("provide_applog", true);
                jSONObject.put("sdk_session_id", com.bytedance.sdk.openadsdk.core.kt.xt.j);
                tl();
                function.apply(com.bytedance.sdk.openadsdk.i.r.j(o95.a().f(21, jSONObject).f(22, context).f(38, this.cw).f(1, new ae() { // from class: com.bytedance.sdk.openadsdk.core.ch.up.1
                    @Override // com.bytedance.sdk.openadsdk.core.ch.ae
                    protected PluginValueSet j(int i, r rVar) {
                        up.this.xt.set(rVar.j());
                        if (rVar.j()) {
                            Function function2 = function;
                            if (function2 != null) {
                                function2.apply(com.bytedance.sdk.openadsdk.i.r.j().j(0).j(Void.class).xt());
                            }
                            up.this.m();
                        } else {
                            if (rVar.xt() != null) {
                                com.bytedance.sdk.component.utils.vl.r("pitaya_ext_plugin", "pit error:" + rVar.xt().toString());
                            }
                            Function function3 = function;
                            if (function3 != null) {
                                function3.apply(com.bytedance.sdk.openadsdk.i.r.j().j(-1).j(Void.class).xt());
                            }
                        }
                        up.this.j(System.currentTimeMillis() - jCurrentTimeMillis, rVar);
                        return super.j(i, rVar);
                    }
                }).f(13, com.bytedance.sdk.component.oq.ae.j()).k().sparseArray()).j(1001).j(Void.class).xt());
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.r("pitaya_ext_plugin", "pit#initPit:" + th.getMessage());
            if (function != null) {
                function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(-1).j(Void.class).xt());
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.cw
    @ATSMethod(6)
    public void j(String str, Function<SparseArray<Object>, Object> function) {
        Function<SparseArray<Object>, Object> functionJ = v.j(10003);
        if (functionJ != null) {
            o95 o95VarA = o95.a();
            o95VarA.f(1, function);
            o95VarA.g(25, str);
            functionJ.apply(com.bytedance.sdk.openadsdk.i.r.j(o95VarA.k().sparseArray()).j(1004).j(Void.class).xt());
        }
    }
}
