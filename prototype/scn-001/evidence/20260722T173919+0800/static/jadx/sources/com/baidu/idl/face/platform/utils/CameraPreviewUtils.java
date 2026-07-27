package com.baidu.idl.face.platform.utils;

import android.graphics.Point;
import android.hardware.Camera;
import com.baidu.idl.face.platform.FaceEnvironment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CameraPreviewUtils {
    private static final int MAX_PREVIEW_PIXELS = 921600;
    private static final int MIN_PREVIEW_PIXELS = 307200;
    private static final String TAG = "CameraPreviewUtils";

    public static Point getBestPreview(Camera.Parameters parameters, Point point) {
        double d;
        double d2;
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        if (supportedPreviewSizes == null) {
            parameters.getPreviewSize();
            return new Point(640, FaceEnvironment.VALUE_CROP_WIDTH);
        }
        ArrayList arrayList = new ArrayList(supportedPreviewSizes);
        Collections.sort(arrayList, new Comparator<Camera.Size>() { // from class: com.baidu.idl.face.platform.utils.CameraPreviewUtils.1
            @Override // java.util.Comparator
            public int compare(Camera.Size size, Camera.Size size2) {
                int i = size.height * size.width;
                int i2 = size2.height * size2.width;
                if (i2 < i) {
                    return -1;
                }
                return i2 > i ? 1 : 0;
            }
        });
        int i = point.x;
        int i2 = point.y;
        if (i > i2) {
            d = i;
            d2 = i2;
        } else {
            d = i2;
            d2 = i;
        }
        double d3 = d / d2;
        Iterator it = arrayList.iterator();
        Camera.Size size = null;
        double d4 = -1.0d;
        while (it.hasNext()) {
            Camera.Size size2 = (Camera.Size) it.next();
            int i3 = size2.width;
            int i4 = size2.height;
            int i5 = i3 * i4;
            if (i5 < MIN_PREVIEW_PIXELS) {
                it.remove();
            } else if (i5 > MAX_PREVIEW_PIXELS) {
                it.remove();
            } else if (i4 % 16 == 0 && i3 % 16 == 0) {
                double dAbs = Math.abs((i3 > i4 ? ((double) i3) / ((double) i4) : ((double) i4) / ((double) i3)) - d3);
                if ((d4 == -1.0d && dAbs <= 0.25d) || (d4 >= dAbs && dAbs <= 0.25d)) {
                    size = size2;
                    d4 = dAbs;
                }
            } else {
                it.remove();
            }
        }
        if (size != null) {
            return new Point(size.width, size.height);
        }
        parameters.getPreviewSize();
        return new Point(640, FaceEnvironment.VALUE_CROP_WIDTH);
    }
}
