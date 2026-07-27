package com.secret.prettyhezi.controls;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: classes.dex */
public class q extends r {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f8561k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f8562l;

    public q(Context context, String str, int i6, int i7) {
        super(context, str);
        this.f8561k = i6;
        this.f8562l = i7;
    }

    @Override // com.secret.prettyhezi.controls.r
    protected void d(Bitmap bitmap) {
        int width;
        int height;
        if (bitmap != null) {
            if (this.f8561k * bitmap.getHeight() > this.f8562l * bitmap.getWidth()) {
                height = this.f8562l;
                width = (bitmap.getWidth() * height) / bitmap.getHeight();
            } else {
                width = this.f8561k;
                height = (bitmap.getHeight() * width) / bitmap.getWidth();
            }
            getLayoutParams().width = width;
            getLayoutParams().height = height;
            requestLayout();
            setBackground(new BitmapDrawable(bitmap));
        }
    }
}
