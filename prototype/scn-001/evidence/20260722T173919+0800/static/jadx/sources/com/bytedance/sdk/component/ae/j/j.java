package com.bytedance.sdk.component.ae.j;

import android.util.Base64;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public class j implements com.bytedance.sdk.component.r.j.j {
    @Override // com.bytedance.sdk.component.r.j.j
    public int j() {
        return 32;
    }

    @Override // com.bytedance.sdk.component.r.j.j
    public <T> String j(T t) {
        return Base64.encodeToString(t.toString().getBytes(Charset.forName("UTF-8")), 0);
    }

    @Override // com.bytedance.sdk.component.r.j.j
    public <T> T xt(T t) {
        return (T) new String(Base64.decode(t.toString().getBytes(Charset.forName("UTF-8")), 0), Charset.forName("UTF-8"));
    }
}
