package com.bytedance.adsdk.lottie.up;

import android.graphics.Path;
import android.graphics.PointF;
import com.baidu.mapapi.map.WeightedLatLng;
import com.bytedance.adsdk.lottie.model.xt.ws;
import com.bytedance.component.sdk.annotation.FloatRange;

/* JADX INFO: loaded from: classes2.dex */
public class tl {
    private static final PointF j = new PointF();

    public static boolean cw(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    public static float j(float f, float f2, @FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY) float f3) {
        return f + (f3 * (f2 - f));
    }

    public static int j(int i, int i2, @FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY) float f) {
        return (int) (i + (f * (i2 - i)));
    }

    public static PointF j(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    private static int xt(int i, int i2) {
        int i3 = i / i2;
        return (((i ^ i2) >= 0) || i % i2 == 0) ? i3 : i3 - 1;
    }

    public static void j(ws wsVar, Path path) {
        path.reset();
        PointF pointFJ = wsVar.j();
        path.moveTo(pointFJ.x, pointFJ.y);
        j.set(pointFJ.x, pointFJ.y);
        for (int i = 0; i < wsVar.cw().size(); i++) {
            com.bytedance.adsdk.lottie.model.j jVar = wsVar.cw().get(i);
            PointF pointFJ2 = jVar.j();
            PointF pointFXt = jVar.xt();
            PointF pointFCw = jVar.cw();
            PointF pointF = j;
            if (pointFJ2.equals(pointF) && pointFXt.equals(pointFCw)) {
                path.lineTo(pointFCw.x, pointFCw.y);
            } else {
                path.cubicTo(pointFJ2.x, pointFJ2.y, pointFXt.x, pointFXt.y, pointFCw.x, pointFCw.y);
            }
            pointF.set(pointFCw.x, pointFCw.y);
        }
        if (wsVar.xt()) {
            path.close();
        }
    }

    public static float xt(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    static int j(float f, float f2) {
        return j((int) f, (int) f2);
    }

    private static int j(int i, int i2) {
        return i - (i2 * xt(i, i2));
    }

    public static int j(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }
}
