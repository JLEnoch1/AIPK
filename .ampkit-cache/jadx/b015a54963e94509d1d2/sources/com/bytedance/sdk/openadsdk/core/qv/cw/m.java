package com.bytedance.sdk.openadsdk.core.qv.cw;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.ed;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.rn.la;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.core.tj;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class m extends up {
    private final com.bytedance.sdk.openadsdk.core.qv.j.cw ch;

    public m(Context context, n nVar, String str, boolean z) {
        super(context, nVar, str, z);
        this.ch = new com.bytedance.sdk.openadsdk.core.qv.j.cw() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.m.1
            @Override // com.bytedance.sdk.openadsdk.core.qv.j.cw, defpackage.eg5
            public void j() {
                m.this.ae.set(1);
                if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
                    m.this.j("onIdle", 0L, 0L, (String) null, (String) null);
                    return;
                }
                com.bytedance.sdk.openadsdk.core.qv.xt.up upVar = m.this.vl;
                if (upVar != null) {
                    upVar.j();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.j.cw
            public void onDownloadActive(long j, long j2, String str2) {
                n nVar2;
                m.this.ae.set(3);
                m.this.tl.set(false);
                if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
                    m mVar = m.this;
                    mVar.j("onDownloadActive", j, j2, str2, mVar.r.cw());
                    return;
                }
                m mVar2 = m.this;
                com.bytedance.sdk.openadsdk.core.qv.xt.up upVar = mVar2.vl;
                if (upVar != null) {
                    upVar.j(j, j2, str2, mVar2.r.cw());
                }
                com.bytedance.sdk.openadsdk.core.qv.xt.up upVar2 = m.this.vl;
                if (upVar2 == null || upVar2.cw() || (nVar2 = m.this.up) == null) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.f.j.xt(nVar2.hm());
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.j.cw
            public void onDownloadFailed(long j, long j2, String str2) {
                m.this.ae.set(5);
                if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
                    m mVar = m.this;
                    mVar.j("onDownloadFailed", j, j2, str2, mVar.r.cw());
                    return;
                }
                m mVar2 = m.this;
                com.bytedance.sdk.openadsdk.core.qv.xt.up upVar = mVar2.vl;
                if (upVar != null) {
                    upVar.cw(j, j2, str2, mVar2.r.cw());
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.j.cw
            public void onDownloadFinished(long j, long j2, String str2) {
                m.this.ae.set(6);
                if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
                    m mVar = m.this;
                    mVar.j("onDownloadFinished", j, j2, str2, mVar.r.cw());
                    return;
                }
                m mVar2 = m.this;
                com.bytedance.sdk.openadsdk.core.qv.xt.up upVar = mVar2.vl;
                if (upVar != null) {
                    upVar.j(j, str2, mVar2.r.cw());
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.j.cw
            public void onDownloadPaused(long j, long j2, String str2) {
                m.this.ae.set(4);
                m.this.tl.set(false);
                if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
                    m mVar = m.this;
                    mVar.j("onDownloadPaused", j, j2, str2, mVar.r.cw());
                    return;
                }
                m mVar2 = m.this;
                com.bytedance.sdk.openadsdk.core.qv.xt.up upVar = mVar2.vl;
                if (upVar != null) {
                    upVar.xt(j, j2, str2, mVar2.r.cw());
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.j.cw
            public void onDownloadStart() {
                m.this.ae.set(2);
                if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
                    m.this.j("onIdle", 0L, 0L, (String) null, (String) null);
                    return;
                }
                com.bytedance.sdk.openadsdk.core.qv.xt.up upVar = m.this.vl;
                if (upVar != null) {
                    upVar.j();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.j.cw
            public void onInstalled(long j, long j2, String str2) {
                m.this.ae.set(7);
                m.this.tl.set(true);
                if (TextUtils.isEmpty(str2)) {
                    str2 = "";
                }
                String str3 = str2;
                if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
                    m mVar = m.this;
                    mVar.j("onInstalled", j, j2, str3, mVar.r.cw());
                    return;
                }
                m mVar2 = m.this;
                com.bytedance.sdk.openadsdk.core.qv.xt.up upVar = mVar2.vl;
                if (upVar != null) {
                    upVar.j(str3, mVar2.r.cw());
                }
            }
        };
    }

    private void i() {
        if (h.xt >= 5400 && cw() && !this.v) {
            com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(false, (com.bytedance.sdk.openadsdk.core.qv.j.r) null, ae());
        }
    }

    private void m(JSONObject jSONObject, final boolean z) {
        i();
        if (getContext() == null || this.r == null || !jy()) {
            return;
        }
        String str = this.m;
        com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(str, str, jSONObject, ae());
        final la<String, Object> laVarJ = new la().j("downloadUrl", this.r.xt()).j("hashCode", Integer.valueOf(ae())).j("action_type_button", 2);
        n nVar = this.up;
        if (nVar != null && !TextUtils.isEmpty(nVar.fs())) {
            laVarJ.j("id", Long.valueOf(Double.valueOf(this.up.fs()).longValue()));
        }
        if (!cw()) {
            j(laVarJ, z);
            return;
        }
        com.bytedance.sdk.openadsdk.core.qv.j.xt xtVar = new com.bytedance.sdk.openadsdk.core.qv.j.xt() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.m.2
            @Override // com.bytedance.sdk.openadsdk.core.qv.j.xt, defpackage.v75
            public void j() {
                if (laVarJ == null) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(0, m.this.ae());
                m.this.tl().j(m.this.ws());
                laVarJ.remove("downloadButtonClickListener");
                if (m.this.j((com.bytedance.sdk.openadsdk.core.tj.r) null, (com.bytedance.sdk.openadsdk.core.qv.j.xt) null, laVarJ, z)) {
                    return;
                }
                m.this.xt(laVarJ);
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.j.xt, defpackage.v75
            public void j(boolean z2) {
            }
        };
        com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(laVarJ, xtVar);
        if (j((com.bytedance.sdk.openadsdk.core.tj.r) null, xtVar, laVarJ, z)) {
            return;
        }
        cw(true);
        j(laVarJ, xtVar);
    }

    private void xt(com.bytedance.sdk.openadsdk.core.qv.j.xt xtVar, Map<String, Object> map) {
        if (this.f == null) {
            return;
        }
        final la<String, Object> laVarJ = new la().j("itemClickListener", null).j("downloadButtonClickListener", com.bytedance.sdk.openadsdk.i.cw.r.j(xtVar)).j("hashCode", Integer.valueOf(ae())).j(map);
        laVarJ.put("itemClickListener", com.bytedance.sdk.openadsdk.i.cw.r.j(new com.bytedance.sdk.openadsdk.core.qv.j.up() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.m.4
            @Override // com.bytedance.sdk.openadsdk.core.qv.j.up
            public void onItemClick() {
                if (m.this.i || m.this.up.mz()) {
                    com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.xt(1, m.this.ae());
                    laVarJ.remove("itemClickListener");
                    m.this.f.apply(com.bytedance.sdk.openadsdk.i.r.j().j(17).j(Void.class).j(0, laVarJ).xt());
                } else {
                    Context context = m.this.getContext();
                    String strYb = m.this.up.yb();
                    m mVar = m.this;
                    ed.j(context, strYb, mVar.up, mVar.m);
                }
            }
        }));
        this.f.apply(com.bytedance.sdk.openadsdk.i.r.j().j(17).j(Void.class).j(0, laVarJ).xt());
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.up
    public synchronized void av() {
        if (this.r == null) {
            return;
        }
        this.oq.set(true);
        if (this.f != null) {
            this.f.apply(com.bytedance.sdk.openadsdk.i.r.j().j(5).j(Void.class).j(0, new la().j("hashCode", Integer.valueOf(ae())).j("downloadStatusChangeListener", com.bytedance.sdk.openadsdk.i.cw.r.j(this.ch))).xt());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.up, com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public boolean cw() {
        Function<SparseArray<Object>, Object> function = this.f;
        return function != null && com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(function, ae()) == 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.up
    public synchronized void qv() {
        if (this.r == null) {
            return;
        }
        if (this.f != null && h.xt >= 6400 && !h.m()) {
            com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j((com.bytedance.sdk.openadsdk.core.qv.j.r) null, ae());
        }
        AtomicBoolean atomicBoolean = this.oq;
        if (atomicBoolean != null && atomicBoolean.get()) {
            this.oq.set(false);
            if (this.f != null) {
                this.f.apply(com.bytedance.sdk.openadsdk.i.r.j().j(4).j(Void.class).j(0, new la().j("hashCode", Integer.valueOf(ae()))).xt());
            }
        }
        oq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void r() {
        if (this.r == null) {
            return;
        }
        this.oq.set(false);
        Function<SparseArray<Object>, Object> function = this.f;
        if (function != null) {
            function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8).j(Void.class).j(0, new la().j("force", Boolean.TRUE).j("hashCode", Integer.valueOf(ae()))).xt());
        }
        av();
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.up
    public void tl(boolean z) {
        com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(this.m, this.up, (JSONObject) null, ae());
        com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(this.up, ae(), z);
        com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(this.m, ae());
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void cw(boolean z) {
        if (h.xt >= 5400 && z) {
            this.v = true;
            if (cw()) {
                try {
                    com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(true, com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(this.up, this.x), ae());
                } catch (Throwable th) {
                    vl.cw("xgcdl", "throwable", th);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(JSONObject jSONObject, boolean z) {
        m(jSONObject, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final Map<String, Object> map, final com.bytedance.sdk.openadsdk.core.qv.j.xt xtVar) {
        com.bytedance.sdk.openadsdk.core.qv.g.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.m.3
            @Override // java.lang.Runnable
            public void run() {
                m.this.j(xtVar, (Map<String, Object>) map);
            }
        }, this.up);
        this.v = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(final Map<String, Object> map) {
        int i = this.tj;
        if (i == 1) {
            return;
        }
        if (i == 2) {
            com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("tt_market_download_check") { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.m.6
                @Override // java.lang.Runnable
                public void run() {
                    s<com.bytedance.sdk.openadsdk.core.jy.j> sVarJ = v.j();
                    m mVar = m.this;
                    com.bytedance.sdk.openadsdk.core.tj.r rVarJ = sVarJ.j(mVar.up, mVar.r.xt());
                    if (rVarJ == null || !rVarJ.up()) {
                        return;
                    }
                    tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.m.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                            m.this.j((com.bytedance.sdk.openadsdk.core.qv.j.xt) null, (Map<String, Object>) map);
                        }
                    });
                }
            });
        } else {
            j((com.bytedance.sdk.openadsdk.core.qv.j.xt) null, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.openadsdk.core.qv.j.xt xtVar, Map<String, Object> map) {
        try {
            if (xtVar == null) {
                j(map);
                this.v = false;
            } else {
                xt(xtVar, map);
                this.v = false;
            }
        } catch (Throwable unused) {
        }
    }

    private void j(final Map<String, Object> map, final boolean z) {
        int i = this.tj;
        if (i == 1) {
            oq.j(v.getContext());
        } else if (i != 2) {
            j((com.bytedance.sdk.openadsdk.core.tj.r) null, map, z);
        } else {
            com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("tt_download_check") { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.m.5
                @Override // java.lang.Runnable
                public void run() {
                    s<com.bytedance.sdk.openadsdk.core.jy.j> sVarJ = v.j();
                    m mVar = m.this;
                    com.bytedance.sdk.openadsdk.core.tj.r rVarJ = sVarJ.j(mVar.up, mVar.r.xt());
                    if (rVarJ == null || !rVarJ.up()) {
                        oq.j(v.getContext());
                    } else {
                        m.this.j(rVarJ, (Map<String, Object>) map, z);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final com.bytedance.sdk.openadsdk.core.tj.r rVar, final Map<String, Object> map, final boolean z) {
        j(new com.bytedance.sdk.openadsdk.core.qv.j.xt() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.m.7
            @Override // com.bytedance.sdk.openadsdk.core.qv.j.xt, defpackage.v75
            public void j() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.j.xt, defpackage.v75
            public void j(boolean z2) {
                if (z2 && m.this.j(rVar, (com.bytedance.sdk.openadsdk.core.qv.j.xt) null, (Map<String, Object>) map, z)) {
                    return;
                }
                m.this.j((com.bytedance.sdk.openadsdk.core.qv.j.xt) null, (Map<String, Object>) map);
            }
        }, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(com.bytedance.sdk.openadsdk.core.tj.r rVar, final com.bytedance.sdk.openadsdk.core.qv.j.xt xtVar, final Map<String, Object> map, boolean z) {
        com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw cwVarTl = tl();
        if (!cwVarTl.r(z)) {
            return false;
        }
        if (j(getContext(), this.up, this.m)) {
            return true;
        }
        cwVarTl.j(rVar, this.m, this.r.xt(), new com.bytedance.sdk.openadsdk.core.qv.cw.j.xt() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.m.8
            @Override // com.bytedance.sdk.openadsdk.core.qv.cw.j.xt
            public void j() {
                if (!m.this.cw()) {
                    m.this.j(xtVar, (Map<String, Object>) map);
                } else {
                    m.this.cw(true);
                    m.this.j((Map<String, Object>) map, xtVar);
                }
            }
        });
        return true;
    }
}
