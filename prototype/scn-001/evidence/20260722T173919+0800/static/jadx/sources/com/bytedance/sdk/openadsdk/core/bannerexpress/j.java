package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.n;

/* JADX INFO: loaded from: classes3.dex */
class j extends FrameLayout {
    protected com.bytedance.sdk.openadsdk.s.j.xt.j.cw ae;
    protected NativeExpressView cw;
    protected boolean g;
    protected final Context j;
    protected com.bytedance.sdk.openadsdk.core.nativeexpress.j m;
    protected String oq;
    protected n r;
    protected int tl;
    protected com.bytedance.sdk.openadsdk.i.cw.cw.xt up;
    protected NativeExpressView xt;

    public j(Context context, n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        super(context);
        this.oq = "banner_ad";
        this.j = context;
        this.r = nVar;
        this.up = xtVar;
        j();
    }

    private ObjectAnimator xt(NativeExpressView nativeExpressView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(nativeExpressView, "translationX", getWidth(), 0.0f);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.j.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                j.this.g = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        return objectAnimatorOfFloat;
    }

    public void cw() {
        NativeExpressView nativeExpressView = this.cw;
        if (nativeExpressView != null) {
            nativeExpressView.i();
        }
    }

    public NativeExpressView getCurView() {
        return this.xt;
    }

    public NativeExpressView getNextView() {
        return this.cw;
    }

    protected void j() {
        NativeExpressView nativeExpressView = new NativeExpressView(this.j, this.r, this.up, this.oq);
        this.xt = nativeExpressView;
        addView(nativeExpressView, new ViewGroup.LayoutParams(-1, -1));
    }

    protected void m() {
        if (this.g || this.cw == null || this.xt == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(j(this.xt)).with(xt(this.cw));
        animatorSet.setDuration(this.tl).start();
        ed.j((View) this.cw, 0);
        this.g = true;
        NativeExpressView nativeExpressView = this.xt;
        this.xt = this.cw;
        this.cw = nativeExpressView;
        if (nativeExpressView != null) {
            removeView(nativeExpressView);
            this.cw.jy();
            this.cw = null;
        }
    }

    public void r() {
        NativeExpressView nativeExpressView = this.xt;
        if (nativeExpressView != null) {
            removeView(nativeExpressView);
            this.xt.jy();
            this.xt = null;
        }
        NativeExpressView nativeExpressView2 = this.cw;
        if (nativeExpressView2 != null) {
            removeView(nativeExpressView2);
            this.cw.jy();
            this.cw = null;
        }
    }

    public void setDuration(int i) {
        this.tl = i;
    }

    public void setExpressInteractionListener(com.bytedance.sdk.openadsdk.core.nativeexpress.j jVar) {
        this.m = jVar;
        NativeExpressView nativeExpressView = this.xt;
        if (nativeExpressView != null) {
            nativeExpressView.setExpressInteractionListener(new com.bytedance.sdk.openadsdk.core.nativeexpress.j() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.j.2
                @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.j
                public void j(View view, int i) {
                    j jVar2 = j.this;
                    com.bytedance.sdk.openadsdk.core.nativeexpress.j jVar3 = jVar2.m;
                    if (jVar3 != null) {
                        jVar3.j(jVar2, i);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.j
                public void j(View view, String str, int i) {
                    j jVar2 = j.this;
                    com.bytedance.sdk.openadsdk.core.nativeexpress.j jVar3 = jVar2.m;
                    if (jVar3 != null) {
                        jVar3.j(jVar2, str, i);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.j
                public void j(View view, float f, float f2) {
                    if (!(view instanceof NativeExpressView) || !((NativeExpressView) view).tj()) {
                        j.this.j(f, f2);
                    }
                    j jVar2 = j.this;
                    com.bytedance.sdk.openadsdk.core.nativeexpress.j jVar3 = jVar2.m;
                    if (jVar3 != null) {
                        jVar3.j(jVar2, f, f2);
                    }
                }
            });
        }
    }

    public void setVideoAdListener(com.bytedance.sdk.openadsdk.s.j.xt.j.cw cwVar) {
        this.ae = cwVar;
    }

    public void up() {
        NativeExpressView nativeExpressView = this.xt;
        if (nativeExpressView != null) {
            nativeExpressView.i();
        }
    }

    public void j(n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        NativeExpressView nativeExpressView = new NativeExpressView(this.j, nVar, xtVar, this.oq);
        this.cw = nativeExpressView;
        nativeExpressView.setExpressInteractionListener(new com.bytedance.sdk.openadsdk.core.nativeexpress.j() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.j.1
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.j
            public void j(View view, int i) {
                j jVar = j.this;
                com.bytedance.sdk.openadsdk.core.nativeexpress.j jVar2 = jVar.m;
                if (jVar2 != null) {
                    jVar2.j(jVar, i);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.j
            public void j(View view, float f, float f2) {
                j.this.j(f, f2);
                j.this.m();
            }
        });
        ed.j((View) this.cw, 8);
        addView(this.cw, new ViewGroup.LayoutParams(-1, -1));
    }

    public boolean xt() {
        return this.cw != null;
    }

    protected void j(float f, float f2) {
        int iCw = ed.cw(this.j, f);
        int iCw2 = ed.cw(this.j, f2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(iCw, iCw2);
        }
        layoutParams.width = iCw;
        layoutParams.height = iCw2;
        setLayoutParams(layoutParams);
    }

    private ObjectAnimator j(NativeExpressView nativeExpressView) {
        return ObjectAnimator.ofFloat(nativeExpressView, "translationX", 0.0f, -getWidth());
    }
}
