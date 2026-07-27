package com.secret.prettyhezi.controls;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class p extends r {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f8558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f8559l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f8560m;

    public p(Context context, String str) {
        super(context, str);
        this.f8559l = 0;
        this.f8560m = 0;
        this.f8558k = str;
    }

    @Override // com.secret.prettyhezi.controls.r
    protected void d(Bitmap bitmap) {
        int i6;
        int i7;
        int i8;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0) {
            int i9 = this.f8559l;
            if (i9 <= 0 || (i8 = this.f8560m) <= 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (layoutParams != null && (i6 = layoutParams.width) > 0 && (i7 = layoutParams.height) > 0) {
                    height = i7;
                    width = i6;
                }
            } else {
                width = i9;
                height = i8;
            }
        }
        if (bitmap == null || width <= 0 || height <= 0) {
            return;
        }
        Bitmap bitmapC = b.c(bitmap, width / height);
        setBackground(new BitmapDrawable(bitmapC));
        if (bitmapC != bitmap) {
            bitmap.recycle();
        }
    }

    public p(Context context, String str, int i6, int i7) {
        super(context, str);
        this.f8558k = str;
        this.f8559l = i6;
        this.f8560m = i7;
    }
}
