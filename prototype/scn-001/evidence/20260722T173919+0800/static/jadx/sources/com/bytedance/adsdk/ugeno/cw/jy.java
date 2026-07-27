package com.bytedance.adsdk.ugeno.cw;

import android.animation.AnimatorSet;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public class jy {
    private String ae;
    private AnimatorSet cw = new AnimatorSet();
    Paint j;
    private int m;
    private View r;
    private int up;
    private j xt;

    public jy(View view, j jVar) {
        this.r = view;
        this.xt = jVar;
        Paint paint = new Paint();
        this.j = paint;
        paint.setAntiAlias(true);
    }

    public void xt() {
        AnimatorSet animatorSet = this.cw;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j() {
        /*
            Method dump skipped, instruction units count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.cw.jy.j():void");
    }

    public void j(Canvas canvas, up upVar) {
        try {
            if (upVar.getRipple() == 0.0f || TextUtils.isEmpty(this.ae)) {
                return;
            }
            this.j.setColor(com.bytedance.adsdk.ugeno.m.j.j(this.ae));
            this.j.setAlpha(90);
            ((ViewGroup) this.r.getParent()).setClipChildren(true);
            canvas.drawCircle(this.up, this.m, Math.min(r0, r2) * 2 * upVar.getRipple(), this.j);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void j(int i, int i2) {
        this.up = i / 2;
        this.m = i2 / 2;
    }
}
