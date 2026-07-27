package com.bytedance.adsdk.j.j.j;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class jy extends tl<com.bytedance.adsdk.j.j.xt.j, com.bytedance.adsdk.j.j.xt.xt> {
    static final /* synthetic */ boolean j = true;

    public jy(com.bytedance.adsdk.j.j.xt.j jVar) {
        super(jVar);
    }

    @Override // com.bytedance.adsdk.j.j.j.tl
    public Bitmap j(Canvas canvas, Paint paint, int i, Bitmap bitmap, com.bytedance.adsdk.j.j.xt.xt xtVar) {
        Bitmap bitmapDecodeStream;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inSampleSize = i;
        options.inMutable = true;
        options.inBitmap = bitmap;
        Bitmap bitmap2 = null;
        try {
            ((com.bytedance.adsdk.j.j.xt.j) this.ae).d_();
            try {
                bitmapDecodeStream = BitmapFactory.decodeStream(((com.bytedance.adsdk.j.j.xt.j) this.ae).up(), null, options);
            } catch (IllegalArgumentException unused) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inJustDecodeBounds = false;
                options2.inSampleSize = i;
                options2.inMutable = true;
                bitmapDecodeStream = BitmapFactory.decodeStream(((com.bytedance.adsdk.j.j.xt.j) this.ae).up(), null, options2);
            }
        } catch (IOException e) {
            e = e;
            com.bytedance.sdk.component.utils.vl.j(e);
            return bitmap2;
        }
        try {
            if (!j && bitmapDecodeStream == null) {
                throw new AssertionError();
            }
            paint.setXfermode(null);
            canvas.drawBitmap(bitmapDecodeStream, 0.0f, 0.0f, paint);
            return bitmapDecodeStream;
        } catch (IOException e2) {
            e = e2;
            bitmap2 = bitmapDecodeStream;
            com.bytedance.sdk.component.utils.vl.j(e);
            return bitmap2;
        }
    }
}
