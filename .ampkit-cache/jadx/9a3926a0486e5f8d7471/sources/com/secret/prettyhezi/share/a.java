package com.secret.prettyhezi.share;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static Bitmap a(String str, Bitmap bitmap) {
        try {
            Matrix matrix = new Matrix();
            matrix.setScale(80.0f / bitmap.getWidth(), 80.0f / bitmap.getHeight());
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
            com.google.zxing.j jVar = new com.google.zxing.j();
            Hashtable hashtable = new Hashtable();
            hashtable.put(com.google.zxing.g.CHARACTER_SET, "UTF-8");
            hashtable.put(com.google.zxing.g.ERROR_CORRECTION, com.google.zxing.qrcode.decoder.f.H);
            s3.b bVarA = jVar.a(str, com.google.zxing.a.QR_CODE, g4.h.r(200.0f), g4.h.r(200.0f), hashtable);
            int i6 = bVarA.i();
            int iG = bVarA.g();
            int i7 = i6 / 2;
            int i8 = iG / 2;
            int[] iArr = new int[i6 * iG];
            for (int i9 = 0; i9 < iG; i9++) {
                for (int i10 = 0; i10 < i6; i10++) {
                    if (i10 > i7 - 40 && i10 < i7 + 40 && i9 > i8 - 40 && i9 < i8 + 40) {
                        iArr[(i9 * i6) + i10] = bitmapCreateBitmap.getPixel((i10 - i7) + 40, (i9 - i8) + 40);
                    } else if (bVarA.e(i10, i9)) {
                        iArr[(i9 * i6) + i10] = -16777216;
                    } else {
                        iArr[(i9 * i6) + i10] = -1;
                    }
                }
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i6, iG, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap2.setPixels(iArr, 0, i6, 0, 0, i6, iG);
            return bitmapCreateBitmap2;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Bitmap b(String str) {
        try {
            com.google.zxing.j jVar = new com.google.zxing.j();
            Hashtable hashtable = new Hashtable();
            hashtable.put(com.google.zxing.g.CHARACTER_SET, "UTF-8");
            hashtable.put(com.google.zxing.g.ERROR_CORRECTION, com.google.zxing.qrcode.decoder.f.H);
            s3.b bVarA = jVar.a(str, com.google.zxing.a.QR_CODE, g4.h.r(200.0f), g4.h.r(200.0f), hashtable);
            int i6 = bVarA.i();
            int iG = bVarA.g();
            int i7 = i6 / 2;
            int i8 = iG / 2;
            int[] iArr = new int[i6 * iG];
            for (int i9 = 0; i9 < iG; i9++) {
                for (int i10 = 0; i10 < i6; i10++) {
                    if (bVarA.e(i10, i9)) {
                        iArr[(i9 * i6) + i10] = -16777216;
                    } else {
                        iArr[(i9 * i6) + i10] = -1;
                    }
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i6, iG, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(iArr, 0, i6, 0, 0, i6, iG);
            return bitmapCreateBitmap;
        } catch (Exception unused) {
            return null;
        }
    }
}
