package xyz.adscope.amps.tool.util;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.uc.crashsdk.export.LogType;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import xyz.adscope.amps.common.AMPSConstants;
import xyz.adscope.amps.tool.material.inner.OnBitmapCapturedListener;
import xyz.adscope.amps.tool.util.AMPSViewToBitmapUtil;
import xyz.adscope.common.tool.LogUtil;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSViewToBitmapUtil {
    private static final int DEFAULT_DIMENSION_THRESHOLD = 1920;
    private static final int DEFAULT_SCALE_SIZE = 2;
    private static final int DEFAULT_SIZE_THRESHOLD = 2073600;

    private static void calculateHistogram(Bitmap bitmap, int[] iArr) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * height;
        Arrays.fill(iArr, 0);
        for (int i2 = 0; i2 < height; i2++) {
            for (int i3 = 0; i3 < width; i3++) {
                int pixel = bitmap.getPixel(i3, i2);
                int iRed = Color.red(pixel);
                iArr[iRed] = iArr[iRed] + 1;
                int iGreen = Color.green(pixel) + 256;
                iArr[iGreen] = iArr[iGreen] + 1;
                int iBlue = Color.blue(pixel) + 512;
                iArr[iBlue] = iArr[iBlue] + 1;
            }
        }
        for (int i4 = 0; i4 < iArr.length; i4++) {
            iArr[i4] = iArr[i4] / i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void drawViewGroupWithoutSurfaceViews(android.view.ViewGroup r8, android.graphics.Canvas r9, int[] r10, int r11) {
        /*
            r0 = 0
            r1 = 0
        L2:
            int r2 = r8.getChildCount()
            if (r1 >= r2) goto L59
            android.view.View r2 = r8.getChildAt(r1)
            boolean r3 = r2 instanceof android.view.SurfaceView
            if (r3 == 0) goto L11
            goto L56
        L11:
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L22
            r3 = r2
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            android.view.SurfaceView r4 = findViewForSurfaceView(r3)
            if (r4 == 0) goto L22
            drawViewGroupWithoutSurfaceViews(r3, r9, r10, r11)
            goto L56
        L22:
            int r3 = r2.getVisibility()
            if (r3 != 0) goto L56
            r3 = 2
            int[] r3 = new int[r3]
            r2.getLocationInWindow(r3)
            r4 = r3[r0]
            r5 = r10[r0]
            int r4 = r4 - r5
            r5 = 1
            r3 = r3[r5]
            r5 = r10[r5]
            int r3 = r3 - r5
            android.graphics.Matrix r5 = new android.graphics.Matrix
            r5.<init>()
            r6 = 1065353216(0x3f800000, float:1.0)
            float r7 = (float) r11
            float r6 = r6 / r7
            r5.setScale(r6, r6)
            r9.setMatrix(r5)
            r9.save()
            float r4 = (float) r4
            float r3 = (float) r3
            r9.translate(r4, r3)
            r2.draw(r9)
            r9.restore()
        L56:
            int r1 = r1 + 1
            goto L2
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xyz.adscope.amps.tool.util.AMPSViewToBitmapUtil.drawViewGroupWithoutSurfaceViews(android.view.ViewGroup, android.graphics.Canvas, int[], int):void");
    }

    public static SurfaceView findViewForSurfaceView(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof SurfaceView) {
                return (SurfaceView) childAt;
            }
            if (childAt instanceof ViewGroup) {
                return findViewForSurfaceView((ViewGroup) childAt);
            }
        }
        return null;
    }

    public static void getBitmapFromView(Context context, final View view, final OnBitmapCapturedListener onBitmapCapturedListener) {
        try {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width <= 0 || height <= 0) {
                view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                width = view.getWidth();
                height = view.getHeight();
            }
            if (width > 0 && height > 0) {
                final int i = shouldScaleView(width, height, DEFAULT_SIZE_THRESHOLD, DEFAULT_DIMENSION_THRESHOLD) ? 2 : 1;
                final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(1, view.getMeasuredWidth() / i), Math.max(1, view.getMeasuredHeight() / i), Bitmap.Config.RGB_565);
                SurfaceView surfaceViewFindViewForSurfaceView = view instanceof ViewGroup ? findViewForSurfaceView((ViewGroup) view) : null;
                if (Build.VERSION.SDK_INT < 26) {
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    Matrix matrix = new Matrix();
                    float f = 1.0f / i;
                    matrix.setScale(f, f);
                    canvas.setMatrix(matrix);
                    view.draw(canvas);
                    onBitmapCapturedListener.onBitmapCaptured(bitmapCreateBitmap);
                    return;
                }
                final int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                if (surfaceViewFindViewForSurfaceView != null && surfaceViewFindViewForSurfaceView.getHolder().getSurface().isValid()) {
                    PixelCopy.request(surfaceViewFindViewForSurfaceView, (Rect) null, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: l
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i2) {
                            AMPSViewToBitmapUtil.lambda$getBitmapFromView$0(bitmapCreateBitmap, view, iArr, i, onBitmapCapturedListener, i2);
                        }
                    }, new Handler(Looper.getMainLooper()));
                } else {
                    int i2 = iArr[0];
                    PixelCopy.request(((Activity) context).getWindow(), new Rect(i2, iArr[1], view.getWidth() + i2, iArr[1] + view.getHeight()), bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: m
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i3) {
                            AMPSViewToBitmapUtil.lambda$getBitmapFromView$1(onBitmapCapturedListener, bitmapCreateBitmap, i3);
                        }
                    }, new Handler(Looper.getMainLooper()));
                }
            }
        } catch (Exception e) {
            LogUtil.e(AMPSConstants.AMPS_LOG_TAG, "getBitmapFromView Exception Message:" + e.getMessage());
        }
    }

    public static double histogramSimilarity(Bitmap bitmap, Bitmap bitmap2) {
        int[] iArr = new int[LogType.UNEXP_OTHER];
        int[] iArr2 = new int[LogType.UNEXP_OTHER];
        calculateHistogram(bitmap, iArr);
        calculateHistogram(bitmap2, iArr2);
        double dSqrt = 0.0d;
        for (int i = 0; i < 768; i++) {
            dSqrt += Math.sqrt(iArr[i] * iArr2[i]);
        }
        return dSqrt * 100.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getBitmapFromView$0(Bitmap bitmap, View view, int[] iArr, int i, OnBitmapCapturedListener onBitmapCapturedListener, int i2) {
        if (i2 == 0) {
            drawViewGroupWithoutSurfaceViews((ViewGroup) view, new Canvas(bitmap), iArr, i);
            onBitmapCapturedListener.onBitmapCaptured(bitmap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getBitmapFromView$1(OnBitmapCapturedListener onBitmapCapturedListener, Bitmap bitmap, int i) {
        if (i == 0) {
            onBitmapCapturedListener.onBitmapCaptured(bitmap);
        }
    }

    public static File saveBitmapToFile(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i, String str, File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, str);
        int i2 = 100;
        boolean z = false;
        while (i2 >= 10 && !z) {
            try {
                try {
                    if (file2.exists()) {
                        file2.delete();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        bitmap.compress(compressFormat, i2, fileOutputStream);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        long length = file2.length();
                        if (length <= i * 1024) {
                            z = true;
                            LogUtil.i(AMPSConstants.AMPS_LOG_TAG, "素材保存成功 | 质量: " + i2 + "% | 大小: " + length + "字节");
                        } else {
                            i2 -= 20;
                            LogUtil.i(AMPSConstants.AMPS_LOG_TAG, "文件过大(" + length + "字节)，重新压缩质量至: " + i2 + "%");
                        }
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (Throwable th3) {
                bitmap.recycle();
                throw th3;
            }
        }
        if (!z) {
            LogUtil.e(AMPSConstants.AMPS_LOG_TAG, "压缩失败！最终文件仍然超过限制|大小：" + file2.length() + "字节");
        }
        bitmap.recycle();
        if (z) {
            return file2;
        }
        return null;
    }

    private static boolean shouldScaleView(int i, int i2, int i3, int i4) {
        return (i * i2 > i3) || (i > i4 || i2 > i4);
    }
}
