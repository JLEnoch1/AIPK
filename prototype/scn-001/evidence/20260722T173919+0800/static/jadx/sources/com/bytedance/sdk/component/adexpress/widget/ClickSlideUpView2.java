package com.bytedance.sdk.component.adexpress.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes2.dex */
public class ClickSlideUpView2 extends SlideUpView {
    private ImageView cw;
    private TextView j;
    private AnimatorSet m;
    private ImageView r;
    private int up;
    private ImageView xt;

    public ClickSlideUpView2(Context context) {
        super(context);
        this.m = new AnimatorSet();
        xt(context);
    }

    private void r() {
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "alphaColor", 0, 60);
        objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
        objectAnimatorOfInt.setDuration(2000L);
        objectAnimatorOfInt.setRepeatCount(-1);
        objectAnimatorOfInt.start();
    }

    private void xt(Context context) {
        addView(com.bytedance.sdk.component.adexpress.cw.j.xt(context));
        this.xt = (ImageView) findViewById(2097610751);
        this.cw = (ImageView) findViewById(2097610750);
        this.r = (ImageView) findViewById(2097610749);
        this.j = (TextView) findViewById(2097610748);
    }

    public float getAlphaColor() {
        return this.up;
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.SlideUpView
    public void j() {
        r();
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.SlideUpView
    protected void j(Context context) {
    }

    public void setAlphaColor(int i) {
        if (i < 0 || i > 60) {
            return;
        }
        int i2 = i + MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO;
        this.r.setColorFilter(Color.rgb(i2, i2, i2), PorterDuff.Mode.SRC_IN);
        int i3 = ((i + 20) % 60) + MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO;
        this.cw.setColorFilter(Color.rgb(i3, i3, i3), PorterDuff.Mode.SRC_IN);
        int i4 = ((i + 40) % 60) + MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO;
        this.xt.setColorFilter(Color.rgb(i4, i4, i4), PorterDuff.Mode.SRC_IN);
    }

    public void setButtonText(String str) {
        if (this.j == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.j.setText(str);
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.SlideUpView
    public void xt() {
        this.m.cancel();
    }
}
