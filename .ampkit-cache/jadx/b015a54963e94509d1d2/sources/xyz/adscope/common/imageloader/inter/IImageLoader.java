package xyz.adscope.common.imageloader.inter;

import android.content.Context;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes6.dex */
public interface IImageLoader {
    void loadCacheImage(Context context, String str, boolean z, IImageLoaderCallback iImageLoaderCallback);

    void loadImage(Context context, String str, IImageLoaderCallback iImageLoaderCallback);

    void loadImage(Context context, String str, boolean z, IImageLoaderCallback iImageLoaderCallback);

    void loadImage(ImageView imageView, String str);
}
