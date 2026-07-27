package com.bytedance.sdk.gromore.init;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.gq;
import com.bytedance.sdk.openadsdk.core.tj;
import com.bytedance.sdk.openadsdk.i.cw.cw.xt;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import defpackage.o95;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class m implements Function<SparseArray<Object>, Object> {
    private Function<SparseArray<Object>, Object> j;
    private Context xt;

    public m(Context context, Function<SparseArray<Object>, Object> function) {
        this.j = function;
        this.xt = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void xt(SparseArray<Object> sparseArray) {
        boolean z;
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        int iIntValue = pluginValueSetK.intValue(-99999982);
        boolean z2 = true;
        Function<SparseArray<Object>, Object> function = (Function) pluginValueSetK.objectValue(1, Function.class);
        if (!com.bytedance.msdk.core.qv.j.j().cw()) {
            if (this.j instanceof gq) {
                com.bytedance.msdk.j.up.cw.xt("TMe", "load csj 代码位未开启聚合开关");
                ((gq) this.j).j(iIntValue, pluginValueSetK, function);
                return;
            }
            return;
        }
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "CSJM_loadAD Type:".concat(String.valueOf(iIntValue)));
        final com.bytedance.sdk.gromore.j.j jVar = new com.bytedance.sdk.gromore.j.j(sparseArray);
        xt.j jVar2 = new xt.j(new com.bytedance.sdk.openadsdk.i.cw.cw.xt(sparseArray));
        com.bytedance.msdk.core.qv.j.j().j(jVar.tl());
        xt.j jVar3 = new xt.j(new com.bytedance.sdk.openadsdk.i.cw.cw.xt(sparseArray));
        j(jVar, jVar3);
        float fCw = jVar.cw();
        float fR = jVar.r();
        if (jVar.j() == 0 || !(fCw == 0.0f || jVar.j() == fCw)) {
            z = false;
        } else {
            jVar2.j(com.bytedance.msdk.api.up.xt(this.xt, jVar.j()));
            if (jVar.j() == fCw) {
                z = true;
            }
        }
        if (jVar.xt() != 0 && ((fCw == 0.0f && fR == 0.0f) || fR == jVar.xt())) {
            jVar2.xt(com.bytedance.msdk.api.up.xt(this.xt, jVar.xt()));
        }
        if (jVar.j() == 0 && fCw != 0.0f) {
            jVar2.j(com.bytedance.msdk.api.up.j(this.xt, fCw));
        }
        if (jVar.xt() == 0 && fR != 0.0f) {
            jVar2.xt(com.bytedance.msdk.api.up.j(this.xt, fR));
        }
        PluginValueSet pluginValueSetJ = com.bytedance.msdk.core.qv.j.j().r() ? com.bytedance.msdk.cw.tl.r.j(jVar.up(), jVar2, iIntValue) : com.bytedance.sdk.openadsdk.mediation.xt.xt.j.j(jVar2.j());
        final com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar4 = new com.bytedance.sdk.openadsdk.mediation.xt.xt.j(pluginValueSetJ != null ? pluginValueSetJ.sparseArray() : new SparseArray<>());
        PluginValueSet pluginValueSetJ2 = j(pluginValueSetK, jVar3.j());
        boolean z3 = !TextUtils.isEmpty(jVar4.p());
        if (iIntValue == 1) {
            if (!com.bytedance.msdk.core.qv.j.j().j(jVar4.r(), 1, z3)) {
                com.bytedance.msdk.j.up.cw.xt("TMe", "load csj banner 代码位 = " + jVar.up());
                j(iIntValue, pluginValueSetJ2);
                return;
            }
            com.bytedance.sdk.gromore.j.j.j.j jVar5 = new com.bytedance.sdk.gromore.j.j.j.j(function);
            if (!tj.j) {
                vl.r("TMe", "please exec TTAdSdk.init and TTAdSdk.start before load ad");
                jVar5.j(10000, "please exec TTAdSdk.init and TTAdSdk.start before load ad");
                return;
            }
            com.bytedance.msdk.j.up.cw.xt("TMe", "load m banner 广告位 = " + jVar.up() + ",ritId:" + jVar4.r());
            com.bytedance.msdk.cw.tl.xt.j(this.xt, jVar4, jVar5, z);
            return;
        }
        if (iIntValue == 3) {
            if (com.bytedance.msdk.core.qv.j.j().j(jVar4.r(), 3, z3)) {
                com.bytedance.msdk.j.up.cw.xt("TMe", "load m splash 广告位 = " + jVar.up() + ",ritId:" + jVar4.r());
            } else if (!com.bytedance.msdk.ae.j.cw.j().cw() || jVar.ae() == null || TextUtils.isEmpty(jVar.ae().j()) || TextUtils.isEmpty(jVar.ae().cw()) || TextUtils.isEmpty(jVar.ae().xt())) {
                z2 = false;
            } else {
                com.bytedance.msdk.j.up.cw.xt("TMe", "load m splash 开屏兜底代码位 = " + jVar.ae().xt());
            }
            if (!z2) {
                com.bytedance.msdk.j.up.cw.xt("TMe", "load csj splash 代码位 = " + jVar.up());
                j(iIntValue, pluginValueSetJ2);
                return;
            }
            final com.bytedance.sdk.gromore.j.j.m.xt xtVar = new com.bytedance.sdk.gromore.j.j.m.xt(function);
            if (tj.j) {
                final boolean z4 = z;
                com.bytedance.msdk.api.r.oq.j(new com.bytedance.msdk.api.r.j.g.j() { // from class: com.bytedance.sdk.gromore.init.m.1
                    @Override // com.bytedance.msdk.api.r.j.g.j
                    public void j() {
                        com.bytedance.msdk.cw.tl.xt.j(m.this.xt, jVar4, jVar, xtVar, z4);
                    }
                });
                return;
            } else {
                vl.r("TMe", "please exec TTAdSdk.init and TTAdSdk.start before load ad");
                xtVar.j(new com.bytedance.sdk.gromore.j.j.j(10000, "please exec TTAdSdk.init and TTAdSdk.start before load ad"));
                return;
            }
        }
        if (iIntValue == 5) {
            boolean zBooleanValue = pluginValueSetJ2.booleanValue(2);
            if (!com.bytedance.msdk.core.qv.j.j().j(jVar4.r(), 5, z3)) {
                com.bytedance.msdk.j.up.cw.xt("TMe", "load csj feed 代码位 = " + jVar.up() + ", isExpress: " + zBooleanValue);
                j(iIntValue, pluginValueSetJ2);
                return;
            }
            com.bytedance.msdk.j.up.cw.xt("TMe", "load m feed 广告位 = " + jVar.up() + ",ritId:" + jVar4.r() + ", isExpress: " + zBooleanValue);
            if (zBooleanValue) {
                com.bytedance.sdk.gromore.j.j.r.qv qvVar = new com.bytedance.sdk.gromore.j.j.r.qv(function);
                if (!tj.j) {
                    vl.r("TMe", "please exec TTAdSdk.init and TTAdSdk.start before load ad");
                    qvVar.j(10000, "please exec TTAdSdk.init and TTAdSdk.start before load ad");
                    return;
                }
                Context context = this.xt;
                if (context != null) {
                    com.bytedance.msdk.cw.tl.xt.j(context, jVar4, qvVar, z);
                    return;
                } else {
                    qvVar.j(81005, "context is null");
                    return;
                }
            }
            com.bytedance.sdk.gromore.j.j.r.vl vlVar = new com.bytedance.sdk.gromore.j.j.r.vl(function);
            if (!tj.j) {
                vl.r("TMe", "please exec TTAdSdk.init and TTAdSdk.start before load ad");
                vlVar.j(10000, "please exec TTAdSdk.init and TTAdSdk.start before load ad");
                return;
            }
            Context context2 = this.xt;
            if (context2 != null) {
                com.bytedance.msdk.cw.tl.xt.j(context2, jVar4, vlVar, z);
                return;
            } else {
                vlVar.j(81005, "context is null");
                return;
            }
        }
        if (iIntValue == 7) {
            if (!com.bytedance.msdk.core.qv.j.j().j(jVar4.r(), 7, z3)) {
                j(iIntValue, pluginValueSetJ2);
                return;
            }
            com.bytedance.sdk.gromore.j.j.up.xt xtVar2 = new com.bytedance.sdk.gromore.j.j.up.xt(function);
            if (!tj.j) {
                vl.r("TMe", "please exec TTAdSdk.init and TTAdSdk.start before load ad");
                xtVar2.j(10000, "please exec TTAdSdk.init and TTAdSdk.start before load ad");
                return;
            }
            com.bytedance.msdk.j.up.cw.xt("TMe", "load m reward video 广告位 = " + jVar.up() + ",ritId:" + jVar4.r());
            com.bytedance.msdk.cw.tl.xt.j(this.xt, jVar4, xtVar2);
            return;
        }
        if (iIntValue != 8) {
            if (iIntValue != 9) {
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "CSJM_loadAD load default mCSJLoader = " + this.j);
                j(iIntValue, pluginValueSetJ2);
                return;
            }
            if (!com.bytedance.msdk.core.qv.j.j().j(jVar4.r(), 9, z3)) {
                com.bytedance.msdk.j.up.cw.xt("TMe", "load csj draw 代码位 = " + jVar.up());
                j(iIntValue, pluginValueSetJ2);
                return;
            }
            com.bytedance.msdk.j.up.cw.xt("TMe", "load m draw 广告位 = " + jVar.up() + ",ritId:" + jVar4.r());
            com.bytedance.sdk.gromore.j.j.xt.cw cwVar = new com.bytedance.sdk.gromore.j.j.xt.cw(function);
            if (!tj.j) {
                vl.r("TMe", "please exec TTAdSdk.init and TTAdSdk.start before load ad");
                cwVar.j(10000, "please exec TTAdSdk.init and TTAdSdk.start before load ad");
                return;
            }
            Context context3 = this.xt;
            if (context3 != null) {
                com.bytedance.msdk.cw.tl.xt.j(context3, jVar4, cwVar);
                return;
            } else {
                cwVar.j(81005, "context is null");
                return;
            }
        }
        if (!com.bytedance.msdk.core.qv.j.j().j(jVar4.r(), 8, z3) && !com.bytedance.msdk.core.qv.j.j().j(jVar4.r(), 10, z3)) {
            com.bytedance.msdk.j.up.cw.xt("TMe", "load csj full");
            j(iIntValue, pluginValueSetJ2);
            return;
        }
        com.bytedance.sdk.gromore.j.j.cw.j jVar6 = new com.bytedance.sdk.gromore.j.j.cw.j(function);
        if (!tj.j) {
            vl.r("TMe", "please exec TTAdSdk.init and TTAdSdk.start before load ad");
            jVar6.j(10000, "please exec TTAdSdk.init and TTAdSdk.start before load ad");
            return;
        }
        com.bytedance.msdk.core.oq.xt xtVarJ = com.bytedance.msdk.core.xt.xt().j(jVar4.r(), 8, 101);
        if (xtVarJ == null) {
            xtVarJ = com.bytedance.msdk.core.xt.xt().j(jVar4.r(), 10, 101);
        }
        if (xtVarJ == null || xtVarJ.wq() != 8) {
            com.bytedance.msdk.j.up.cw.xt("TMe", "load m interstitial full 广告位 = " + jVar.up() + ",ritId:" + jVar4.r());
            com.bytedance.msdk.cw.tl.xt.xt(this.xt, jVar4, jVar6);
            return;
        }
        com.bytedance.msdk.j.up.cw.xt("TMe", "load m full 广告位 = " + jVar.up() + ",ritId:" + jVar4.r());
        com.bytedance.msdk.cw.tl.xt.j(this.xt, jVar4, jVar6);
    }

    private PluginValueSet j(PluginValueSet pluginValueSet) {
        if (pluginValueSet == null) {
            return null;
        }
        String strF = new com.bytedance.sdk.openadsdk.i.cw.cw.xt(pluginValueSet.sparseArray()).f();
        try {
            JSONArray jSONArray = TextUtils.isEmpty(strF) ? new JSONArray() : new JSONArray(strF);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && TextUtils.equals("personal_ads_type", jSONObjectOptJSONObject.optString("name"))) {
                    return pluginValueSet;
                }
            }
            JSONObject jSONObject = new JSONObject();
            com.bytedance.msdk.j.cw.cw cwVarXt = com.bytedance.msdk.core.j.qv().xt();
            if (cwVarXt != null) {
                String str = cwVarXt.ae() ? "0" : "1";
                jSONObject.put("name", "personal_ads_type");
                jSONObject.put("value", str);
                jSONArray.put(jSONObject);
                return com.bytedance.sdk.openadsdk.mediation.xt.xt.j.j(pluginValueSet, jSONArray.toString());
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        return pluginValueSet;
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        xt(sparseArray);
        return null;
    }

    private void j(int i, PluginValueSet pluginValueSet) {
        if (this.j instanceof gq) {
            Object objObjectValue = j(pluginValueSet).objectValue(1, Object.class);
            if (objObjectValue == null) {
                vl.cw("apply->load with null callback");
            } else {
                ((gq) this.j).j(i, pluginValueSet, com.bytedance.sdk.openadsdk.p.cw.j(objObjectValue));
            }
        }
    }

    private void j(com.bytedance.sdk.gromore.j.j jVar, xt.j jVar2) {
        jVar2.r(jVar.up());
        jVar2.j(jVar.cw());
        jVar2.xt(jVar.r());
        jVar2.xt(jVar.xt());
        jVar2.j(jVar.j());
    }

    private PluginValueSet j(PluginValueSet pluginValueSet, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        o95 o95VarJ = o95.j(pluginValueSet);
        o95VarJ.d(260009, xtVar.g());
        o95VarJ.d(260008, xtVar.tl());
        o95VarJ.e(260007, xtVar.ae());
        o95VarJ.e(260006, xtVar.m());
        o95VarJ.g(260004, xtVar.r());
        return o95VarJ.k();
    }
}
