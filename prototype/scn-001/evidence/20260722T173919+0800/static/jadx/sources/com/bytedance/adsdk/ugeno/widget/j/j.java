package com.bytedance.adsdk.ugeno.widget.j;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.j;
import com.bytedance.adsdk.ugeno.m.j;
import com.bytedance.adsdk.ugeno.m.tl;
import com.bytedance.adsdk.ugeno.r;
import com.bytedance.adsdk.ugeno.widget.text.UGTextView;
import com.bytedance.adsdk.ugeno.widget.text.xt;
import com.bytedance.adsdk.ugeno.xt.cw;

/* JADX INFO: loaded from: classes2.dex */
public class j extends xt {
    private j.C0200j d;
    private boolean fx;
    private String oy;
    private String px;
    private String qe;
    private boolean tk;
    private int wi;
    private int xw;
    private String yl;

    public j(Context context) {
        super(context);
        this.yl = "row";
    }

    private void tl() {
        if (TextUtils.isEmpty(this.oy)) {
            return;
        }
        ((UGTextView) this.up).setCompoundDrawables(null, null, null, null);
        if (!this.oy.startsWith("local://")) {
            r.j().xt().j(this.g, this.oy, new j.InterfaceC0198j() { // from class: com.bytedance.adsdk.ugeno.widget.j.j.1
                @Override // com.bytedance.adsdk.ugeno.j.InterfaceC0198j
                public void j(final Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    tl.j(new Runnable() { // from class: com.bytedance.adsdk.ugeno.widget.j.j.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            j.this.xt(new BitmapDrawable(((cw) j.this).xt.getResources(), bitmap));
                        }
                    });
                }
            });
            return;
        }
        try {
            String strReplace = this.oy.replace("local://", "");
            Context context = this.xt;
            xt(tl.j(context, com.bytedance.adsdk.ugeno.m.r.xt(context, strReplace)));
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    protected void n() {
        super.n();
        if (this.tk) {
            ((UGTextView) this.up).setTextColor(this.wi);
        }
        if (this.fx) {
            if (this.u) {
                j(this.d);
            } else {
                cw(this.xw);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    protected void nd() {
        super.nd();
        if (this.tk) {
            ((UGTextView) this.up).setTextColor(((xt) this).ll);
        }
        if (this.fx) {
            if (this.u) {
                j(this.wo);
            } else {
                cw(this.ed);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.widget.text.xt, com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
        tl();
        ((UGTextView) this.up).setGravity(17);
    }

    @Override // com.bytedance.adsdk.ugeno.widget.text.xt, com.bytedance.adsdk.ugeno.xt.cw
    public void j(String str, String str2) {
        super.j(str, str2);
        str.hashCode();
        switch (str) {
            case "direction":
                this.yl = str2;
                break;
            case "highlightTextColor":
            case "highlightedTextColor":
                this.wi = com.bytedance.adsdk.ugeno.m.j.j(str2);
                this.tk = true;
                break;
            case "image":
                this.oy = str2;
                break;
            case "highlightImage":
                this.qe = str2;
                break;
            case "highlightBackgroundColor":
                if (com.bytedance.adsdk.ugeno.m.j.cw(str2)) {
                    this.u = true;
                    this.d = com.bytedance.adsdk.ugeno.m.j.xt(str2);
                } else {
                    this.xw = com.bytedance.adsdk.ugeno.m.j.j(str2);
                    this.u = false;
                }
                this.fx = true;
                break;
            case "highlightBackgroundImage":
                this.px = str2;
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void xt(android.graphics.drawable.Drawable r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L3
            return
        L3:
            java.lang.String r0 = r4.yl
            int r1 = r0.hashCode()
            r2 = 2
            r3 = 1
            switch(r1) {
                case -1781065991: goto L2d;
                case -1354837162: goto L23;
                case -207799939: goto L19;
                case 113114: goto Lf;
                default: goto Le;
            }
        Le:
            goto L37
        Lf:
            java.lang.String r1 = "row"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L37
            r0 = 3
            goto L38
        L19:
            java.lang.String r1 = "row_reverse"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L37
            r0 = 0
            goto L38
        L23:
            java.lang.String r1 = "column"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L37
            r0 = 1
            goto L38
        L2d:
            java.lang.String r1 = "column_reverse"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L37
            r0 = 2
            goto L38
        L37:
            r0 = -1
        L38:
            r1 = 0
            if (r0 == 0) goto L57
            if (r0 == r3) goto L4f
            if (r0 == r2) goto L47
            T extends android.view.View r0 = r4.up
            com.bytedance.adsdk.ugeno.widget.text.UGTextView r0 = (com.bytedance.adsdk.ugeno.widget.text.UGTextView) r0
            r0.setCompoundDrawablesWithIntrinsicBounds(r5, r1, r1, r1)
            return
        L47:
            T extends android.view.View r0 = r4.up
            com.bytedance.adsdk.ugeno.widget.text.UGTextView r0 = (com.bytedance.adsdk.ugeno.widget.text.UGTextView) r0
            r0.setCompoundDrawablesWithIntrinsicBounds(r1, r1, r1, r5)
            return
        L4f:
            T extends android.view.View r0 = r4.up
            com.bytedance.adsdk.ugeno.widget.text.UGTextView r0 = (com.bytedance.adsdk.ugeno.widget.text.UGTextView) r0
            r0.setCompoundDrawablesWithIntrinsicBounds(r1, r5, r1, r1)
            return
        L57:
            T extends android.view.View r0 = r4.up
            com.bytedance.adsdk.ugeno.widget.text.UGTextView r0 = (com.bytedance.adsdk.ugeno.widget.text.UGTextView) r0
            r0.setCompoundDrawablesWithIntrinsicBounds(r1, r1, r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.widget.j.j.xt(android.graphics.drawable.Drawable):void");
    }
}
