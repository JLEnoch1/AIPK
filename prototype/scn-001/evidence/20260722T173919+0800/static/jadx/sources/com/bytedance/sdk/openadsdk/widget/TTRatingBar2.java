package com.bytedance.sdk.openadsdk.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.GravityCompat;
import com.bytedance.sdk.component.utils.kt;

/* JADX INFO: loaded from: classes3.dex */
public class TTRatingBar2 extends FrameLayout {
    private int ae;
    private int cw;
    private int g;
    LinearLayout j;
    private int m;
    private Drawable oq;
    private Drawable qv;
    private int r;
    private int tl;
    private double up;
    LinearLayout xt;

    public TTRatingBar2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = new LinearLayout(getContext());
        this.xt = new LinearLayout(getContext());
        this.j.setOrientation(0);
        this.j.setGravity(GravityCompat.START);
        this.xt.setOrientation(0);
        this.xt.setGravity(GravityCompat.START);
        this.oq = kt.cw(context, "tt_ratingbar_empty_star2");
        this.qv = kt.cw(context, "tt_ratingbar_full_star2");
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.cw, this.r);
        layoutParams.leftMargin = this.m;
        layoutParams.topMargin = this.ae;
        layoutParams.rightMargin = this.tl;
        layoutParams.bottomMargin = this.g;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    public Drawable getEmptyStarDrawable() {
        return this.oq;
    }

    public Drawable getFillStarDrawable() {
        return this.qv;
    }

    public void j(int i, int i2) {
        this.cw = i2;
        this.r = i;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.j.measure(i, i2);
        double dFloor = Math.floor(this.up);
        int i3 = this.m;
        int i4 = this.tl + i3;
        int i5 = this.cw;
        this.xt.measure(View.MeasureSpec.makeMeasureSpec((int) ((((double) (i4 + i5)) * dFloor) + ((double) i3) + ((this.up - dFloor) * ((double) i5))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.j.getMeasuredHeight(), 1073741824));
    }

    public void setRating(double d) {
        this.up = d;
    }

    public void j() {
        removeAllViews();
        for (int i = 0; i < 5; i++) {
            ImageView starImageView = getStarImageView();
            starImageView.setImageDrawable(getFillStarDrawable());
            this.xt.addView(starImageView);
        }
        for (int i2 = 0; i2 < 5; i2++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setImageDrawable(getEmptyStarDrawable());
            this.j.addView(starImageView2);
        }
        addView(this.j);
        addView(this.xt);
        requestLayout();
    }

    public void j(int i, int i2, int i3, int i4) {
        this.m = i;
        this.ae = i2;
        this.tl = i3;
        this.g = i4;
    }
}
