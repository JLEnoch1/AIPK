package com.bytedance.sdk.openadsdk.mediation.xt.xt;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot;
import defpackage.o95;
import java.lang.reflect.Field;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class j extends com.bytedance.sdk.openadsdk.i.cw.cw.xt {
    private final PluginValueSet xt;

    public j(SparseArray<Object> sparseArray) {
        super(sparseArray);
        this.xt = o95.i(sparseArray).k();
    }

    private static Function<SparseArray<Object>, Object> j(PluginValueSet pluginValueSet) {
        Object objObjectValue;
        if (pluginValueSet != null) {
            objObjectValue = pluginValueSet.objectValue(8260028, Object.class);
            if (objObjectValue == null) {
                try {
                    objObjectValue = pluginValueSet.objectValue(260026, Function.class);
                } catch (Throwable unused) {
                }
            }
        } else {
            objObjectValue = null;
        }
        return com.bytedance.sdk.openadsdk.p.cw.j(objObjectValue);
    }

    public boolean a() {
        PluginValueSet pluginValueSet = this.xt;
        if (pluginValueSet == null) {
            return false;
        }
        return pluginValueSet.booleanValue(8260030);
    }

    public PluginValueSet h() {
        return this.xt;
    }

    public xt l() {
        Function<SparseArray<Object>, Object> functionJ = j(this.xt);
        if (functionJ != null) {
            return new xt(functionJ);
        }
        return null;
    }

    public String p() {
        PluginValueSet pluginValueSet = this.xt;
        if (pluginValueSet == null) {
            return null;
        }
        return (String) pluginValueSet.objectValue(8260029, String.class);
    }

    public static final PluginValueSet j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        return j(xtVar, null, false);
    }

    public static final PluginValueSet j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, String str, boolean z) {
        o95 o95VarA = o95.a();
        if (xtVar == null) {
            return o95VarA.k();
        }
        o95VarA.g(260001, xtVar.j());
        o95VarA.g(260002, xtVar.xt());
        o95VarA.g(260003, xtVar.cw());
        o95VarA.g(260004, xtVar.r());
        o95VarA.h(260005, xtVar.up());
        o95VarA.e(260006, xtVar.m());
        o95VarA.e(260007, xtVar.ae());
        o95VarA.e(7, xtVar.m());
        o95VarA.e(8, xtVar.ae());
        o95VarA.d(260008, xtVar.tl());
        o95VarA.d(260009, xtVar.g());
        o95VarA.d(10, xtVar.tl());
        o95VarA.d(9, xtVar.g());
        o95VarA.h(260010, xtVar.oq());
        o95VarA.h(260011, xtVar.qv());
        o95VarA.e(2600012, xtVar.vl());
        o95VarA.g(260013, xtVar.jy());
        o95VarA.g(260014, xtVar.ws());
        o95VarA.e(260015, xtVar.az());
        o95VarA.e(260016, xtVar.av());
        o95VarA.f(260017, xtVar.i());
        o95VarA.e(260018, xtVar.w());
        o95VarA.g(260019, xtVar.mi());
        o95VarA.e(260020, xtVar.kt());
        o95VarA.g(260021, xtVar.tj());
        o95VarA.g(260022, xtVar.f());
        o95VarA.f(260023, xtVar.v());
        PluginValueSet pluginValueSet = null;
        try {
            for (Field field : xtVar.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                if (field.get(xtVar) instanceof PluginValueSet) {
                    pluginValueSet = (PluginValueSet) field.get(xtVar);
                }
                field.setAccessible(false);
            }
        } catch (Exception unused) {
        }
        if (pluginValueSet != null) {
            o95VarA.f(8260028, j(pluginValueSet));
            o95VarA.f(260027, pluginValueSet.objectValue(260027, IMediationAdSlot.class));
        }
        o95VarA.g(260024, xtVar.x());
        o95VarA.e(260025, xtVar.ch());
        o95VarA.d(260008, xtVar.tl());
        if (!TextUtils.isEmpty(str)) {
            o95VarA.g(8260029, str);
            o95VarA.h(8260030, z);
        }
        return o95VarA.k();
    }

    public static PluginValueSet j(PluginValueSet pluginValueSet, String str) {
        o95 o95VarJ = o95.j(pluginValueSet);
        o95VarJ.g(260022, str);
        return o95VarJ.k();
    }
}
