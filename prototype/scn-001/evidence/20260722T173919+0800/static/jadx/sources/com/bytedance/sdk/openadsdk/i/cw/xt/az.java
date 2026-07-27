package com.bytedance.sdk.openadsdk.i.cw.xt;

import android.app.Activity;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes3.dex */
public abstract class az extends tl {
    private PluginValueSet j;

    private PluginValueSet m() {
        o95 o95VarA = o95.a();
        o95VarA.f(120001, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Integer>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.az.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(az.this.j());
            }
        }));
        o95VarA.f(120002, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Map<String, Object>>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.az.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> get() {
                return az.this.xt();
            }
        }));
        o95VarA.f(120003, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Integer>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.az.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(az.this.cw());
            }
        }));
        o95VarA.f(120004, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Long>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.az.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Long get() {
                return Long.valueOf(az.this.r());
            }
        }));
        return o95VarA.k();
    }

    public abstract int cw();

    public abstract int j();

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl, java.util.function.Function
    /* JADX INFO: renamed from: j */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        int iIntValue = pluginValueSetK.intValue(-99999987);
        pluginValueSetK.objectValue(-99999985, Class.class);
        if (iIntValue == -99999986) {
            return tl().sparseArray();
        }
        if (iIntValue == 121109) {
            return up();
        }
        switch (iIntValue) {
            case 120101:
                j(new com.bytedance.sdk.openadsdk.a.j.xt.j.j((Function) pluginValueSetK.objectValue(0, Function.class)));
                return null;
            case 120102:
                xt(new com.bytedance.sdk.openadsdk.a.j.xt.j.j((Function) pluginValueSetK.objectValue(0, Function.class)));
                return null;
            case 120103:
                j(new com.bytedance.sdk.openadsdk.a.j.xt.j.xt((Function) pluginValueSetK.objectValue(0, Function.class)));
                return null;
            case 120104:
                j(new com.bytedance.sdk.openadsdk.i.cw.j.cw((Function) pluginValueSetK.objectValue(0, Function.class)));
                return null;
            case 120105:
                j((Activity) pluginValueSetK.objectValue(0, Activity.class));
                return null;
            case 120106:
                j((Activity) pluginValueSetK.objectValue(0, Activity.class), pluginValueSetK.objectValue(1, Object.class), (String) pluginValueSetK.objectValue(2, String.class));
                return null;
            default:
                return super.apply(sparseArray);
        }
    }

    public abstract void j(Activity activity);

    public abstract void j(Activity activity, Object obj, String str);

    public abstract void j(com.bytedance.sdk.openadsdk.a.j.xt.j.j jVar);

    public abstract void j(com.bytedance.sdk.openadsdk.a.j.xt.j.xt xtVar);

    public abstract void j(com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar);

    public abstract long r();

    public PluginValueSet tl() {
        PluginValueSet pluginValueSet = this.j;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM = m();
        this.j = pluginValueSetM;
        return pluginValueSetM;
    }

    public abstract com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.m up();

    public abstract Map<String, Object> xt();

    public abstract void xt(com.bytedance.sdk.openadsdk.a.j.xt.j.j jVar);
}
