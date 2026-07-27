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
    */
    public int ed() {
        oq oqVar = this.j;
        if (oqVar != null) {
            int iM = oqVar.m();
            switch (this.j.jy()) {
                case 1:
                    return 20001;
                case 2:
                    return 20004;
                case 3:
                    return 20007;
                case 4:
                case 6:
                default:
                    return 0;
                case 5:
                    if (iM == 4) {
                        return 20005;
                    }
                    if (iM == 5) {
                        return 20002;
                    }
                    return iM == 3 ? 20001 : 20005;
                case 7:
                    return (iM != 6 && iM == 7) ? 20003 : 20006;
                case 8:
                    return 20003;
                case 9:
                    return 20002;
                case 10:
                    if (iM == 1) {
                        return 20004;
                    }
                    if (iM == 2) {
                        return 20003;
                    }
                    break;
            }
        } else {
            return 0;
        }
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
    */
    public String w() {
        String str;
        oq oqVar = this.j;
        String str2 = "";
        if (oqVar == null) {
            return "";
        }
        String strAz = oqVar.az();
        strAz.hashCode();
        switch (strAz) {
            case "klevin":
                str = "com.bytedance.msdk.adapter.klevin.Klevin";
                break;
            case "pangle":
                str = "com.bytedance.msdk.adapter.pangle_csjm.Pangle";
                break;
            case "sigmob":
                str = "com.bytedance.msdk.adapter.sigmob.Sigmob";
                break;
            case "xiaomi":
                str = "com.bytedance.msdk.adapter.xiaomi.Xiaomi";
                break;
            case "ks":
                str = "com.bytedance.msdk.adapter.ks.Ks";
                break;
            case "gdt":
                str = "com.bytedance.msdk.adapter.gdt.Gdt";
                break;
            case "admob":
                str = "com.bytedance.msdk.adapter.admob.Admob";
                break;
            case "baidu":
                str = "com.bytedance.msdk.adapter.baidu.Baidu";
                break;
            case "unity":
                str = "com.bytedance.msdk.adapter.unity.Unity";
                break;
            case "mintegral":
                str = "com.bytedance.msdk.adapter.mintegral.Mintegral";
                break;
            default:
                str = "";
                break;
        }
        int iM = this.j.m();
        switch (this.j.jy()) {
            case 1:
                str2 = "BannerLoader";
                break;
            case 2:
                str2 = "InterstitialLoader";
                break;
            case 3:
                str2 = "SplashLoader";
                break;
            case 5:
                str2 = "NativeLoader";
                if (iM != 4) {
                    if (iM == 5) {
                        str2 = "DrawLoader";
                        break;
                    } else if (iM == 3) {
                    }
                }
                break;
            case 7:
                str2 = "RewardLoader";
                if (iM != 6 && iM == 7) {
                    str2 = "FullVideoLoader";
                }
                break;
            case 8:
                str2 = "FullVideoLoader";
                break;
            case 10:
                if (iM != 1) {
                    if (iM == 2) {
                        str2 = "FullVideoLoader";
                    }
                    break;
                }
                break;
        }
        return str + str2;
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
