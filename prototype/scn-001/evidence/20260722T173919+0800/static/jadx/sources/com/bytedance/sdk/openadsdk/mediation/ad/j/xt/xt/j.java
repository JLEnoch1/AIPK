package com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt;

import android.app.Activity;
import android.app.Dialog;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.i.cw.xt.ae;
import defpackage.o95;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j implements Function<SparseArray<Object>, Object> {
    private PluginValueSet j;

    private PluginValueSet az() {
        o95 o95VarA = o95.a();
        o95VarA.f(268101, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<r>() { // from class: com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public r get() {
                return j.this.qv();
            }
        }));
        return o95VarA.k();
    }

    public abstract List<String> ae();

    public abstract String cw();

    public abstract int g();

    public abstract cw j(Activity activity);

    public abstract cw j(Activity activity, Map<String, Object> map);

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        int iIntValue = pluginValueSetK.intValue(-99999987);
        pluginValueSetK.objectValue(-99999985, Class.class);
        if (iIntValue == -99999986) {
            return ws().sparseArray();
        }
        switch (iIntValue) {
            case 268001:
                return j();
            case 268002:
                return xt();
            case 268003:
                return cw();
            case 268004:
                return r();
            case 268005:
                return up();
            case 268006:
                return Double.class.cast(Double.valueOf(m()));
            case 268007:
                return ae();
            case 268008:
                return tl();
            case 268009:
                return Integer.class.cast(Integer.valueOf(g()));
            case 268010:
                return Integer.class.cast(Integer.valueOf(oq()));
            case 268011:
                j((Activity) pluginValueSetK.objectValue(0, Activity.class), (ViewGroup) pluginValueSetK.objectValue(1, ViewGroup.class), (List) pluginValueSetK.objectValue(2, List.class), (List) pluginValueSetK.objectValue(3, List.class), (List) pluginValueSetK.objectValue(4, List.class), new com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.r((Function) pluginValueSetK.objectValue(5, Function.class)));
                return null;
            case 268012:
                return Boolean.class.cast(Boolean.valueOf(vl()));
            default:
                switch (iIntValue) {
                    case 268016:
                        j((Activity) pluginValueSetK.objectValue(0, Activity.class), new com.bytedance.sdk.openadsdk.kt.j.xt.j.j((Function) pluginValueSetK.objectValue(1, Function.class)));
                        return null;
                    case 268017:
                        j((Dialog) pluginValueSetK.objectValue(0, Dialog.class), (Integer[]) pluginValueSetK.arrayValue(1, Integer.class));
                        return null;
                    case 268018:
                        return xt((Activity) pluginValueSetK.objectValue(0, Activity.class));
                    case 268019:
                        return xt((Dialog) pluginValueSetK.objectValue(0, Dialog.class), (Integer[]) pluginValueSetK.arrayValue(1, Integer.class));
                    case 268020:
                        return jy();
                    default:
                        switch (iIntValue) {
                            case 268102:
                                return j((Activity) pluginValueSetK.objectValue(0, Activity.class));
                            case 268103:
                                return j((Activity) pluginValueSetK.objectValue(0, Activity.class), (Map<String, Object>) pluginValueSetK.objectValue(1, Map.class));
                            default:
                                return null;
                        }
                }
        }
    }

    public abstract String j();

    public abstract void j(Activity activity, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.r rVar);

    public abstract void j(Activity activity, com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar);

    public abstract void j(Dialog dialog, Integer[] numArr);

    public abstract com.bytedance.sdk.openadsdk.i.cw.xt.r jy();

    public abstract double m();

    public abstract int oq();

    public abstract r qv();

    public abstract String r();

    public abstract String tl();

    public abstract String up();

    public abstract boolean vl();

    public PluginValueSet ws() {
        PluginValueSet pluginValueSet = this.j;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetAz = az();
        this.j = pluginValueSetAz;
        return pluginValueSetAz;
    }

    public abstract ae xt(Activity activity);

    public abstract ae xt(Dialog dialog, Integer[] numArr);

    public abstract String xt();
}
