package com.bytedance.msdk.m.xt;

import com.bytedance.msdk.api.r.qv;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private static volatile xt cw;
    public qv j;
    private final Map<String, com.bytedance.msdk.j.j.r> xt = new ConcurrentHashMap();

    private xt() {
    }

    public static xt j() {
        if (cw == null) {
            synchronized (xt.class) {
                if (cw == null) {
                    cw = new xt();
                }
            }
        }
        return cw;
    }

    public Collection<com.bytedance.msdk.j.j.r> cw() {
        return this.xt.values();
    }

    public synchronized Map<String, com.bytedance.msdk.j.j.r> xt() {
        return this.xt;
    }

    private com.bytedance.msdk.j.j.r cw(String str) {
        return MediationConstant.ADN_PANGLE.equalsIgnoreCase(str) ? new com.bytedance.msdk.j.cw.j() : new r();
    }

    private com.bytedance.msdk.j.j.r xt(String str) {
        if (str == null) {
            return null;
        }
        return this.xt.get(str);
    }

    public com.bytedance.msdk.j.j.r j(String str, qv qvVar) {
        this.j = qvVar;
        return j(str);
    }

    public synchronized com.bytedance.msdk.j.j.r j(String str) {
        com.bytedance.msdk.j.j.r rVarXt;
        qv qvVar;
        rVarXt = xt(str);
        if (rVarXt == null) {
            com.bytedance.msdk.core.oq.j jVarJ = com.bytedance.msdk.core.xt.xt().j(str);
            if (jVarJ == null && (qvVar = this.j) != null) {
                jVarJ = new com.bytedance.msdk.core.oq.j(qvVar.cw(), this.j.r());
                this.j = null;
            }
            if (jVarJ != null && !jVarJ.r()) {
                rVarXt = cw(str);
            }
            if (rVarXt != null) {
                j(str, rVarXt);
            }
        }
        return rVarXt;
    }

    private void j(String str, com.bytedance.msdk.j.j.r rVar) {
        if (str == null) {
            return;
        }
        this.xt.put(str, rVar);
    }
}
