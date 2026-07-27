package com.bytedance.sdk.component.adexpress.dynamic.cw;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.beizi.fusion.widget.ScrollClickView;
import com.bytedance.sdk.component.adexpress.dynamic.r.qv;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes2.dex */
public class ae {
    private String ae;
    public String cw;
    public int j;
    private up m;
    public JSONObject r;
    private m up;
    public String xt;

    public ae(up upVar) {
        this.m = upVar;
        this.j = upVar.j();
        this.xt = upVar.xt();
        this.cw = upVar.cw();
        this.r = upVar.up().rr();
        this.ae = upVar.r();
        if (com.bytedance.sdk.component.adexpress.r.xt() == 1) {
            this.up = upVar.ae();
        } else {
            this.up = upVar.up();
        }
        if (com.bytedance.sdk.component.adexpress.r.j()) {
            this.up = upVar.up();
        }
    }

    private boolean ki() {
        if (com.bytedance.sdk.component.adexpress.r.j()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.xt) && this.xt.contains("adx:")) || qv.xt();
    }

    private boolean ri() {
        return (com.bytedance.sdk.component.adexpress.r.j() && (this.m.getType().contains("logo-union") || this.m.getType().contains("logounion") || this.m.getType().contains("logoad"))) || "logo-union".equals(this.m.getType()) || "logounion".equals(this.m.getType()) || "logoad".equals(this.m.getType());
    }

    public int a() {
        String strC = this.up.c();
        if ("skip-with-time-skip-btn".equals(this.m.getType()) || "skip".equals(this.m.getType()) || TextUtils.equals("skip-with-countdowns-skip-btn", this.m.getType())) {
            return 6;
        }
        if (!"skip-with-time-countdown".equals(this.m.getType()) && !"skip-with-time".equals(this.m.getType())) {
            if (this.j == 10 && TextUtils.equals(this.up.gx(), AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK)) {
                return 5;
            }
            if (ri() && ki()) {
                return 0;
            }
            if (ri()) {
                return 7;
            }
            if ("feedback-dislike".equals(this.m.getType())) {
                return 3;
            }
            if (!TextUtils.isEmpty(strC) && !strC.equals("none")) {
                if (strC.equals("video") || (this.m.j() == 7 && TextUtils.equals(strC, "normal"))) {
                    return (com.bytedance.sdk.component.adexpress.r.j() && this.m.up() != null && this.m.up().gr()) ? 11 : 4;
                }
                if (strC.equals("normal")) {
                    return 1;
                }
                return (strC.equals("creative") || "slide".equals(this.up.gx())) ? 2 : 0;
            }
        }
        return 0;
    }

    public int ae() {
        return j(this.up.f());
    }

    public int aq() {
        return this.up.yl();
    }

    public int av() {
        return j(this.up.s());
    }

    public float az() {
        return this.up.qv();
    }

    public int b() {
        return this.up.ki();
    }

    public boolean c() {
        return this.up.pz();
    }

    public String ch() {
        return this.up.jl();
    }

    public int cw() {
        return (int) this.up.az();
    }

    public boolean e() {
        return this.up.ll();
    }

    public String ed() {
        return this.up.gx();
    }

    public boolean f() {
        return this.up.rh();
    }

    public int ff() {
        return this.up.gq();
    }

    public int g() {
        int iTl = tl();
        if (iTl == 4) {
            return 17;
        }
        return iTl == 3 ? GravityCompat.END : GravityCompat.START;
    }

    public int gq() {
        return this.up.up();
    }

    public int gx() {
        return this.up.wf();
    }

    public int h() {
        return this.up.cw();
    }

    public int hh() {
        return this.up.d();
    }

    public int hl() {
        return this.up.qo();
    }

    public float i() {
        return this.up.vl();
    }

    public String im() {
        return this.up.ch();
    }

    public int j() {
        return (int) this.up.ws();
    }

    public double jy() {
        if (this.j == 11) {
            try {
                return !com.bytedance.sdk.component.adexpress.r.j() ? (int) r0 : Double.parseDouble(this.xt);
            } catch (NumberFormatException unused) {
            }
        }
        return -1.0d;
    }

    public String k() {
        return this.up.h();
    }

    public double kc() {
        return this.up.uf();
    }

    public boolean kt() {
        return this.up.tk();
    }

    public int l() {
        return j(this.up.v());
    }

    public int la() {
        return this.up.xt();
    }

    public int ln() {
        return this.up.ik();
    }

    public String m() {
        return this.j == 0 ? !TextUtils.isEmpty(this.xt) ? this.xt : this.r.optString(com.bytedance.sdk.component.adexpress.r.tl.r(com.bytedance.sdk.component.adexpress.r.getContext())) : "";
    }

    public int mi() {
        return this.up.fx();
    }

    public int n() {
        return this.up.qa();
    }

    public String nd() {
        return this.up.ed();
    }

    public List<String> nt() {
        return this.up.o();
    }

    public int ol() {
        return this.up.ae();
    }

    public String oq() {
        int i = this.j;
        return (i == 2 || i == 13) ? this.xt : "";
    }

    public double p() {
        return this.up.tl();
    }

    public boolean pz() {
        return this.up.uq();
    }

    public String q() {
        return this.up.p();
    }

    public int qa() {
        return this.up.u();
    }

    public String qb() {
        return this.up.oy();
    }

    public String qv() {
        int i = this.j;
        return (i == 1 || i == 29) ? this.xt : "";
    }

    public int r() {
        return (int) this.up.av();
    }

    public boolean rh() {
        return this.up.wo();
    }

    public int rn() {
        return this.up.r();
    }

    public String rr() {
        return this.up.zs();
    }

    public int ry() {
        return this.up.rn();
    }

    public long s() {
        return this.up.ig();
    }

    public boolean sm() {
        return this.up.jy();
    }

    public String st() {
        return this.up.t();
    }

    public String tj() {
        return this.up.x();
    }

    public int tl() {
        String strTj = this.up.tj();
        if (ScrollClickView.DIR_LEFT.equals(strTj)) {
            return 17;
        }
        if ("center".equals(strTj)) {
            return 4;
        }
        return ScrollClickView.DIR_RIGHT.equals(strTj) ? 3 : 2;
    }

    public boolean uc() {
        return this.up.el();
    }

    public String uf() {
        return this.up.oq();
    }

    public float up() {
        return this.up.w();
    }

    public int v() {
        return this.up.ol();
    }

    public String vl() {
        return this.ae;
    }

    public int w() {
        return this.up.wi();
    }

    public int wf() {
        return this.up.ka();
    }

    public int wq() {
        return this.up.g();
    }

    public double ws() {
        return this.up.mi();
    }

    public String x() {
        return this.up.c();
    }

    public boolean xp() {
        return this.up.ll();
    }

    public boolean xq() {
        return this.up.la();
    }

    public int xt() {
        return (int) this.up.i();
    }

    public String y() {
        return this.j == 29 ? this.cw : "";
    }

    public String ya() {
        return this.up.ov();
    }

    public int z() {
        return this.up.et();
    }

    public double zz() {
        return this.up.wq();
    }

    public static float[] xt(String str) {
        String[] strArrSplit = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        return (strArrSplit == null || strArrSplit.length != 4) ? new float[]{0.0f, 0.0f, 0.0f, 0.0f} : new float[]{Float.parseFloat(strArrSplit[0]), Float.parseFloat(strArrSplit[1]), Float.parseFloat(strArrSplit[2]), Float.parseFloat(strArrSplit[3])};
    }

    public void j(float f) {
        this.up.j(f);
    }

    public static int j(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str)) {
            return ViewCompat.MEASURED_STATE_MASK;
        }
        if (str.equals("transparent")) {
            return 0;
        }
        if (str.charAt(0) == '#' && str.length() == 7) {
            return Color.parseColor(str);
        }
        if (str.charAt(0) == '#' && str.length() == 9) {
            return Color.parseColor(str);
        }
        if (str.startsWith("rgba") && (strArrSplit = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(Constants.ACCEPT_TIME_SEPARATOR_SP)) != null) {
            try {
                if (strArrSplit.length == 4) {
                    return (((int) ((Float.parseFloat(strArrSplit[3]) * 255.0f) + 0.5f)) << 24) | (((int) Float.parseFloat(strArrSplit[0])) << 16) | (((int) Float.parseFloat(strArrSplit[1])) << 8) | ((int) Float.parseFloat(strArrSplit[2])) | 0;
                }
            } catch (NumberFormatException unused) {
                return 0;
            }
        }
        return ViewCompat.MEASURED_STATE_MASK;
    }

    public boolean j(int i) {
        up upVar = this.m;
        if (upVar == null) {
            return false;
        }
        if (i == 1) {
            this.up = upVar.ae();
        } else {
            this.up = upVar.up();
        }
        return this.up != null;
    }
}
