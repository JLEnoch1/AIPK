package com.bytedance.sdk.component.m;

import com.bytedance.sdk.openadsdk.ats.ATSApi;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
@ATSApi("img_service")
public interface az {
    @ATSMethod(4)
    void cw(double d);

    @ATSMethod(1)
    oq j(String str);

    @ATSMethod(6)
    InputStream j(String str, String str2);

    @ATSMethod(7)
    InputStream j(String str, String str2, String str3);

    @ATSMethod(5)
    void j();

    @ATSMethod(2)
    void j(double d);

    @ATSMethod(3)
    void xt(double d);

    @ATSMethod(8)
    boolean xt(String str, String str2, String str3);
}
