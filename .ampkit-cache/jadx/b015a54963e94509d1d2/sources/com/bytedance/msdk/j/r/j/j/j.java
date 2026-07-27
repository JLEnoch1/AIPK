package com.bytedance.msdk.j.r.j.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.i.cw;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class j extends com.bytedance.msdk.api.r.j.ae.j {
    public j(Function<SparseArray<Object>, Object> function) {
        PluginValueSet pluginValueSetXt;
        if (function == null || (pluginValueSetXt = cw.xt(function)) == null) {
            return;
        }
        r(pluginValueSetXt.stringValue(8505));
        up(pluginValueSetXt.stringValue(8506));
        j(pluginValueSetXt.longValue(8507));
        m(pluginValueSetXt.stringValue(8508));
        j((Map<String, String>) pluginValueSetXt.objectValue(8509, Map.class));
        ae(pluginValueSetXt.stringValue(8510));
        tl(pluginValueSetXt.stringValue(8511));
        xt((Map<String, Object>) pluginValueSetXt.objectValue(8512, Map.class));
        cw(pluginValueSetXt.stringValue(8551));
    }
}
