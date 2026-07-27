package com.bytedance.sdk.openadsdk.core.ch.xt;

import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.ch.oq;
import com.bytedance.sdk.openadsdk.core.wq.r;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    public static void j() {
        try {
            com.bytedance.sdk.openadsdk.core.ch.j.j.xt().up();
            oq.j(new r() { // from class: com.bytedance.sdk.openadsdk.core.ch.xt.j.1
                @Override // com.bytedance.sdk.openadsdk.core.wq.r
                public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
                    if (i != 0) {
                        return null;
                    }
                    com.bytedance.sdk.openadsdk.core.ch.r.j.up();
                    return null;
                }
            });
        } catch (Throwable th) {
            vl.j(th);
        }
    }
}
