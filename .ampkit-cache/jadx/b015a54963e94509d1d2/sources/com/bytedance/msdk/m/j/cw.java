package com.bytedance.msdk.m.j;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.bytedance.msdk.tl.l;
import com.bytedance.msdk.tl.x;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cw {
    private com.bytedance.msdk.j.j.cw j;
    private final Set<String> xt = new CopyOnWriteArraySet();
    private final AtomicBoolean cw = new AtomicBoolean(false);

    private synchronized void cw(com.bytedance.msdk.api.r.qv qvVar) {
        try {
            if (up()) {
                return;
            }
            String strCw = cw();
            if (!TextUtils.isEmpty(strCw)) {
                throw new Exception("adn init ".concat(String.valueOf(strCw)));
            }
            Map<String, Object> mapJ = j();
            if (mapJ == null) {
                throw new Exception("adn init getConfig() is null");
            }
            mapJ.put(MediationConstant.EXTRA_ADN_NAME, xt());
            mapJ.put("q_x_c", Integer.valueOf(com.bytedance.msdk.ae.j.j.j().r()));
            mapJ.put("wf_q_x_c", Integer.valueOf(com.bytedance.msdk.ae.j.j.j().up()));
            com.bytedance.msdk.j.j.r rVarJ = com.bytedance.msdk.m.xt.xt.j().j(xt(), qvVar);
            if (rVarJ == null) {
                throw new Exception("configuration is null");
            }
            j(rVarJ, mapJ);
            r();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
            com.bytedance.msdk.m.xt.j.j(xt(), (Pair<Boolean, String>) new Pair(Boolean.FALSE, th.toString()));
        }
    }

    protected com.bytedance.msdk.core.oq.j ae() {
        return com.bytedance.msdk.core.xt.xt().j(xt());
    }

    protected abstract String cw();

    protected abstract Map<String, Object> j();

    public void m() {
        xt((com.bytedance.msdk.api.r.qv) null);
    }

    public final synchronized void r() {
        this.cw.set(true);
    }

    public synchronized void tl() {
        if (!up()) {
            m();
        }
    }

    public final synchronized boolean up() {
        return this.cw.get();
    }

    protected abstract String xt();

    private void xt(com.bytedance.msdk.api.r.qv qvVar) {
        com.bytedance.msdk.core.oq.j jVarJ = com.bytedance.msdk.core.xt.xt().j(xt());
        if (qvVar != null || jVarJ != null || "pangle_custom".equals(xt()) || MediationConstant.ADN_PANGLE.equals(xt())) {
            cw(qvVar);
        }
    }

    public void j(com.bytedance.msdk.api.r.qv qvVar) {
        xt(qvVar);
    }

    public void j(com.bytedance.msdk.api.r.qv qvVar, com.bytedance.msdk.j.j.cw cwVar) {
        this.j = cwVar;
        xt(qvVar);
    }

    private synchronized void j(com.bytedance.msdk.j.j.r rVar, Map<String, Object> map) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.msdk.j.up.cw.j("TMe", "--==--time: start " + xt());
        rVar.j(com.bytedance.msdk.core.xt.getContext(), map, new com.bytedance.msdk.j.j.cw() { // from class: com.bytedance.msdk.m.j.cw.1
            @Override // com.bytedance.msdk.j.j.cw
            public void j() {
                if (cw.this.j != null) {
                    cw.this.j.j();
                }
                if (TextUtils.equals(cw.this.xt(), MediationConstant.ADN_PANGLE)) {
                    x.j();
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                com.bytedance.msdk.j.up.cw.j("TMe", "--==--time: " + cw.this.xt() + ", ----==----- " + jElapsedRealtime2);
                if (!cw.this.xt.contains(cw.this.xt())) {
                    cw.this.xt.add(cw.this.xt());
                    l.cw(cw.this.xt(), jElapsedRealtime2);
                }
                com.bytedance.msdk.m.xt.j.j(cw.this.xt(), (Pair<Boolean, String>) new Pair(Boolean.TRUE, ""));
            }

            @Override // com.bytedance.msdk.j.j.cw
            public void j(@NonNull com.bytedance.msdk.api.j jVar) {
                if (cw.this.j != null) {
                    cw.this.j.j(jVar);
                }
                if (jVar != null) {
                    com.bytedance.msdk.m.xt.j.j(cw.this.xt(), (Pair<Boolean, String>) new Pair(Boolean.FALSE, "errorCode = " + jVar.j + " errorMessage = " + jVar.xt));
                }
            }
        });
    }
}
