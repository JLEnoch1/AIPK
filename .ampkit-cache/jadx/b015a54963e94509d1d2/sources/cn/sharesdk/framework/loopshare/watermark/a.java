package cn.sharesdk.framework.loopshare.watermark;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.onekeyshare.OnekeyShare;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f2785b = 15;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f2786c = 270;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int[] f2784a = new int[3];
    private static float[] d = {60.0f, 30.0f, 10.0f};
    private static int e = -1;
    private static int f = 0;
    private static int g = 100;

    public static boolean a(String str, String[] strArr) {
        try {
            Paint paint = new Paint(1);
            paint.setColor(e);
            f2786c = 0;
            f2785b = 0;
            for (int i = 0; i < strArr.length; i++) {
                paint.setTextSize(d[i]);
                Rect rect = new Rect();
                String str2 = strArr[i];
                paint.getTextBounds(str2, 0, str2.length(), rect);
                if (f2786c < rect.width()) {
                    f2786c = rect.width();
                }
                f2784a[i] = rect.height();
                f2785b += rect.height() * 2;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(f2786c, f2785b, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawColor(f);
            int i2 = 0;
            for (int i3 = 0; i3 < strArr.length; i3++) {
                paint.setTextSize(d[i3]);
                int[] iArr = f2784a;
                i2 += iArr[i3];
                if (i3 > 0) {
                    i2 += iArr[i3 - 1];
                }
                canvas.drawText(strArr[i3], 0.0f, i2, paint);
            }
            SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, "path:" + str);
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, g, new FileOutputStream(str));
            g.f2807a = f2786c;
            g.f2808b = f2785b;
            return true;
        } catch (Throwable th) {
            SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, "e:" + th.toString());
            SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, "writeImage catch: " + th);
            return false;
        }
    }
}
