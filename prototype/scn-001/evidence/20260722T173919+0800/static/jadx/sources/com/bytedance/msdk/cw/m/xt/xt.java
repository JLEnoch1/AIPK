package com.bytedance.msdk.cw.m.xt;

import android.text.TextUtils;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.core.oq.tl;
import com.bytedance.msdk.j.up.m;
import com.bytedance.msdk.xt.cw;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements j {
    private boolean ae;
    private String cw;
    private int g;
    private oq j;
    private int m;
    private String r;
    private long tl = -1;
    private int up;
    private com.bytedance.msdk.cw.xt.xt.j xt;

    private xt() {
    }

    public int a() {
        oq oqVar = this.j;
        if (oqVar != null) {
            return oqVar.j();
        }
        return 0;
    }

    public int ae() {
        return this.up;
    }

    public String av() {
        oq oqVar = this.j;
        return oqVar != null ? oqVar.s() : "";
    }

    public int az() {
        oq oqVar = this.j;
        if (oqVar != null) {
            return oqVar.m();
        }
        return 0;
    }

    public String ch() {
        return (v() && la() != null) ? la().oq() : "";
    }

    public int cw() {
        return this.g;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0045 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int ed() {
        /*
            r7 = this;
            com.bytedance.msdk.core.oq.oq r0 = r7.j
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r0.m()
            com.bytedance.msdk.core.oq.oq r2 = r7.j
            int r2 = r2.jy()
            r3 = 20002(0x4e22, float:2.8029E-41)
            r4 = 20004(0x4e24, float:2.8032E-41)
            r5 = 20001(0x4e21, float:2.8027E-41)
            r6 = 20003(0x4e23, float:2.803E-41)
            switch(r2) {
                case 1: goto L44;
                case 2: goto L43;
                case 3: goto L40;
                case 4: goto L1b;
                case 5: goto L31;
                case 6: goto L1b;
                case 7: goto L26;
                case 8: goto L25;
                case 9: goto L24;
                case 10: goto L1c;
                default: goto L1b;
            }
        L1b:
            goto L45
        L1c:
            r2 = 1
            if (r0 != r2) goto L20
            return r4
        L20:
            r2 = 2
            if (r0 != r2) goto L45
            return r6
        L24:
            return r3
        L25:
            return r6
        L26:
            r1 = 6
            r2 = 20006(0x4e26, float:2.8034E-41)
            if (r0 != r1) goto L2c
            return r2
        L2c:
            r1 = 7
            if (r0 != r1) goto L30
            return r6
        L30:
            return r2
        L31:
            r1 = 4
            r2 = 20005(0x4e25, float:2.8033E-41)
            if (r0 != r1) goto L37
            return r2
        L37:
            r1 = 5
            if (r0 != r1) goto L3b
            return r3
        L3b:
            r1 = 3
            if (r0 != r1) goto L3f
            return r5
        L3f:
            return r2
        L40:
            r0 = 20007(0x4e27, float:2.8036E-41)
            return r0
        L43:
            return r4
        L44:
            return r5
        L45:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.msdk.cw.m.xt.xt.ed():int");
    }

    public String f() {
        oq oqVar = this.j;
        return oqVar != null ? oqVar.az() : "";
    }

    public void g() {
        m.j(new Runnable() { // from class: com.bytedance.msdk.cw.m.xt.xt.3
            @Override // java.lang.Runnable
            public void run() {
                if (xt.this.xt != null) {
                    xt.this.xt.j();
                }
            }
        });
    }

    public String gq() {
        oq oqVar = this.j;
        return oqVar != null ? oqVar.ws() : "";
    }

    public double h() {
        oq oqVar = this.j;
        if (oqVar != null) {
            return oqVar.f();
        }
        return 0.0d;
    }

    public String i() {
        return this.cw;
    }

    public String jy() {
        oq oqVar = this.j;
        return oqVar != null ? oqVar.az() : "";
    }

    public int kt() {
        oq oqVar = this.j;
        if (oqVar != null) {
            return oqVar.x();
        }
        return 0;
    }

    public double l() {
        oq oqVar;
        if (v() || j() || x() || (oqVar = this.j) == null) {
            return 0.0d;
        }
        return oqVar.v();
    }

    public tl la() {
        oq oqVar = this.j;
        if (oqVar != null) {
            return oqVar.l();
        }
        return null;
    }

    public int m() {
        return this.m;
    }

    public int mi() {
        oq oqVar = this.j;
        if (oqVar != null) {
            return oqVar.mi();
        }
        return 0;
    }

    public boolean oq() {
        oq oqVar = this.j;
        if (oqVar != null) {
            return oqVar.c();
        }
        return false;
    }

    public double p() {
        oq oqVar = this.j;
        if (oqVar != null) {
            return oqVar.tj();
        }
        return 0.0d;
    }

    public boolean qv() {
        oq oqVar = this.j;
        if (oqVar != null) {
            return TextUtils.equals(oqVar.az(), MediationConstant.ADN_PANGLE);
        }
        return false;
    }

    public long r() {
        return this.tl;
    }

    public int rn() {
        oq oqVar = this.j;
        if (oqVar != null) {
            return oqVar.g();
        }
        return 0;
    }

    public int s() {
        oq oqVar = this.j;
        if (oqVar != null) {
            return oqVar.jy();
        }
        return 0;
    }

    public int tj() {
        oq oqVar = this.j;
        if (oqVar != null) {
            return oqVar.ch();
        }
        return 0;
    }

    public oq tl() {
        return this.j;
    }

    public Object uf() {
        if (v() && la() != null) {
            return la().xt();
        }
        return null;
    }

    public boolean up() {
        return this.ae;
    }

    public boolean v() {
        oq oqVar = this.j;
        return oqVar != null && oqVar.mi() == 2;
    }

    public String vl() {
        oq oqVar = this.j;
        return oqVar != null ? oqVar.w() : "";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String w() {
        /*
            Method dump skipped, instruction units count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.msdk.cw.m.xt.xt.w():java.lang.String");
    }

    public String wq() {
        oq oqVar = this.j;
        return oqVar != null ? oqVar.ed() : "";
    }

    public int ws() {
        oq oqVar = this.j;
        if (oqVar != null) {
            return oqVar.oq();
        }
        return 0;
    }

    public boolean x() {
        oq oqVar = this.j;
        return oqVar != null && oqVar.mi() == 3;
    }

    public void xt(int i) {
        this.m = i;
    }

    public static xt j(oq oqVar, com.bytedance.msdk.cw.xt.xt.j jVar) {
        xt xtVar = new xt();
        xtVar.j = oqVar;
        xtVar.xt = jVar;
        return xtVar;
    }

    public void cw(int i) {
        this.up = i;
    }

    public void xt(String str) {
        this.r = str;
    }

    @Override // com.bytedance.msdk.cw.m.xt.j
    public String xt() {
        return this.r;
    }

    public void j(int i) {
        this.g = i;
    }

    public void j(long j) {
        this.tl = j;
    }

    public void j(boolean z) {
        this.ae = z;
    }

    public void j(final List<cw> list, final oq oqVar) {
        m.j(new Runnable() { // from class: com.bytedance.msdk.cw.m.xt.xt.1
            @Override // java.lang.Runnable
            public void run() {
                if (xt.this.xt != null) {
                    xt.this.xt.j(list, oqVar);
                }
            }
        });
    }

    public void j(final com.bytedance.msdk.api.j jVar, final oq oqVar) {
        m.j(new Runnable() { // from class: com.bytedance.msdk.cw.m.xt.xt.2
            @Override // java.lang.Runnable
            public void run() {
                if (xt.this.xt != null) {
                    xt.this.xt.j(jVar, oqVar);
                }
            }
        });
    }

    public void j(String str) {
        this.cw = str;
    }

    @Override // com.bytedance.msdk.cw.m.xt.j
    public boolean j() {
        oq oqVar = this.j;
        return oqVar != null && oqVar.mi() == 1;
    }
}
