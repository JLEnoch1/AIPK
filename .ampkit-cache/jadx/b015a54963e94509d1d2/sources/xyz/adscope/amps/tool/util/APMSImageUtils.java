package xyz.adscope.amps.tool.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class APMSImageUtils {
    private static int[] calculateHistogram(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[64];
        int i = width * height;
        int[] iArr2 = new int[i];
        bitmap.getPixels(iArr2, 0, width, 0, 0, width, height);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr2[i2];
            int i4 = ((i3 & 255) >> 6) | ((((i3 >> 16) & 255) >> 6) << 4) | ((((i3 >> 8) & 255) >> 6) << 2);
            iArr[i4] = iArr[i4] + 1;
        }
        return iArr;
    }

    private static int calculateInSampleSize(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        int i5 = 1;
        if (i3 > i2 || i4 > i) {
            int i6 = i3 / 2;
            int i7 = i4 / 2;
            while (i6 / i5 >= i2 && i7 / i5 >= i) {
                i5 *= 2;
            }
        }
        return i5;
    }

    public static float calculateSimilarityBalanced(Bitmap bitmap, Bitmap bitmap2) {
        return compareHistograms(calculateHistogram(createThumbnail(bitmap, 64)), calculateHistogram(createThumbnail(bitmap2, 64)));
    }

    public static float calculateSimilarityFast(Bitmap bitmap, Bitmap bitmap2) {
        return comparePixels(createThumbnail(bitmap, 32), createThumbnail(bitmap2, 32));
    }

    private static float compareHistograms(int[] iArr, int[] iArr2) {
        double dSqrt = 0.0d;
        double d = 0.0d;
        double d2 = 0.0d;
        for (int i = 0; i < iArr.length; i++) {
            d += (double) iArr[i];
            d2 += (double) iArr2[i];
        }
        if (d == 0.0d || d2 == 0.0d) {
            return 0.0f;
        }
        for (int i2 = 0; i2 < iArr.length; i2++) {
            dSqrt += Math.sqrt((((double) iArr[i2]) / d) * (((double) iArr2[i2]) / d2));
        }
        return (float) dSqrt;
    }

    private static float comparePixels(Bitmap bitmap, Bitmap bitmap2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * height;
        if (width != bitmap2.getWidth() || height != bitmap2.getHeight()) {
            return 0.0f;
        }
        int[] iArr = new int[i];
        int[] iArr2 = new int[i];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        bitmap2.getPixels(iArr2, 0, width, 0, 0, width, height);
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = iArr[i3];
            int i5 = (i4 >> 16) & 255;
            int i6 = (i4 >> 8) & 255;
            int i7 = iArr2[i3];
            if (Math.abs(i5 - ((i7 >> 16) & 255)) + Math.abs(i6 - ((i7 >> 8) & 255)) + Math.abs((i4 & 255) - (i7 & 255)) > 25) {
                i2++;
            }
        }
        return 1.0f - (i2 / i);
    }

    private static Bitmap createThumbnail(Bitmap bitmap, int i) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = i;
        float fMin = Math.min(f / width, f / height);
        Matrix matrix = new Matrix();
        matrix.postScale(fMin, fMin);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public static Bitmap decodeSampledBitmap(File file) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(file.getAbsolutePath(), options);
            options.inSampleSize = calculateInSampleSize(options, 1024, 1024);
            options.inJustDecodeBounds = false;
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            options.inMutable = false;
            return BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        } catch (Exception | OutOfMemoryError unused) {
            return null;
        }
    }
}
