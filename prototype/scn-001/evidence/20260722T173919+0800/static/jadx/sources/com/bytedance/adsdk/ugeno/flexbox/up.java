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
            To view partially-correct add '--show-bad-code' argument
        */
        private int up(java.lang.String r8) {
            /*
                r7 = this;
                r8.hashCode()
                int r0 = r8.hashCode()
                r1 = 4
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                r6 = -1
                switch(r0) {
                    case -1881872635: goto L3e;
                    case -1720785339: goto L33;
                    case -1364013995: goto L28;
                    case 1384876188: goto L1d;
                    case 1744442261: goto L12;
                    default: goto L10;
                }
            L10:
                r8 = -1
                goto L48
            L12:
                java.lang.String r0 = "flex_end"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L1b
                goto L10
            L1b:
                r8 = 4
                goto L48
            L1d:
                java.lang.String r0 = "flex_start"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L26
                goto L10
            L26:
                r8 = 3
                goto L48
            L28:
                java.lang.String r0 = "center"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L31
                goto L10
            L31:
                r8 = 2
                goto L48
            L33:
                java.lang.String r0 = "baseline"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L3c
                goto L10
            L3c:
                r8 = 1
                goto L48
            L3e:
                java.lang.String r0 = "stretch"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L47
                goto L10
            L47:
                r8 = 0
            L48:
                switch(r8) {
                    case 0: goto L54;
                    case 1: goto L53;
                    case 2: goto L51;
                    case 3: goto L4f;
                    case 4: goto L4d;
                    default: goto L4b;
                }
            L4b:
                r1 = -1
                goto L54
            L4d:
                r1 = 1
                goto L54
            L4f:
                r1 = 0
                goto L54
            L51:
                r1 = 2
                goto L54
            L53:
                r1 = 3
            L54:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.flexbox.up.j.up(java.lang.String):int");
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
        To view partially-correct add '--show-bad-code' argument
    */
    private int az(java.lang.String r8) {
        /*
            r7 = this;
            int r0 = r8.hashCode()
            r1 = 5
            r2 = 0
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            switch(r0) {
                case -1881872635: goto L40;
                case -1364013995: goto L36;
                case -932331738: goto L2c;
                case 1384876188: goto L22;
                case 1682480591: goto L18;
                case 1744442261: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L4a
        Le:
            java.lang.String r0 = "flex_end"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L4a
            r8 = 1
            goto L4b
        L18:
            java.lang.String r0 = "space_between"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L4a
            r8 = 4
            goto L4b
        L22:
            java.lang.String r0 = "flex_start"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L4a
            r8 = 0
            goto L4b
        L2c:
            java.lang.String r0 = "space_around"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L4a
            r8 = 3
            goto L4b
        L36:
            java.lang.String r0 = "center"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L4a
            r8 = 2
            goto L4b
        L40:
            java.lang.String r0 = "stretch"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L4a
            r8 = 5
            goto L4b
        L4a:
            r8 = -1
        L4b:
            if (r8 == 0) goto L5a
            if (r8 == r6) goto L59
            if (r8 == r5) goto L58
            if (r8 == r4) goto L57
            if (r8 == r3) goto L56
            return r1
        L56:
            return r4
        L57:
            return r3
        L58:
            return r5
        L59:
            return r6
        L5a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.flexbox.up.az(java.lang.String):int");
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
        To view partially-correct add '--show-bad-code' argument
    */
    private int ws(java.lang.String r7) {
        /*
            r6 = this;
            int r0 = r7.hashCode()
            r1 = 4
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r0) {
                case -1881872635: goto L35;
                case -1720785339: goto L2b;
                case -1364013995: goto L21;
                case 1384876188: goto L17;
                case 1744442261: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L3f
        Ld:
            java.lang.String r0 = "flex_end"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L3f
            r7 = 1
            goto L40
        L17:
            java.lang.String r0 = "flex_start"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L3f
            r7 = 0
            goto L40
        L21:
            java.lang.String r0 = "center"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L3f
            r7 = 2
            goto L40
        L2b:
            java.lang.String r0 = "baseline"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L3f
            r7 = 3
            goto L40
        L35:
            java.lang.String r0 = "stretch"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L3f
            r7 = 4
            goto L40
        L3f:
            r7 = -1
        L40:
            if (r7 == 0) goto L4c
            if (r7 == r5) goto L4b
            if (r7 == r4) goto L4a
            if (r7 == r3) goto L49
            return r1
        L49:
            return r3
        L4a:
            return r4
        L4b:
            return r5
        L4c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.flexbox.up.ws(java.lang.String):int");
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
