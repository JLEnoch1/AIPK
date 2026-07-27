package com.bytedance.sdk.openadsdk.core.wq.j;

import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static Boolean j;

    private static boolean j() {
        if (j == null) {
            try {
                MediationConstant.AdIsReadyStatus adIsReadyStatus = MediationConstant.AdIsReadyStatus.ADN_NO_READY_API;
                j = Boolean.TRUE;
            } catch (Throwable unused) {
                j = Boolean.FALSE;
            }
        }
        return j.booleanValue();
    }

    public static Integer j(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        try {
            if (j()) {
                if (obj == MediationConstant.AdIsReadyStatus.ADN_NO_READY_API) {
                    return 1;
                }
                if (obj == MediationConstant.AdIsReadyStatus.AD_IS_READY) {
                    return 2;
                }
                if (obj == MediationConstant.AdIsReadyStatus.AD_IS_EXPIRED) {
                    return 3;
                }
                if (obj == MediationConstant.AdIsReadyStatus.AD_IS_NOT_READY) {
                    return 4;
                }
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        return null;
    }
}
