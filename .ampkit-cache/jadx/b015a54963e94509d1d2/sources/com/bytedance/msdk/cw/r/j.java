package com.bytedance.msdk.cw.r;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.bytedance.msdk.cw.r.oq;
import com.bytedance.msdk.tl.av;
import com.bytedance.msdk.tl.mi;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

/* JADX INFO: loaded from: classes2.dex */
public class j extends r {
    com.bytedance.msdk.j.xt.xt j;
    private com.bytedance.msdk.api.r.j.m.xt kt;
    private com.bytedance.msdk.api.r.j.m.j tj;
    com.bytedance.msdk.j.xt.cw xt;

    public j(Context context) {
        super(context);
        this.j = new com.bytedance.msdk.j.xt.xt() { // from class: com.bytedance.msdk.cw.r.j.3
            @Override // com.bytedance.msdk.api.r.j.r.j
            public void cw() {
                j.this.v();
                if (j.this.av) {
                    if (!av.j()) {
                        j.this.s();
                        if (j.this.tj != null) {
                            j.this.tj.cw();
                            return;
                        }
                        return;
                    }
                    com.bytedance.msdk.xt.cw cwVar = j.this.r;
                    if (cwVar != null && MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                        if (!av.cw()) {
                            String strJ = mi.j();
                            j jVar = j.this;
                            com.bytedance.msdk.up.m.j(jVar.r, jVar.m, 2, 1, jVar.tj() ? 1 : 0, strJ);
                            return;
                        }
                        j jVar2 = j.this;
                        com.bytedance.msdk.up.m.j(jVar2.r, jVar2.m, 2, 0, jVar2.tj() ? 1 : 0, (String) null);
                    }
                    if (j.this.ch()) {
                        return;
                    }
                    j.this.s();
                    if (j.this.tj != null) {
                        j.this.tj.cw();
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x005e  */
            @Override // com.bytedance.msdk.api.r.j.r.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void g_() {
                String strJ;
                String str;
                long jCurrentTimeMillis;
                com.bytedance.msdk.xt.cw cwVar;
                j.this.f();
                if (!av.j() || (cwVar = j.this.r) == null || !MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                    strJ = null;
                } else {
                    if (!av.cw()) {
                        j.this.j(true);
                        com.bytedance.msdk.api.j jVar = new com.bytedance.msdk.api.j(40063, com.bytedance.msdk.api.j.j(40063));
                        String strJ2 = mi.j();
                        j jVar2 = j.this;
                        com.bytedance.msdk.up.m.j(jVar2.r, jVar2.m, jVar, 1, jVar2.tj() ? 1 : 0, (String) null, 0L, strJ2);
                        j.this.j(jVar);
                        return;
                    }
                    if (av.ae()) {
                        strJ = mi.j();
                    }
                }
                if (j.this.tj != null) {
                    j.this.tj.j();
                }
                com.bytedance.msdk.core.tl.jy.j().ae(j.this.up);
                if (j.this.r != null) {
                    com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(j.this.up, "show_listen") + "adSlotId：" + j.this.r.qa() + "，广告类型：" + com.bytedance.msdk.xt.j.j(j.this.r.pz()));
                    com.bytedance.msdk.core.tl.qv qvVarJ = com.bytedance.msdk.core.tl.qv.j();
                    j jVar3 = j.this;
                    qvVarJ.xt(jVar3.up, jVar3.r.qa());
                }
                j jVar4 = j.this;
                jVar4.j(jVar4.cw);
                j jVar5 = j.this;
                jVar5.cw(jVar5.r);
                com.bytedance.msdk.xt.cw cwVar2 = j.this.r;
                if (cwVar2 != null) {
                    String strZz = cwVar2.zz();
                    j jVar6 = j.this;
                    com.bytedance.msdk.core.cw.cw.j(strZz, jVar6.up, jVar6.r.qa());
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (mi.j(j.this.r)) {
                    String strXt = mi.xt();
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                    str = strXt;
                } else {
                    str = null;
                    jCurrentTimeMillis = -1;
                }
                j jVar7 = j.this;
                com.bytedance.msdk.up.m.j(jVar7.r, jVar7.m, jVar7.tj() ? 1 : 0, str, jCurrentTimeMillis, strJ, false);
                com.bytedance.msdk.core.xt.j.ae(j.this.up);
                com.bytedance.msdk.core.xt.j.cw(j.this.up);
                com.bytedance.msdk.core.g.r.j(1, j.this.m.v(), j.this.r.om(), j.this.r.t());
                j jVar8 = j.this;
                com.bytedance.msdk.core.ae.cw.j(jVar8.up, jVar8.r);
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
            @Override // com.bytedance.msdk.api.r.j.r.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void h_() {
                String str;
                String str2;
                long jCurrentTimeMillis;
                String strJ;
                j.this.x();
                if (av.j()) {
                    com.bytedance.msdk.xt.cw cwVar = j.this.r;
                    if (cwVar == null || !MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                        strJ = null;
                        if (!j.this.ch() && j.this.tj != null) {
                            j.this.tj.xt();
                        }
                        str = strJ;
                    } else if (!av.cw()) {
                        String strJ2 = mi.j();
                        j jVar = j.this;
                        com.bytedance.msdk.up.m.j(jVar.r, jVar.m, 5, 1, jVar.tj() ? 1 : 0, strJ2);
                        return;
                    } else {
                        if (av.tl()) {
                            strJ = mi.j();
                        }
                        if (!j.this.ch()) {
                            j.this.tj.xt();
                        }
                        str = strJ;
                    }
                } else {
                    if (j.this.tj != null) {
                        j.this.tj.xt();
                    }
                    str = null;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (mi.j(j.this.r)) {
                    String strXt = mi.xt();
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                    str2 = strXt;
                } else {
                    str2 = null;
                    jCurrentTimeMillis = -1;
                }
                com.bytedance.msdk.core.xt.j.up(j.this.up);
                j jVar2 = j.this;
                com.bytedance.msdk.up.m.xt(jVar2.r, jVar2.m, jVar2.tj() ? 1 : 0, str2, jCurrentTimeMillis, str, j.this.r.gq());
            }

            @Override // com.bytedance.msdk.api.r.j.r.j
            public void j(@NonNull com.bytedance.msdk.api.j jVar) {
                String strXt;
                long jCurrentTimeMillis;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (mi.j(j.this.r)) {
                    strXt = mi.xt();
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                } else {
                    strXt = null;
                    jCurrentTimeMillis = -1;
                }
                j jVar2 = j.this;
                com.bytedance.msdk.up.m.j(jVar2.r, jVar2.m, jVar, 1, jVar2.tj() ? 1 : 0, strXt, jCurrentTimeMillis);
                j.this.j(jVar);
            }

            @Override // com.bytedance.msdk.api.r.j.r.j
            public void m() {
                if (!av.j()) {
                    j.this.s();
                    if (j.this.tj != null) {
                        j.this.tj.m();
                        return;
                    }
                    return;
                }
                com.bytedance.msdk.xt.cw cwVar = j.this.r;
                if (cwVar != null && MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                    if (!av.cw()) {
                        String strJ = mi.j();
                        j jVar = j.this;
                        com.bytedance.msdk.up.m.j(jVar.r, jVar.m, 3, 1, jVar.tj() ? 1 : 0, strJ);
                        return;
                    }
                    j jVar2 = j.this;
                    com.bytedance.msdk.up.m.j(jVar2.r, jVar2.m, 3, 0, jVar2.tj() ? 1 : 0, (String) null);
                }
                if (j.this.ch()) {
                    return;
                }
                j.this.s();
                if (j.this.tj != null) {
                    j.this.tj.m();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.r.j
            public void r() {
                if (!av.j()) {
                    j.this.s();
                    if (j.this.tj != null) {
                        j.this.tj.r();
                        return;
                    }
                    return;
                }
                com.bytedance.msdk.xt.cw cwVar = j.this.r;
                if (cwVar != null && MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                    if (!av.cw()) {
                        String strJ = mi.j();
                        j jVar = j.this;
                        com.bytedance.msdk.up.m.j(jVar.r, jVar.m, 1, 1, jVar.tj() ? 1 : 0, strJ);
                        return;
                    }
                    j jVar2 = j.this;
                    com.bytedance.msdk.up.m.j(jVar2.r, jVar2.m, 1, 0, jVar2.tj() ? 1 : 0, (String) null);
                }
                if (j.this.ch()) {
                    return;
                }
                j.this.s();
                if (j.this.tj != null) {
                    j.this.tj.r();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.r.j
            public void up() {
                String strXt;
                long jCurrentTimeMillis;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (mi.j(j.this.r)) {
                    strXt = mi.xt();
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                } else {
                    strXt = null;
                    jCurrentTimeMillis = -1;
                }
                j jVar = j.this;
                com.bytedance.msdk.up.m.j(jVar.r, jVar.m, (com.bytedance.msdk.api.j) null, 2, jVar.tj() ? 1 : 0, strXt, jCurrentTimeMillis);
                if (j.this.tj != null) {
                    j.this.tj.up();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.r.j
            public void j(@NonNull com.bytedance.msdk.api.cw.j jVar) {
                if (j.this.tj != null) {
                    com.bytedance.msdk.api.r.j.m.j jVar2 = j.this.tj;
                    j jVar3 = j.this;
                    jVar2.j(vl.j(jVar3.m, jVar, jVar3.r));
                }
            }
        };
        this.xt = new com.bytedance.msdk.j.xt.cw() { // from class: com.bytedance.msdk.cw.r.j.4
            @Override // com.bytedance.msdk.api.r.j.up.j
            public void cw() {
                j.this.v();
                j jVar = j.this;
                if (jVar.av) {
                    jVar.s();
                    if (j.this.tj != null) {
                        j.this.tj.cw();
                    }
                }
            }

            @Override // com.bytedance.msdk.api.r.j.up.j
            public void j() {
                String strXt;
                long jCurrentTimeMillis;
                j.this.f();
                if (j.this.tj != null) {
                    j.this.tj.j();
                }
                com.bytedance.msdk.core.tl.jy.j().ae(j.this.up);
                if (j.this.r != null) {
                    com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(j.this.up, "show_listen") + "adSlotId：" + j.this.r.qa() + "，广告类型：" + com.bytedance.msdk.xt.j.j(j.this.r.pz()));
                    com.bytedance.msdk.core.tl.qv qvVarJ = com.bytedance.msdk.core.tl.qv.j();
                    j jVar = j.this;
                    qvVarJ.xt(jVar.up, jVar.r.qa());
                }
                j jVar2 = j.this;
                jVar2.j(jVar2.cw);
                j jVar3 = j.this;
                jVar3.cw(jVar3.r);
                com.bytedance.msdk.xt.cw cwVar = j.this.r;
                if (cwVar != null) {
                    String strZz = cwVar.zz();
                    j jVar4 = j.this;
                    com.bytedance.msdk.core.cw.cw.j(strZz, jVar4.up, jVar4.r.qa());
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (mi.j(j.this.r)) {
                    strXt = mi.xt();
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                } else {
                    strXt = null;
                    jCurrentTimeMillis = -1;
                }
                j jVar5 = j.this;
                com.bytedance.msdk.up.m.j(jVar5.r, jVar5.m, jVar5.tj() ? 1 : 0, strXt, jCurrentTimeMillis, false);
                j jVar6 = j.this;
                com.bytedance.msdk.core.ae.cw.j(jVar6.up, jVar6.r);
            }

            @Override // com.bytedance.msdk.api.r.j.up.j
            public void r() {
                if (j.this.tj != null) {
                    j.this.tj.ae();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.up.j
            public void up() {
                if (j.this.tj != null) {
                    j.this.tj.tl();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.up.j
            public void xt() {
                String strXt;
                long jCurrentTimeMillis;
                j.this.x();
                if (j.this.tj != null) {
                    j.this.tj.xt();
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (mi.j(j.this.r)) {
                    strXt = mi.xt();
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                } else {
                    strXt = null;
                    jCurrentTimeMillis = -1;
                }
                j jVar = j.this;
                com.bytedance.msdk.xt.cw cwVar = jVar.r;
                com.bytedance.msdk.api.j.xt xtVar = jVar.m;
                boolean zTj = jVar.tj();
                boolean zGq = j.this.r.gq();
                com.bytedance.msdk.up.m.xt(cwVar, xtVar, zTj ? 1 : 0, strXt, jCurrentTimeMillis, zGq);
            }

            @Override // com.bytedance.msdk.api.r.j.up.j
            public void j(@NonNull com.bytedance.msdk.api.j jVar) {
                String strXt;
                long jCurrentTimeMillis;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (mi.j(j.this.r)) {
                    strXt = mi.xt();
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                } else {
                    strXt = null;
                    jCurrentTimeMillis = -1;
                }
                j jVar2 = j.this;
                com.bytedance.msdk.up.m.j(jVar2.r, jVar2.m, jVar, 1, jVar2.tj() ? 1 : 0, strXt, jCurrentTimeMillis);
                j.this.j(jVar);
            }
        };
    }

    private void xt(Activity activity, Object obj, String str) {
        super.j(activity, obj, str, new oq.j() { // from class: com.bytedance.msdk.cw.r.j.1
            @Override // com.bytedance.msdk.cw.r.oq.j
            public void j() {
                j.this.j(new com.bytedance.msdk.api.j(40052, com.bytedance.msdk.api.j.j(40052)));
            }
        });
    }

    @Override // com.bytedance.msdk.cw.r.xt, com.bytedance.msdk.cw.xt.j.j
    public void ae() {
        com.bytedance.msdk.api.r.j.m.xt xtVar = this.kt;
        if (xtVar != null) {
            xtVar.j();
        }
    }

    @Override // com.bytedance.msdk.cw.r.xt, com.bytedance.msdk.cw.xt.j.j
    public void tl() {
        com.bytedance.msdk.api.r.j.m.xt xtVar = this.kt;
        if (xtVar != null) {
            xtVar.xt();
        }
    }

    @Override // com.bytedance.msdk.cw.r.xt, com.bytedance.msdk.cw.xt.j.j
    public void xt(com.bytedance.msdk.api.j jVar) {
        com.bytedance.msdk.api.r.j.m.xt xtVar = this.kt;
        if (xtVar != null) {
            xtVar.j(jVar);
        }
    }

    public void j(com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.api.r.j.m.xt xtVar2) {
        super.xt(xtVar);
        this.m = xtVar;
        this.kt = xtVar2;
        this.g = this.j;
        g();
    }

    public void j(Activity activity) {
        j(activity, (Object) null, (String) null);
    }

    @Override // com.bytedance.msdk.cw.r.r
    public void j(Activity activity, Object obj, String str) {
        if (activity == null) {
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "activity can not be null !");
        } else {
            xt(activity, obj, str);
            j(this.r);
        }
    }

    public void j(com.bytedance.msdk.api.r.j.m.j jVar) {
        this.tj = jVar;
    }

    @Override // com.bytedance.msdk.cw.r.oq, com.bytedance.msdk.cw.r.xt
    public void j() {
        if (this.r == null) {
            com.bytedance.msdk.core.up.j.j.j().j(this.cw.kt(), this.up, this.m, mi(), this.r);
        }
        super.j();
        this.tj = null;
        this.kt = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final com.bytedance.msdk.api.j jVar) {
        com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.cw.r.j.2
            @Override // java.lang.Runnable
            public void run() {
                if (j.this.tj != null) {
                    j.this.tj.j(jVar);
                }
            }
        });
    }

    @Override // com.bytedance.msdk.cw.r.r, com.bytedance.msdk.cw.r.oq
    public void j(com.bytedance.msdk.xt.cw cwVar, Activity activity, Object obj, String str) {
        if (cwVar != null) {
            if (cwVar.rh() == 1) {
                this.g = this.xt;
            } else if (cwVar.rh() == 2) {
                this.g = this.j;
            }
        }
        super.j(cwVar, activity, obj, str);
    }
}
