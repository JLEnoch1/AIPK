package com.bytedance.sdk.openadsdk.jy;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.webkit.ProxyConfig;
import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.component.xt.j.av;
import com.bytedance.sdk.component.xt.j.m;
import com.bytedance.sdk.component.xt.j.oq;
import com.bytedance.sdk.component.xt.j.ws;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.v.up;
import com.bytedance.sdk.openadsdk.jy.j.j;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.sdk.SDKOptions;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r implements j {
    public static final AtomicInteger j = new AtomicInteger(0);
    private String m;
    private List<com.bytedance.sdk.openadsdk.jy.j.j> r = new ArrayList();
    private HashMap<String, HashMap<String, byte[]>> up = new HashMap<>();
    public AtomicInteger xt = new AtomicInteger(0);
    final ExecutorService cw = ae.j();

    private r(cw cwVar, String str, String str2, JSONObject jSONObject, String str3, String str4) {
        if (cwVar != null) {
            if (cwVar.j()) {
                com.bytedance.sdk.openadsdk.jy.j.xt xtVar = new com.bytedance.sdk.openadsdk.jy.j.xt(this, str, str2, jSONObject, str3, str4);
                xtVar.xt();
                this.r.add(xtVar);
            }
            if (cwVar.xt()) {
                com.bytedance.sdk.openadsdk.jy.j.cw cwVar2 = new com.bytedance.sdk.openadsdk.jy.j.cw(this, str, str2, jSONObject, str3, str4);
                cwVar2.xt();
                this.r.add(cwVar2);
            }
            this.m = str4;
            j.incrementAndGet();
            j((WebView) null, this.m);
        }
    }

    public static boolean cw() {
        return true;
    }

    private String j(int i) {
        if (i == 100) {
            return "Continue";
        }
        if (i == 101) {
            return "Switching Protocols";
        }
        switch (i) {
            case 200:
                return "OK";
            case 201:
                return "Created";
            case 202:
                return "Accepted";
            case 203:
                return "Non-Authoritative Information";
            case 204:
                return "No Content";
            case 205:
                return "Reset Content";
            case 206:
                return "Partial Content";
            default:
                switch (i) {
                    case 400:
                        return "Bad Request";
                    case 401:
                        return "Unauthorized";
                    case 402:
                        return "Payment Required";
                    case 403:
                        return "Forbidden";
                    case 404:
                        return "Not Found";
                    case 405:
                        return "Method Not Allowed";
                    case 406:
                        return "Not Acceptable";
                    case 407:
                        return "Proxy Authentication Required";
                    case TTAdConstant.INTERACTION_TYPE_CODE /* 408 */:
                        return "Request Time-out";
                    case TTAdConstant.IMAGE_LIST_CODE /* 409 */:
                        return "Conflict";
                    case TTAdConstant.IMAGE_LIST_SIZE_CODE /* 410 */:
                        return "Gone";
                    case TTAdConstant.IMAGE_CODE /* 411 */:
                        return "Length Required";
                    case TTAdConstant.IMAGE_URL_CODE /* 412 */:
                        return "Precondition Failed";
                    case TTAdConstant.VIDEO_INFO_CODE /* 413 */:
                        return "Request Entity Too Large";
                    case 414:
                        return "Request-URI Too Large";
                    case TTAdConstant.VIDEO_COVER_URL_CODE /* 415 */:
                        return "Unsupported Media Type";
                    case 416:
                        return "Requested range not satisfiable";
                    case TTAdConstant.LIVE_FEED_URL_CODE /* 417 */:
                        return "Expectation Failed";
                    default:
                        switch (i) {
                            case 500:
                                return "Internal Server Error";
                            case 501:
                                return "Not Implemented";
                            case 502:
                                return "Bad Gateway";
                            case 503:
                                return "Service Unavailable";
                            case 504:
                                return "Gateway Time-out";
                            case 505:
                                return "HTTP Version not supported";
                            default:
                                return "";
                        }
                }
        }
    }

    public void r() {
        if (!this.r.isEmpty()) {
            Iterator<com.bytedance.sdk.openadsdk.jy.j.j> it = this.r.iterator();
            while (it.hasNext()) {
                it.next().cw();
            }
        }
        this.r.clear();
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j
    public AtomicInteger xt() {
        return this.xt;
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j
    public HashMap<String, HashMap<String, byte[]>> j() {
        return this.up;
    }

    public WebResourceResponse xt(WebView webView, final xt xtVar, WebResourceResponse webResourceResponse) {
        String strXt;
        if (xtVar != null && (strXt = xtVar.xt()) != null && TextUtils.equals(strXt, "get")) {
            if (v.xt().ol() == 1) {
                WebResourceResponse webResourceResponseJ = j(v.getContext(), this.m, xtVar);
                if (webResourceResponseJ != null) {
                    webResourceResponseJ.getResponseHeaders().put("Access-Control-Allow-Origin", ProxyConfig.MATCH_ALL_SCHEMES);
                    return webResourceResponseJ;
                }
            } else {
                j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.jy.r.2
                    @Override // java.lang.Runnable
                    public void run() {
                        r.this.j(v.getContext(), r.this.m, xtVar);
                    }
                });
            }
        }
        return webResourceResponse;
    }

    public static cw j(n nVar, Context context) {
        boolean z = false;
        boolean z2 = nVar.pz() == 1;
        boolean zJ = com.bytedance.sdk.openadsdk.core.m.xt.j(nVar.xt() / 100.0f, false);
        boolean z3 = v.xt().nd() == 1;
        boolean z4 = ws.r(context) || !(v.xt().b() == 1);
        boolean zCw = cw();
        boolean z5 = z2 && z3 && z4 && zCw;
        if (zJ && z3 && zCw) {
            z = true;
        }
        cw cwVar = new cw();
        cwVar.j(z5);
        cwVar.xt(z);
        return cwVar;
    }

    public static String xt(Context context) {
        return com.bytedance.sdk.openadsdk.api.plugin.xt.xt(context).getAbsolutePath() + File.separator + ".lp_cache";
    }

    public static r j(Context context, n nVar, String str) {
        JSONObject jSONObjectOt;
        cw cwVarJ = j(nVar, context);
        if ((!cwVarJ.j() && !cwVarJ.xt()) || (jSONObjectOt = nVar.ot()) == null) {
            return null;
        }
        String strOptString = jSONObjectOt.optString("cid");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        String strOptString2 = jSONObjectOt.optString("req_id");
        if (TextUtils.isEmpty(strOptString2)) {
            return null;
        }
        return new r(cwVarJ, strOptString, strOptString2, jSONObjectOt, nVar.os(), str);
    }

    public WebResourceResponse j(WebView webView, xt xtVar, WebResourceResponse webResourceResponse) {
        Iterator<com.bytedance.sdk.openadsdk.jy.j.j> it = this.r.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().j(webView)) {
                z = true;
            }
        }
        return !z ? webResourceResponse : xt(webView, xtVar, webResourceResponse);
    }

    @Override // com.bytedance.sdk.openadsdk.jy.j
    public void j(final Runnable runnable) {
        this.cw.submit(new Runnable() { // from class: com.bytedance.sdk.openadsdk.jy.r.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (r.this.cw) {
                    try {
                        runnable.run();
                    } finally {
                    }
                }
            }
        });
    }

    protected WebResourceResponse j(final Context context, final String str, final xt xtVar) {
        WebResourceResponse webResourceResponse;
        final Pair<WebResourceResponse, WebResourceResponse> pairJ;
        final Pair<WebResourceResponse, oq> pairJ2 = j(xtVar);
        if (pairJ2 == null || (webResourceResponse = (WebResourceResponse) pairJ2.first) == null) {
            return null;
        }
        Iterator<com.bytedance.sdk.openadsdk.jy.j.j> it = this.r.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().j((oq) pairJ2.second)) {
                z = true;
            }
        }
        if (!z || (pairJ = j(webResourceResponse)) == null) {
            return null;
        }
        for (final com.bytedance.sdk.openadsdk.jy.j.j jVar : this.r) {
            jVar.j(xtVar, (WebResourceResponse) pairJ.second, (oq) pairJ2.second, new j.InterfaceC0379j() { // from class: com.bytedance.sdk.openadsdk.jy.r.3
                @Override // com.bytedance.sdk.openadsdk.jy.j.j.InterfaceC0379j
                public void j(boolean z2, final Map<String, Object> map) {
                    if (z2) {
                        r.this.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.jy.r.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    AtomicBoolean atomicBoolean = jVar.up;
                                    if (atomicBoolean == null || atomicBoolean.get()) {
                                        return;
                                    }
                                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                    r.this.j(context, str, xtVar, (WebResourceResponse) pairJ.second, (oq) pairJ2.second, map, jVar);
                                } catch (Throwable th) {
                                    vl.j(th);
                                }
                            }
                        });
                    }
                }
            });
        }
        return (WebResourceResponse) pairJ.first;
    }

    protected void j(Context context, String str, xt xtVar, WebResourceResponse webResourceResponse, oq oqVar, Map<String, Object> map, com.bytedance.sdk.openadsdk.jy.j.j jVar) {
        if (jVar.j(oqVar)) {
            v.xt().q();
            if (v.xt().q() == 1) {
                jVar.j(context, str, xtVar, webResourceResponse, oqVar, map);
            } else {
                jVar.xt(context, str, xtVar, webResourceResponse, oqVar, map);
            }
        }
    }

    private Pair<WebResourceResponse, WebResourceResponse> j(WebResourceResponse webResourceResponse) {
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayInputStream byteArrayInputStream2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            if (com.bytedance.sdk.openadsdk.jy.xt.xt.j(webResourceResponse.getData(), byteArrayOutputStream) != -1) {
                byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                try {
                    byteArrayInputStream2 = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                } catch (Exception e) {
                    e = e;
                    vl.j(e);
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th) {
                        vl.j(th);
                    }
                    byteArrayInputStream2 = null;
                }
            } else {
                byteArrayInputStream2 = null;
                byteArrayInputStream = null;
            }
        } catch (Exception e2) {
            e = e2;
            byteArrayInputStream = null;
        }
        if (!cw()) {
            return null;
        }
        String mimeType = webResourceResponse.getMimeType();
        String encoding = webResourceResponse.getEncoding();
        int statusCode = webResourceResponse.getStatusCode();
        String reasonPhrase = webResourceResponse.getReasonPhrase();
        Map<String, String> responseHeaders = webResourceResponse.getResponseHeaders();
        if (byteArrayInputStream == null) {
            byteArrayInputStream = new ByteArrayInputStream(new byte[0]);
        }
        WebResourceResponse webResourceResponse2 = new WebResourceResponse(mimeType, encoding, statusCode, reasonPhrase, responseHeaders, byteArrayInputStream);
        String mimeType2 = webResourceResponse.getMimeType();
        String encoding2 = webResourceResponse.getEncoding();
        int statusCode2 = webResourceResponse.getStatusCode();
        String reasonPhrase2 = webResourceResponse.getReasonPhrase();
        Map<String, String> responseHeaders2 = webResourceResponse.getResponseHeaders();
        if (byteArrayInputStream2 == null) {
            byteArrayInputStream2 = new ByteArrayInputStream(new byte[0]);
        }
        return new Pair<>(webResourceResponse2, new WebResourceResponse(mimeType2, encoding2, statusCode2, reasonPhrase2, responseHeaders2, byteArrayInputStream2));
    }

    private Pair<WebResourceResponse, oq> j(xt xtVar) {
        if (cw() && xtVar != null) {
            try {
                com.bytedance.sdk.component.xt.j.vl vlVarM = up.j().xt().m();
                ws.j jVar = new ws.j();
                Map<String, String> mapCw = xtVar.cw();
                if (mapCw != null) {
                    for (String str : mapCw.keySet()) {
                        jVar.xt(str, mapCw.get(str));
                    }
                }
                jVar.j(xtVar.j().toString());
                av avVarJ = vlVarM.j(jVar.xt()).j();
                int iCw = avVarJ.cw();
                if (iCw == 200) {
                    HashMap map = new HashMap();
                    m mVarAe = avVarJ.ae();
                    if (mVarAe != null) {
                        for (int i = 0; i < mVarAe.j(); i++) {
                            map.put(mVarAe.j(i), mVarAe.xt(i));
                        }
                    }
                    InputStream inputStreamCw = avVarJ.m().cw();
                    oq oqVarJ = j(map);
                    return new Pair<>(new WebResourceResponse(oqVarJ.j() + HXBridgeUtil.SPLIT_MARK + oqVarJ.xt(), oqVarJ.cw() == null ? null : oqVarJ.cw().toString(), iCw, j(iCw), map, inputStreamCw), oqVarJ);
                }
            } catch (Throwable th) {
                vl.j(th);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.bytedance.sdk.component.xt.j.oq j(java.util.Map<java.lang.String, java.lang.String> r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L2f
            java.lang.String r0 = "Content-Type"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L11
            java.lang.Object r3 = r3.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            goto L30
        L11:
            java.lang.String r0 = "content-type"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L20
            java.lang.Object r3 = r3.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            goto L30
        L20:
            java.lang.String r0 = "CONTENT-TYPE"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L2f
            java.lang.Object r3 = r3.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            goto L30
        L2f:
            r3 = 0
        L30:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto L38
            java.lang.String r3 = "text/html; charset=UTF-8"
        L38:
            com.bytedance.sdk.component.xt.j.oq r3 = com.bytedance.sdk.component.xt.j.oq.j(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.jy.r.j(java.util.Map):com.bytedance.sdk.component.xt.j.oq");
    }

    public static void j(Context context) {
        if (cw()) {
            try {
                File file = new File(xt(context));
                if (System.currentTimeMillis() - file.lastModified() <= SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL || !file.exists()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.jy.xt.j.xt(xt(context));
            } catch (Throwable th) {
                vl.j(th);
            }
        }
    }

    public void j(WebView webView, String str) {
        if (com.bytedance.sdk.component.utils.ws.j(str)) {
            this.xt.incrementAndGet();
            this.xt.get();
            Iterator<com.bytedance.sdk.openadsdk.jy.j.j> it = this.r.iterator();
            while (it.hasNext()) {
                it.next().j(str);
            }
        }
    }
}
