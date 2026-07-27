package com.bytedance.sdk.openadsdk.core.wq.j;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private static Boolean j;

    private static boolean j() {
        if (j == null) {
            try {
                MediationConstant.BiddingLossReason biddingLossReason = MediationConstant.BiddingLossReason.LOW_PRICE;
                j = Boolean.TRUE;
            } catch (Throwable unused) {
                j = Boolean.FALSE;
            }
        }
        return j.booleanValue();
    }

    public static Object j(int i) {
        if (!j()) {
            return Integer.valueOf(i);
        }
        try {
            if (i == 1) {
                return MediationConstant.BiddingLossReason.LOW_PRICE;
            }
            if (i == 2) {
                return MediationConstant.BiddingLossReason.TIME_OUT;
            }
            if (i == 3) {
                return MediationConstant.BiddingLossReason.NO_AD;
            }
            if (i == 4) {
                return MediationConstant.BiddingLossReason.AD_DATA_ERROR;
            }
            if (i != 10001) {
                return null;
            }
            return MediationConstant.BiddingLossReason.OTHER;
        } catch (Throwable unused) {
            return null;
        }
    }
}
