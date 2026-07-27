package com.bytedance.sdk.openadsdk.core.component.reward.view.saas;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.sdk.component.m.av;
import com.bytedance.sdk.component.m.qv;
import com.bytedance.sdk.component.utils.tl;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import com.bytedance.sdk.openadsdk.core.rn;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.c;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tl.cw;
import com.bytedance.sdk.openadsdk.g.xt;

/* JADX INFO: loaded from: classes3.dex */
public class SaasAuthRewardDialog extends RelativeLayout implements Runnable {
    private static boolean oq = false;
    private n ae;
    private ImageView cw;
    private int g;
    private SaasAuthEnvelope j;
    private boolean m;
    private RotateAnimation r;
    private String tl;
    private ScaleAnimation up;
    private BaseSaasEnvelope xt;

    private static class j implements av {
        private j() {
        }

        @Override // com.bytedance.sdk.component.m.av
        @ATSMethod(2)
        public void j(int i, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.m.av
        @ATSMethod(1)
        public void j(qv qvVar) {
        }
    }

    public SaasAuthRewardDialog(@NonNull Context context) {
        super(context);
        this.m = false;
        j(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rn.xt(false);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (getVisibility() == 0) {
            if (this.m) {
                setVisibility(8);
                return;
            } else {
                tl.xt().postDelayed(this, PushUIConfig.dismissTime);
                xt();
                return;
            }
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        this.up = scaleAnimation;
        scaleAnimation.setDuration(600L);
        this.up.setFillAfter(true);
        this.up.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.view.saas.SaasAuthRewardDialog.3
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                SaasAuthRewardDialog.this.r = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                SaasAuthRewardDialog.this.r.setDuration(PushUIConfig.dismissTime);
                SaasAuthRewardDialog.this.r.setRepeatCount(-1);
                SaasAuthRewardDialog.this.r.setFillAfter(true);
                SaasAuthRewardDialog.this.r.setInterpolator(new LinearInterpolator());
                SaasAuthRewardDialog.this.cw.startAnimation(SaasAuthRewardDialog.this.r);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        this.cw.startAnimation(this.up);
        rn.xt(true);
        setVisibility(0);
        this.j.j();
        tl.xt().postDelayed(this, 2000L);
    }

    private void cw() {
        try {
            if (oq) {
                return;
            }
            j jVar = new j();
            xt.j(cw.j("saas_light_shine.webp")).j(jVar);
            xt.j(cw.j("saas_red_envelope.webp")).j(jVar);
            xt.j(cw.j("saas_reward_goods_bg.webp")).j(jVar);
            xt.j(cw.j("saas_reward_coupon_bg.webp")).j(jVar);
            xt.j(cw.j("saas_reward_title.webp")).j(jVar);
            oq = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt() {
        this.m = true;
        c cVarYx = this.ae.yx();
        if (cVarYx.oq() != null) {
            this.xt = new SaasAuthCouponEnvelope(getContext(), cVarYx.oq());
        } else if (cVarYx.qv() != null) {
            this.xt = new SaasAuthProductEnvelope(getContext(), cVarYx.qv());
        }
        BaseSaasEnvelope baseSaasEnvelope = this.xt;
        if (baseSaasEnvelope != null) {
            addView(baseSaasEnvelope, new RelativeLayout.LayoutParams(-1, -1));
            this.xt.j();
            com.bytedance.sdk.openadsdk.core.xt.j jVar = new com.bytedance.sdk.openadsdk.core.xt.j(getContext(), this.ae, this.tl, this.g);
            setTag(TTAdConstant.KEY_CLICK_AREA, 2917);
            com.bytedance.sdk.component.qv.up.j.j().j(this.ae.hashCode() + this.ae.ej()).put("live_saas_interaction_type", 101);
            setOnClickListener(jVar);
            this.xt.setOnCloseClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.view.saas.SaasAuthRewardDialog.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    SaasAuthRewardDialog.this.j();
                }
            });
            this.xt.setOnButtonClickListener(jVar);
        }
        SaasAuthEnvelope saasAuthEnvelope = this.j;
        if (saasAuthEnvelope != null) {
            saasAuthEnvelope.xt();
        }
        removeView(this.j);
    }

    public void j(n nVar, String str, int i) {
        if (nVar != null && com.bytedance.sdk.openadsdk.core.live.xt.j().cw() == 2) {
            c cVarYx = nVar.yx();
            if (cVarYx != null && ((cVarYx.qv() != null || cVarYx.oq() != null) && cVarYx.g())) {
                this.ae = nVar;
                this.tl = str;
                this.g = i;
                setBackgroundColor(Color.parseColor("#aa000000"));
                tl.xt().postDelayed(this, PushUIConfig.dismissTime);
                j(getContext());
                cw();
                return;
            }
            setVisibility(8);
            return;
        }
        setVisibility(8);
    }

    private void j(Context context) {
        this.cw = new ImageView(context);
        try {
            xt.j(cw.j("saas_light_shine.webp")).j(this.cw);
            this.cw.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } catch (Error unused) {
        }
        int iR = ed.r(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iR, iR);
        layoutParams.addRule(13);
        addView(this.cw, layoutParams);
        SaasAuthEnvelope saasAuthEnvelope = new SaasAuthEnvelope(context);
        this.j = saasAuthEnvelope;
        saasAuthEnvelope.setId(2114387470);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        addView(this.j, layoutParams2);
        this.j.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.view.saas.SaasAuthRewardDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SaasAuthRewardDialog.this.xt();
                tl.xt().removeCallbacks(SaasAuthRewardDialog.this);
            }
        });
        this.j.setOnCloseClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.view.saas.SaasAuthRewardDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SaasAuthRewardDialog.this.j();
            }
        });
    }

    public void j() {
        SaasAuthEnvelope saasAuthEnvelope = this.j;
        if (saasAuthEnvelope != null) {
            saasAuthEnvelope.xt();
        }
        BaseSaasEnvelope baseSaasEnvelope = this.xt;
        if (baseSaasEnvelope != null) {
            baseSaasEnvelope.xt();
        }
        RotateAnimation rotateAnimation = this.r;
        if (rotateAnimation != null) {
            rotateAnimation.cancel();
            this.r = null;
        }
        ScaleAnimation scaleAnimation = this.up;
        if (scaleAnimation != null) {
            scaleAnimation.cancel();
            this.up = null;
        }
        tl.xt().removeCallbacks(this);
        setVisibility(8);
        rn.xt(false);
    }
}
