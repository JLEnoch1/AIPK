package xyz.adscope.common.imageloader.inter;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes6.dex */
public interface IImageLoaderCallback {
    void failCallback(String str);

    void successCallback(Bitmap bitmap);
}
