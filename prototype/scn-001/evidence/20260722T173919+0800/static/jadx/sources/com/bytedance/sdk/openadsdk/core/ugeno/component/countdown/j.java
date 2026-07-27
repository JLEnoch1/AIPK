package com.bytedance.sdk.openadsdk.core.ugeno.component.countdown;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.widget.text.UGTextView;

/* JADX INFO: loaded from: classes3.dex */
public class j extends com.bytedance.adsdk.ugeno.widget.text.xt {
    protected String oy;
    private String qe;
    private String yl;

    public j(Context context) {
        super(context);
    }

    public void j(int i, int i2, int i3) {
        if (i <= 0 && !TextUtils.isEmpty(this.oy)) {
            String str = this.oy;
            ((com.bytedance.adsdk.ugeno.widget.text.xt) this).j = str;
            vl(str);
            return;
        }
        if (TextUtils.isEmpty(this.qe) || TextUtils.equals(this.qe, "null")) {
            this.qe = "";
        }
        if (TextUtils.isEmpty(this.yl) || TextUtils.equals(this.yl, "null")) {
            this.yl = "";
        }
        String str2 = this.yl + i + this.qe;
        ((com.bytedance.adsdk.ugeno.widget.text.xt) this).j = str2;
        vl(str2);
    }

    protected void vl(String str) {
        ((UGTextView) this.up).setText(str);
        try {
            float fMeasureText = ((UGTextView) this.up).getPaint().measureText(str);
            if (fMeasureText >= 0.0f) {
                r((int) fMeasureText);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.widget.text.xt, com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
        if (TextUtils.isEmpty(this.qe) || TextUtils.equals(this.qe, "null")) {
            this.qe = "";
        }
        if (TextUtils.isEmpty(this.yl) || TextUtils.equals(this.yl, "null")) {
            this.yl = "";
        }
        String str = this.yl + this.qe;
        ((com.bytedance.adsdk.ugeno.widget.text.xt) this).j = str;
        vl(str);
        ((UGTextView) this.up).setGravity(17);
    }

    @Override // com.bytedance.adsdk.ugeno.widget.text.xt, com.bytedance.adsdk.ugeno.xt.cw
    public void j(String str, String str2) {
        super.j(str, str2);
        str.hashCode();
        switch (str) {
            case "before":
                this.yl = str2;
                break;
            case "finish":
                this.oy = str2;
                break;
            case "after":
                this.qe = str2;
                break;
        }
    }
}
