package com.bytedance.sdk.openadsdk.core.ugeno.component.lottie;

import android.content.Context;
import com.bytedance.adsdk.lottie.LottieAnimationView;
import com.bytedance.adsdk.ugeno.cw;

/* JADX INFO: loaded from: classes3.dex */
public class UgenLottieView extends LottieAnimationView {
    private cw j;

    public UgenLottieView(Context context) {
        super(context);
    }

    public void j(cw cwVar) {
        this.j = cwVar;
    }

    @Override // com.bytedance.adsdk.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.up();
        }
    }

    @Override // com.bytedance.adsdk.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.m();
        }
    }
}
