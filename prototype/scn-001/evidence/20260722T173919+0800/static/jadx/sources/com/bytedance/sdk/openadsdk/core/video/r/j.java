package com.bytedance.sdk.openadsdk.core.video.r;

import com.bytedance.sdk.openadsdk.i.cw.xt.ws;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class j {
    static final Map<Integer, WeakReference<ws>> j = new HashMap();

    public static void j(Integer num, ws wsVar) {
        j.put(num, new WeakReference<>(wsVar));
    }

    public static ws j(Integer num) {
        WeakReference<ws> weakReference = j.get(num);
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }
}
