package com.bytedance.adsdk.ugeno.j;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class tl implements ae {
    private float cw;
    private View j;
    private float m;
    private float r;
    private float up;
    private float xt;

    public tl(View view) {
        this.j = view;
    }

    public void cw(float f) {
        View view = this.j;
        if (view == null) {
            return;
        }
        this.r = f;
        view.postInvalidate();
    }

    @Override // com.bytedance.adsdk.ugeno.j.ae
    public float getRipple() {
        return this.cw;
    }

    @Override // com.bytedance.adsdk.ugeno.j.ae
    public float getRubIn() {
        return this.m;
    }

    @Override // com.bytedance.adsdk.ugeno.j.ae
    public float getShine() {
        return this.r;
    }

    @Override // com.bytedance.adsdk.ugeno.j.ae
    public float getStretch() {
        return this.up;
    }

    public void j(float f) {
        View view = this.j;
        if (view == null) {
            return;
        }
        this.xt = f;
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setCornerRadius(f);
        }
    }

    public void r(float f) {
        this.up = f;
        this.j.postInvalidate();
    }

    public void up(float f) {
        this.m = f;
        this.j.postInvalidate();
    }

    public void xt(float f) {
        View view = this.j;
        if (view == null) {
            return;
        }
        this.cw = f;
        view.postInvalidate();
    }

    public float j() {
        return this.xt;
    }

    public void j(int i) {
        View view = this.j;
        if (view == null) {
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(i);
        } else if (background instanceof ColorDrawable) {
            ((ColorDrawable) background.mutate()).setColor(i);
        }
    }
}
