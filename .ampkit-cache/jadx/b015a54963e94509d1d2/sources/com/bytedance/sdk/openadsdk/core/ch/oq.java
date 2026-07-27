package com.bytedance.sdk.openadsdk.core.ch;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.ats.AutoService;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.wq;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class oq {
    public static boolean cw() {
        return com.bytedance.sdk.openadsdk.core.cw.up.j().az() == 1;
    }

    public static boolean j() {
        JSONObject jSONObjectLn = v.xt().ln();
        return jSONObjectLn != null && jSONObjectLn.optInt("video_cache", 0) == 1;
    }

    public static boolean xt() {
        JSONObject jSONObjectLn = v.xt().ln();
        return jSONObjectLn != null && jSONObjectLn.optInt("pre_drop", 0) == 1;
    }

    public static void j(final Function<SparseArray<Object>, Object> function) {
        cw cwVar;
        Function<SparseArray<Object>, Object> functionQb = com.bytedance.sdk.openadsdk.core.oq.i().qb();
        if (v.xt().ch()) {
            Object objApply = functionQb.apply(com.bytedance.sdk.openadsdk.i.r.j().j(6).j(Boolean.class).j(0, "com.byted.csj.ext").xt());
            if (objApply != null ? ((Boolean) objApply).booleanValue() : false) {
                Object objApply2 = functionQb.apply(com.bytedance.sdk.openadsdk.i.r.j().j(7).j(Boolean.class).j(0, "com.byted.csj.ext").xt());
                if (((objApply2 != null ? ((Boolean) objApply2).booleanValue() : false) || wq.j().j(functionQb, false)) && (cwVar = (cw) AutoService.j(cw.class)) != null) {
                    cwVar.j(v.getContext(), new com.bytedance.sdk.openadsdk.core.wq.r() { // from class: com.bytedance.sdk.openadsdk.core.ch.oq.1
                        @Override // com.bytedance.sdk.openadsdk.core.wq.r
                        public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
                            if (function == null) {
                                return null;
                            }
                            function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(i).j(Void.class).j(-99999979, (SparseArray) pluginValueSet.objectValue(-99999979, SparseArray.class)).xt());
                            return null;
                        }
                    });
                }
            }
        }
    }
}
