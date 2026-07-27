package com.bytedance.sdk.gromore.init;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.gq;
import com.bytedance.sdk.openadsdk.i.cw.cw.xt;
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
        To view partially-correct add '--show-bad-code' argument
    */
    private void xt(android.util.SparseArray<java.lang.Object> r17) {
        /*
            Method dump skipped, instruction units count: 1140
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.gromore.init.m.xt(android.util.SparseArray):void");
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
