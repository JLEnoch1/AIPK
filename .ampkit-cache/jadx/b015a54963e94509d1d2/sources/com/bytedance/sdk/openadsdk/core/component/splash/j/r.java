package com.bytedance.sdk.openadsdk.core.component.splash.j;

import android.text.TextUtils;
import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.openadsdk.core.a;
import com.bytedance.sdk.openadsdk.core.component.splash.j.j;
import com.bytedance.sdk.openadsdk.core.component.splash.m;
import com.bytedance.sdk.openadsdk.core.cw.up;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.rn.h;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.sm;
import com.bytedance.sdk.openadsdk.core.v;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r extends com.bytedance.sdk.openadsdk.core.component.splash.j.j {
    private xt m;
    private volatile com.bytedance.sdk.component.r.j.xt ae = null;
    private com.bytedance.sdk.component.r.j.xt tl = h.j("tt_materialMeta");

    static class j {
        boolean j = true;
        long xt = 0;
        long cw = 0;
        long r = 0;

        j() {
        }
    }

    private class xt extends g {
        private sm xt;

        public xt(sm smVar) {
            super("WriteCacheTask");
            this.xt = smVar;
        }

        public void j(sm smVar) {
            this.xt = smVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            j();
        }

        private void j() {
            try {
                int iJ = m.j(this.xt);
                if (iJ <= 0) {
                    return;
                }
                String strXt = r.this.tl.xt("net_ad_already_shown", "");
                if (!TextUtils.isEmpty(strXt) && strXt.equals(this.xt.j().ej())) {
                    com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "该缓存已show-则不再save： rit: " + iJ + "   reqId: " + this.xt.j().ej());
                    return;
                }
                JSONObject jSONObjectCw = this.xt.xt().cw();
                if (jSONObjectCw != null) {
                    r.this.tl.j("materialMeta".concat(String.valueOf(iJ)), jSONObjectCw.toString());
                }
                r.this.tl.j("net_ad_save_success".concat(String.valueOf(iJ)), this.xt.j().ej());
                com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "缓存成功： rit: " + iJ + "   reqId: " + this.xt.j().ej());
            } catch (Throwable unused) {
            }
        }
    }

    private boolean cw(final String str) {
        final j jVarXt = xt(str);
        if (jVarXt.j) {
            ws.j().ae(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.j.r.1
                @Override // com.bytedance.sdk.openadsdk.vl.j.j
                public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                    j jVar = jVarXt;
                    long j2 = jVar.r - jVar.xt;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("available_type", 0);
                    jSONObject.putOpt("creative_timeout_duration", Long.valueOf(j2 / 3600));
                    return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j(4).cw(str).xt(jSONObject.toString());
                }
            });
        }
        return jVarXt.j;
    }

    private void r(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.component.r.j.xt xtVarUp = up();
        this.tl.j("materialMeta" + str);
        if (xtVarUp != null) {
            xtVarUp.j("has_ad_cache" + str);
            xtVarUp.j("expiration" + str);
        }
        com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "清除成功： rit: " + str);
    }

    private com.bytedance.sdk.component.r.j.xt up() {
        if (this.ae == null) {
            this.ae = h.j("tt_splash");
        }
        return this.ae;
    }

    private j xt(String str) {
        j jVar = new j();
        if (TextUtils.isEmpty(str)) {
            return jVar;
        }
        com.bytedance.sdk.component.r.j.xt xtVarUp = up();
        long jXt = xtVarUp.xt("expiration" + str, 0L);
        long jXt2 = xtVarUp.xt("update" + str, 0L);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        jVar.j = jCurrentTimeMillis < jXt2 || jCurrentTimeMillis >= jXt;
        jVar.xt = jXt2;
        jVar.cw = jXt;
        jVar.r = jCurrentTimeMillis;
        return jVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.j.j
    public void j(String str, String str2, boolean z, boolean z2, Object obj) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.j.j
    public void xt() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.j.j
    public void j(sm smVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, boolean z) {
        int iJ;
        if (smVar != null && (iJ = m.j(smVar)) > 0) {
            j(iJ, smVar.j().xj());
            j(smVar);
        }
    }

    private com.bytedance.sdk.openadsdk.core.tj.j up(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strXt = this.tl.xt("materialMeta" + str, (String) null);
        if (!TextUtils.isEmpty(strXt)) {
            try {
                a.j jVarJ = a.j.j(new JSONObject(strXt));
                if (jVarJ != null) {
                    com.bytedance.sdk.openadsdk.core.tj.j jVar = jVarJ.tl;
                    if (jVar != null) {
                        return jVar;
                    }
                }
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    private void j(sm smVar) {
        xt xtVar = this.m;
        if (xtVar == null) {
            this.m = new xt(smVar);
        } else {
            xtVar.j(smVar);
        }
        ae.j(this.m, 10);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.j.j
    public void cw() {
        try {
            h.j("tt_materialMeta").j();
            h.j("tt_splash").j();
        } catch (Throwable unused) {
        }
    }

    public static void r() {
        v.xt().dj();
    }

    private void j(int i, long j2) {
        com.bytedance.sdk.component.r.j.xt xtVarUp = up();
        xtVarUp.j("expiration" + i, j2);
        xtVarUp.j("update" + i, System.currentTimeMillis() / 1000);
        xtVarUp.j("has_ad_cache" + i, true);
    }

    private boolean j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae aeVar, String str) {
        if (j(str)) {
            return true;
        }
        if (aeVar != null) {
            aeVar.r(0);
            aeVar.xt(1);
            aeVar.j("no cache");
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    @Override // com.bytedance.sdk.openadsdk.core.component.splash.j.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae aeVar, String str, j.InterfaceC0327j interfaceC0327j) {
        n nVar;
        if (TextUtils.isEmpty(str) || interfaceC0327j == null) {
            return;
        }
        if (!j(aeVar, str)) {
            interfaceC0327j.j();
            return;
        }
        com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar = null;
        try {
            com.bytedance.sdk.openadsdk.core.tj.j jVarUp = up(str);
            com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar2 = new com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m(jVarUp, true);
            if (jVarUp != null) {
                try {
                    nVar = (jVarUp.xt() == null || jVarUp.xt().isEmpty()) ? null : jVarUp.xt().get(0);
                    if (nVar != null) {
                        mVar2.j(nVar);
                    }
                } catch (Throwable unused) {
                }
                if (com.bytedance.sdk.openadsdk.core.live.xt.j().cw(nVar) != 3) {
                    mVar = mVar2;
                } else {
                    mVar2.j((n) null);
                }
            }
        } catch (Throwable unused2) {
        }
        interfaceC0327j.j(mVar);
        if (up.j().oq()) {
            return;
        }
        r(str);
    }

    public boolean j(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        com.bytedance.sdk.component.r.j.xt xtVarUp = up();
        StringBuilder sb = new StringBuilder("has_ad_cache");
        sb.append(str);
        return xtVarUp.xt(sb.toString(), false) && !cw(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.j.j
    public void j(com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.r<com.bytedance.sdk.openadsdk.core.component.splash.cw.j.g, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae> rVar, n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, boolean z) {
        if (nVar == null) {
            return;
        }
        if (z) {
            this.tl.j("net_ad_already_shown", nVar.ej());
        }
        if (this.up.get()) {
            return;
        }
        String strXt = this.tl.xt("net_ad_save_success" + uf.g(nVar), "");
        if (TextUtils.isEmpty(strXt) || !strXt.equals(nVar.ej())) {
            return;
        }
        this.up.set(true);
        com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "计划清除缓存 reqId:  " + strXt);
        r(xtVar != null ? xtVar.r() : null);
        if (rVar != null) {
            rVar.j();
        }
    }
}
