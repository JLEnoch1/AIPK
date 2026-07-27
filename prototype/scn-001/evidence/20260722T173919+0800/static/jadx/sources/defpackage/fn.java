package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class fn {
    public static final float a(Bitmap bitmap, int i, int i2) {
        pn1.f(bitmap, "<this>");
        float width = bitmap.getWidth() / i;
        float height = bitmap.getHeight() / i2;
        e("width scale = " + width);
        e("height scale = " + height);
        return Math.max(1.0f, Math.min(width, height));
    }

    public static final void b(Bitmap bitmap, int i, int i2, int i3, int i4, OutputStream outputStream, int i5) {
        pn1.f(bitmap, "<this>");
        pn1.f(outputStream, "outputStream");
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        e("src width = " + width);
        e("src height = " + height);
        float fA = a(bitmap, i, i2);
        e("scale = " + fA);
        float f = width / fA;
        float f2 = height / fA;
        e("dst width = " + f);
        e("dst height = " + f2);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) f, (int) f2, true);
        pn1.e(bitmapCreateScaledBitmap, "createScaledBitmap(\n    …destH.toInt(), true\n    )");
        f(bitmapCreateScaledBitmap, i4).compress(d(i5), i3, outputStream);
    }

    public static final byte[] c(Bitmap bitmap, int i, int i2, int i3, int i4, int i5) {
        pn1.f(bitmap, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        b(bitmap, i, i2, i3, i4, byteArrayOutputStream, i5);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        pn1.e(byteArray, "outputStream.toByteArray()");
        return byteArray;
    }

    public static final Bitmap.CompressFormat d(int i) {
        return i != 1 ? i != 3 ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.PNG;
    }

    private static final void e(Object obj) {
        if (ii1.f22247c.a()) {
            if (obj == null) {
                obj = "null";
            }
            System.out.println(obj);
        }
    }

    public static final Bitmap f(Bitmap bitmap, int i) {
        pn1.f(bitmap, "<this>");
        if (i % 360 == 0) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(i);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
        pn1.e(bitmapCreateBitmap, "{\n        val matrix = M…ght, matrix, false)\n    }");
        return bitmapCreateBitmap;
    }
}
