package xyz.adscope.common.v2.image.loader;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes6.dex */
public interface IBitmapResult {
    void onImageLoadFailed();

    void onImageLoaded(Bitmap bitmap);
}
