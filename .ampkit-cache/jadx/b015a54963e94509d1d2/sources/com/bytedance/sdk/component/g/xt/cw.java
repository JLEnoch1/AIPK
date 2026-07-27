package com.bytedance.sdk.component.g.xt;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.xt.j.ae;
import com.bytedance.sdk.component.xt.j.av;
import com.bytedance.sdk.component.xt.j.i;
import com.bytedance.sdk.component.xt.j.j;
import com.bytedance.sdk.component.xt.j.m;
import com.bytedance.sdk.component.xt.j.vl;
import com.bytedance.sdk.component.xt.j.ws;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class cw extends r {
    public static final com.bytedance.sdk.component.xt.j.j j = new j.C0301j().j().xt();
    public static final com.bytedance.sdk.component.xt.j.j xt = new j.C0301j().xt();
    private boolean g;
    private Map<String, String> oq;
    private com.bytedance.sdk.component.xt.j.j tl;

    public cw(vl vlVar) {
        super(vlVar);
        this.tl = j;
        this.g = false;
        this.oq = new HashMap();
    }

    public void j(String str, String str2) {
        if (str == null) {
            com.bytedance.sdk.component.g.r.up.j("GetExecutor", "name cannot be null !!!");
        } else {
            this.oq.put(str, str2);
        }
    }

    public void j(final com.bytedance.sdk.component.g.j.j jVar) {
        try {
            ws.j jVar2 = new ws.j();
            if (this.g) {
                jVar2.j(this.m);
            } else {
                ae.j jVar3 = new ae.j();
                Uri uri = Uri.parse(this.m);
                jVar3.j(uri.getScheme());
                jVar3.xt(uri.getHost());
                String encodedPath = uri.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith(HXBridgeUtil.SPLIT_MARK)) {
                        encodedPath = encodedPath.substring(1);
                    }
                    jVar3.cw(encodedPath);
                }
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.oq.put(str, uri.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.oq.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String strEncode = URLEncoder.encode(key, "UTF-8");
                        if (value == null) {
                            value = "";
                        }
                        jVar3.j(strEncode, URLEncoder.encode(value, "UTF-8"));
                    }
                }
                jVar2.j(jVar3.xt());
            }
            j(jVar2);
            jVar2.j(this.tl);
            jVar2.j((Object) xt());
            this.cw.j(jVar2.j().xt()).j(new com.bytedance.sdk.component.xt.j.cw() { // from class: com.bytedance.sdk.component.g.xt.cw.1
                @Override // com.bytedance.sdk.component.xt.j.cw
                public void onFailure(com.bytedance.sdk.component.xt.j.xt xtVar, IOException iOException) {
                    com.bytedance.sdk.component.g.j.j jVar4 = jVar;
                    if (jVar4 != null) {
                        jVar4.j(cw.this, iOException);
                    }
                }

                @Override // com.bytedance.sdk.component.xt.j.cw
                public void onResponse(com.bytedance.sdk.component.xt.j.xt xtVar, av avVar) throws IOException {
                    if (jVar != null) {
                        HashMap map = new HashMap();
                        if (avVar != null) {
                            m mVarAe = avVar.ae();
                            if (mVarAe != null) {
                                for (int i = 0; i < mVarAe.j(); i++) {
                                    map.put(mVarAe.j(i), mVarAe.xt(i));
                                }
                            }
                            i iVarM = avVar.m();
                            jVar.j(cw.this, new com.bytedance.sdk.component.g.xt(avVar.r(), avVar.cw(), avVar.up(), map, iVarM == null ? "" : iVarM.xt(), avVar.xt(), avVar.j()));
                        }
                    }
                }
            });
        } catch (Throwable th) {
            if (com.bytedance.sdk.component.g.r.up.j()) {
                com.bytedance.sdk.component.utils.vl.j(th);
            }
            if (jVar != null) {
                jVar.j(this, new IOException(th.getMessage()));
            }
        }
    }

    @Override // com.bytedance.sdk.component.g.xt.r
    public com.bytedance.sdk.component.g.xt j() {
        try {
            ws.j jVar = new ws.j();
            String strXt = "";
            if (this.g) {
                jVar.j(this.m);
            } else {
                ae.j jVar2 = new ae.j();
                Uri uri = Uri.parse(this.m);
                jVar2.j(uri.getScheme());
                jVar2.xt(uri.getHost());
                String encodedPath = uri.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith(HXBridgeUtil.SPLIT_MARK)) {
                        encodedPath = encodedPath.substring(1);
                    }
                    jVar2.cw(encodedPath);
                }
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.oq.put(str, uri.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.oq.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String strEncode = URLEncoder.encode(key, "UTF-8");
                        if (value == null) {
                            value = "";
                        }
                        jVar2.j(strEncode, URLEncoder.encode(value, "UTF-8"));
                    }
                }
                jVar.j(jVar2.xt());
            }
            j(jVar);
            jVar.j(this.tl);
            jVar.j((Object) xt());
            av avVarJ = this.cw.j(jVar.j().xt()).j();
            if (avVarJ == null) {
                return null;
            }
            HashMap map = new HashMap();
            m mVarAe = avVarJ.ae();
            if (mVarAe != null) {
                for (int i = 0; i < mVarAe.j(); i++) {
                    map.put(mVarAe.j(i), mVarAe.xt(i));
                }
            }
            i iVarM = avVarJ.m();
            if (iVarM != null) {
                strXt = iVarM.xt();
            }
            return new com.bytedance.sdk.component.g.xt(avVarJ.r(), avVarJ.cw(), avVarJ.up(), map, strXt, avVarJ.xt(), avVarJ.j());
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
            return null;
        }
    }
}
