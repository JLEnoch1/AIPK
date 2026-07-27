package com.bytedance.sdk.component.adexpress.r;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.widget.GifView;
import com.bytedance.sdk.component.utils.vl;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private static final byte[] j = j("VP8X");

    private static void cw(final ImageView imageView, byte[] bArr, int i, int i2) {
        if (!j(bArr)) {
            r(imageView, bArr, i, i2);
        } else {
            final com.bytedance.adsdk.j.j.j jVarJ = com.bytedance.adsdk.j.j.j.j(ByteBuffer.wrap(bArr));
            com.bytedance.sdk.component.utils.tl.xt().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.r.m.1
                @Override // java.lang.Runnable
                public void run() {
                    imageView.setImageDrawable(jVarJ);
                }
            });
        }
    }

    private static byte[] j(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new byte[1];
        }
    }

    private static void r(final ImageView imageView, byte[] bArr, int i, int i2) {
        final Bitmap bitmapJ = new com.bytedance.sdk.component.m.cw.xt.j(i, i2, imageView.getScaleType(), Bitmap.Config.RGB_565, i, i2).j(bArr);
        if (bitmapJ != null) {
            com.bytedance.sdk.component.utils.tl.xt().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.r.m.2
                @Override // java.lang.Runnable
                public void run() {
                    imageView.setImageBitmap(bitmapJ);
                }
            });
        }
    }

    public static void xt(ImageView imageView, byte[] bArr, int i, int i2) {
        try {
            if (imageView instanceof GifView) {
                ((GifView) imageView).j(bArr, false);
                return;
            }
            if (TextUtils.equals("png", com.bytedance.sdk.component.utils.g.j(Arrays.copyOfRange(bArr, 0, com.bytedance.sdk.component.utils.g.j())))) {
                cw(imageView, bArr, i, i2);
            } else if (j(bArr, 0)) {
                j(imageView, bArr, i, i2);
            } else {
                r(imageView, bArr, i, i2);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static boolean j(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return false;
        }
        return j.j(bArr);
    }

    public static void j(final ImageView imageView, byte[] bArr, int i, int i2) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                final Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(byteBufferWrap));
                com.bytedance.sdk.component.utils.tl.xt().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.r.m.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Drawable drawable = drawableDecodeDrawable;
                        if (drawable instanceof AnimatedImageDrawable) {
                            ((AnimatedImageDrawable) drawable).start();
                        }
                        imageView.setImageDrawable(drawableDecodeDrawable);
                    }
                });
                return;
            } catch (IOException e) {
                vl.j(e);
                return;
            }
        }
        r(imageView, bArr, i, i2);
    }

    public static boolean j(byte[] bArr, int i) {
        try {
            boolean zJ = j(bArr, i + 12, j);
            int i2 = i + 20;
            if (bArr.length <= i2) {
                return false;
            }
            return zJ && ((bArr[i2] & 2) == 2);
        } catch (Throwable th) {
            vl.j(th);
            return false;
        }
    }

    private static boolean j(byte[] bArr, int i, byte[] bArr2) {
        if (bArr2 == null || bArr == null || bArr2.length + i > bArr.length) {
            return false;
        }
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            if (bArr[i2 + i] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }
}
