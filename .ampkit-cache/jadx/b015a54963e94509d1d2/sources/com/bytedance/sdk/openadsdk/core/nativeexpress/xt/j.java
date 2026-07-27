package com.bytedance.sdk.openadsdk.core.nativeexpress.xt;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.webkit.ProxyConfig;
import com.bytedance.sdk.component.adexpress.r.oq;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.tj.h;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.xt.j$j, reason: collision with other inner class name */
    public interface InterfaceC0344j {
        com.bytedance.sdk.component.adexpress.j.xt.j j(String str, oq.j jVar, String str2);

        boolean j();
    }

    public static com.bytedance.sdk.component.adexpress.j.xt.j j(WebView webView, n nVar, String str, InterfaceC0344j interfaceC0344j) {
        h next;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        oq.j jVarJ = oq.j(str);
        boolean z = interfaceC0344j != null && interfaceC0344j.j();
        if (jVarJ == oq.j.IMAGE || !z || nVar == null) {
            next = null;
        } else {
            Iterator<h> it = nVar.fp().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (!TextUtils.isEmpty(next.j()) && !TextUtils.isEmpty(str)) {
                    String strJ = next.j();
                    if (strJ.startsWith("https")) {
                        strJ = strJ.replaceFirst("https", "http");
                    }
                    if ((str.startsWith("https") ? str.replaceFirst("https", "http") : str).equals(strJ)) {
                        break;
                    }
                }
            }
            next = null;
        }
        if (jVarJ == oq.j.IMAGE) {
            com.bytedance.sdk.component.adexpress.j.xt.j jVar = new com.bytedance.sdk.component.adexpress.j.xt.j();
            jVar.j(5);
            jVar.j(j(str, xt.j(nVar, str)));
            return jVar;
        }
        if (next == null) {
            if (interfaceC0344j == null) {
                return null;
            }
            return interfaceC0344j.j(str, jVarJ, "");
        }
        com.bytedance.sdk.component.adexpress.j.xt.j jVar2 = new com.bytedance.sdk.component.adexpress.j.xt.j();
        jVar2.j(j(str, next.ae()));
        jVar2.j(5);
        return jVar2;
    }

    private static WebResourceResponse j(String str, String str2) {
        WebResourceResponse webResourceResponse = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            InputStream inputStreamJ = com.bytedance.sdk.openadsdk.g.xt.j(str, str2);
            if (inputStreamJ == null) {
                return null;
            }
            WebResourceResponse webResourceResponse2 = new WebResourceResponse(oq.j.IMAGE.getType(), "utf-8", inputStreamJ);
            try {
                Map<String, String> responseHeaders = webResourceResponse2.getResponseHeaders();
                if (responseHeaders == null) {
                    responseHeaders = new HashMap<>();
                }
                responseHeaders.put("Access-Control-Allow-Origin", ProxyConfig.MATCH_ALL_SCHEMES);
                webResourceResponse2.setResponseHeaders(responseHeaders);
                return webResourceResponse2;
            } catch (Throwable th) {
                th = th;
                webResourceResponse = webResourceResponse2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        vl.cw("CacheInterceptUtil", "get image WebResourceResponse error", th);
        return webResourceResponse;
    }
}
