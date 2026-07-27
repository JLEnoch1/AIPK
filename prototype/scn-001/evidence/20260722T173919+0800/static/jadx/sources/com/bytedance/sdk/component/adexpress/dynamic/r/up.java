package com.bytedance.sdk.component.adexpress.dynamic.r;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.r.xt;
import com.bytedance.sdk.component.adexpress.xt.jy;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    private com.bytedance.sdk.component.adexpress.dynamic.cw.tl cw;
    public com.bytedance.sdk.component.adexpress.dynamic.cw.xt j;
    private j r;
    protected xt xt;

    static class j {
        float cw;
        float j;
        float xt;

        j() {
        }
    }

    public up(double d, int i, double d2, String str, jy jyVar) {
        this.xt = new xt(d, i, d2, str, jyVar);
    }

    public void j(j jVar) {
        this.r = jVar;
    }

    public void j() {
        this.xt.j();
    }

    public void j(com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar, float f, float f2) {
        if (tlVar != null) {
            this.cw = tlVar;
        }
        com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar2 = this.cw;
        float fTl = tlVar2.tl();
        float fG = tlVar2.g();
        float f3 = TextUtils.equals(tlVar2.oq().up().a(), "fixed") ? fG : 65536.0f;
        this.xt.j();
        this.xt.cw(tlVar2, fTl, f3);
        xt.cw cwVarJ = this.xt.j(tlVar2);
        com.bytedance.sdk.component.adexpress.dynamic.cw.xt xtVar = new com.bytedance.sdk.component.adexpress.dynamic.cw.xt();
        xtVar.j = f;
        xtVar.xt = f2;
        if (cwVarJ != null) {
            fTl = cwVarJ.j;
        }
        xtVar.cw = fTl;
        if (cwVarJ != null) {
            fG = cwVarJ.xt;
        }
        xtVar.r = fG;
        xtVar.up = "root";
        xtVar.g = 1280.0f;
        xtVar.m = tlVar2;
        tlVar2.cw(f);
        xtVar.m.r(xtVar.xt);
        xtVar.m.up(xtVar.cw);
        xtVar.m.m(xtVar.r);
        com.bytedance.sdk.component.adexpress.dynamic.cw.xt xtVarJ = j(xtVar, 0.0f);
        this.j = xtVarJ;
        j(xtVarJ);
    }

    public void j(com.bytedance.sdk.component.adexpress.dynamic.cw.xt xtVar) {
        if (xtVar == null) {
            return;
        }
        xtVar.m.oq().getType();
        List<List<com.bytedance.sdk.component.adexpress.dynamic.cw.xt>> list = xtVar.ae;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (List<com.bytedance.sdk.component.adexpress.dynamic.cw.xt> list2 : list) {
            if (list2 != null && list2.size() > 0) {
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.cw.xt> it = list2.iterator();
                while (it.hasNext()) {
                    j(it.next());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0320  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.component.adexpress.dynamic.cw.xt j(com.bytedance.sdk.component.adexpress.dynamic.cw.xt r37, float r38) {
        /*
            Method dump skipped, instruction units count: 1009
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.r.up.j(com.bytedance.sdk.component.adexpress.dynamic.cw.xt, float):com.bytedance.sdk.component.adexpress.dynamic.cw.xt");
    }

    private com.bytedance.sdk.component.adexpress.dynamic.cw.g j(com.bytedance.sdk.component.adexpress.dynamic.cw.m mVar, xt.cw cwVar, xt.cw cwVar2) {
        float fLn = mVar.ln();
        float fIm = mVar.im();
        float fXp = mVar.xp();
        float fY = mVar.y();
        boolean zFf = mVar.ff();
        boolean zRy = mVar.ry();
        boolean zZz = mVar.zz();
        boolean zKc = mVar.kc();
        if (!zFf) {
            if (zRy) {
                float f = this.r.j;
                fLn = ((f != 0.0f ? Math.min(f, cwVar.j) : cwVar.j) - fXp) - cwVar2.j;
            } else {
                fLn = 0.0f;
            }
        }
        if (!zZz) {
            if (zKc) {
                float f2 = this.r.xt;
                if (f2 == 0.0f) {
                    f2 = cwVar.xt;
                }
                fIm = (f2 - fY) - cwVar2.xt;
            } else {
                fIm = 0.0f;
            }
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.cw.g(fLn, fIm);
    }

    private com.bytedance.sdk.component.adexpress.dynamic.cw.g j(com.bytedance.sdk.component.adexpress.dynamic.cw.xt xtVar, com.bytedance.sdk.component.adexpress.dynamic.cw.m mVar, float f, float f2) {
        float f3;
        float f4;
        float f5 = xtVar.j;
        float f6 = xtVar.xt;
        float fLn = mVar.ln();
        float fIm = mVar.im();
        float fXp = mVar.xp();
        float fY = mVar.y();
        boolean zFf = mVar.ff();
        boolean zRy = mVar.ry();
        boolean zZz = mVar.zz();
        boolean zKc = mVar.kc();
        String strK = mVar.k();
        float f7 = xtVar.cw;
        float f8 = xtVar.r;
        if (TextUtils.equals(strK, "0")) {
            if (zFf) {
                f5 = xtVar.j + fLn;
            } else if (zRy) {
                f5 = ((xtVar.j + f7) - fXp) - f;
            }
            if (zZz) {
                f4 = xtVar.xt;
                f6 = f4 + fIm;
            } else if (zKc) {
                f3 = xtVar.xt;
                f6 = ((f3 + f8) - fY) - f2;
            }
        } else if (TextUtils.equals(strK, "1")) {
            f5 = xtVar.j + ((f7 - f) / 2.0f);
            if (zZz) {
                f4 = xtVar.xt;
                f6 = f4 + fIm;
            } else if (zKc) {
                f3 = xtVar.xt;
                f6 = ((f3 + f8) - fY) - f2;
            }
        } else if (TextUtils.equals(strK, "2")) {
            f6 = xtVar.xt + ((f8 - f2) / 2.0f);
            if (zFf) {
                f5 = xtVar.j + fLn;
            } else if (zRy) {
                f5 = ((xtVar.j + f7) - fXp) - f;
            }
        } else if (TextUtils.equals(strK, "3")) {
            f5 = xtVar.j + ((f7 - f) / 2.0f);
            f6 = xtVar.xt + ((f8 - f2) / 2.0f);
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.cw.g(f5, f6);
    }
}
