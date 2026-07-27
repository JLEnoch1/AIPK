package com.bytedance.msdk.m.xt;

import android.util.SparseArray;
import com.bytedance.msdk.api.r.oq;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class up {

    private static class j extends ae {
        public j(com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.xt xtVar) {
            super(xtVar);
        }

        @Override // com.bytedance.msdk.m.xt.ae
        public boolean j() {
            int iYa = com.bytedance.msdk.core.xt.xt().ya();
            if (iYa > 0) {
                return true;
            }
            if (iYa < 0) {
                return false;
            }
            return super.j();
        }

        @Override // com.bytedance.msdk.m.xt.ae
        public boolean xt() {
            int iSm = com.bytedance.msdk.core.xt.xt().sm();
            if (iSm > 0) {
                return false;
            }
            if (iSm < 0) {
                return true;
            }
            return super.xt();
        }
    }

    public static void j(com.bytedance.sdk.openadsdk.i.r rVar) {
        com.bytedance.sdk.openadsdk.i.cw.cw.j jVar = new com.bytedance.sdk.openadsdk.i.cw.cw.j(com.bytedance.msdk.core.j.qv().ol().sparseArray());
        rVar.j(8475, com.bytedance.sdk.openadsdk.i.cw.r.j(j(jVar.qv())));
        rVar.j(8457, com.bytedance.sdk.openadsdk.i.cw.r.j(j(jVar.az())));
        rVar.j(1, Boolean.valueOf(com.bytedance.msdk.ae.j.j.j().g()));
    }

    public static JSONObject xt() {
        try {
            JSONObject jSONObject = new JSONObject();
            Map<String, com.bytedance.msdk.j.j.r> mapXt = xt.j().xt();
            if (mapXt != null && mapXt.size() > 0) {
                for (Map.Entry<String, com.bytedance.msdk.j.j.r> entry : mapXt.entrySet()) {
                    String key = entry.getKey();
                    com.bytedance.msdk.j.j.r value = entry.getValue();
                    long jUp = value.up();
                    int iM = value.m();
                    if (jUp != 0) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("status", iM);
                        jSONObject2.put("duration", jUp);
                        jSONObject.put(key, jSONObject2);
                        value.ae();
                    }
                }
            }
            if (com.bytedance.sdk.gromore.init.up.m > 0) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("status", 1);
                jSONObject3.put("duration", com.bytedance.sdk.gromore.init.up.m);
                jSONObject3.put("plugin", h.xt() ? 1 : 0);
                jSONObject.put(MediationConstant.ADN_PANGLE, jSONObject3);
                com.bytedance.sdk.gromore.init.up.m = 0L;
            }
            if (com.bytedance.sdk.gromore.init.up.ae > 0) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("status", 1);
                jSONObject4.put("duration", com.bytedance.sdk.gromore.init.up.ae);
                jSONObject4.put("plugin", h.xt() ? 1 : 0);
                jSONObject.put("fusion", jSONObject4);
                com.bytedance.sdk.gromore.init.up.ae = 0L;
            }
            if (com.bytedance.msdk.m.xt.j.r() != null && com.bytedance.msdk.m.xt.j.r().j() != null && com.bytedance.msdk.m.xt.j.r().j().size() > 0) {
                for (Map.Entry<String, com.bytedance.msdk.api.r.j.xt.m.j> entry2 : com.bytedance.msdk.m.xt.j.r().j().entrySet()) {
                    String key2 = entry2.getKey();
                    com.bytedance.msdk.api.r.j.xt.m.j value2 = entry2.getValue();
                    long jUp2 = value2.up();
                    int iM2 = value2.m();
                    if (jUp2 != 0) {
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("status", iM2);
                        jSONObject5.put("duration", jUp2);
                        jSONObject.put(key2, jSONObject5);
                        value2.ae();
                    }
                }
            }
            if (jSONObject.length() == 0) {
                return null;
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void j(com.bytedance.sdk.openadsdk.i.r rVar, com.bytedance.sdk.openadsdk.i.r rVar2) {
        rVar.j(8424, com.bytedance.sdk.openadsdk.i.cw.r.j(rVar2.xt()));
    }

    public static SparseArray<Object> j(com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.j jVar) {
        if (jVar == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.i.r rVarJ = com.bytedance.sdk.openadsdk.i.r.j();
        rVarJ.j(8458, Boolean.valueOf(jVar.up()));
        rVarJ.j(8459, jVar.qv());
        rVarJ.j(8460, jVar.j());
        rVarJ.j(8461, Boolean.valueOf(jVar.xt()));
        rVarJ.j(8310, new tl(jVar.cw()));
        rVarJ.j(8462, jVar.r());
        rVarJ.j(8463, jVar.m());
        rVarJ.j(8464, jVar.ae());
        rVarJ.j(8465, Boolean.valueOf(jVar.tl()));
        rVarJ.j(8466, Boolean.valueOf(jVar.g()));
        rVarJ.j(8467, Boolean.valueOf(jVar.oq()));
        return rVarJ.xt();
    }

    public static SparseArray<Object> j(com.bytedance.sdk.openadsdk.i.cw.cw.r rVar) {
        com.bytedance.sdk.openadsdk.i.r rVarJ = com.bytedance.sdk.openadsdk.i.r.j();
        if (rVar != null) {
            rVarJ.j(8311, new j(rVar.av()));
            rVarJ.j(8023, Boolean.valueOf(rVar.cw()));
            rVarJ.j(8024, Boolean.valueOf(rVar.j()));
            rVarJ.j(8025, Boolean.valueOf(rVar.up()));
            rVarJ.j(8026, Boolean.valueOf(rVar.xt()));
            rVarJ.j(8480, Boolean.valueOf(rVar.r()));
            rVarJ.j(8479, Boolean.valueOf(rVar.m()));
            rVarJ.j(8312, rVar.g() != null ? new m(rVar.g()) : null);
            rVarJ.j(8483, rVar.g());
            rVarJ.j(8484, rVar.oq());
            rVarJ.j(8485, rVar.ws());
            rVarJ.j(8486, rVar.vl());
            rVarJ.j(8487, rVar.qv());
            rVarJ.j(8554, rVar.az());
            rVarJ.j(8549, Boolean.valueOf(rVar.ae()));
        } else {
            rVarJ.j(8311, new j(null));
            Boolean bool = Boolean.TRUE;
            rVarJ.j(8023, bool);
            rVarJ.j(8024, bool);
            rVarJ.j(8025, bool);
            rVarJ.j(8026, bool);
            rVarJ.j(8480, bool);
            rVarJ.j(8479, bool);
            rVarJ.j(8312, new m(null));
            rVarJ.j(8483, null);
            rVarJ.j(8484, "");
            rVarJ.j(8485, "");
            rVarJ.j(8486, "");
            rVarJ.j(8487, "");
            rVarJ.j(8549, bool);
        }
        return rVarJ.xt();
    }

    public static void j() {
        oq.j(new com.bytedance.sdk.openadsdk.i.cw.cw.j(com.bytedance.msdk.core.j.qv().ol().sparseArray()).qv());
    }
}
