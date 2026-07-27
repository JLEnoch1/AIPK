package com.bytedance.sdk.openadsdk.jy;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private Map<String, String> cw;
    private Uri j;
    private String xt;

    public xt(WebResourceRequest webResourceRequest, String str) {
        if (webResourceRequest != null) {
            this.j = webResourceRequest.getUrl();
            this.xt = webResourceRequest.getMethod();
            this.cw = webResourceRequest.getRequestHeaders();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.j = Uri.parse(str);
        this.xt = "GET";
    }

    public Map<String, String> cw() {
        return this.cw;
    }

    public Uri j() {
        return this.j;
    }

    public String xt() {
        return this.xt;
    }
}
