package com.bytedance.sdk.openadsdk.core.ugeno.component.interact;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes3.dex */
public class qv extends com.bytedance.adsdk.ugeno.widget.frame.j {
    private String ll;
    private final float[] oy;

    public qv(Context context) {
        super(context);
        this.oy = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
    }

    private void qv(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strTrim = str.trim();
        if (strTrim.length() <= 2 || (strArrSplit = strTrim.substring(1, strTrim.length() - 1).split(Constants.ACCEPT_TIME_SEPARATOR_SP)) == null || strArrSplit.length != 4) {
            return;
        }
        for (int i = 0; i < strArrSplit.length; i++) {
            String str2 = strArrSplit[i];
            if (!TextUtils.isEmpty(str2)) {
                try {
                    this.oy[i] = Float.parseFloat(com.bytedance.sdk.openadsdk.upie.j.j.j(str2.trim(), this.r));
                } catch (NumberFormatException e) {
                    com.bytedance.sdk.component.utils.vl.j(e);
                }
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(String str, String str2) {
        if (TextUtils.equals(str, "clickableInteract")) {
            this.ll = str2;
        } else {
            super.j(str, str2);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.widget.frame.j, com.bytedance.adsdk.ugeno.xt.j, com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        qv(this.ll);
        super.xt();
    }

    public float[] ya() {
        return this.oy;
    }
}
