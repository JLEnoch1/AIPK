package com.bytedance.sdk.openadsdk.core.wq.j;

import com.bytedance.sdk.openadsdk.TTAdLoadType;

/* JADX INFO: loaded from: classes3.dex */
public class m {
    private static Boolean j;

    private static boolean j() {
        if (j == null) {
            try {
                TTAdLoadType tTAdLoadType = TTAdLoadType.UNKNOWN;
                j = Boolean.TRUE;
            } catch (Throwable unused) {
                j = Boolean.FALSE;
            }
        }
        return j.booleanValue();
    }

    public static int j(Object obj) {
        if (obj == null) {
            return -1;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (j()) {
            try {
                if (TTAdLoadType.LOAD == obj) {
                    return 3;
                }
                if (TTAdLoadType.PRELOAD == obj) {
                    return 1;
                }
                TTAdLoadType tTAdLoadType = TTAdLoadType.UNKNOWN;
            } catch (Throwable unused) {
            }
        }
        return -1;
    }
}
