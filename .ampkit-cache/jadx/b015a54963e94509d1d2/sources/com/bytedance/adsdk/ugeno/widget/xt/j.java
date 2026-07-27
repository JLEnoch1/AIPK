package com.bytedance.adsdk.ugeno.widget.xt;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.widget.image.RoundImageView;
import com.bytedance.adsdk.ugeno.widget.image.xt;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j extends xt {
    private int qe;

    public j(Context context) {
        super(context);
        this.qe = ViewCompat.MEASURED_STATE_MASK;
    }

    private String jy(String str) {
        String strQv = qv(str);
        return TextUtils.isEmpty(strQv) ? "" : "local://".concat(String.valueOf(strQv));
    }

    @Override // com.bytedance.adsdk.ugeno.widget.image.xt
    protected String ae() {
        return "drawable";
    }

    @Override // com.bytedance.adsdk.ugeno.widget.image.xt, com.bytedance.adsdk.ugeno.xt.cw
    public void j(String str, String str2) {
        super.j(str, str2);
        str.hashCode();
        if (str.equals("textColor")) {
            this.qe = com.bytedance.adsdk.ugeno.m.j.j(str2);
        }
    }

    public abstract String qv(String str);

    @Override // com.bytedance.adsdk.ugeno.widget.image.xt, com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        ((xt) this).j = jy(((xt) this).j);
        super.xt();
        ((RoundImageView) this.up).setColorFilter(this.qe);
        ((RoundImageView) this.up).setScaleType(ImageView.ScaleType.FIT_CENTER);
    }
}
