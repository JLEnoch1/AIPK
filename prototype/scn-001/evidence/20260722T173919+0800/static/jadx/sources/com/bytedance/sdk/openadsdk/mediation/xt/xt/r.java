package com.bytedance.sdk.openadsdk.mediation.xt.xt;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r implements Function<SparseArray<Object>, Object> {
    private PluginValueSet j;

    private PluginValueSet cw() {
        return o95.a().k();
    }

    public abstract int j(com.bytedance.sdk.openadsdk.mediation.xt.xt.j.r rVar);

    public abstract Object j(int i, PluginValueSet pluginValueSet);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        int iIntValue = pluginValueSetK.intValue(-99999987);
        pluginValueSetK.objectValue(-99999985, Class.class);
        switch (iIntValue) {
            case -99999986:
                return xt().sparseArray();
            case 270024:
                return j();
            case 271043:
                return j(pluginValueSetK.intValue(0), o95.i((SparseArray) pluginValueSetK.objectValue(1, SparseArray.class)).k());
            case 271050:
                j((Map<String, Object>) pluginValueSetK.objectValue(0, Map.class));
                return null;
            default:
                switch (iIntValue) {
                    case 270013:
                        Activity activity = (Activity) pluginValueSetK.objectValue(0, Activity.class);
                        List arrayList = (List) pluginValueSetK.objectValue(1, List.class);
                        if (arrayList == null) {
                            arrayList = new ArrayList(0);
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(new up((Function) it.next()));
                        }
                        j(activity, arrayList2, pluginValueSetK.intValue(2), pluginValueSetK.intValue(3), (Function) pluginValueSetK.objectValue(4, Function.class));
                        return null;
                    case 270014:
                        j(new com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.cw((SparseArray) pluginValueSetK.objectValue(0, SparseArray.class)));
                        return null;
                    case 270015:
                        j((String) pluginValueSetK.objectValue(0, String.class));
                        return null;
                    case 270016:
                        j(new com.bytedance.sdk.openadsdk.i.cw.cw.r((SparseArray) pluginValueSetK.objectValue(0, SparseArray.class)));
                        return null;
                    case 270017:
                        j((Context) pluginValueSetK.objectValue(0, Context.class));
                        return null;
                    case 270018:
                        j((Context) pluginValueSetK.objectValue(0, Context.class), (int[]) pluginValueSetK.objectValue(1, int[].class));
                        return null;
                    case 270019:
                        j(pluginValueSetK.intValue(0));
                        return null;
                    case 270020:
                        return Integer.class.cast(Integer.valueOf(j(new com.bytedance.sdk.openadsdk.mediation.xt.xt.j.r((Function) pluginValueSetK.objectValue(0, Function.class)))));
                    case 270021:
                        Context context = (Context) pluginValueSetK.objectValue(0, Context.class);
                        Function<SparseArray<Object>, Object> function = (Function) pluginValueSetK.objectValue(3, Function.class);
                        j(context, new j((SparseArray) pluginValueSetK.objectValue(1, SparseArray.class)), new com.bytedance.sdk.openadsdk.mediation.xt.xt.j.cw((Function) pluginValueSetK.objectValue(2, Function.class)), function);
                        return null;
                    case 270022:
                        Context context2 = (Context) pluginValueSetK.objectValue(0, Context.class);
                        Function<SparseArray<Object>, Object> function2 = (Function) pluginValueSetK.objectValue(3, Function.class);
                        j(context2, new j((SparseArray) pluginValueSetK.objectValue(1, SparseArray.class)), new com.bytedance.sdk.openadsdk.mediation.xt.xt.j.j((Function) pluginValueSetK.objectValue(2, Function.class)), function2);
                        return null;
                    default:
                        return null;
                }
        }
    }

    public abstract Map<String, Object> j();

    public abstract void j(int i);

    public abstract void j(Activity activity, List<up> list, int i, int i2, Function<SparseArray<Object>, Object> function);

    public abstract void j(Context context);

    public abstract void j(Context context, j jVar, com.bytedance.sdk.openadsdk.mediation.xt.xt.j.cw cwVar, Function<SparseArray<Object>, Object> function);

    public abstract void j(Context context, j jVar, com.bytedance.sdk.openadsdk.mediation.xt.xt.j.j jVar2, Function<SparseArray<Object>, Object> function);

    public abstract void j(Context context, int[] iArr);

    public abstract void j(com.bytedance.sdk.openadsdk.i.cw.cw.r rVar);

    public abstract void j(com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.cw cwVar);

    public abstract void j(String str);

    public abstract void j(Map<String, Object> map);

    public PluginValueSet xt() {
        PluginValueSet pluginValueSet = this.j;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetCw = cw();
        this.j = pluginValueSetCw;
        return pluginValueSetCw;
    }
}
