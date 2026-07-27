package com.bytedance.adsdk.ugeno.widget.text;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.beizi.fusion.widget.ScrollClickView;
import com.bytedance.adsdk.ugeno.m.tl;
import com.bytedance.adsdk.ugeno.xt.cw;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends cw<UGTextView> {
    private int d;
    private boolean et;
    private float fx;
    private int gr;
    protected String j;
    protected int ll;
    private float na;

    @Deprecated
    private float nu;
    private float om;

    @Deprecated
    private float ov;
    private float oy;
    private int px;
    private int qe;
    private float qg;
    private float rs;
    private TextUtils.TruncateAt tk;

    @Deprecated
    private TextUtils.TruncateAt wi;
    private int xw;
    private int yl;
    private float zs;

    public xt(Context context) {
        super(context);
        this.ll = ViewCompat.MEASURED_STATE_MASK;
        this.oy = 12.0f;
        this.qe = Integer.MAX_VALUE;
        this.xw = GravityCompat.START;
        this.tk = TextUtils.TruncateAt.END;
        this.fx = -1.0f;
        this.na = 400.0f;
    }

    private int av(String str) {
        str.hashCode();
        switch (str) {
            case "underline":
                return 8;
            case "strikethrough":
                return 16;
            case "none":
            default:
                return Integer.MAX_VALUE;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private int az(String str) {
        str.hashCode();
        byte b2 = -1;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    b2 = 0;
                }
                break;
            case -348726240:
                if (str.equals("center_vertical")) {
                    b2 = 1;
                }
                break;
            case 3317767:
                if (str.equals(ScrollClickView.DIR_LEFT)) {
                    b2 = 2;
                }
                break;
            case 108511772:
                if (str.equals(ScrollClickView.DIR_RIGHT)) {
                    b2 = 3;
                }
                break;
            case 1063616078:
                if (str.equals("center_horizontal")) {
                    b2 = 4;
                }
                break;
        }
        switch (b2) {
            case 0:
                return 17;
            case 1:
                return 16;
            case 2:
            default:
                return 3;
            case 3:
                return 5;
            case 4:
                return 1;
        }
    }

    private TextUtils.TruncateAt jy(String str) {
        if (TextUtils.equals(str, "none")) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }

    private void qb() {
        float f = this.fx;
        if (f <= 3.0f) {
            ((UGTextView) this.up).setLineSpacing(0.0f, f);
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            int iRound = Math.round(tl.j(this.xt, (f - (this.oy * 1.2f)) / 2.0f));
            int paddingTop = ((UGTextView) this.up).getPaddingTop() + iRound;
            int paddingBottom = ((UGTextView) this.up).getPaddingBottom() + iRound;
            T t = this.up;
            ((UGTextView) t).setPadding(((UGTextView) t).getPaddingLeft(), paddingTop, ((UGTextView) this.up).getPaddingRight(), paddingBottom);
            ((UGTextView) this.up).setLineHeight(Math.round(tl.j(this.xt, this.fx)));
        }
    }

    private void tl() {
        ((UGTextView) this.up).setLineSpacing(0.0f, this.fx);
    }

    private TextUtils.TruncateAt vl(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                this.wi = TextUtils.TruncateAt.MIDDLE;
                break;
            case "end":
                this.wi = TextUtils.TruncateAt.END;
                break;
            case "start":
                this.wi = TextUtils.TruncateAt.START;
                break;
            default:
                this.wi = null;
                break;
        }
        return this.wi;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int ws(java.lang.String r6) {
        /*
            r5 = this;
            int r0 = r6.hashCode()
            r1 = -1178781136(0xffffffffb9bd3a30, float:-3.6092242E-4)
            r2 = 0
            r3 = 2
            r4 = 1
            if (r0 == r1) goto L2b
            r1 = -1039745817(0xffffffffc206bce7, float:-33.684475)
            if (r0 == r1) goto L21
            r1 = 3029637(0x2e3a85, float:4.245426E-39)
            if (r0 == r1) goto L17
            goto L35
        L17:
            java.lang.String r0 = "bold"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L35
            r6 = 0
            goto L36
        L21:
            java.lang.String r0 = "normal"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L35
            r6 = 2
            goto L36
        L2b:
            java.lang.String r0 = "italic"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L35
            r6 = 1
            goto L36
        L35:
            r6 = -1
        L36:
            if (r6 == 0) goto L3d
            if (r6 == r4) goto L3b
            goto L3e
        L3b:
            r2 = 2
            goto L3e
        L3d:
            r2 = 1
        L3e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.widget.text.xt.ws(java.lang.String):int");
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    /* JADX INFO: renamed from: ae, reason: merged with bridge method [inline-methods] */
    public UGTextView j() {
        UGTextView uGTextView = new UGTextView(this.xt);
        uGTextView.j(this);
        return uGTextView;
    }

    public void m(int i) {
        this.d = i;
        if (i == Integer.MAX_VALUE) {
            return;
        }
        ((UGTextView) this.up).setPaintFlags(i);
    }

    public void qv(String str) {
        this.j = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.equals("null", str)) {
            this.j = "";
        }
        ((UGTextView) this.up).setText(this.j);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
        if (TextUtils.equals("null", this.j)) {
            this.j = "";
        }
        qv(this.j);
        ((UGTextView) this.up).setTextSize(1, this.oy);
        ((UGTextView) this.up).setTextColor(this.ll);
        ((UGTextView) this.up).setLines(this.px);
        ((UGTextView) this.up).setMaxLines(this.qe);
        ((UGTextView) this.up).setGravity(this.xw);
        ((UGTextView) this.up).setIncludeFontPadding(false);
        m(this.d);
        if (p()) {
            j(this.tk);
        } else {
            j(this.wi);
        }
        if (this.fx > 0.0f) {
            if (p()) {
                qb();
            } else {
                tl();
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 23) {
            ((UGTextView) this.up).setBreakStrategy(0);
        }
        if (!p()) {
            ((UGTextView) this.up).setShadowLayer(this.qg, this.ov, this.nu, this.gr);
        } else if (this.et) {
            if (this.qg <= 0.0f) {
                this.qg = 1.0E-5f;
            }
            ((UGTextView) this.up).setShadowLayer(this.qg, this.om, this.zs, this.gr);
        }
        int i2 = this.yl;
        if (i2 == 1) {
            ((UGTextView) this.up).setTypeface(Typeface.DEFAULT, i2);
        } else if (i >= 28) {
            ((UGTextView) this.up).setTypeface(Typeface.create(Typeface.DEFAULT, (int) this.na, i2 == 2));
        } else if (this.na >= 500.0f) {
            ((UGTextView) this.up).setTypeface(Typeface.DEFAULT, 1);
        }
        if (tl.j(this.xt, this.oy) > 0.0f) {
            ((UGTextView) this.up).setLetterSpacing(this.rs / tl.j(this.xt, this.oy));
        }
    }

    public void j(TextUtils.TruncateAt truncateAt) {
        if (truncateAt == null) {
            return;
        }
        ((UGTextView) this.up).setEllipsize(truncateAt);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.j(str, str2);
        str.hashCode();
        byte b2 = -1;
        switch (str.hashCode()) {
            case -1621067310:
                if (str.equals("shadowRadius")) {
                    b2 = 0;
                }
                break;
            case -1589741021:
                if (str.equals("shadowColor")) {
                    b2 = 1;
                }
                break;
            case -1230714651:
                if (str.equals("shadowOffsetX")) {
                    b2 = 2;
                }
                break;
            case -1230714650:
                if (str.equals("shadowOffsetY")) {
                    b2 = 3;
                }
                break;
            case -1065511464:
                if (str.equals("textAlign")) {
                    b2 = 4;
                }
                break;
            case -1063571914:
                if (str.equals("textColor")) {
                    b2 = 5;
                }
                break;
            case -1048634236:
                if (str.equals("textStyle")) {
                    b2 = 6;
                }
                break;
            case -1021145689:
                if (str.equals("shadowBlur")) {
                    b2 = 7;
                }
                break;
            case -1003668786:
                if (str.equals("textSize")) {
                    b2 = 8;
                }
                break;
            case -879295043:
                if (str.equals("textDecoration")) {
                    b2 = 9;
                }
                break;
            case -756368940:
                if (str.equals("shadowDx")) {
                    b2 = 10;
                }
                break;
            case -756368939:
                if (str.equals("shadowDy")) {
                    b2 = 11;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    b2 = 12;
                }
                break;
            case -515807685:
                if (str.equals("lineHeight")) {
                    b2 = ei.k;
                }
                break;
            case 3556653:
                if (str.equals("text")) {
                    b2 = ei.l;
                }
                break;
            case 102977279:
                if (str.equals("lines")) {
                    b2 = ei.m;
                }
                break;
            case 188702929:
                if (str.equals("ellipsis")) {
                    b2 = 16;
                }
                break;
            case 390232059:
                if (str.equals("maxLines")) {
                    b2 = 17;
                }
                break;
            case 1554823821:
                if (str.equals("ellipsize")) {
                    b2 = 18;
                }
                break;
            case 2111078717:
                if (str.equals("letterSpacing")) {
                    b2 = 19;
                }
                break;
        }
        switch (b2) {
            case 0:
            case 7:
                this.qg = com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f);
                break;
            case 1:
                this.gr = com.bytedance.adsdk.ugeno.m.j.j(str2);
                this.et = true;
                break;
            case 2:
                this.om = tl.j(this.xt, com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f));
                break;
            case 3:
                this.zs = tl.j(this.xt, com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f));
                break;
            case 4:
                this.xw = az(str2);
                break;
            case 5:
                this.ll = com.bytedance.adsdk.ugeno.m.j.j(str2);
                break;
            case 6:
                this.yl = ws(str2);
                break;
            case 8:
                this.oy = com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f);
                break;
            case 9:
                this.d = av(str2);
                break;
            case 10:
                this.ov = com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f);
                break;
            case 11:
                this.nu = com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f);
                break;
            case 12:
                float fJ = com.bytedance.adsdk.ugeno.m.cw.j(str2, -1.0f);
                this.na = fJ;
                if (fJ < 1.0f || fJ > 1000.0f) {
                    this.na = 400.0f;
                }
                break;
            case 13:
                this.fx = com.bytedance.adsdk.ugeno.m.cw.j(str2, 1.0f);
                break;
            case 14:
                this.j = str2;
                break;
            case 15:
                this.px = com.bytedance.adsdk.ugeno.m.cw.j(str2, 0);
                break;
            case 16:
                this.tk = jy(str2);
                break;
            case 17:
                int iJ = com.bytedance.adsdk.ugeno.m.cw.j(str2, Integer.MAX_VALUE);
                this.qe = iJ > 0 ? iJ : Integer.MAX_VALUE;
                break;
            case 18:
                this.wi = vl(str2);
                break;
            case 19:
                this.rs = tl.j(this.xt, com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f));
                break;
        }
    }
}
