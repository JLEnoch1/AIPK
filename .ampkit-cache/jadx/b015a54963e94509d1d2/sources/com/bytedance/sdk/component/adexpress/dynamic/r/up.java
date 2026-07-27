package com.bytedance.sdk.component.adexpress.dynamic.r;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.r.xt;
import com.bytedance.sdk.component.adexpress.xt.jy;
import java.util.ArrayList;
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
    */
    public com.bytedance.sdk.component.adexpress.dynamic.cw.xt j(com.bytedance.sdk.component.adexpress.dynamic.cw.xt xtVar, float f) {
        float fJ;
        float fJ2;
        float f2;
        float f3;
        com.bytedance.sdk.component.adexpress.dynamic.cw.m mVar;
        float fJ3;
        float fJ4;
        float f4;
        List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> list;
        float f5;
        com.bytedance.sdk.component.adexpress.dynamic.cw.xt xtVar2;
        com.bytedance.sdk.component.adexpress.dynamic.cw.g gVarJ;
        float f6;
        com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar;
        com.bytedance.sdk.component.adexpress.dynamic.cw.g gVarJ2;
        float f7;
        com.bytedance.sdk.component.adexpress.dynamic.cw.g gVar;
        xt.cw cwVarJ;
        xt.cw cwVarJ2;
        com.bytedance.sdk.component.adexpress.dynamic.cw.xt xtVar3 = xtVar;
        com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar2 = xtVar3.m;
        if (tlVar2 == null) {
            return xtVar3;
        }
        tlVar2.tj();
        List<List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl>> listI = tlVar2.i();
        if (listI == null || listI.size() <= 0) {
            return xtVar3;
        }
        com.bytedance.sdk.component.adexpress.dynamic.cw.m mVarUp = tlVar2.oq().up();
        float fI = mVarUp.i();
        float fAv = mVarUp.av();
        float fWs = mVarUp.ws();
        float fAz = mVarUp.az();
        float fVl = mVarUp.vl();
        String strN = mVarUp.n();
        String strNd = mVarUp.nd();
        float f8 = xtVar3.j + fAz;
        float f9 = xtVar3.xt + fI;
        float f10 = fVl * 2.0f;
        float f11 = ((xtVar3.cw - fAz) - fAv) - f10;
        float f12 = ((xtVar3.r - fI) - fWs) - f10;
        com.bytedance.sdk.component.adexpress.dynamic.cw.g gVar2 = new com.bytedance.sdk.component.adexpress.dynamic.cw.g(f8, f9);
        if (xtVar3.ae == null) {
            xtVar3.ae = new ArrayList();
        }
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl>> it = listI.iterator();
        float f13 = 0.0f;
        while (it.hasNext()) {
            xt.cw cwVarJ3 = this.xt.j(it.next());
            if (cwVarJ3 != null) {
                f13 += cwVarJ3.xt;
            }
        }
        String str = "space-between";
        String str2 = "space-around";
        if (f13 >= f12) {
            fJ = 0.0f;
            fJ2 = 0.0f;
        } else {
            if (TextUtils.equals(strNd, "center")) {
                fJ = (f12 - f13) / 2.0f;
            } else if (TextUtils.equals(strNd, "flex-end")) {
                fJ = f12 - f13;
            } else if (TextUtils.equals(strNd, "space-around")) {
                fJ = oq.j((f12 - f13) / (listI.size() + 1));
                fJ2 = fJ;
            } else {
                if (TextUtils.equals(strNd, "space-between") && listI.size() > 1) {
                    fJ2 = oq.j((f12 - f13) / (listI.size() - 1));
                    fJ = 0.0f;
                }
                fJ = 0.0f;
            }
            fJ2 = 0.0f;
        }
        gVar2.xt += fJ;
        float f14 = f;
        int i = 0;
        while (i < listI.size()) {
            List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> list2 = listI.get(i);
            int i2 = i + 1;
            List<List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl>> list3 = listI;
            if (i2 >= xtVar3.ae.size()) {
                int size = (i2 - xtVar3.ae.size()) + 1;
                f3 = f14;
                int i3 = 0;
                while (i3 < size) {
                    xtVar3.ae.add(new ArrayList());
                    i3++;
                    size = size;
                    fJ2 = fJ2;
                }
                f2 = fJ2;
            } else {
                f2 = fJ2;
                f3 = f14;
            }
            Iterator<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> it2 = list2.iterator();
            float f15 = 0.0f;
            while (true) {
                mVar = mVarUp;
                if (!it2.hasNext()) {
                    break;
                }
                com.bytedance.sdk.component.adexpress.dynamic.cw.tl next = it2.next();
                com.bytedance.sdk.component.adexpress.dynamic.cw.m mVarUp2 = next.oq().up();
                String strL = mVarUp2.l();
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> it3 = it2;
                int iXq = mVarUp2.xq();
                if (!TextUtils.equals(strL, "flex") && iXq != 1 && iXq != 2 && (cwVarJ2 = this.xt.j(next)) != null) {
                    f15 += cwVarJ2.j;
                }
                mVarUp = mVar;
                it2 = it3;
            }
            float fMax = Math.max(f11 - f15, 0.0f);
            Iterator<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> it4 = list2.iterator();
            float f16 = 0.0f;
            while (it4.hasNext()) {
                com.bytedance.sdk.component.adexpress.dynamic.cw.tl next2 = it4.next();
                com.bytedance.sdk.component.adexpress.dynamic.cw.m mVarUp3 = next2.oq().up();
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> it5 = it4;
                if (mVarUp3.xq() != 1 && mVarUp3.xq() != 2 && (cwVarJ = this.xt.j(next2)) != null) {
                    f16 += cwVarJ.j;
                }
                it4 = it5;
            }
            if (f16 >= f11) {
                fJ3 = 0.0f;
                fJ4 = 0.0f;
            } else {
                if (TextUtils.equals(strN, "center")) {
                    fJ3 = (f11 - f16) / 2.0f;
                } else if (TextUtils.equals(strN, "flex-end")) {
                    fJ3 = f11 - f16;
                } else if (TextUtils.equals(strN, str2)) {
                    fJ3 = oq.j((f11 - f16) / (list2.size() + 1));
                    fJ4 = fJ3;
                } else {
                    if (TextUtils.equals(strN, str) && list2.size() > 1) {
                        fJ4 = oq.j((f11 - f16) / (list2.size() - 1.0f));
                        fJ3 = 0.0f;
                    }
                    fJ3 = 0.0f;
                }
                fJ4 = 0.0f;
            }
            gVar2.j += fJ3;
            Iterator<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> it6 = list2.iterator();
            float fMax2 = 0.0f;
            while (it6.hasNext()) {
                com.bytedance.sdk.component.adexpress.dynamic.cw.tl next3 = it6.next();
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> it7 = it6;
                float f17 = this.xt.j(next3) != null ? this.xt.j(next3).xt : 0.0f;
                com.bytedance.sdk.component.adexpress.dynamic.cw.m mVarUp4 = next3.oq().up();
                String str3 = str;
                fMax2 = Math.max(fMax2, (mVarUp4.xq() == 1 || mVarUp4.xq() == 2) ? 0.0f : f17);
                it6 = it7;
                str = str3;
            }
            String str4 = str;
            Iterator<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> it8 = list2.iterator();
            f14 = f3;
            while (it8.hasNext()) {
                com.bytedance.sdk.component.adexpress.dynamic.cw.tl next4 = it8.next();
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> it9 = it8;
                xt.cw cwVarJ4 = this.xt.j(next4);
                String str5 = str2;
                com.bytedance.sdk.component.adexpress.dynamic.cw.m mVarUp5 = next4.oq().up();
                String str6 = strN;
                float fHh = mVarUp5.hh();
                float f18 = f14;
                float fB = mVarUp5.b();
                float f19 = f11;
                float fZ = mVarUp5.z();
                float f20 = fJ4;
                float fHl = mVarUp5.hl();
                com.bytedance.sdk.component.adexpress.dynamic.cw.g gVar3 = gVar2;
                float f21 = cwVarJ4 == null ? 0.0f : cwVarJ4.j;
                if (cwVarJ4 == null) {
                    list = list2;
                    f4 = 0.0f;
                } else {
                    f4 = cwVarJ4.xt;
                    list = list2;
                }
                com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar3 = tlVar2;
                float f22 = TextUtils.equals(tlVar2.cw(), "root") ? i2 : f18;
                int i4 = i2;
                if (mVarUp5.xq() == 1) {
                    f5 = f22;
                    xtVar2 = xtVar;
                    gVarJ = j(xtVar2, mVarUp5, (f21 - fB) - fHl, (f4 - fHh) - fZ);
                } else {
                    f5 = f22;
                    xtVar2 = xtVar;
                    gVarJ = gVar3;
                }
                com.bytedance.sdk.component.adexpress.dynamic.cw.g gVar4 = gVarJ;
                if (mVarUp5.xq() == 2) {
                    f6 = fMax;
                    tlVar = next4;
                    gVarJ2 = j(mVarUp5, this.xt.j(this.cw), new xt.cw((f21 - fB) - fHl, (f4 - fHh) - fZ));
                } else {
                    f6 = fMax;
                    tlVar = next4;
                    gVarJ2 = gVar4;
                }
                String strNt = mVar.nt();
                if (fMax2 <= f4 || TextUtils.equals(strNt, "flex-start")) {
                    f7 = 0.0f;
                } else {
                    strNt.hashCode();
                    if (strNt.equals("center")) {
                        f7 = (fMax2 - f4) / 2.0f;
                    } else if (strNt.equals("flex-end")) {
                        f7 = fMax2 - f4;
                    }
                }
                com.bytedance.sdk.component.adexpress.dynamic.cw.xt xtVar4 = new com.bytedance.sdk.component.adexpress.dynamic.cw.xt();
                xtVar4.j = gVarJ2.j + fHl;
                xtVar4.xt = gVarJ2.xt + fHh + f7;
                xtVar4.cw = (f21 - fB) - fHl;
                xtVar4.r = (f4 - fHh) - fZ;
                xtVar4.up = xtVar2.up + "." + tlVar.cw();
                xtVar4.tl = xtVar2;
                com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar4 = tlVar;
                xtVar4.m = tlVar4;
                fMax = f6;
                xtVar4.g = fMax;
                List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> list4 = list;
                xtVar4.oq = list4;
                tlVar4.cw(xtVar4.j);
                xtVar4.m.r(xtVar4.xt);
                xtVar4.m.up(xtVar4.cw);
                xtVar4.m.m(xtVar4.r);
                float f23 = f5;
                xtVar2.ae.get(i4).add(j(xtVar4, f23));
                if (mVarUp5.xq() == 1) {
                    gVar = gVar3;
                } else if (mVarUp5.xq() != 2) {
                    gVar = gVar3;
                    gVar.j += f21 + f20;
                } else {
                    gVar = gVar3;
                }
                list2 = list4;
                f14 = f23;
                gVar2 = gVar;
                i2 = i4;
                strN = str6;
                str2 = str5;
                f11 = f19;
                fJ4 = f20;
                tlVar2 = tlVar3;
                it8 = it9;
            }
            com.bytedance.sdk.component.adexpress.dynamic.cw.g gVar5 = gVar2;
            gVar5.j = f8;
            gVar5.xt += fMax2 + f2;
            xtVar3 = xtVar;
            i = i2;
            strN = strN;
            listI = list3;
            mVarUp = mVar;
            fJ2 = f2;
            str = str4;
            tlVar2 = tlVar2;
        }
        return xtVar3;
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
