package com.bytedance.sdk.openadsdk.tools;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.v;
import defpackage.o95;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements Function<SparseArray<Object>, Object> {
    private static volatile cw j;

    private cw() {
    }

    public static cw j() {
        if (j == null) {
            j = new cw();
        }
        return j;
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        int iIntValue = pluginValueSetK.intValue(-99999987);
        if (iIntValue == 10001) {
            oq.i().oq(pluginValueSetK.booleanValue(1));
        } else {
            if (iIntValue == 10002) {
                return Boolean.valueOf(oq.i().zz());
            }
            if (iIntValue == 10003) {
                v.j().j((Function<SparseArray<Object>, Object>) pluginValueSetK.objectValue(0, Function.class));
            } else if (iIntValue == 10004) {
                Function<SparseArray<Object>, Object> function = (Function) pluginValueSetK.objectValue(0, Function.class);
                String str = (String) pluginValueSetK.objectValue(1, String.class);
                String str2 = (String) pluginValueSetK.objectValue(2, String.class);
                String str3 = (String) pluginValueSetK.objectValue(3, String.class);
                String str4 = (String) pluginValueSetK.objectValue(4, String.class);
                HashMap map = new HashMap();
                map.put("adtype", str2);
                map.put("rit", str);
                map.put("image_mode", str3);
                map.put("preview_extra", str4);
                v.j().j(map, function);
            } else {
                if (iIntValue == 10005) {
                    o95 o95VarA = o95.a();
                    o95VarA.g(0, oq.i().aq());
                    o95VarA.g(1, oq.i().rr());
                    return o95VarA.k().sparseArray();
                }
                if (iIntValue == 10006) {
                    v.j().j((Map<String, Object>) pluginValueSetK.objectValue(0, Map.class), (Function<SparseArray<Object>, Object>) pluginValueSetK.objectValue(1, Function.class));
                } else if (iIntValue == 10007) {
                    oq.i().j((oq.r) null);
                }
            }
        }
        return null;
    }
}
