package com.bytedance.sdk.openadsdk.core.p;

import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.v;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class g {
    private static PluginValueSet cw;
    private static final AtomicInteger j = new AtomicInteger(com.bytedance.sdk.openadsdk.api.plugin.xt.xt(v.getContext(), "sync_switch", 0).getInt("status", 1));
    private static com.bytedance.sdk.openadsdk.core.cw xt;

    public static boolean j() {
        return j.get() == 1;
    }

    protected static void j(int i) {
        com.bytedance.sdk.openadsdk.core.cw cwVar;
        if (i == 1 || i == 2) {
            com.bytedance.sdk.openadsdk.api.plugin.xt.xt(v.getContext(), "sync_switch", 0).edit().putInt("status", i).apply();
            AtomicInteger atomicInteger = j;
            int i2 = atomicInteger.get();
            atomicInteger.set(i);
            if (i2 != 2 || i != 1 || (cwVar = xt) == null || cwVar.j()) {
                return;
            }
            try {
                xt.j(v.getContext(), cw, new com.bytedance.sdk.openadsdk.core.wq.cw((Function) cw.objectValue(15, Function.class)));
                xt = null;
                cw = null;
            } catch (Throwable th) {
                vl.cw("SdkSwitch", "init sdk error", th);
            }
        }
    }
}
