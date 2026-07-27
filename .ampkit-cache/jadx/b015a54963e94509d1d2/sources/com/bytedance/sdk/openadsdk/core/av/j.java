package com.bytedance.sdk.openadsdk.core.av;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.qv.cw.oq;
import com.bytedance.sdk.openadsdk.core.qv.tl;
import com.bytedance.sdk.openadsdk.core.qv.xt.r;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.h;
import com.bytedance.sdk.openadsdk.core.tj.i;
import com.bytedance.sdk.openadsdk.core.tj.m;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.tj;
import com.bytedance.sdk.openadsdk.core.tj.up;
import com.bytedance.sdk.openadsdk.core.tj.xp;
import com.huawei.updatesdk.service.otaupdate.UpdateKey;
import com.taobao.agoo.a.a.b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.common.v2.persistent.db.IBaseDBOperator;

/* JADX INFO: loaded from: classes3.dex */
public class j implements cw {
    private boolean cw;
    private final n j;
    private com.bytedance.sdk.openadsdk.core.qv.xt.j m;
    private final xt xt;
    private final Map<String, com.bytedance.sdk.openadsdk.core.qv.xt.r> r = new HashMap();
    private boolean up = true;
    private boolean ae = false;

    private j(xt xtVar, n nVar, boolean z) {
        this.xt = xtVar;
        this.j = nVar;
        this.cw = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.av.cw
    public void cw() {
        xt();
        for (com.bytedance.sdk.openadsdk.core.qv.xt.r rVar : this.r.values()) {
            if (rVar != null) {
                rVar.xt();
            }
        }
        this.r.clear();
    }

    public static j j(xt xtVar, n nVar, boolean z) {
        return new j(xtVar, nVar, z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.av.cw
    public void xt() {
        Iterator<com.bytedance.sdk.openadsdk.core.qv.xt.r> it = this.r.values().iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.av.cw
    public void j() {
        for (com.bytedance.sdk.openadsdk.core.qv.xt.r rVar : this.r.values()) {
            if (rVar != null) {
                rVar.j();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.av.cw
    public void xt(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || this.xt == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.qv.xt.r rVar = this.r.get(j(this.j, jSONObjectOptJSONObject, (String) null).by().xt());
        if (rVar != null) {
            rVar.r();
        }
    }

    public static n j(n nVar, JSONObject jSONObject, String str) {
        String strOptString;
        boolean z;
        n nVarJ;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("download_url");
            z = true;
        } else {
            strOptString = "";
            z = false;
        }
        if (TextUtils.isEmpty(strOptString)) {
            z = false;
        }
        boolean z2 = (nVar.by() == null || nVar.by().xt() == null || !nVar.by().xt().equals(strOptString)) ? z : false;
        if (jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("download_config_json")) != null && !jSONObjectOptJSONObject2.optBoolean("has_valid_download_url", true)) {
            z2 = true;
        }
        if (z2) {
            nVarJ = new n();
            nVarJ.up(nVar.ae());
            nVarJ.h(nVar.om());
            nVarJ.p(nVar.nu());
            nVarJ.h(jSONObject.optInt("lp_down_rule"));
            nVarJ.gq(4);
            nVarJ.kt(jSONObject.optString("id"));
            nVarJ.jy(jSONObject.optString("source"));
            up upVar = new up();
            upVar.r(jSONObject.optString("pkg_name"));
            upVar.cw(jSONObject.optString("name"));
            upVar.xt(strOptString);
            nVarJ.j(upVar);
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("download_config_json");
            if (jSONObjectOptJSONObject3 != null) {
                nVarJ.j(new tj(jSONObjectOptJSONObject3));
                if (!jSONObjectOptJSONObject3.optBoolean("has_valid_download_url", true)) {
                    nVarJ.oq(true);
                }
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("app_manage_json");
            if (jSONObjectOptJSONObject4 != null) {
                m mVarEt = nVarJ.et();
                if (mVarEt == null) {
                    mVarEt = new m();
                }
                mVarEt.j(jSONObjectOptJSONObject4.optInt("score"));
                mVarEt.j(jSONObjectOptJSONObject4.optJSONArray("creative_tags"));
                nVarJ.j(mVarEt);
                nVarJ.vl(jSONObjectOptJSONObject4.toString());
                h hVarIg = nVarJ.ig();
                if (hVarIg == null) {
                    hVarIg = new h();
                }
                hVarIg.j(jSONObjectOptJSONObject4.optString("icon_url"));
                nVarJ.j(hVarIg);
                nVarJ.w(jSONObjectOptJSONObject4.optString(IBaseDBOperator.ORDER_BY_DESC));
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("app_manage_type_json");
            if (jSONObjectOptJSONObject5 != null) {
                nVarJ.p(jSONObjectOptJSONObject5.optInt("app_manage_type"));
            }
            int iOptInt = jSONObject.optInt("live_interaction_type");
            String strOptString2 = jSONObject.optString("live_room_id");
            if (iOptInt > 0 && !TextUtils.isEmpty(strOptString2)) {
                nVarJ.qb(iOptInt);
                nVarJ.rn(strOptString2);
            }
            nVarJ.q(jSONObject.optInt("ad_type"));
            xp xpVarJ = xp.j(jSONObject.optJSONObject("wc_miniapp_info"));
            if (xpVarJ != null) {
                nVarJ.j(xpVarJ);
            }
            String strOptString3 = jSONObject.optString("quick_app_url");
            if (!TextUtils.isEmpty(strOptString3)) {
                up upVarBy = nVarJ.by() != null ? nVarJ.by() : new up();
                upVarBy.j(strOptString3);
                nVarJ.j(upVarBy);
            }
        } else {
            nVarJ = com.bytedance.sdk.openadsdk.core.j.j(nVar.tv());
        }
        if (!TextUtils.isEmpty(str)) {
            nVarJ.tj(str);
        }
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("deep_link")) != null) {
            i iVar = new i();
            if (nVar.m125if() != null) {
                iVar.j(nVar.m125if());
            }
            iVar.j(new i(jSONObjectOptJSONObject));
            nVarJ.j(iVar);
        }
        return nVarJ;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.av.j$j, reason: collision with other inner class name */
    public static class C0308j {
        private static ConcurrentHashMap<String, JSONObject> j = new ConcurrentHashMap<>();

        public static synchronized JSONObject j(String str) {
            if (TextUtils.isEmpty(str)) {
                return new JSONObject();
            }
            ConcurrentHashMap<String, JSONObject> concurrentHashMap = j;
            if (concurrentHashMap == null) {
                return new JSONObject();
            }
            JSONObject jSONObject = concurrentHashMap.get(str);
            if (jSONObject != null) {
                return jSONObject;
            }
            return new JSONObject();
        }

        public static synchronized void j(String str, int i, int i2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (j == null) {
                j = new ConcurrentHashMap<>();
            }
            JSONObject jSONObject = j.get(str);
            if (jSONObject == null) {
                jSONObject = new JSONObject();
                j.put(str, jSONObject);
            }
            try {
                jSONObject.put(UpdateKey.MARKET_DLD_STATUS, i);
                jSONObject.put("downloadProcessRate", i2);
                jSONObject.put("code", 0);
                jSONObject.put("codeMsg", "get ad_down_load_id success");
            } catch (Exception e) {
                vl.j(e);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.av.cw
    public void xt(boolean z) {
        this.ae = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.av.cw
    public void j(Context context, JSONObject jSONObject, String str, int i, boolean z, boolean z2) {
        JSONObject jSONObjectOptJSONObject;
        if (context == null || jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        n nVarJ = j(this.j, jSONObjectOptJSONObject, str);
        j(context, nVarJ, jSONObjectOptJSONObject, i, z ? oq.j(nVarJ) : 0, z2);
    }

    private void j(Context context, n nVar, JSONObject jSONObject, int i, int i2, boolean z) {
        if (context == null || nVar == null || nVar.by() == null || jSONObject == null || this.xt == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.qv.xt.r rVar = this.r.get(nVar.by().xt());
        if (rVar != null) {
            rVar.j(i2);
            return;
        }
        String strJ = uf.j(i);
        if (TextUtils.isEmpty(strJ)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.qv.xt.r rVarJ = j(context, nVar, jSONObject, strJ);
        rVarJ.j(i2);
        if (rVarJ instanceof com.bytedance.sdk.openadsdk.core.qv.cw.r) {
            ((com.bytedance.sdk.openadsdk.core.qv.cw.r) rVarJ).m(z);
        }
        this.r.put(nVar.by().xt(), rVarJ);
    }

    @Override // com.bytedance.sdk.openadsdk.core.av.cw
    public void j(Context context, JSONObject jSONObject, String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        if (context == null || jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        j(context, j(this.j, jSONObjectOptJSONObject, str2), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void j(Context context, n nVar, String str) {
        if (context == 0 || nVar == null) {
            return;
        }
        if (nVar.by() == null) {
            com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVarXt = tl.xt(context, nVar, str, false);
            if (cwVarXt instanceof com.bytedance.sdk.openadsdk.core.qv.cw.up) {
                ((com.bytedance.sdk.openadsdk.core.qv.cw.up) cwVarXt).m(this.cw);
            }
            cwVarXt.j(nVar, false);
        } else {
            final String strFs = nVar.fs();
            com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar = (com.bytedance.sdk.openadsdk.core.qv.xt.r) this.r.get(nVar.by().xt());
            if (cwVar != null) {
                cwVar.cw(this.ae);
                if (cwVar instanceof com.bytedance.sdk.openadsdk.core.qv.cw.up) {
                    ((com.bytedance.sdk.openadsdk.core.qv.cw.up) cwVar).tl().j(this.up);
                } else if (cwVar instanceof com.bytedance.sdk.openadsdk.core.qv.cw.tl) {
                    ((com.bytedance.sdk.openadsdk.core.qv.cw.tl) cwVar).m().j(this.up);
                }
                cwVar.j(nVar, false);
                cwVar.j(new com.bytedance.sdk.openadsdk.core.qv.xt.j() { // from class: com.bytedance.sdk.openadsdk.core.av.j.1
                    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                    public void cw(long j, long j2, String str2, String str3) {
                        if (j > 0) {
                            C0308j.j(strFs, 4, (int) ((j2 * 100) / j));
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                    public void j() {
                        C0308j.j(strFs, 1, 0);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                    public void xt(long j, long j2, String str2, String str3) {
                        if (j > 0) {
                            C0308j.j(strFs, 2, (int) ((j2 * 100) / j));
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                    public void j(long j, long j2, String str2, String str3) {
                        if (j > 0) {
                            C0308j.j(strFs, 3, (int) ((j2 * 100) / j));
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                    public void j(long j, String str2, String str3) {
                        C0308j.j(strFs, 5, 100);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                    public void j(String str2, String str3) {
                        C0308j.j(strFs, 6, 100);
                    }
                });
            }
        }
        if (context instanceof com.bytedance.sdk.openadsdk.core.tl.xt) {
            ((com.bytedance.sdk.openadsdk.core.tl.xt) context).j(1);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.av.cw
    public void j(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        j(j(this.j, jSONObjectOptJSONObject, (String) null), jSONObjectOptJSONObject);
    }

    private void j(n nVar, JSONObject jSONObject) {
        if (this.xt == null || nVar == null || nVar.by() == null) {
            return;
        }
        String strXt = nVar.by().xt();
        if (this.r.containsKey(strXt)) {
            com.bytedance.sdk.openadsdk.core.qv.xt.r rVarRemove = this.r.remove(strXt);
            if (rVarRemove != null) {
                try {
                    rVarRemove.xt();
                } catch (JSONException e) {
                    vl.j(e);
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("message", b.JSON_SUCCESS);
            jSONObject2.put("status", "unsubscribed");
            jSONObject2.put("appad", jSONObject);
            this.xt.j("app_ad_event", jSONObject2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.av.cw
    public void j(boolean z) {
        this.up = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.av.cw
    public void j(String str, boolean z) {
        com.bytedance.sdk.openadsdk.core.qv.xt.r rVar;
        if (TextUtils.isEmpty(str) || (rVar = this.r.get(str)) == null) {
            return;
        }
        rVar.xt(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private com.bytedance.sdk.openadsdk.core.qv.xt.r j(Context context, n nVar, final JSONObject jSONObject, String str) {
        com.bytedance.sdk.openadsdk.core.qv.xt.r rVarXt = tl.xt(context, nVar, str, false);
        if (rVarXt instanceof com.bytedance.sdk.openadsdk.core.qv.cw.up) {
            ((com.bytedance.sdk.openadsdk.core.qv.cw.up) rVarXt).m(this.cw);
        }
        rVarXt.j(new com.bytedance.sdk.openadsdk.core.qv.xt.j() { // from class: com.bytedance.sdk.openadsdk.core.av.j.2
            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void cw(long j, long j2, String str2, String str3) {
                j("status", "download_failed", "total_bytes", String.valueOf(j), "current_bytes", String.valueOf(j2));
                if (j.this.m == null) {
                    return;
                }
                j.this.m.cw(j, j2, str2, str3);
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void j() {
                j("status", "idle");
                if (j.this.m == null) {
                    return;
                }
                j.this.m.j();
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void xt(long j, long j2, String str2, String str3) {
                j("status", "download_paused", "total_bytes", String.valueOf(j), "current_bytes", String.valueOf(j2));
                if (j.this.m == null) {
                    return;
                }
                j.this.m.xt(j, j2, str2, str3);
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void j(long j, long j2, String str2, String str3) {
                j("status", "download_active", "total_bytes", String.valueOf(j), "current_bytes", String.valueOf(j2));
                if (j.this.m == null) {
                    return;
                }
                j.this.m.j(j, j2, str2, str3);
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void j(long j, String str2, String str3) {
                j("status", "download_finished", "total_bytes", String.valueOf(j), "current_bytes", String.valueOf(j));
                if (j.this.m == null) {
                    return;
                }
                j.this.m.j(j, str2, str3);
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void j(String str2, String str3) {
                j("status", "installed");
                if (j.this.m == null) {
                    return;
                }
                j.this.m.j(str2, str3);
            }

            private void j(String... strArr) {
                if (strArr == null || strArr.length % 2 != 0) {
                    return;
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("message", b.JSON_SUCCESS);
                    jSONObject2.put("appad", jSONObject);
                    for (int i = 0; i < strArr.length; i += 2) {
                        jSONObject2.put(strArr[i], strArr[i + 1]);
                    }
                    j.this.xt.j("app_ad_event", jSONObject2);
                } catch (JSONException unused) {
                }
            }
        });
        rVarXt.j(new r.j() { // from class: com.bytedance.sdk.openadsdk.core.av.j.3
        });
        return rVarXt;
    }
}
