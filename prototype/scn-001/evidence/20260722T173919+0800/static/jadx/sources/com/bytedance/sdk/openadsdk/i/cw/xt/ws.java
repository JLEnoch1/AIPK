package com.bytedance.sdk.openadsdk.i.cw.xt;

import android.app.Activity;
import android.app.Dialog;
import android.util.SparseArray;
import android.view.View;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ws extends tl {
    private PluginValueSet j;

    private PluginValueSet oq() {
        o95 o95VarA = o95.a();
        o95VarA.f(150001, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<View>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.ws.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public View get() {
                return ws.this.j();
            }
        }));
        o95VarA.f(150002, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Integer>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.ws.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(ws.this.xt());
            }
        }));
        o95VarA.f(150003, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<r>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.ws.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public r get() {
                return ws.this.m();
            }
        }));
        o95VarA.f(150004, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Integer>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.ws.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(ws.this.cw());
            }
        }));
        o95VarA.f(150005, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Map<String, Object>>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.ws.5
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> get() {
                return ws.this.tl();
            }
        }));
        return o95VarA.k();
    }

    public abstract void ae();

    public abstract int cw();

    public abstract com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.up g();

    public abstract View j();

    public abstract ae j(Activity activity);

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
            return vl().sparseArray();
        }
        switch (iIntValue) {
            case 150101:
                j(new com.bytedance.sdk.openadsdk.s.j.xt.j.xt((Function) pluginValueSetK.objectValue(0, Function.class)));
                return null;
            case 150102:
                j(new com.bytedance.sdk.openadsdk.s.j.xt.j.j((Function) pluginValueSetK.objectValue(0, Function.class)));
                return null;
            case 150103:
                j(new com.bytedance.sdk.openadsdk.i.cw.j.cw((Function) pluginValueSetK.objectValue(0, Function.class)));
                return null;
            case 150104:
                r();
                return null;
            case 150105:
                up();
                return null;
            case 150106:
                j((Activity) pluginValueSetK.objectValue(0, Activity.class), new com.bytedance.sdk.openadsdk.kt.j.xt.j.j((Function) pluginValueSetK.objectValue(1, Function.class)));
                return null;
            case 150107:
                Dialog dialog = (Dialog) pluginValueSetK.objectValue(0, Dialog.class);
                Integer[] numArr = (Integer[]) pluginValueSetK.arrayValue(1, Integer.class);
                if (numArr == null) {
                    numArr = new Integer[0];
                }
                j(dialog, numArr);
                return null;
            case 150108:
                return j((Activity) pluginValueSetK.objectValue(0, Activity.class));
            case 150109:
                pluginValueSetK.objectValue(0, Activity.class);
                return null;
            case 150110:
                j(pluginValueSetK.intValue(0));
                return null;
            case 150111:
                j(new com.bytedance.sdk.openadsdk.s.j.xt.j.cw((Function) pluginValueSetK.objectValue(0, Function.class)));
                return null;
            case 150112:
                j(pluginValueSetK.booleanValue(0));
                return null;
            case 150113:
                return g();
            case 150114:
                j((String) pluginValueSetK.objectValue(0, String.class));
                return null;
            case 150115:
                j((JSONObject) pluginValueSetK.objectValue(0, JSONObject.class));
                return null;
            case 150116:
                ae();
                return null;
            default:
                return super.apply(sparseArray);
        }
    }

    public abstract void j(int i);

    public abstract void j(Activity activity, com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar);

    public abstract void j(Dialog dialog, Integer[] numArr);

    public abstract void j(com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar);

    public abstract void j(com.bytedance.sdk.openadsdk.s.j.xt.j.cw cwVar);

    public abstract void j(com.bytedance.sdk.openadsdk.s.j.xt.j.j jVar);

    public abstract void j(com.bytedance.sdk.openadsdk.s.j.xt.j.xt xtVar);

    public abstract void j(String str);

    public abstract void j(JSONObject jSONObject);

    public abstract void j(boolean z);

    public abstract r m();

    public abstract void r();

    public abstract Map<String, Object> tl();

    public abstract void up();

    public PluginValueSet vl() {
        PluginValueSet pluginValueSet = this.j;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetOq = oq();
        this.j = pluginValueSetOq;
        return pluginValueSetOq;
    }

    public abstract int xt();
}
