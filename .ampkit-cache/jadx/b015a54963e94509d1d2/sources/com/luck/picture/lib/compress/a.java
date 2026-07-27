package com.luck.picture.lib.compress;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import defpackage.ol1;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ol1 f13098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private File f13099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13100c;
    private int d;
    private boolean e;
    private int f;

    a(ol1 ol1Var, File file, boolean z, int i) throws IOException {
        this.f13099b = file;
        this.f13098a = ol1Var;
        this.e = z;
        this.f = i <= 0 ? 80 : i;
        if (ol1Var.a() != null && ol1Var.a().t() > 0 && ol1Var.a().f() > 0) {
            this.f13100c = ol1Var.a().t();
            this.d = ol1Var.a().f();
            return;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        BitmapFactory.decodeStream(ol1Var.open(), null, options);
        this.f13100c = options.outWidth;
        this.d = options.outHeight;
    }

    private int b() {
        int i = this.f13100c;
        if (i % 2 == 1) {
            i++;
        }
        this.f13100c = i;
        int i2 = this.d;
        if (i2 % 2 == 1) {
            i2++;
        }
        this.d = i2;
        int iMax = Math.max(i, i2);
        float fMin = Math.min(this.f13100c, this.d) / iMax;
        if (fMin > 1.0f || fMin <= 0.5625d) {
            double d = fMin;
            if (d > 0.5625d || d <= 0.5d) {
                return (int) Math.ceil(((double) iMax) / (1280.0d / d));
            }
            int i3 = iMax / 1280;
            if (i3 == 0) {
                return 1;
            }
            return i3;
        }
        if (iMax < 1664) {
            return 1;
        }
        if (iMax < 4990) {
            return 2;
        }
        if (iMax <= 4990 || iMax >= 10240) {
            return iMax / 1280;
        }
        return 4;
    }

    private Bitmap c(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    File a() throws IOException {
        int iL;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = b();
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(this.f13098a.open(), null, options);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (this.f13098a.a() != null && !this.f13098a.a().w() && Checker.SINGLE.isJPG(this.f13098a.a().i()) && (iL = this.f13098a.a().l()) > 0) {
            boolean z = true;
            if (iL == 3) {
                iL = 180;
            } else if (iL == 6) {
                iL = 90;
            } else if (iL != 8) {
                z = false;
            } else {
                iL = 270;
            }
            if (z) {
                bitmapDecodeStream = c(bitmapDecodeStream, iL);
            }
        }
        if (bitmapDecodeStream != null) {
            int i = this.f;
            if (i <= 0 || i > 100) {
                i = 80;
            }
            this.f = i;
            bitmapDecodeStream.compress(this.e ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            bitmapDecodeStream.recycle();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(this.f13099b);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStream.flush();
        fileOutputStream.close();
        byteArrayOutputStream.close();
        return this.f13099b;
    }
}
