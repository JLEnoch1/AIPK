package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.r;
import com.bytedance.sdk.component.adexpress.r.tl;
import com.bytedance.sdk.component.utils.vl;

/* JADX INFO: loaded from: classes2.dex */
public class SlideUpView extends RelativeLayout {
    private AnimatorSet ae;
    private ImageView cw;
    private AnimatorSet g;
    private ImageView j;
    private AnimatorSet m;
    private String oq;
    private int qv;
    private TextView r;
    private AnimatorSet tl;
    private TextView up;
    private ImageView xt;

    public SlideUpView(Context context) {
        super(context);
        this.m = new AnimatorSet();
        this.ae = new AnimatorSet();
        this.tl = new AnimatorSet();
        this.g = new AnimatorSet();
        this.qv = 100;
        j(context);
    }

    public void cw() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.j, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.j, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.j, "translationY", 0.0f, tl.j(getContext(), -this.qv));
        objectAnimatorOfFloat3.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, (int) tl.j(getContext(), this.qv));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.widget.SlideUpView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (SlideUpView.this.cw != null) {
                    Integer num = (Integer) valueAnimator.getAnimatedValue();
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) SlideUpView.this.cw.getLayoutParams();
                    layoutParams.height = num.intValue();
                    SlideUpView.this.cw.setLayoutParams(layoutParams);
                }
            }
        });
        valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.cw, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.cw, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.xt, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.xt, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.xt, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.xt, "scaleY", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(this.xt, "translationY", 0.0f, tl.j(getContext(), -this.qv));
        objectAnimatorOfFloat10.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.ae.setDuration(50L);
        this.g.setDuration(1500L);
        this.tl.setDuration(50L);
        this.ae.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat7, objectAnimatorOfFloat5);
        this.tl.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat6, objectAnimatorOfFloat8, objectAnimatorOfFloat9, objectAnimatorOfFloat4);
        this.g.playTogether(objectAnimatorOfFloat3, valueAnimatorOfInt, objectAnimatorOfFloat10);
        this.m.playSequentially(this.tl, this.g, this.ae);
    }

    public AnimatorSet getSlideUpAnimatorSet() {
        return this.m;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xt();
    }

    public void setGuideText(String str) {
        TextView textView = this.r;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setSlideText(String str) {
        if (this.up != null) {
            if (TextUtils.isEmpty(str)) {
                this.up.setText("");
            } else {
                this.up.setText(str);
            }
        }
    }

    protected void j(Context context) {
        if (context == null) {
            context = r.getContext();
        }
        if ("5".equals(this.oq)) {
            addView(com.bytedance.sdk.component.adexpress.cw.j.m(context));
            this.qv = (int) (((double) this.qv) * 1.25d);
        } else {
            addView(com.bytedance.sdk.component.adexpress.cw.j.up(context));
        }
        this.j = (ImageView) findViewById(2097610734);
        this.xt = (ImageView) findViewById(2097610735);
        this.r = (TextView) findViewById(2097610730);
        this.cw = (ImageView) findViewById(2097610733);
        this.up = (TextView) findViewById(2097610731);
    }

    public void xt() {
        try {
            AnimatorSet animatorSet = this.m;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.tl;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.ae;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.g;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Exception e) {
            vl.cw(e.getMessage());
        }
    }

    public SlideUpView(Context context, String str) {
        super(context);
        this.m = new AnimatorSet();
        this.ae = new AnimatorSet();
        this.tl = new AnimatorSet();
        this.g = new AnimatorSet();
        this.qv = 100;
        setClipChildren(false);
        this.oq = str;
        j(context);
    }

    public void j() {
        cw();
        this.m.start();
        this.m.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.adexpress.widget.SlideUpView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                SlideUpView.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.widget.SlideUpView.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SlideUpView.this.m.start();
                    }
                }, 200L);
            }
        });
    }
}
