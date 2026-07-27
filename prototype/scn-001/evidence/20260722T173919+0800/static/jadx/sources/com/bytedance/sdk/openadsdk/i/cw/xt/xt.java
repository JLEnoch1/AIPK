package com.bytedance.sdk.openadsdk.i.cw.xt;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xt extends tl {
    private PluginValueSet j;

    private PluginValueSet tl() {
        o95 o95VarA = o95.a();
        o95VarA.f(110001, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<View>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.xt.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public View get() {
                return xt.this.xt();
            }
        }));
        o95VarA.f(110003, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<View>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.xt.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public View get() {
                return xt.this.cw();
            }
        }));
        o95VarA.f(110004, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Integer>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.xt.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(xt.this.r());
            }
        }));
        o95VarA.f(110005, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Map<String, Object>>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.xt.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> get() {
                return xt.this.up();
            }
        }));
        return o95VarA.k();
    }

    public abstract com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.ae ae();

    public abstract View cw();

    public PluginValueSet j() {
        PluginValueSet pluginValueSet = this.j;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetTl = tl();
        this.j = pluginValueSetTl;
        return pluginValueSetTl;
    }

    public abstract void j(ViewGroup viewGroup);

    public abstract void j(ViewGroup viewGroup, Activity activity);

    public abstract void j(com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar);

    public abstract void j(com.bytedance.sdk.openadsdk.r.j.xt.j.j jVar);

    public abstract void j(com.bytedance.sdk.openadsdk.r.j.xt.j.xt xtVar);

    public abstract void m();

    public abstract int r();

    public abstract Map<String, Object> up();

    public abstract View xt();

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl, java.util.function.Function
    /* JADX INFO: renamed from: j */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        int iIntValue = pluginValueSetK.intValue(-99999987);
        pluginValueSetK.objectValue(-99999985, Class.class);
        switch (iIntValue) {
            case -99999986:
                return j().sparseArray();
            case 110101:
                m();
                return null;
            case 110102:
                j(new com.bytedance.sdk.openadsdk.i.cw.j.cw((Function) pluginValueSetK.objectValue(0, Function.class)));
                return null;
            case 110103:
                j(new com.bytedance.sdk.openadsdk.r.j.xt.j.j((Function) pluginValueSetK.objectValue(0, Function.class)));
                return null;
            case 110106:
                j(new com.bytedance.sdk.openadsdk.r.j.xt.j.xt((Function) pluginValueSetK.objectValue(0, Function.class)));
                return null;
            case 110108:
                j((ViewGroup) pluginValueSetK.objectValue(0, ViewGroup.class));
                return null;
            case 110109:
                j((ViewGroup) pluginValueSetK.objectValue(0, ViewGroup.class), (Activity) pluginValueSetK.objectValue(1, Activity.class));
                return null;
            case 110110:
                return ae();
            default:
                return super.apply(sparseArray);
        }
    }
}
