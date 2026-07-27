package com.bytedance.adsdk.lottie.up;

import com.bytedance.adsdk.lottie.qv;
import com.bytedance.sdk.component.utils.vl;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class r implements qv {
    private static final Set<String> j = new HashSet();

    @Override // com.bytedance.adsdk.lottie.qv
    public void j(String str) {
        j(str, null);
    }

    @Override // com.bytedance.adsdk.lottie.qv
    public void xt(String str, Throwable th) {
        boolean z = com.bytedance.adsdk.lottie.up.j;
    }

    @Override // com.bytedance.adsdk.lottie.qv
    public void j(String str, Throwable th) {
        Set<String> set = j;
        if (set.contains(str)) {
            return;
        }
        vl.xt("LOTTIE", str, th);
        set.add(str);
    }
}
