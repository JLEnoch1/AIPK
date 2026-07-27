package com.bytedance.adsdk.ugeno.widget.ratingbar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.GravityCompat;
import com.bytedance.adsdk.ugeno.cw;
import com.bytedance.adsdk.ugeno.m.r;
import com.bytedance.adsdk.ugeno.m.tl;

/* JADX INFO: loaded from: classes2.dex */
public class UGRatingBar extends FrameLayout {
    private Context ae;
    private double cw;
    private float j;
    private LinearLayout m;
    private float r;
    private cw tl;
    private LinearLayout up;
    private float xt;

    public UGRatingBar(Context context) {
        super(context);
        this.ae = context;
        this.up = new LinearLayout(context);
        this.m = new LinearLayout(context);
        this.up.setOrientation(0);
        this.up.setGravity(GravityCompat.START);
        this.m.setOrientation(0);
        this.m.setGravity(GravityCompat.START);
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) this.j, (int) this.xt);
        float f = this.r;
        layoutParams.leftMargin = (int) f;
        layoutParams.topMargin = 0;
        layoutParams.rightMargin = (int) f;
        layoutParams.bottomMargin = 1;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    public void j(double d, int i, int i2, float f, int i3) {
        removeAllViews();
        this.up.removeAllViews();
        this.m.removeAllViews();
        this.j = (int) tl.j(this.ae, f);
        this.xt = (int) tl.j(this.ae, f);
        this.cw = d;
        this.r = i3;
        for (int i4 = 0; i4 < 5; i4++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setImageResource(r.xt(this.ae, "tt_ugen_rating_star"));
            starImageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            this.m.addView(starImageView);
        }
        for (int i5 = 0; i5 < 5; i5++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageResource(r.xt(this.ae, "tt_ugen_rating_star"));
            starImageView2.setColorFilter(i2);
            this.up.addView(starImageView2);
        }
        addView(this.up);
        addView(this.m);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        cw cwVar = this.tl;
        if (cwVar != null) {
            cwVar.up();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cw cwVar = this.tl;
        if (cwVar != null) {
            cwVar.m();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        cw cwVar = this.tl;
        if (cwVar != null) {
            cwVar.j(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        cw cwVar = this.tl;
        if (cwVar != null) {
            cwVar.j(i, i2);
        }
        super.onMeasure(i, i2);
        this.up.measure(i, i2);
        double dFloor = Math.floor(this.cw);
        float f = this.r;
        float f2 = this.j;
        this.m.measure(View.MeasureSpec.makeMeasureSpec((int) ((((double) (f + f + f2)) * dFloor) + ((double) f) + ((this.cw - dFloor) * ((double) f2))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.up.getMeasuredHeight(), 1073741824));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        cw cwVar = this.tl;
        if (cwVar != null) {
            cwVar.xt(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        cw cwVar = this.tl;
        if (cwVar != null) {
            cwVar.j(z);
        }
    }

    public void j(cw cwVar) {
        this.tl = cwVar;
    }
}
