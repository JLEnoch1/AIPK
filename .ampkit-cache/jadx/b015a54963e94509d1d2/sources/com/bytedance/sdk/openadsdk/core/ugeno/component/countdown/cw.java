package com.bytedance.sdk.openadsdk.core.ugeno.component.countdown;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends j {
    private int px;
    private String qe;
    private String yl;

    public cw(Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.countdown.j
    public void j(int i, int i2, int i3) {
        if (i3 <= 0 && !TextUtils.isEmpty(((j) this).oy)) {
            String str = ((j) this).oy;
            ((com.bytedance.adsdk.ugeno.widget.text.xt) this).j = str;
            vl(str);
            return;
        }
        int i4 = this.px;
        int i5 = i4 - i2;
        if (i4 <= 0 || i5 <= 0) {
            ((com.bytedance.adsdk.ugeno.widget.text.xt) this).j = this.qe;
        } else {
            ((com.bytedance.adsdk.ugeno.widget.text.xt) this).j = this.yl;
        }
        String strReplace = ((com.bytedance.adsdk.ugeno.widget.text.xt) this).j.replace("${_countdownTime_}", String.valueOf(i5)).replace("${_remainTime_}", String.valueOf(i3));
        ((com.bytedance.adsdk.ugeno.widget.text.xt) this).j = strReplace;
        vl(strReplace);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000e  */
    @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.countdown.j, com.bytedance.adsdk.ugeno.widget.text.xt, com.bytedance.adsdk.ugeno.xt.cw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(String str, String str2) {
        super.j(str, str2);
        str.hashCode();
        switch (str) {
            case "text1":
                this.yl = str2;
                break;
            case "text2":
                this.qe = str2;
                break;
            case "startCountDown":
                this.px = com.bytedance.adsdk.ugeno.m.cw.j(str2, -1);
                break;
        }
    }
}
