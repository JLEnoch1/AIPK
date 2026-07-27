package com.bytedance.sdk.gromore.init;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.sdk.openadsdk.core.gq;
import com.bytedance.sdk.openadsdk.core.la;

/* JADX INFO: loaded from: classes2.dex */
public class DispatchAdSdkInitializerHolder {
    private static volatile Object j;
    private static com.bytedance.sdk.openadsdk.core.cw xt;

    public static gq getCsjLoader(Context context) {
        if (getCsjManger() != null) {
            return getCsjManger().j(context);
        }
        return null;
    }

    public static la getCsjManger() {
        com.bytedance.sdk.openadsdk.core.cw cwVar = xt;
        if (cwVar != null) {
            return cwVar.xt();
        }
        return null;
    }

    public static Object getInstance(Bundle bundle, com.bytedance.sdk.openadsdk.core.cw cwVar) {
        xt = cwVar;
        if (j == null) {
            synchronized (DispatchAdSdkInitializerHolder.class) {
                if (j == null) {
                    j = new qv(bundle, cwVar);
                }
            }
        }
        return j;
    }

    public static boolean isInitSuccess() {
        com.bytedance.sdk.openadsdk.core.cw cwVar = xt;
        return cwVar != null && cwVar.j();
    }
}
