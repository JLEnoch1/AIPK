package com.bytedance.sdk.component.tl.xt.m;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.taobao.agoo.a.a.b;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements xt {
    private com.bytedance.sdk.component.tl.j.up cw;
    private final Context j;
    private final up xt;

    @SuppressLint({"StaticFieldLeak"})
    private class j extends com.bytedance.sdk.component.tl.xt.up.xt {
        private final String cw;
        private final Map<String, String> r;
        private final r xt;

        private String cw(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            if (str.contains("{TS}") || str.contains("__TS__")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                str = str.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
            }
            return ((str.contains("{UID}") || str.contains("__UID__")) && !TextUtils.isEmpty(this.cw)) ? str.replace("{UID}", this.cw).replace("__UID__", this.cw) : str;
        }

        boolean j(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return str.startsWith("http://") || str.startsWith("https://");
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.tl.j.j.up upVarJ;
            com.bytedance.sdk.component.tl.j.r rVarR = cw.this.cw.r();
            if (rVarR == null || cw.this.cw.getContext() == null || !rVarR.r()) {
                return;
            }
            if (!j(this.xt.cw())) {
                r rVar = this.xt;
                j(null, rVarR, rVar, rVar.cw(), "not http url");
                return;
            }
            if (this.xt.up() == 0) {
                cw.this.xt.delete(this.xt);
                r rVar2 = this.xt;
                j(null, rVarR, rVar2, rVar2.cw(), "retry max");
                return;
            }
            try {
                if (this.xt.up() == 5) {
                    cw.this.xt.insert(this.xt);
                }
                if (!rVarR.j(cw.this.getContext())) {
                    r rVar3 = this.xt;
                    j(null, rVarR, rVar3, rVar3.cw(), "no net");
                    return;
                }
                System.currentTimeMillis();
                String strCw = this.xt.cw();
                if (rVarR.oq() == 0) {
                    strCw = cw(this.xt.cw());
                    if (this.xt.r()) {
                        strCw = xt(strCw);
                    }
                }
                String str = strCw;
                com.bytedance.sdk.component.tl.j.j.xt xtVarAe = rVarR.ae();
                if (xtVarAe == null) {
                    j(null, this.xt, str, "no executor");
                    return;
                }
                xtVarAe.j("User-Agent", rVarR.up());
                xtVarAe.j("csj_client_source_from", "1");
                if (this.r != null) {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry<String, String> entry : this.r.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                    xtVarAe.j("csj_extra_info", jSONObject.toString());
                }
                xtVarAe.j(str);
                try {
                    upVarJ = xtVarAe.j();
                } catch (Throwable unused) {
                    upVarJ = null;
                }
                if (upVarJ == null || !upVarJ.j()) {
                    if (upVarJ != null && upVarJ.cw() == 8848) {
                        upVarJ.r();
                        cw.this.xt.delete(this.xt);
                    }
                    com.bytedance.sdk.component.tl.j.up unused2 = cw.this.cw;
                    this.xt.j(r0.up() - 1);
                    if (this.xt.up() == 0) {
                        cw.this.xt.delete(this.xt);
                        com.bytedance.sdk.component.tl.j.up unused3 = cw.this.cw;
                    } else {
                        cw.this.xt.update(this.xt);
                    }
                    if (upVarJ != null) {
                        upVarJ.r();
                        System.currentTimeMillis();
                    } else {
                        System.currentTimeMillis();
                    }
                } else {
                    cw.this.xt.delete(this.xt);
                    com.bytedance.sdk.component.tl.j.up unused4 = cw.this.cw;
                    System.currentTimeMillis();
                }
                j(upVarJ, rVarR, this.xt, str, null);
            } catch (Throwable unused5) {
            }
        }

        String xt(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            try {
                return str.replace("[ss_random]", String.valueOf(cw.xt().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
            } catch (Exception e) {
                vl.j(e);
                return str;
            }
        }

        private j(r rVar, String str, Map<String, String> map) {
            super("AdsStats");
            this.xt = rVar;
            this.cw = str;
            this.r = map;
        }

        private void j(com.bytedance.sdk.component.tl.j.j.up upVar, com.bytedance.sdk.component.tl.j.r rVar, r rVar2, String str, String str2) {
            try {
                rVar.j(this.xt.j(), j(upVar, rVar2, str, str2));
            } catch (Exception e) {
                vl.j(e);
            }
        }

        private JSONObject j(com.bytedance.sdk.component.tl.j.j.up upVar, r rVar, String str, String str2) {
            JSONObject jSONObject = new JSONObject();
            if (rVar == null) {
                return jSONObject;
            }
            try {
                jSONObject.put("retry_count", 5 - rVar.up());
                JSONObject jSONObjectJ = rVar.j();
                if (jSONObjectJ != null) {
                    jSONObject.put("track_type", jSONObjectJ.optString("track_type", ""));
                }
                jSONObject.put("url", str);
                jSONObject.put("current", System.currentTimeMillis());
                jSONObject.put("error_msg", str2);
                if (upVar != null) {
                    jSONObject.put("http_code", upVar.cw());
                    String strXt = upVar.xt();
                    if (!TextUtils.isEmpty(strXt)) {
                        if (strXt.length() > 5000) {
                            strXt = strXt.substring(0, 5000);
                        }
                        jSONObject.put("http_response", strXt);
                    }
                    jSONObject.put(b.JSON_SUCCESS, upVar.j() ? 1 : 0);
                }
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    public cw(up upVar, com.bytedance.sdk.component.tl.j.up upVar2) {
        this.j = upVar2.getContext();
        this.xt = upVar;
        this.cw = upVar2;
    }

    public Context getContext() {
        Context context = this.j;
        return context == null ? this.cw.getContext() : context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Random xt() {
        if (Build.VERSION.SDK_INT < 26) {
            return new SecureRandom();
        }
        try {
            return SecureRandom.getInstanceStrong();
        } catch (Throwable unused) {
            return new SecureRandom();
        }
    }

    @Override // com.bytedance.sdk.component.tl.xt.m.xt
    public void j(String str, List<String> list, boolean z, Map<String, String> map, JSONObject jSONObject) {
        com.bytedance.sdk.component.tl.j.r rVarR = this.cw.r();
        if (rVarR == null || this.cw.getContext() == null || rVarR.tl() == null || !rVarR.r() || list == null || list.size() == 0) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            rVarR.tl().execute(new j(new r(UUID.randomUUID().toString() + HXBridgeUtil.UNDERLINE_STR + System.currentTimeMillis(), it.next(), z, 5, jSONObject, 1), str, map));
        }
    }

    @Override // com.bytedance.sdk.component.tl.xt.m.xt
    public void j(final String str) {
        com.bytedance.sdk.component.tl.j.r rVarR = this.cw.r();
        if (rVarR == null || this.cw.getContext() == null || !rVarR.r()) {
            return;
        }
        com.bytedance.sdk.component.tl.xt.up.xt xtVar = new com.bytedance.sdk.component.tl.xt.up.xt("trackFailedUrls") { // from class: com.bytedance.sdk.component.tl.xt.m.cw.1
            @Override // java.lang.Runnable
            public void run() {
                cw.this.j(cw.this.xt.j(), str);
            }
        };
        xtVar.j(1);
        if (rVarR.tl() != null) {
            rVarR.tl().execute(xtVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(List<r> list, String str) {
        if (list == null || list.size() == 0) {
            return;
        }
        com.bytedance.sdk.component.tl.j.r rVarR = this.cw.r();
        for (r rVar : list) {
            if (rVarR != null && rVarR.tl() != null) {
                rVarR.tl().execute(new j(rVar, str, null));
            }
        }
    }
}
