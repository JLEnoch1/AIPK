package com.bytedance.sdk.openadsdk.core.g.j.j.j;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.component.utils.a;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.qv.g;
import com.bytedance.sdk.openadsdk.core.rn.la;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.tj;
import com.bytedance.sdk.openadsdk.core.v;
import defpackage.eg5;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j implements com.bytedance.sdk.openadsdk.core.g.j.j.j {
    protected String cw;
    protected n j;
    private com.bytedance.sdk.openadsdk.core.g.j.j.j jy;
    protected boolean m;
    private tj oq;
    protected com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw r;
    protected eg5 tl;
    protected String up;
    private volatile boolean vl;
    protected Context xt;
    protected volatile boolean ae = false;
    private int qv = 0;
    protected Function<SparseArray<Object>, Object> g = oq.i().gx();

    private void ae(Map<String, Object> map) {
        if (this.g != null) {
            int iCw = cw(map);
            if (map != null) {
                map.put("hashCode", Integer.valueOf(iCw));
            }
            this.g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(16).j(Void.class).j(0, map).xt());
        }
    }

    public static int cw(Map<String, Object> map) {
        if (map == null) {
            return 0;
        }
        Object obj = map.get("download_manager_hash_code");
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    private boolean m(Map<String, Object> map) {
        if (this.g == null) {
            return true;
        }
        tj tjVar = this.oq;
        if (tjVar != null && tjVar.up() == 1) {
            return true;
        }
        tj tjVar2 = this.oq;
        if (tjVar2 != null && tjVar2.cw()) {
            return true;
        }
        Object objApply = this.g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(6).j(Boolean.class).j(0, new la().j("hashCode", Integer.valueOf(cw(map))).j("downloadUrl", this.up)).xt());
        if (objApply == null || !((Boolean) objApply).booleanValue()) {
            return true;
        }
        com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.j.j.j.j.1
            @Override // java.lang.Runnable
            public void run() {
                a.j(j.this.xt, "应用正在下载...", 0);
            }
        });
        return false;
    }

    private void up(Map<String, Object> map) {
        int iCw = cw(map);
        j(this.vl, iCw);
        if (this.xt == null || TextUtils.isEmpty(this.up) || !m(map)) {
            return;
        }
        this.r.j(xt(iCw), this.j);
        la<String, Object> laVarJ = new la().j("downloadUrl", this.up);
        laVarJ.put("is_feed_register_direct_download", map.get("is_feed_register_direct_download"));
        laVarJ.put("download_manager_hash_code", map.get("download_manager_hash_code"));
        com.bytedance.sdk.openadsdk.core.qv.j.xt xtVarR = r(laVarJ);
        if (xtVarR == null || j((com.bytedance.sdk.openadsdk.core.tj.r) null, xtVarR, laVarJ)) {
            return;
        }
        j(true, iCw);
        j(laVarJ, xtVarR);
    }

    abstract boolean cw(int i);

    abstract com.bytedance.sdk.openadsdk.core.qv.j.up j(Map<String, Object> map, la<String, Object> laVar);

    abstract com.bytedance.sdk.openadsdk.core.qv.j.xt r(Map<String, Object> map);

    abstract void xt(boolean z, int i);

    public boolean xt(Map<String, Object> map) {
        if (this.j.er() || TextUtils.isEmpty(this.up)) {
            return false;
        }
        if (ws.cw(this.xt) != 0) {
            up(map);
            return true;
        }
        try {
            Context context = this.xt;
            a.j(context, kt.j(context, "tt_no_network"), 0);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.g.j.j.j
    public boolean j(Map<String, Object> map) {
        if (j()) {
            return xt(map);
        }
        return false;
    }

    protected boolean j() {
        return (this.j == null || this.xt == null || this.g == null || TextUtils.isEmpty(this.up) || TextUtils.isEmpty(this.cw) || this.r == null) ? false : true;
    }

    private void xt(com.bytedance.sdk.openadsdk.core.qv.j.xt xtVar, Map<String, Object> map) {
        if (this.g == null) {
            return;
        }
        la<String, Object> laVarJ = new la().j("itemClickListener", null).j("downloadButtonClickListener", com.bytedance.sdk.openadsdk.i.cw.r.j(xtVar)).j("hashCode", Integer.valueOf(cw(map))).j(map);
        laVarJ.put("itemClickListener", com.bytedance.sdk.openadsdk.i.cw.r.j(j(map, laVarJ)));
        this.g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(17).j(Void.class).j(0, laVarJ).xt());
    }

    boolean j(com.bytedance.sdk.openadsdk.core.tj.r rVar, final com.bytedance.sdk.openadsdk.core.qv.j.xt xtVar, final Map<String, Object> map) {
        boolean zJ = com.bytedance.sdk.openadsdk.core.g.j.r.j.j(map);
        final int iCw = cw(map);
        if (!this.r.r(zJ)) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.g.j.j.j jVar = this.jy;
        if (jVar != null && jVar.j(new HashMap())) {
            return true;
        }
        this.r.j(rVar, this.cw, this.up, new com.bytedance.sdk.openadsdk.core.qv.cw.j.xt() { // from class: com.bytedance.sdk.openadsdk.core.g.j.j.j.j.2
            @Override // com.bytedance.sdk.openadsdk.core.qv.cw.j.xt
            public void j() {
                if (!j.this.cw(iCw)) {
                    j.this.j(xtVar, map);
                } else {
                    j.this.j(true, iCw);
                    j.this.j((Map<String, Object>) map, xtVar);
                }
            }
        });
        return true;
    }

    protected com.bytedance.sdk.openadsdk.core.qv.cw.cw.j xt(int i) {
        if (cw(i)) {
            return new com.bytedance.sdk.openadsdk.core.qv.cw.cw.up();
        }
        if (this.ae) {
            return new com.bytedance.sdk.openadsdk.core.qv.cw.cw.r();
        }
        return new com.bytedance.sdk.openadsdk.core.qv.cw.cw.xt();
    }

    public void j(boolean z, int i) {
        if (h.xt >= 5400 && cw(i)) {
            xt(z, i);
        }
    }

    public void xt(boolean z) {
        this.m = z;
    }

    private com.bytedance.sdk.openadsdk.core.qv.j.xt xt(final com.bytedance.sdk.openadsdk.core.tj.r rVar, final Map<String, Object> map) {
        return new com.bytedance.sdk.openadsdk.core.qv.j.xt() { // from class: com.bytedance.sdk.openadsdk.core.g.j.j.j.j.5
            @Override // com.bytedance.sdk.openadsdk.core.qv.j.xt, defpackage.v75
            public void j() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.j.xt, defpackage.v75
            public void j(boolean z) {
                if (z && j.this.j(rVar, (com.bytedance.sdk.openadsdk.core.qv.j.xt) null, map)) {
                    return;
                }
                j.this.j((com.bytedance.sdk.openadsdk.core.qv.j.xt) null, map);
            }
        };
    }

    public void j(boolean z) {
        this.ae = z;
    }

    public void j(eg5 eg5Var) {
        this.tl = eg5Var;
    }

    public void j(tj tjVar) {
        this.oq = tjVar;
    }

    public void j(int i) {
        this.qv = i;
    }

    public void j(com.bytedance.sdk.openadsdk.core.g.j.j.j jVar) {
        this.jy = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final Map<String, Object> map, final com.bytedance.sdk.openadsdk.core.qv.j.xt xtVar) {
        g.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.j.j.j.j.3
            @Override // java.lang.Runnable
            public void run() {
                j.this.j(xtVar, map);
            }
        }, this.j);
        this.vl = false;
    }

    void j(com.bytedance.sdk.openadsdk.core.qv.j.xt xtVar, Map<String, Object> map) {
        try {
            if (xtVar == null) {
                ae(map);
                this.vl = false;
            } else {
                xt(xtVar, map);
                this.vl = false;
            }
        } catch (Throwable unused) {
        }
    }

    void j(final Map<String, Object> map, final boolean z) {
        int i = this.qv;
        if (i == 1) {
            com.bytedance.sdk.openadsdk.core.qv.cw.oq.j(v.getContext());
            return;
        }
        if (i == 2) {
            com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("tt_download_check") { // from class: com.bytedance.sdk.openadsdk.core.g.j.j.j.j.4
                @Override // java.lang.Runnable
                public void run() {
                    s<com.bytedance.sdk.openadsdk.core.jy.j> sVarJ = v.j();
                    j jVar = j.this;
                    com.bytedance.sdk.openadsdk.core.tj.r rVarJ = sVarJ.j(jVar.j, jVar.up);
                    if (rVarJ == null || !rVarJ.up()) {
                        com.bytedance.sdk.openadsdk.core.qv.cw.oq.j(v.getContext());
                    } else if (z) {
                        j.this.j(rVarJ, (Map<String, Object>) map);
                    } else {
                        j.this.j((com.bytedance.sdk.openadsdk.core.qv.j.xt) null, map);
                    }
                }
            });
        } else if (z) {
            j((com.bytedance.sdk.openadsdk.core.tj.r) null, map);
        } else {
            j((com.bytedance.sdk.openadsdk.core.qv.j.xt) null, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.openadsdk.core.tj.r rVar, Map<String, Object> map) {
        j(xt(rVar, map), map);
    }
}
