package com.bytedance.sdk.openadsdk.core.g.j.j.j;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.component.utils.xt;
import com.bytedance.sdk.openadsdk.core.ed;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.c;
import com.bytedance.sdk.openadsdk.core.rn.j;
import com.bytedance.sdk.openadsdk.core.rn.la;
import com.bytedance.sdk.openadsdk.core.rn.m;
import com.bytedance.sdk.openadsdk.core.tj.hl;
import com.bytedance.sdk.openadsdk.core.tj.i;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.uf;
import com.bytedance.sdk.openadsdk.core.tj.v;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.sdk.SDKOptions;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements com.bytedance.sdk.openadsdk.core.g.j.j.j {
    private String cw;
    private boolean g;
    private com.bytedance.sdk.openadsdk.core.g.j.j.j j;
    private com.bytedance.sdk.openadsdk.core.video.xt.xt jy;
    private boolean oq;
    private com.bytedance.sdk.openadsdk.core.qv.xt.cw qv;
    private Context r;
    private i up;
    private String vl;
    private n xt;
    private boolean m = false;
    private boolean ae = false;
    private Function<SparseArray<Object>, Object> tl = oq.i().gx();

    public cw(com.bytedance.sdk.openadsdk.core.g.j.j.j jVar, n nVar, String str, i iVar, Context context) {
        this.j = jVar;
        this.xt = nVar;
        this.cw = str;
        this.r = context;
        this.up = iVar;
    }

    public void cw(boolean z) {
        this.g = z;
    }

    public void xt(boolean z) {
        this.ae = z;
    }

    private String cw(String str) {
        n nVar;
        uf ufVarYv;
        if (TextUtils.isEmpty(str) || (nVar = this.xt) == null || !hl.j(nVar) || (ufVarYv = this.xt.yv()) == null) {
            return str;
        }
        try {
            String strCw = ufVarYv.cw();
            String strR = ufVarYv.r();
            Map<String, String> mapJ = c.j(str);
            mapJ.put("live_short_touch_params", strCw);
            mapJ.put("extra_pangle_scheme_params", strR);
            String strJ = c.j(str, mapJ);
            com.bytedance.sdk.openadsdk.core.xt.j().j("is_reward_deep_link_to_live", true);
            return strJ;
        } catch (Exception unused) {
            return str;
        }
    }

    private boolean xt() {
        String strCw = v.cw(this.xt, this.vl);
        n nVar = this.xt;
        Context context = this.r;
        String str = this.cw;
        com.bytedance.sdk.openadsdk.core.g.j.j.xt.j jVar = new com.bytedance.sdk.openadsdk.core.g.j.j.xt.j(nVar, context, str, com.bytedance.sdk.openadsdk.core.rn.uf.xt(str));
        jVar.cw(true);
        jVar.j(strCw);
        jVar.j(this.jy);
        return jVar.j((Map<String, Object>) new HashMap());
    }

    public void j(com.bytedance.sdk.openadsdk.core.video.xt.xt xtVar) {
        this.jy = xtVar;
    }

    public void j(boolean z) {
        this.m = z;
    }

    public void j(com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar) {
        this.qv = cwVar;
    }

    public void j(String str) {
        this.vl = str;
    }

    private i j() {
        i iVar = this.up;
        return iVar == null ? new i() : iVar;
    }

    protected String xt(String str) {
        Uri uri;
        return (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null || TextUtils.isEmpty(uri.getScheme())) ? "" : uri.getScheme().toLowerCase(Locale.US);
    }

    public Boolean j(Map<String, Object> map, String str, JSONObject jSONObject) {
        String strCw = cw(str);
        if (TextUtils.isEmpty(strCw)) {
            return null;
        }
        i.j((String) null);
        Uri uri = Uri.parse(strCw);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        if (this.m) {
            com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.xt, this.cw, "lp_open_dpl", xt(strCw));
        }
        boolean zXt = com.bytedance.sdk.openadsdk.core.rn.uf.xt(this.r);
        try {
            jSONObject.putOpt("is_lp", Boolean.valueOf(this.m));
            jSONObject.putOpt("can_qry_pkg", Boolean.valueOf(zXt));
        } catch (Exception unused) {
        }
        if (zXt) {
            boolean zJ = com.bytedance.sdk.openadsdk.core.rn.uf.j(this.r, intent);
            try {
                jSONObject.putOpt("installed", Boolean.valueOf(zJ));
            } catch (Exception unused2) {
            }
            if (zJ) {
                return j(map, intent, true, jSONObject);
            }
            j(map, true, (Throwable) null);
            j(1);
            return null;
        }
        try {
            jSONObject.putOpt("installed_douyin", Boolean.valueOf(com.bytedance.sdk.openadsdk.core.live.up.j.j(strCw)));
            String strX = com.bytedance.sdk.openadsdk.core.rn.uf.x(this.xt);
            if (strX != null && strX.length() > 0) {
                jSONObject.putOpt("installed_other", Boolean.valueOf(com.bytedance.sdk.openadsdk.core.rn.uf.j(strX)));
            }
            jSONObject.putOpt("pkg", strX);
        } catch (Throwable unused3) {
        }
        return j(map, intent, false, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(final Intent intent) {
        n nVar = this.xt;
        if (nVar == null || this.r == null || intent == null) {
            return;
        }
        String strCw = nVar.by() != null ? this.xt.by().cw() : "";
        com.bytedance.sdk.openadsdk.core.rn.m.j(this.r, this.xt.fs(), strCw, TextUtils.isEmpty(strCw) ? "是否立即打开应用" : "是否立即打开".concat(String.valueOf(strCw)), "立即打开", "退出", new m.j() { // from class: com.bytedance.sdk.openadsdk.core.g.j.j.j.cw.3
            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnNo() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnYes() {
                HashMap map = new HashMap();
                map.put("source", "DeepLinkConverter");
                com.bytedance.sdk.openadsdk.core.jy.cw.tl(cw.this.xt, cw.this.cw, "open_url_app", map);
                com.bytedance.sdk.component.utils.xt.j(cw.this.r, intent, new xt.j() { // from class: com.bytedance.sdk.openadsdk.core.g.j.j.j.cw.3.1
                    @Override // com.bytedance.sdk.component.utils.xt.j
                    public void j() {
                        com.bytedance.sdk.openadsdk.core.jy.m.j().j(cw.this.xt, cw.this.cw, false);
                        com.bytedance.sdk.openadsdk.core.jy.cw.j(cw.this.xt, cw.this.cw, "deeplink_success_realtime", (Throwable) null);
                    }

                    @Override // com.bytedance.sdk.component.utils.xt.j
                    public void j(Throwable th) {
                        com.bytedance.sdk.openadsdk.core.jy.cw.j(cw.this.xt, cw.this.cw, "deeplink_fail_realtime", th);
                    }
                }, TextUtils.equals("main", UMModuleRegister.INNER));
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogCancel() {
            }
        });
    }

    private Boolean j(JSONObject jSONObject) {
        Boolean boolValueOf;
        try {
            jSONObject.putOpt(RemoteMessageConst.Notification.TAG, this.vl);
        } catch (JSONException unused) {
        }
        if (TextUtils.isEmpty(this.vl) || !v.j(this.xt, this.vl)) {
            return null;
        }
        int iXt = v.xt(this.xt, this.vl);
        if (iXt != 1) {
            boolValueOf = j(new HashMap(), v.cw(this.xt, this.vl), jSONObject);
        } else {
            boolValueOf = Boolean.valueOf(xt());
        }
        try {
            jSONObject.putOpt("convert_type", Integer.valueOf(iXt));
            jSONObject.putOpt("dpl_result", boolValueOf);
        } catch (JSONException unused2) {
        }
        return boolValueOf;
    }

    private Boolean j(final Map<String, Object> map, Intent intent, final boolean z, JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.rn.uf.xt(intent);
        j(intent);
        HashMap map2 = new HashMap();
        map2.put("source", "DeepLinkConverter");
        if (this.ae) {
            boolean zJ = j(this.cw, "open_fallback_url", this.xt, map);
            if (!zJ) {
                com.bytedance.sdk.openadsdk.core.jy.cw.tl(this.xt, this.cw, "open_url_app", map2);
            }
            try {
                jSONObject.putOpt("intercept", Boolean.valueOf(zJ));
            } catch (JSONException unused) {
            }
        } else {
            com.bytedance.sdk.openadsdk.core.jy.cw.tl(this.xt, this.cw, "open_url_app", map2);
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        com.bytedance.sdk.component.utils.xt.j(this.r, intent, new xt.j() { // from class: com.bytedance.sdk.openadsdk.core.g.j.j.j.cw.1
            @Override // com.bytedance.sdk.component.utils.xt.j
            public void j() {
                atomicBoolean.set(true);
                if (cw.this.m) {
                    com.bytedance.sdk.openadsdk.core.jy.cw.j(cw.this.xt, cw.this.cw, "lp_openurl", (Throwable) null);
                    com.bytedance.sdk.openadsdk.core.jy.cw.j(cw.this.xt, cw.this.cw, "lp_deeplink_success_realtime", (Throwable) null);
                } else {
                    com.bytedance.sdk.openadsdk.core.jy.cw.j(cw.this.xt, cw.this.cw, "deeplink_success_realtime", (Throwable) null);
                }
                com.bytedance.sdk.openadsdk.core.jy.m.j().j(cw.this.xt, cw.this.cw, cw.this.m);
                cw.this.j(0);
            }

            @Override // com.bytedance.sdk.component.utils.xt.j
            public void j(Throwable th) {
                atomicBoolean.set(false);
                cw.this.j((Map<String, Object>) map, z, th);
                cw.this.j(3);
            }
        }, TextUtils.equals("main", UMModuleRegister.INNER));
        return Boolean.valueOf(atomicBoolean.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i) {
        n nVar = this.xt;
        if (nVar == null || nVar.li() != 1) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.jy.cw.j(this.xt, this.cw, 1, 1, i, h.m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Map<String, Object> map, boolean z, Throwable th) {
        if (this.ae && !z) {
            com.bytedance.sdk.openadsdk.core.jy.cw.cw(this.xt, this.cw, "open_fallback_download");
        }
        if (this.ae) {
            com.bytedance.sdk.openadsdk.core.jy.cw.cw(this.xt, this.cw, "lp_openurl_failed");
            if (!this.oq && !j(this.cw, "open_fallback_url", this.xt, map)) {
                this.oq = true;
                com.bytedance.sdk.openadsdk.core.jy.cw.tl(this.xt, this.cw, "open_fallback_url", null);
            }
        } else {
            com.bytedance.sdk.openadsdk.core.jy.cw.tl(this.xt, this.cw, "open_fallback_url", null);
        }
        if (this.g) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.jy.cw.j(this.xt, this.cw, (this.ae && this.m) ? "lp_deeplink_fail_realtime" : "deeplink_fail_realtime", th);
    }

    private boolean j(String str, String str2, n nVar, Map<String, Object> map) {
        if (this.tl == null) {
            return false;
        }
        Object objApply = this.tl.apply(com.bytedance.sdk.openadsdk.i.r.j().j(2).j(Boolean.class).j(0, new la().j("tagIntercept", str).j("label", str2).j("hashCode", Integer.valueOf(j.cw(map))).j("meta", nVar.tv().toString())).xt());
        return objApply != null && ((Boolean) objApply).booleanValue();
    }

    public void j(final Intent intent) {
        final com.bytedance.sdk.openadsdk.core.rn.j jVarR;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        n nVar = this.xt;
        if (nVar == null || intent == null || this.r == null) {
            return;
        }
        i iVarM125if = nVar.m125if();
        if (iVarM125if != null && iVarM125if.cw() == 2 && !iVarM125if.j() && com.bytedance.sdk.openadsdk.core.xt.j().xt("dpl_reject_by_dialog", false)) {
            ed.j(this.xt, this.cw);
        } else if (this.xt.sh() && (jVarR = oq.i().r()) != null) {
            jVarR.j(new j.InterfaceC0349j() { // from class: com.bytedance.sdk.openadsdk.core.g.j.j.j.cw.2
                @Override // com.bytedance.sdk.openadsdk.core.rn.j.InterfaceC0349j
                public void j() {
                    if (System.currentTimeMillis() - jCurrentTimeMillis <= SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL) {
                        cw.this.xt(intent);
                    }
                    com.bytedance.sdk.openadsdk.core.rn.j jVar = jVarR;
                    if (jVar != null) {
                        jVar.cw();
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.g.j.j.j
    public boolean j(Map<String, Object> map) {
        Object objValueOf;
        JSONObject jSONObject = new JSONObject();
        try {
            Boolean boolJ = j(jSONObject);
            try {
                if (boolJ != null && boolJ.booleanValue()) {
                    try {
                        jSONObject.putOpt("dpa_sub", Boolean.TRUE);
                    } catch (Exception unused) {
                    }
                    jSONObject.putOpt("uchain", Boolean.TRUE);
                    jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.xt.ww()));
                    jSONObject.putOpt("req_id", this.xt.ej());
                    objValueOf = Boolean.valueOf(this.xt.j());
                } else {
                    i iVarJ = j();
                    if (iVarJ == null) {
                        iVarJ = this.xt.m125if();
                    }
                    if (iVarJ != null && !TextUtils.isEmpty(iVarJ.xt())) {
                        String strXt = iVarJ.xt();
                        Boolean boolJ2 = j(map, strXt, jSONObject);
                        try {
                            jSONObject.putOpt("dpl_result", boolJ2);
                            jSONObject.putOpt("url", strXt);
                        } catch (Exception unused2) {
                        }
                        if (iVarJ.up() == 2 && this.qv != null && !this.ae && (boolJ2 == null || !boolJ2.booleanValue())) {
                            this.qv.r(false);
                            this.qv.j(this.xt, com.bytedance.sdk.openadsdk.core.g.j.r.j.j(map));
                            jSONObject.putOpt("uchain", Boolean.TRUE);
                            jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.xt.ww()));
                            jSONObject.putOpt("req_id", this.xt.ej());
                            objValueOf = Boolean.valueOf(this.xt.j());
                        } else {
                            if (boolJ2 != null && !this.ae) {
                                return boolJ2.booleanValue();
                            }
                            if (this.ae && (boolJ2 == null || !boolJ2.booleanValue())) {
                                try {
                                    jSONObject.putOpt("uchain", Boolean.TRUE);
                                    jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.xt.ww()));
                                    jSONObject.putOpt("req_id", this.xt.ej());
                                    jSONObject.putOpt("web_meta", Boolean.valueOf(this.xt.j()));
                                } catch (Exception unused3) {
                                }
                                ws.j().j("open_detail_page", AMPSConstants.AdType.AD_TYPE_NATIVE, 0, jSONObject);
                                com.bytedance.sdk.openadsdk.core.g.j.j.j jVar = this.j;
                                return jVar != null && jVar.j(map);
                            }
                            try {
                                jSONObject.putOpt("uchain", Boolean.TRUE);
                                jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.xt.ww()));
                                jSONObject.putOpt("req_id", this.xt.ej());
                                jSONObject.putOpt("web_meta", Boolean.valueOf(this.xt.j()));
                            } catch (Exception unused4) {
                            }
                            ws.j().j("open_detail_page", AMPSConstants.AdType.AD_TYPE_NATIVE, 0, jSONObject);
                            return false;
                        }
                    } else {
                        try {
                            jSONObject.putOpt("dpl_null", Boolean.TRUE);
                        } catch (Exception unused5) {
                        }
                        com.bytedance.sdk.openadsdk.core.g.j.j.j jVar2 = this.j;
                        z = jVar2 != null && jVar2.j(map);
                        jSONObject.putOpt("uchain", Boolean.TRUE);
                        jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.xt.ww()));
                        jSONObject.putOpt("req_id", this.xt.ej());
                        objValueOf = Boolean.valueOf(this.xt.j());
                    }
                }
                jSONObject.putOpt("web_meta", objValueOf);
            } catch (Exception unused6) {
            }
            ws.j().j("open_detail_page", AMPSConstants.AdType.AD_TYPE_NATIVE, 0, jSONObject);
            return z;
        } finally {
            try {
                jSONObject.putOpt("uchain", Boolean.TRUE);
                jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.xt.ww()));
                jSONObject.putOpt("req_id", this.xt.ej());
                jSONObject.putOpt("web_meta", Boolean.valueOf(this.xt.j()));
            } catch (Exception unused7) {
            }
            ws.j().j("open_detail_page", AMPSConstants.AdType.AD_TYPE_NATIVE, 0, jSONObject);
        }
    }
}
