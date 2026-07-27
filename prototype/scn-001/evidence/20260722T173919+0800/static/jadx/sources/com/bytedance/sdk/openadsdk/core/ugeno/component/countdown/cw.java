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
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            super.j(r3, r4)
            r3.hashCode()
            int r0 = r3.hashCode()
            r1 = -1
            switch(r0) {
                case 110256292: goto L26;
                case 110256293: goto L1b;
                case 996930575: goto L10;
                default: goto Le;
            }
        Le:
            r3 = -1
            goto L30
        L10:
            java.lang.String r0 = "startCountDown"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L19
            goto Le
        L19:
            r3 = 2
            goto L30
        L1b:
            java.lang.String r0 = "text2"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L24
            goto Le
        L24:
            r3 = 1
            goto L30
        L26:
            java.lang.String r0 = "text1"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L2f
            goto Le
        L2f:
            r3 = 0
        L30:
            switch(r3) {
                case 0: goto L3e;
                case 1: goto L3b;
                case 2: goto L34;
                default: goto L33;
            }
        L33:
            goto L3a
        L34:
            int r3 = com.bytedance.adsdk.ugeno.m.cw.j(r4, r1)
            r2.px = r3
        L3a:
            return
        L3b:
            r2.qe = r4
            return
        L3e:
            r2.yl = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ugeno.component.countdown.cw.j(java.lang.String, java.lang.String):void");
    }
}
