package com.bytedance.sdk.component.m.cw.xt;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static final ImageView.ScaleType j = ImageView.ScaleType.CENTER_INSIDE;
    public static final Bitmap.Config xt = Bitmap.Config.ARGB_4444;
    private final int ae;
    private final Bitmap.Config cw;
    private final int m;
    private int r;
    private final ImageView.ScaleType tl;
    private int up;
    private final int g = 3840;
    private final int oq = 104857600;

    public j(int i, int i2, ImageView.ScaleType scaleType, Bitmap.Config config, int i3, int i4) {
        this.cw = config;
        this.r = i;
        this.up = i2;
        this.tl = scaleType;
        this.m = i3;
        this.ae = i4;
        j(i, i2);
    }

    static int j(int i, int i2, int i3, int i4, int i5, int i6) {
        double dMin = Math.min(((double) i) / ((double) i3), ((double) i2) / ((double) i4));
        if (i5 > 0 && i6 > 0) {
            dMin = Math.max(dMin, Math.min(((double) Math.max(i, i2)) / ((double) Math.max(i5, i6)), ((double) Math.min(i, i2)) / ((double) Math.min(i5, i6))));
        }
        float f = 1.0f;
        while (true) {
            float f2 = 2.0f * f;
            if (f2 > dMin) {
                return (int) f;
            }
            f = f2;
        }
    }

    private static int j(int i, int i2, int i3, int i4, ImageView.ScaleType scaleType) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        if (scaleType == ImageView.ScaleType.FIT_XY) {
            return i == 0 ? i3 : i;
        }
        if (i == 0) {
            return (int) (((double) i3) * (((double) i2) / ((double) i4)));
        }
        if (i2 == 0) {
            return i;
        }
        double d = ((double) i4) / ((double) i3);
        if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            double d2 = i2;
            return ((double) i) * d < d2 ? (int) (d2 / d) : i;
        }
        double d3 = i2;
        return ((double) i) * d > d3 ? (int) (d3 / d) : i;
    }

    public Bitmap j(byte[] bArr) {
        Bitmap bitmapDecodeByteArray;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.r == 0 && this.up == 0) {
            options.inPreferredConfig = this.cw;
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            int iJ = j(this.r, this.up, i, i2, this.tl);
            int iJ2 = j(this.up, this.r, i2, i, this.tl);
            options.inJustDecodeBounds = false;
            options.inSampleSize = j(i, i2, iJ, iJ2, this.m, this.ae);
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (bitmapDecodeByteArray != null && (bitmapDecodeByteArray.getWidth() > iJ || bitmapDecodeByteArray.getHeight() > iJ2)) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, iJ, iJ2, true);
                if (bitmapCreateScaledBitmap != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                bitmapDecodeByteArray = bitmapCreateScaledBitmap;
            }
        }
        if (bitmapDecodeByteArray != null && bitmapDecodeByteArray.getByteCount() > 104857600) {
            int width = bitmapDecodeByteArray.getWidth() / 2;
            int height = bitmapDecodeByteArray.getHeight() / 2;
            if (width > 0 && height > 0) {
                Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapDecodeByteArray, width, height, true);
                if (bitmapCreateScaledBitmap2 != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                return bitmapCreateScaledBitmap2;
            }
        }
        return bitmapDecodeByteArray;
    }

    private void j(int i, int i2) {
        if (i > 3840 && i2 > 3840) {
            if (i > i2) {
                this.r = 3840;
                this.up = (i2 * 3840) / i;
                return;
            } else {
                this.r = (i * 3840) / i2;
                this.up = 3840;
                return;
            }
        }
        if (i > 3840) {
            this.r = 3840;
            this.up = (i2 * 3840) / i;
        } else if (i2 > 3840) {
            this.r = (i * 3840) / i2;
            this.up = 3840;
        }
    }
}
