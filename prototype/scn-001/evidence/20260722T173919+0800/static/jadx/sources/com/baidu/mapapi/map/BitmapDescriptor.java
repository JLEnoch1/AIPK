package com.baidu.mapapi.map;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import com.litepal_n.crud.LitePalSupport;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public final class BitmapDescriptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Bitmap f4672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bundle f4673b;

    BitmapDescriptor(Bitmap bitmap) {
        if (bitmap != null) {
            this.f4672a = a(bitmap, bitmap.getWidth(), bitmap.getHeight());
        }
    }

    private Bitmap a(Bitmap bitmap, int i, int i2) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    byte[] b() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f4672a.getWidth() * this.f4672a.getHeight() * 4);
        this.f4672a.copyPixelsToBuffer(byteBufferAllocate);
        return byteBufferAllocate.array();
    }

    public void clearCache() {
        Bundle bundle = this.f4673b;
        if (bundle != null) {
            bundle.clear();
            this.f4673b = null;
        }
    }

    public Bitmap getBitmap() {
        return this.f4672a;
    }

    public void recycle() {
        Bitmap bitmap = this.f4672a;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f4672a.recycle();
        this.f4672a = null;
    }

    Bundle a() {
        MessageDigest messageDigest;
        if (this.f4672a != null) {
            if (this.f4673b == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("image_width", this.f4672a.getWidth());
                bundle.putInt("image_height", this.f4672a.getHeight());
                byte[] bArrB = b();
                bundle.putByteArray("image_data", bArrB);
                try {
                    messageDigest = MessageDigest.getInstance(LitePalSupport.MD5);
                } catch (NoSuchAlgorithmException e) {
                    e.printStackTrace();
                    messageDigest = null;
                }
                if (messageDigest != null) {
                    messageDigest.update(bArrB, 0, bArrB.length);
                    byte[] bArrDigest = messageDigest.digest();
                    StringBuilder sb = new StringBuilder("");
                    for (byte b2 : bArrDigest) {
                        sb.append(Integer.toString((b2 & 255) + 256, 16).substring(1));
                    }
                    bundle.putString("image_hashcode", sb.toString());
                }
                this.f4673b = bundle;
            }
            return this.f4673b;
        }
        throw new IllegalStateException("BDMapSDKException: the bitmap has been recycled! you can not use it again");
    }
}
