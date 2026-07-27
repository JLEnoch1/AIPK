package com.bytedance.msdk.cw.r;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.bytedance.msdk.cw.r.oq;
import com.bytedance.msdk.tl.av;
import com.bytedance.msdk.tl.mi;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

/* JADX INFO: loaded from: classes2.dex */
public class tl extends r implements com.bytedance.msdk.j.xt.xt {
    private com.bytedance.msdk.api.r.j.r.xt j;
    private com.bytedance.msdk.api.r.j.r.j xt;

    public tl(Context context) {
        super(context);
    }

    @Override // com.bytedance.msdk.cw.r.xt, com.bytedance.msdk.cw.xt.j.j
    public void ae() {
        com.bytedance.msdk.api.r.j.r.xt xtVar = this.j;
        if (xtVar != null) {
            xtVar.j();
        }
    }

    @Override // com.bytedance.msdk.api.r.j.r.j
    public void cw() {
        v();
        if (this.av) {
            if (!av.j()) {
                s();
                com.bytedance.msdk.api.r.j.r.j jVar = this.xt;
                if (jVar != null) {
                    jVar.cw();
                    return;
                }
                return;
            }
            com.bytedance.msdk.xt.cw cwVar = this.r;
            if (cwVar != null && MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                if (!av.cw()) {
                    com.bytedance.msdk.up.m.j(this.r, this.m, 2, 1, tj() ? 1 : 0, mi.j());
                    return;
                }
                com.bytedance.msdk.up.m.j(this.r, this.m, 2, 0, tj() ? 1 : 0, (String) null);
            }
            if (ch()) {
                return;
            }
            s();
            com.bytedance.msdk.api.r.j.r.j jVar2 = this.xt;
            if (jVar2 != null) {
                jVar2.cw();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    @Override // com.bytedance.msdk.api.r.j.r.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g_() {
        String strJ;
        String str;
        long jCurrentTimeMillis;
        com.bytedance.msdk.xt.cw cwVar;
        f();
        if (!av.j() || (cwVar = this.r) == null || !MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
            strJ = null;
        } else {
            if (!av.cw()) {
                j(true);
                com.bytedance.msdk.api.j jVar = new com.bytedance.msdk.api.j(40063, com.bytedance.msdk.api.j.j(40063));
                com.bytedance.msdk.up.m.j(this.r, this.m, jVar, 1, tj() ? 1 : 0, (String) null, 0L, mi.j());
                cw(jVar);
                return;
            }
            if (av.ae()) {
                strJ = mi.j();
            }
        }
        com.bytedance.msdk.api.r.j.r.j jVar2 = this.xt;
        if (jVar2 != null) {
            jVar2.g_();
        }
        com.bytedance.msdk.core.tl.jy.j().ae(this.up);
        if (this.r != null) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.up, "show_listen") + "adSlotId：" + this.r.qa() + "，广告类型：" + com.bytedance.msdk.xt.j.j(this.r.pz()));
            com.bytedance.msdk.core.tl.qv.j().xt(this.up, this.r.qa());
        }
        j(this.cw);
        cw(this.r);
        com.bytedance.msdk.xt.cw cwVar2 = this.r;
        if (cwVar2 != null) {
            com.bytedance.msdk.core.cw.cw.j(cwVar2.zz(), this.up, this.r.qa());
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (mi.j(this.r)) {
            String strXt = mi.xt();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            str = strXt;
        } else {
            str = null;
            jCurrentTimeMillis = -1;
        }
        com.bytedance.msdk.up.m.j(this.r, this.m, tj() ? 1 : 0, str, jCurrentTimeMillis, strJ, false);
        com.bytedance.msdk.core.xt.j.ae(this.m.v());
        com.bytedance.msdk.core.xt.j.cw(this.m.v());
        com.bytedance.msdk.core.g.r.j(1, this.m.v(), this.r.om(), this.r.t());
        com.bytedance.msdk.core.ae.cw.j(this.up, this.r);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    @Override // com.bytedance.msdk.api.r.j.r.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void h_() {
        String str;
        String str2;
        long jCurrentTimeMillis;
        String strJ;
        com.bytedance.msdk.api.r.j.r.j jVar;
        x();
        if (av.j()) {
            com.bytedance.msdk.xt.cw cwVar = this.r;
            if (cwVar == null || !MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                strJ = null;
                if (!ch() && (jVar = this.xt) != null) {
                    jVar.h_();
                }
                str = strJ;
            } else {
                if (!av.cw()) {
                    com.bytedance.msdk.up.m.j(this.r, this.m, 5, 1, tj() ? 1 : 0, mi.j());
                    return;
                }
                if (av.tl()) {
                    strJ = mi.j();
                }
                if (!ch()) {
                    jVar.h_();
                }
                str = strJ;
            }
        } else {
            com.bytedance.msdk.api.r.j.r.j jVar2 = this.xt;
            if (jVar2 != null) {
                jVar2.h_();
            }
            str = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (mi.j(this.r)) {
            String strXt = mi.xt();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            str2 = strXt;
        } else {
            str2 = null;
            jCurrentTimeMillis = -1;
        }
        com.bytedance.msdk.core.xt.j.up(this.m.v());
        com.bytedance.msdk.up.m.xt(this.r, this.m, tj() ? 1 : 0, str2, jCurrentTimeMillis, str, this.r.gq());
    }

    @Override // com.bytedance.msdk.api.r.j.r.j
    public void m() {
        if (!av.j()) {
            s();
            com.bytedance.msdk.api.r.j.r.j jVar = this.xt;
            if (jVar != null) {
                jVar.m();
                return;
            }
            return;
        }
        com.bytedance.msdk.xt.cw cwVar = this.r;
        if (cwVar != null && MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
            if (!av.cw()) {
                com.bytedance.msdk.up.m.j(this.r, this.m, 3, 1, tj() ? 1 : 0, mi.j());
                return;
            }
            com.bytedance.msdk.up.m.j(this.r, this.m, 3, 0, tj() ? 1 : 0, (String) null);
        }
        if (ch()) {
            return;
        }
        s();
        com.bytedance.msdk.api.r.j.r.j jVar2 = this.xt;
        if (jVar2 != null) {
            jVar2.m();
        }
    }

    @Override // com.bytedance.msdk.api.r.j.r.j
    public void r() {
        if (!av.j()) {
            s();
            com.bytedance.msdk.api.r.j.r.j jVar = this.xt;
            if (jVar != null) {
                jVar.r();
                return;
            }
            return;
        }
        com.bytedance.msdk.xt.cw cwVar = this.r;
        if (cwVar != null && MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
            if (!av.cw()) {
                com.bytedance.msdk.up.m.j(this.r, this.m, 1, 1, tj() ? 1 : 0, mi.j());
                return;
            }
            com.bytedance.msdk.up.m.j(this.r, this.m, 1, 0, tj() ? 1 : 0, (String) null);
        }
        if (ch()) {
            return;
        }
        s();
        com.bytedance.msdk.api.r.j.r.j jVar2 = this.xt;
        if (jVar2 != null) {
            jVar2.r();
        }
    }

    @Override // com.bytedance.msdk.cw.r.xt, com.bytedance.msdk.cw.xt.j.j
    public void tl() {
        com.bytedance.msdk.api.r.j.r.xt xtVar = this.j;
        if (xtVar != null) {
            xtVar.xt();
        }
    }

    @Override // com.bytedance.msdk.api.r.j.r.j
    public void up() {
        String strXt;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (mi.j(this.r)) {
            strXt = mi.xt();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strXt = null;
            jCurrentTimeMillis = -1;
        }
        com.bytedance.msdk.up.m.j(this.r, this.m, (com.bytedance.msdk.api.j) null, 2, tj() ? 1 : 0, strXt, jCurrentTimeMillis);
        com.bytedance.msdk.api.r.j.r.j jVar = this.xt;
        if (jVar != null) {
            jVar.up();
        }
    }

    public void xt(Activity activity, Object obj, String str) {
        j(activity, obj, str);
    }

    @Override // com.bytedance.msdk.cw.r.xt, com.bytedance.msdk.cw.xt.j.j
    public void xt(com.bytedance.msdk.api.j jVar) {
        com.bytedance.msdk.api.r.j.r.xt xtVar = this.j;
        if (xtVar != null) {
            xtVar.j(jVar);
        }
    }

    public void j(com.bytedance.msdk.api.j.xt xtVar, @NonNull com.bytedance.msdk.api.r.j.r.xt xtVar2) {
        super.xt(xtVar);
        this.j = xtVar2;
        this.m = xtVar;
        this.g = this;
        g();
    }

    public void j(Activity activity) {
        xt(activity, null, null);
    }

    @Override // com.bytedance.msdk.cw.r.r
    @MainThread
    protected void j(Activity activity, Object obj, String str) {
        super.j(activity, obj, str, new oq.j() { // from class: com.bytedance.msdk.cw.r.tl.1
            @Override // com.bytedance.msdk.cw.r.oq.j
            public void j() {
                tl.this.cw(new com.bytedance.msdk.api.j(40052, com.bytedance.msdk.api.j.j(40052)));
            }
        });
        if (this.xt == null) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "注意：未设置GMFullVideoAdListener，将收不到广告播放/点击/关闭等回调信息");
        }
        j(this.r);
    }

    public void j(com.bytedance.msdk.api.r.j.r.j jVar) {
        this.xt = jVar;
    }

    @Override // com.bytedance.msdk.cw.r.oq, com.bytedance.msdk.cw.r.xt
    public void j() {
        if (this.r == null) {
            com.bytedance.msdk.core.up.j.j.j().j(this.cw.kt(), this.up, this.m, mi(), this.r);
        }
        super.j();
        this.xt = null;
        this.j = null;
    }

    @Override // com.bytedance.msdk.api.r.j.r.j
    public void j(com.bytedance.msdk.api.j jVar) {
        String strXt;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (mi.j(this.r)) {
            strXt = mi.xt();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strXt = null;
            jCurrentTimeMillis = -1;
        }
        com.bytedance.msdk.up.m.j(this.r, this.m, jVar, 1, tj() ? 1 : 0, strXt, jCurrentTimeMillis);
        cw(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw(final com.bytedance.msdk.api.j jVar) {
        com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.cw.r.tl.2
            @Override // java.lang.Runnable
            public void run() {
                if (tl.this.xt != null) {
                    tl.this.xt.j(jVar);
                }
            }
        });
    }

    @Override // com.bytedance.msdk.api.r.j.r.j
    public void j(@NonNull com.bytedance.msdk.api.cw.j jVar) {
        com.bytedance.msdk.api.r.j.r.j jVar2 = this.xt;
        if (jVar2 != null) {
            jVar2.j(vl.j(this.m, jVar, this.r));
        }
    }
}
