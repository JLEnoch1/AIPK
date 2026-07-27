package com.beizi.fusion.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.beizi.fusion.R;

/* JADX INFO: loaded from: classes2.dex */
public class SlideClickView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f7523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f7524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f7525c;
    private String d;
    private int e;
    private int f;
    private int g;
    private AnimationDrawable h;

    public SlideClickView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f7523a = false;
        this.f = 45;
        this.g = 45;
        init(context);
    }

    private void a() {
        AnimationDrawable animationDrawable = new AnimationDrawable();
        this.h = animationDrawable;
        animationDrawable.addFrame(getResources().getDrawable(R.drawable.slide_down_one), 600);
        this.h.addFrame(getResources().getDrawable(R.drawable.slide_down_two), 600);
        this.h.addFrame(getResources().getDrawable(R.drawable.slide_down_three), 600);
        this.h.setOneShot(false);
        ImageView imageView = this.f7524b;
        if (imageView != null) {
            imageView.setImageDrawable(this.h);
        }
    }

    public void init(Context context) {
        if (this.f7523a) {
            return;
        }
        this.f7523a = true;
        TextView textView = new TextView(context);
        this.f7525c = textView;
        textView.setGravity(17);
        this.f7524b = new ImageView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        setOrientation(1);
        setGravity(17);
        addView(this.f7525c, layoutParams);
        addView(this.f7524b, layoutParams2);
        a();
    }

    public void setImageWidthAndHeight(int i, int i2) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i2);
        ImageView imageView = this.f7524b;
        if (imageView != null) {
            imageView.setLayoutParams(layoutParams);
        }
    }

    public void setTitleFont(int i) {
        TextView textView;
        this.e = i;
        if (i == 0 || (textView = this.f7525c) == null) {
            return;
        }
        textView.setTextSize(2, i);
    }

    public void setTitleText(String str) {
        TextView textView;
        this.d = str;
        if (TextUtils.isEmpty(str) || (textView = this.f7525c) == null) {
            return;
        }
        textView.setText(str);
        this.f7525c.setTypeface(Typeface.DEFAULT, 1);
        this.f7525c.setTextColor(Color.parseColor("#FFFFFFFF"));
        this.f7525c.setShadowLayer(5.0f, 1.0f, 1.0f, Color.parseColor("#80000000"));
    }

    public void startAnim() {
        AnimationDrawable animationDrawable = this.h;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
    }

    public void stopAnim() {
        AnimationDrawable animationDrawable = this.h;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
    }

    public SlideClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7523a = false;
        this.f = 45;
        this.g = 45;
        init(context);
    }

    public SlideClickView(Context context) {
        super(context);
        this.f7523a = false;
        this.f = 45;
        this.g = 45;
        init(context);
    }
}
