package com.bytedance.sdk.openadsdk.core.component.reward.j.j;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.rn.a;
import com.bytedance.sdk.openadsdk.core.rn.h;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    private static final com.bytedance.sdk.component.r.j.xt j = h.j("full_reward_adslot");

    public com.bytedance.sdk.openadsdk.i.cw.cw.xt j(String str) {
        try {
            return a.j(j.xt(str, (String) null));
        } catch (Throwable unused) {
            return null;
        }
    }

    public void j(String str, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        if (xtVar != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                j.j(str, a.j(xtVar, str).toString());
            } catch (Throwable unused) {
            }
        }
    }
}
