package com.bytedance.sdk.openadsdk.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.kt;

/* JADX INFO: loaded from: classes3.dex */
public class TTRatingBar extends LinearLayout {
    private Drawable ae;
    private int cw;
    private Drawable g;
    private int j;
    private float m;
    private float r;
    private Drawable tl;
    private float up;
    private int xt;

    public TTRatingBar(Context context) {
        super(context);
        this.j = 5;
        this.xt = 0;
        this.cw = 0;
        j(context);
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams(Math.round(this.r), Math.round(this.up)));
        imageView.setPadding(0, 0, Math.round(this.m), 0);
        return imageView;
    }

    private void j(Context context) {
        setOrientation(0);
        this.ae = kt.cw(context, "tt_star_empty_bg");
        this.tl = kt.cw(context, "tt_star_full_bg");
        this.g = kt.cw(context, "tt_star_empty_bg");
        this.r = j(context, 15.0f);
        this.up = j(context, 15.0f);
        this.m = j(context, 5.0f);
    }

    public Drawable getStarEmptyDrawable() {
        return this.ae;
    }

    public int getStarEmptyNum() {
        return this.cw;
    }

    public Drawable getStarFillDrawable() {
        return this.tl;
    }

    public int getStarFillNum() {
        return this.j;
    }

    public Drawable getStarHalfDrawable() {
        return this.g;
    }

    public int getStarHalfNum() {
        return this.xt;
    }

    public float getStarImageHeight() {
        return this.up;
    }

    public float getStarImagePadding() {
        return this.m;
    }

    public float getStarImageWidth() {
        return this.r;
    }

    public void setStarEmptyDrawable(Drawable drawable) {
        this.ae = drawable;
    }

    public void setStarEmptyNum(int i) {
        this.cw = i;
    }

    public void setStarFillDrawable(Drawable drawable) {
        this.tl = drawable;
    }

    public void setStarFillNum(int i) {
        this.j = i;
    }

    public void setStarHalfDrawable(Drawable drawable) {
        this.g = drawable;
    }

    public void setStarHalfNum(int i) {
        this.xt = i;
    }

    public void setStarImageHeight(float f) {
        this.up = f;
    }

    public void setStarImagePadding(float f) {
        this.m = f;
    }

    public void setStarImageWidth(float f) {
        this.r = f;
    }

    private int j(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void j() {
        removeAllViews();
        for (int i = 0; i < getStarFillNum(); i++) {
            ImageView starImageView = getStarImageView();
            starImageView.setImageDrawable(getStarFillDrawable());
            addView(starImageView);
        }
        for (int i2 = 0; i2 < getStarHalfNum(); i2++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setImageDrawable(getStarHalfDrawable());
            addView(starImageView2);
        }
        for (int i3 = 0; i3 < getStarEmptyNum(); i3++) {
            ImageView starImageView3 = getStarImageView();
            starImageView3.setImageDrawable(getStarEmptyDrawable());
            addView(starImageView3);
        }
    }
}
