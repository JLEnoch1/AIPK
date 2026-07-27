package io.flutter.plugins.camera.features.zoomlevel;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.core.math.MathUtils;

/* JADX INFO: loaded from: classes5.dex */
final class ZoomUtils {
    ZoomUtils() {
    }

    static Float computeZoomRatio(float f, float f2, float f3) {
        return Float.valueOf(MathUtils.clamp(f, f2, f3));
    }

    static Rect computeZoomRect(float f, @NonNull Rect rect, float f2, float f3) {
        float fFloatValue = computeZoomRatio(f, f2, f3).floatValue();
        int iWidth = rect.width() / 2;
        int iHeight = rect.height() / 2;
        int iWidth2 = (int) ((rect.width() * 0.5f) / fFloatValue);
        int iHeight2 = (int) ((rect.height() * 0.5f) / fFloatValue);
        return new Rect(iWidth - iWidth2, iHeight - iHeight2, iWidth + iWidth2, iHeight + iHeight2);
    }
}
