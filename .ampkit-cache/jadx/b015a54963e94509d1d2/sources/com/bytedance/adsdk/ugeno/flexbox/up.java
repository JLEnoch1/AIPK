package com.bytedance.adsdk.ugeno.flexbox;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.flexbox.FlexboxLayout;
import com.bytedance.adsdk.ugeno.xt.j;
import com.bytedance.sdk.component.utils.vl;

/* JADX INFO: loaded from: classes2.dex */
public class up extends com.bytedance.adsdk.ugeno.xt.j<FlexboxLayout> {
    private int ll;
    private int oy;
    private int px;
    private int qe;
    private int yl;

    public static class j extends j.C0206j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f8061a;
        public int gq;
        public float h;
        public float l;
        public int la;
        public int p;
        public int rn;
        public int s;
        public int wq;

        public j(com.bytedance.adsdk.ugeno.xt.j jVar) {
            super(jVar);
            this.s = 1;
            this.f8061a = 0.0f;
            this.l = 0.0f;
            this.p = -1;
            this.h = -1.0f;
            this.la = -1;
            this.gq = -1;
            this.rn = ViewCompat.MEASURED_SIZE_MASK;
            this.wq = ViewCompat.MEASURED_SIZE_MASK;
        }

        private float cw(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception e) {
                vl.j(e);
                return 0.0f;
            }
        }

        private float r(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception e) {
                vl.j(e);
                return -1.0f;
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:4:0x0010  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private int up(String str) {
            str.hashCode();
            switch (str) {
                case "stretch":
                    return 4;
                case "baseline":
                    return 3;
                case "center":
                    return 2;
                case "flex_start":
                    return 0;
                case "flex_end":
                    return 1;
                default:
                    return -1;
            }
        }

        private float xt(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception e) {
                vl.j(e);
                return 0.0f;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.xt.j.C0206j
        public String toString() {
            return "LayoutParams{mWidth=" + this.j + ", mHeight=" + this.xt + ", mMargin=" + this.up + ", mMarginLeft=" + this.m + ", mMarginRight=" + this.ae + ", mMarginTop=" + this.tl + ", mMarginBottom=" + this.g + ", mParams=" + this.x + ", mOrder=" + this.s + ", mFlexGrow=" + this.f8061a + ", mFlexShrink=" + this.l + ", mAlignSelf=" + this.p + ", mFlexBasisPercent=" + this.h + ", mMinWidth=" + this.la + ", mMinHeight=" + this.gq + ", mMaxWidth=" + this.rn + ", mMaxHeight=" + this.wq + "} " + super.toString();
        }

        @Override // com.bytedance.adsdk.ugeno.xt.j.C0206j
        public void j(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
            }
            super.j(context, str, str2);
            str.hashCode();
            switch (str) {
                case "flexBasisPercent":
                    this.h = r(str2);
                    break;
                case "order":
                    this.s = j(str2);
                    break;
                case "flexShrink":
                    this.l = cw(str2);
                    break;
                case "flexGrow":
                    this.f8061a = xt(str2);
                    break;
                case "alignSelf":
                    this.p = up(str2);
                    break;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.xt.j.C0206j
        /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
        public FlexboxLayout.j j() {
            FlexboxLayout.j jVar = new FlexboxLayout.j((int) this.j, (int) this.xt);
            ((ViewGroup.MarginLayoutParams) jVar).leftMargin = (int) this.m;
            ((ViewGroup.MarginLayoutParams) jVar).rightMargin = (int) this.ae;
            ((ViewGroup.MarginLayoutParams) jVar).topMargin = (int) this.tl;
            ((ViewGroup.MarginLayoutParams) jVar).bottomMargin = (int) this.g;
            jVar.cw(this.s);
            jVar.r(this.p);
            jVar.j(this.f8061a);
            jVar.xt(this.l);
            jVar.cw(this.h);
            return jVar;
        }

        private int j(String str) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e) {
                vl.j(e);
                return 1;
            }
        }
    }

    public up(Context context) {
        super(context);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int az(String str) {
        byte b2;
        switch (str.hashCode()) {
            case -1881872635:
                b2 = !str.equals("stretch") ? (byte) -1 : (byte) 5;
                break;
            case -1364013995:
                if (str.equals("center")) {
                    b2 = 2;
                    break;
                }
                break;
            case -932331738:
                if (str.equals("space_around")) {
                    b2 = 3;
                    break;
                }
                break;
            case 1384876188:
                if (str.equals("flex_start")) {
                    b2 = 0;
                    break;
                }
                break;
            case 1682480591:
                if (str.equals("space_between")) {
                    b2 = 4;
                    break;
                }
                break;
            case 1744442261:
                if (str.equals("flex_end")) {
                    b2 = 1;
                    break;
                }
                break;
        }
        if (b2 == 0) {
            return 0;
        }
        if (b2 == 1) {
            return 1;
        }
        if (b2 == 2) {
            return 2;
        }
        if (b2 != 3) {
            return b2 != 4 ? 5 : 3;
        }
        return 4;
    }

    private int jy(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                return 2;
            case "space_around":
                return 4;
            case "space_between":
                return 3;
            case "flex_end":
                return 1;
            default:
                return 0;
        }
    }

    private int vl(String str) {
        str.hashCode();
        return !str.equals("wrap") ? 0 : 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int ws(String str) {
        byte b2;
        switch (str.hashCode()) {
            case -1881872635:
                b2 = !str.equals("stretch") ? (byte) -1 : (byte) 4;
                break;
            case -1720785339:
                if (str.equals("baseline")) {
                    b2 = 3;
                    break;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    b2 = 2;
                    break;
                }
                break;
            case 1384876188:
                if (str.equals("flex_start")) {
                    b2 = 0;
                    break;
                }
                break;
            case 1744442261:
                if (str.equals("flex_end")) {
                    b2 = 1;
                    break;
                }
                break;
        }
        if (b2 == 0) {
            return 0;
        }
        if (b2 == 1) {
            return 1;
        }
        if (b2 != 2) {
            return b2 != 3 ? 4 : 3;
        }
        return 2;
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    /* JADX INFO: renamed from: qb, reason: merged with bridge method [inline-methods] */
    public FlexboxLayout j() {
        FlexboxLayout flexboxLayout = new FlexboxLayout(this.xt);
        flexboxLayout.j(this);
        return flexboxLayout;
    }

    int qv(String str) {
        str.hashCode();
        switch (str) {
            case "column_reverse":
                return 3;
            case "column":
                return 2;
            case "row_reverse":
                return 1;
            default:
                return 0;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.xt.j
    public j.C0206j tl() {
        return new j(this);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.j, com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
        ((FlexboxLayout) this.up).setFlexDirection(this.ll);
        ((FlexboxLayout) this.up).setFlexWrap(this.oy);
        ((FlexboxLayout) this.up).setJustifyContent(this.yl);
        ((FlexboxLayout) this.up).setAlignItems(this.qe);
        ((FlexboxLayout) this.up).setAlignContent(this.px);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.j(str, str2);
        str.hashCode();
        switch (str) {
            case "alignItems":
                this.qe = ws(str2);
                break;
            case "flexDirection":
                this.ll = qv(str2);
                break;
            case "alignContent":
                this.px = az(str2);
                break;
            case "flexWrap":
                this.oy = vl(str2);
                break;
            case "justifyContent":
                this.yl = jy(str2);
                break;
        }
    }
}
