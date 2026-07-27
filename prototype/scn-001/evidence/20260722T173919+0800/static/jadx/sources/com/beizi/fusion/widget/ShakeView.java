package com.beizi.fusion.widget;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.beizi.fusion.R;

/* JADX INFO: loaded from: classes2.dex */
public class ShakeView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ImageView f7516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView f7517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7518c;
    private String d;
    private AnimationDrawable e;
    private boolean f;

    public ShakeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f7518c = false;
        init(context);
    }

    private void a() {
        removeAllViews();
        ImageView imageView = new ImageView(getContext());
        this.f7516a = imageView;
        imageView.setBackgroundResource(R.drawable.anim_shake_download);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        setOrientation(1);
        addView(this.f7516a, layoutParams);
        this.e = (AnimationDrawable) this.f7516a.getBackground();
    }

    public void init(Context context) {
        if (this.f7518c) {
            return;
        }
        this.f7518c = true;
        ImageView imageView = new ImageView(context);
        this.f7516a = imageView;
        imageView.setBackgroundResource(R.drawable.anim_shake);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        setOrientation(1);
        addView(this.f7516a, layoutParams);
        this.e = (AnimationDrawable) this.f7516a.getBackground();
    }

    public void setDownloadApp(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        this.f = zBooleanValue;
        if (zBooleanValue) {
            a();
        }
    }

    public void setTitleText(String str) {
        this.d = str;
        TextView textView = this.f7517b;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void startShake() {
        AnimationDrawable animationDrawable = this.e;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
    }

    public void stopShake() {
        AnimationDrawable animationDrawable = this.e;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
    }

    public void updateTwistRollAnim() {
        removeAllViews();
        ImageView imageView = new ImageView(getContext());
        this.f7516a = imageView;
        imageView.setBackgroundResource(R.drawable.beizi_twist_roll);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        setOrientation(1);
        addView(this.f7516a, layoutParams);
        this.e = (AnimationDrawable) this.f7516a.getBackground();
    }

    public ShakeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7518c = false;
        init(context);
    }

    public ShakeView(Context context) {
        super(context);
        this.f7518c = false;
        init(context);
    }
}
