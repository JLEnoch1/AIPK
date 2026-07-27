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
                To view partially-correct add '--show-bad-code' argument
            */
            public void g_() {
                /*
                    Method dump skipped, instruction units count: 353
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.msdk.cw.r.j.AnonymousClass3.g_():void");
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
            @Override // com.bytedance.msdk.api.r.j.r.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void h_() {
                /*
                    r10 = this;
                    com.bytedance.msdk.cw.r.j r0 = com.bytedance.msdk.cw.r.j.this
                    r0.x()
                    boolean r0 = com.bytedance.msdk.tl.av.j()
                    r1 = 0
                    if (r0 == 0) goto L5f
                    com.bytedance.msdk.cw.r.j r0 = com.bytedance.msdk.cw.r.j.this
                    com.bytedance.msdk.xt.cw r0 = r0.r
                    if (r0 == 0) goto L43
                    java.lang.String r2 = "pangle"
                    java.lang.String r0 = r0.ff()
                    boolean r0 = r2.equals(r0)
                    if (r0 == 0) goto L43
                    boolean r0 = com.bytedance.msdk.tl.av.cw()
                    if (r0 != 0) goto L38
                    java.lang.String r7 = com.bytedance.msdk.tl.mi.j()
                    com.bytedance.msdk.cw.r.j r0 = com.bytedance.msdk.cw.r.j.this
                    com.bytedance.msdk.xt.cw r2 = r0.r
                    com.bytedance.msdk.api.j.xt r3 = r0.m
                    r4 = 5
                    r5 = 1
                    boolean r6 = r0.tj()
                    com.bytedance.msdk.up.m.j(r2, r3, r4, r5, r6, r7)
                    return
                L38:
                    boolean r0 = com.bytedance.msdk.tl.av.tl()
                    if (r0 == 0) goto L43
                    java.lang.String r0 = com.bytedance.msdk.tl.mi.j()
                    goto L44
                L43:
                    r0 = r1
                L44:
                    com.bytedance.msdk.cw.r.j r2 = com.bytedance.msdk.cw.r.j.this
                    boolean r2 = r2.ch()
                    if (r2 != 0) goto L5d
                    com.bytedance.msdk.cw.r.j r2 = com.bytedance.msdk.cw.r.j.this
                    com.bytedance.msdk.api.r.j.m.j r2 = com.bytedance.msdk.cw.r.j.j(r2)
                    if (r2 == 0) goto L5d
                    com.bytedance.msdk.cw.r.j r2 = com.bytedance.msdk.cw.r.j.this
                    com.bytedance.msdk.api.r.j.m.j r2 = com.bytedance.msdk.cw.r.j.j(r2)
                    r2.xt()
                L5d:
                    r8 = r0
                    goto L71
                L5f:
                    com.bytedance.msdk.cw.r.j r0 = com.bytedance.msdk.cw.r.j.this
                    com.bytedance.msdk.api.r.j.m.j r0 = com.bytedance.msdk.cw.r.j.j(r0)
                    if (r0 == 0) goto L70
                    com.bytedance.msdk.cw.r.j r0 = com.bytedance.msdk.cw.r.j.this
                    com.bytedance.msdk.api.r.j.m.j r0 = com.bytedance.msdk.cw.r.j.j(r0)
                    r0.xt()
                L70:
                    r8 = r1
                L71:
                    long r2 = java.lang.System.currentTimeMillis()
                    com.bytedance.msdk.cw.r.j r0 = com.bytedance.msdk.cw.r.j.this
                    com.bytedance.msdk.xt.cw r0 = r0.r
                    boolean r0 = com.bytedance.msdk.tl.mi.j(r0)
                    if (r0 == 0) goto L8b
                    java.lang.String r1 = com.bytedance.msdk.tl.mi.xt()
                    long r4 = java.lang.System.currentTimeMillis()
                    long r4 = r4 - r2
                    r6 = r4
                    r5 = r1
                    goto L8f
                L8b:
                    r2 = -1
                    r5 = r1
                    r6 = r2
                L8f:
                    com.bytedance.msdk.cw.r.j r0 = com.bytedance.msdk.cw.r.j.this
                    java.lang.String r0 = r0.up
                    com.bytedance.msdk.core.xt.j.up(r0)
                    com.bytedance.msdk.cw.r.j r0 = com.bytedance.msdk.cw.r.j.this
                    com.bytedance.msdk.xt.cw r2 = r0.r
                    com.bytedance.msdk.api.j.xt r3 = r0.m
                    boolean r4 = r0.tj()
                    com.bytedance.msdk.cw.r.j r0 = com.bytedance.msdk.cw.r.j.this
                    com.bytedance.msdk.xt.cw r0 = r0.r
                    boolean r9 = r0.gq()
                    com.bytedance.msdk.up.m.xt(r2, r3, r4, r5, r6, r8, r9)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.msdk.cw.r.j.AnonymousClass3.h_():void");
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
