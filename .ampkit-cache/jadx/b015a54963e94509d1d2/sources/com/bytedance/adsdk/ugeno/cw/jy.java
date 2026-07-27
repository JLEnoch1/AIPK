package com.bytedance.adsdk.ugeno.cw;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.adsdk.ugeno.cw.j;
import java.util.ArrayList;
import java.util.List;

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
    */
    public void j() {
        ObjectAnimator objectAnimator;
        ArrayList arrayList = new ArrayList();
        List<j.C0197j> listCw = this.xt.cw();
        if (listCw == null || listCw.size() <= 0) {
            return;
        }
        for (j.C0197j c0197j : listCw) {
            if (c0197j != null) {
                objectAnimator = new ObjectAnimator();
                objectAnimator.setDuration(c0197j.j());
                if (TextUtils.equals(c0197j.getType(), "translateX")) {
                    objectAnimator.setPropertyName("translationX");
                } else if (TextUtils.equals(c0197j.getType(), "translateY")) {
                    objectAnimator.setPropertyName("translationY");
                } else {
                    objectAnimator.setPropertyName(c0197j.getType());
                }
                objectAnimator.setStartDelay(c0197j.r());
                objectAnimator.setTarget(this.r);
                if (TextUtils.equals(c0197j.getType(), "backgroundColor")) {
                    objectAnimator.setIntValues((int) c0197j.up(), (int) c0197j.m());
                } else {
                    objectAnimator.setFloatValues(c0197j.up(), c0197j.m());
                }
                int iXt = (int) this.xt.xt();
                if (iXt != 0) {
                    objectAnimator.setRepeatCount(iXt);
                } else {
                    objectAnimator.setRepeatCount((int) c0197j.xt());
                }
                if (TextUtils.equals(c0197j.getType(), "backgroundColor")) {
                    objectAnimator.setEvaluator(new ArgbEvaluator());
                }
                String strM = this.xt.m();
                if (TextUtils.isEmpty(strM)) {
                    strM = c0197j.cw();
                }
                if (TextUtils.equals(strM, "reverse")) {
                    objectAnimator.setRepeatMode(2);
                } else {
                    objectAnimator.setRepeatMode(1);
                }
                if (c0197j.ae() != null && c0197j.ae().length > 0) {
                    objectAnimator.setFloatValues(c0197j.ae());
                }
                if (TextUtils.equals(c0197j.getType(), "rotationX")) {
                    this.r.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.cw.jy.1
                        @Override // java.lang.Runnable
                        public void run() {
                            jy.this.r.setPivotX(jy.this.r.getWidth() / 2.0f);
                            jy.this.r.setPivotY(jy.this.r.getHeight());
                        }
                    });
                }
                if (TextUtils.equals(c0197j.getType(), "ripple")) {
                    this.ae = c0197j.g();
                }
                String strTl = c0197j.tl();
                strTl.hashCode();
                switch (strTl) {
                    case "accelerate":
                        objectAnimator.setInterpolator(new AccelerateInterpolator());
                        break;
                    case "decelerate":
                        objectAnimator.setInterpolator(new DecelerateInterpolator());
                        break;
                    case "linear":
                    case "standard":
                        objectAnimator.setInterpolator(new LinearInterpolator());
                        break;
                    case "accelerateDecelerate":
                        objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                        break;
                }
                arrayList.add(objectAnimator);
            }
        }
        if (this.xt.r() != 0) {
            this.cw.setDuration(this.xt.r());
        }
        this.cw.setStartDelay(this.xt.up());
        if (TextUtils.equals(this.xt.j(), "sequentially")) {
            this.cw.playSequentially(arrayList);
        } else {
            this.cw.playTogether(arrayList);
        }
        this.cw.start();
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
