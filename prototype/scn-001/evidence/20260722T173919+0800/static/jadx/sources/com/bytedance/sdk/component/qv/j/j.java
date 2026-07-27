package com.bytedance.sdk.component.qv.j;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.qv.r.r;
import com.bytedance.sdk.component.qv.r.up;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private r ae;
    private com.bytedance.sdk.component.qv.cw.j cw;
    private Map<String, Object> g;
    private JSONObject j;
    private r m;
    private int oq = 1;
    private com.bytedance.sdk.component.qv.r.xt qv;
    private String r;
    private String tl;
    private String up;
    private Map<String, Object> xt;

    public j(com.bytedance.sdk.component.qv.cw.j jVar, JSONObject jSONObject, Map<String, Object> map) {
        this.cw = jVar;
        this.j = jSONObject;
        this.xt = map;
    }

    private void tl() {
        if (this.oq != 2) {
            com.bytedance.sdk.component.qv.cw.j jVar = this.cw;
            if (jVar == null) {
                return;
            } else {
                this.tl = jVar.xt();
            }
        }
        if (!TextUtils.isEmpty(this.tl)) {
            this.r = Uri.parse(this.tl).getHost();
        }
        if (!TextUtils.isEmpty(this.r)) {
            String str = this.r.split(HXBridgeUtil.SPLIT_MARK)[0];
            this.r = str;
            int iIndexOf = str.indexOf(Constants.COLON_SEPARATOR);
            if (iIndexOf == -1) {
                iIndexOf = this.r.length();
            }
            this.r = this.r.substring(0, iIndexOf);
        }
        xt(this.tl);
    }

    public com.bytedance.sdk.component.qv.cw.j ae() {
        return this.cw;
    }

    public JSONObject cw() {
        return this.j;
    }

    public Map<String, Object> j() {
        return this.xt;
    }

    public void m() {
        tl();
        com.bytedance.sdk.component.qv.r.xt xtVar = this.qv;
        if (xtVar != null) {
            xtVar.j();
        } else {
            com.bytedance.sdk.component.qv.ae.j.j().j(this.r, this, new com.bytedance.sdk.component.qv.r.j() { // from class: com.bytedance.sdk.component.qv.j.j.1
            });
        }
    }

    public String r() {
        return this.up;
    }

    public r up() {
        return this.m;
    }

    public Map<String, Object> xt() {
        return this.g;
    }

    private void xt(String str) {
        JSONObject jSONObjectJ = com.bytedance.sdk.component.qv.tl.xt.j(str);
        if (jSONObjectJ == null) {
            return;
        }
        Iterator<String> itKeys = jSONObjectJ.keys();
        this.g = new HashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                Object objOpt = jSONObjectJ.opt(next);
                if (objOpt instanceof String) {
                    objOpt = j((String) objOpt, this.j);
                }
                this.g.put(next, objOpt);
            }
        }
    }

    public void j(String str) {
        this.up = str;
    }

    public void j(r rVar) {
        if (rVar instanceof xt) {
            this.m = rVar;
        } else {
            this.ae = rVar;
        }
    }

    public j(StringBuilder sb, JSONObject jSONObject, Map<String, Object> map) {
        this.j = jSONObject;
        this.xt = map;
    }

    private static Object j(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return str;
        }
        try {
            return (str.startsWith("${") && str.endsWith("}")) ? com.bytedance.adsdk.xt.xt.j.j(str.substring(2, str.length() - 1)).j(jSONObject) : str;
        } catch (Throwable unused) {
            return str;
        }
    }

    public void j(com.bytedance.sdk.component.qv.r.xt xtVar) {
        this.qv = xtVar;
    }

    public void j(Map<String, Object> map) {
        up upVarXt;
        up upVarXt2;
        r rVar = this.m;
        if (rVar != null && (upVarXt2 = rVar.xt()) != null) {
            upVarXt2.j(this, map);
        }
        r rVar2 = this.ae;
        if (rVar2 == null || (upVarXt = rVar2.xt()) == null) {
            return;
        }
        upVarXt.j(this, map);
    }

    public void xt(Map<String, Object> map) {
        up upVarXt;
        up upVarXt2;
        r rVar = this.m;
        if (rVar != null && (upVarXt2 = rVar.xt()) != null) {
            upVarXt2.xt(this, this.xt);
        }
        r rVar2 = this.ae;
        if (rVar2 == null || (upVarXt = rVar2.xt()) == null) {
            return;
        }
        upVarXt.xt(this, map);
    }
}
