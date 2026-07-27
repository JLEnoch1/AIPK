package com.bytedance.sdk.component.r;

import com.bytedance.sdk.openadsdk.ats.ATSApi;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;

/* JADX INFO: loaded from: classes2.dex */
@ATSApi("embed_applog")
public interface xt {
    @ATSMethod(1)
    String j();

    @ATSMethod(3)
    byte[] j(byte[] bArr, int i);

    @ATSMethod(2)
    String xt();
}
