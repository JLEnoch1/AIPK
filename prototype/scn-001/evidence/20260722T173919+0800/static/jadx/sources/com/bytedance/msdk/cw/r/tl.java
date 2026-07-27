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
        To view partially-correct add '--show-bad-code' argument
    */
    public void g_() {
        /*
            Method dump skipped, instruction units count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.msdk.cw.r.tl.g_():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    @Override // com.bytedance.msdk.api.r.j.r.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h_() {
        /*
            r10 = this;
            r10.x()
            boolean r0 = com.bytedance.msdk.tl.av.j()
            r1 = 0
            if (r0 == 0) goto L4d
            com.bytedance.msdk.xt.cw r0 = r10.r
            if (r0 == 0) goto L3d
            java.lang.String r2 = "pangle"
            java.lang.String r0 = r0.ff()
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L3d
            boolean r0 = com.bytedance.msdk.tl.av.cw()
            if (r0 != 0) goto L32
            java.lang.String r7 = com.bytedance.msdk.tl.mi.j()
            com.bytedance.msdk.xt.cw r2 = r10.r
            com.bytedance.msdk.api.j.xt r3 = r10.m
            r4 = 5
            r5 = 1
            boolean r6 = r10.tj()
            com.bytedance.msdk.up.m.j(r2, r3, r4, r5, r6, r7)
            return
        L32:
            boolean r0 = com.bytedance.msdk.tl.av.tl()
            if (r0 == 0) goto L3d
            java.lang.String r0 = com.bytedance.msdk.tl.mi.j()
            goto L3e
        L3d:
            r0 = r1
        L3e:
            boolean r2 = r10.ch()
            if (r2 != 0) goto L4b
            com.bytedance.msdk.api.r.j.r.j r2 = r10.xt
            if (r2 == 0) goto L4b
            r2.h_()
        L4b:
            r8 = r0
            goto L55
        L4d:
            com.bytedance.msdk.api.r.j.r.j r0 = r10.xt
            if (r0 == 0) goto L54
            r0.h_()
        L54:
            r8 = r1
        L55:
            long r2 = java.lang.System.currentTimeMillis()
            com.bytedance.msdk.xt.cw r0 = r10.r
            boolean r0 = com.bytedance.msdk.tl.mi.j(r0)
            if (r0 == 0) goto L6d
            java.lang.String r1 = com.bytedance.msdk.tl.mi.xt()
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r2
            r6 = r4
            r5 = r1
            goto L71
        L6d:
            r2 = -1
            r5 = r1
            r6 = r2
        L71:
            com.bytedance.msdk.api.j.xt r0 = r10.m
            java.lang.String r0 = r0.v()
            com.bytedance.msdk.core.xt.j.up(r0)
            com.bytedance.msdk.xt.cw r2 = r10.r
            com.bytedance.msdk.api.j.xt r3 = r10.m
            boolean r4 = r10.tj()
            com.bytedance.msdk.xt.cw r0 = r10.r
            boolean r9 = r0.gq()
            com.bytedance.msdk.up.m.xt(r2, r3, r4, r5, r6, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.msdk.cw.r.tl.h_():void");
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
