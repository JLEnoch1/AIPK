package com.bytedance.sdk.component.adexpress.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.r.g;
import com.bytedance.sdk.component.adexpress.r.tl;
import com.bytedance.sdk.component.utils.p;

/* JADX INFO: loaded from: classes2.dex */
public class CircleLongPressView extends FrameLayout {
    private ImageView cw;
    private Context j;
    private AnimatorSet m;
    private TextView r;
    private RingProgressView up;
    private ImageView xt;

    public CircleLongPressView(Context context) {
        super(context);
        this.m = new AnimatorSet();
        this.j = context;
        up();
        m();
    }

    private void m() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.cw, "scaleX", 1.0f, 0.9f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.setRepeatMode(2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.cw, "scaleY", 1.0f, 0.9f);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.m.setDuration(800L);
        this.m.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    private void up() {
        FrameLayout frameLayout = new FrameLayout(this.j);
        this.up = new RingProgressView(this.j);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) tl.j(this.j, 95.0f), (int) tl.j(this.j, 95.0f));
        layoutParams.gravity = 17;
        frameLayout.addView(this.up, layoutParams);
        this.xt = new ImageView(this.j);
        int iJ = p.j(this.j, 60.0f);
        this.xt.setImageDrawable(g.j(1, null, null, new int[]{iJ, iJ}, Integer.valueOf(p.j(this.j, 1.0f)), Integer.valueOf(Color.parseColor("#80FFFFFF"))));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) tl.j(this.j, 75.0f), (int) tl.j(this.j, 75.0f));
        layoutParams2.gravity = 17;
        frameLayout.addView(this.xt, layoutParams2);
        this.cw = new ImageView(this.j);
        int iJ2 = p.j(this.j, 50.0f);
        this.cw.setImageDrawable(g.j(1, Integer.valueOf(Color.parseColor("#80FFFFFF")), null, new int[]{iJ2, iJ2}, null, null));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) tl.j(this.j, 63.0f), (int) tl.j(this.j, 63.0f));
        layoutParams3.gravity = 17;
        frameLayout.addView(this.cw, layoutParams3);
        addView(frameLayout);
        TextView textView = new TextView(this.j);
        this.r = textView;
        textView.setTextColor(-1);
        this.r.setMaxLines(1);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 81;
        addView(this.r, layoutParams4);
    }

    public void cw() {
        this.up.j();
    }

    public void j() {
        this.m.start();
    }

    public void r() {
        this.up.xt();
        this.up.cw();
    }

    public void setGuideText(String str) {
        this.r.setText(str);
    }

    public void xt() {
        this.m.cancel();
    }
}
