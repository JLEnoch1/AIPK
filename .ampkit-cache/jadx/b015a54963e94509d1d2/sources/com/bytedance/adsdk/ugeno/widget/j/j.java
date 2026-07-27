package com.bytedance.adsdk.ugeno.widget.j;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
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
    */
    public void xt(Drawable drawable) {
        byte b2;
        if (drawable == null) {
            return;
        }
        String str = this.yl;
        switch (str.hashCode()) {
            case -1781065991:
                b2 = !str.equals("column_reverse") ? (byte) -1 : (byte) 2;
                break;
            case -1354837162:
                if (str.equals("column")) {
                    b2 = 1;
                    break;
                }
                break;
            case -207799939:
                if (str.equals("row_reverse")) {
                    b2 = 0;
                    break;
                }
                break;
            case 113114:
                if (str.equals("row")) {
                    b2 = 3;
                    break;
                }
                break;
        }
        if (b2 == 0) {
            ((UGTextView) this.up).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
            return;
        }
        if (b2 == 1) {
            ((UGTextView) this.up).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
        } else if (b2 != 2) {
            ((UGTextView) this.up).setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            ((UGTextView) this.up).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
        }
    }
}
