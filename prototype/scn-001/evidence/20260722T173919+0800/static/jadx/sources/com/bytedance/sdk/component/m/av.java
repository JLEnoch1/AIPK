package com.bytedance.sdk.component.m;

import com.bytedance.sdk.openadsdk.ats.ATSApi;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;

/* JADX INFO: loaded from: classes2.dex */
@ATSApi
public interface av<T> {
    @ATSMethod(2)
    void j(int i, String str, Throwable th);

    @ATSMethod(1)
    void j(qv<T> qvVar);
}
