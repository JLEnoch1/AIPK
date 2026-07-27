package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.GravityCompat;
import com.bytedance.sdk.component.adexpress.dynamic.r.qv;
import com.bytedance.sdk.component.adexpress.r.tl;
import com.bytedance.sdk.component.utils.kt;

/* JADX INFO: loaded from: classes2.dex */
public class TTRatingBar2 extends FrameLayout {
    private static final int g = (qv.xt("", 0.0f, true)[1] / 2) + 1;
    private static final int oq = (qv.xt("", 0.0f, true)[1] / 2) + 3;
    private double ae;
    private float cw;
    LinearLayout j;
    private Drawable m;
    private float r;
    private float tl;
    private Drawable up;
    LinearLayout xt;

    public TTRatingBar2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = new LinearLayout(getContext());
        this.xt = new LinearLayout(getContext());
        this.j.setOrientation(0);
        this.j.setGravity(GravityCompat.START);
        this.xt.setOrientation(0);
        this.xt.setGravity(GravityCompat.START);
        this.up = kt.cw(context, "tt_star_thick");
        this.m = kt.cw(context, "tt_star");
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams((int) this.cw, (int) this.r));
        imageView.setPadding(1, g, 1, oq);
        return imageView;
    }

    public Drawable getStarEmptyDrawable() {
        return this.up;
    }

    public Drawable getStarFillDrawable() {
        return this.m;
    }

    public void j(double d, int i, int i2, int i3) {
        float f = i2;
        this.cw = (int) tl.cw(getContext(), f);
        this.r = (int) tl.cw(getContext(), f);
        this.ae = d;
        this.tl = i3;
        removeAllViews();
        for (int i4 = 0; i4 < 5; i4++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            starImageView.setImageDrawable(getStarFillDrawable());
            this.xt.addView(starImageView);
        }
        for (int i5 = 0; i5 < 5; i5++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageDrawable(getStarEmptyDrawable());
            this.j.addView(starImageView2);
        }
        addView(this.j);
        addView(this.xt);
        requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.j.measure(i, i2);
        double d = this.ae;
        float f = this.cw;
        this.xt.measure(View.MeasureSpec.makeMeasureSpec((int) (((double) ((((int) d) * f) + 1.0f)) + (((double) (f - 2.0f)) * (d - ((double) ((int) d))))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.j.getMeasuredHeight(), 1073741824));
        if (this.tl > 0.0f) {
            this.j.setPadding(0, ((int) (r7.getMeasuredHeight() - this.tl)) / 2, 0, 0);
            this.xt.setPadding(0, ((int) (this.j.getMeasuredHeight() - this.tl)) / 2, 0, 0);
        }
    }
}
