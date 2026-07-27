package com.bytedance.adsdk.lottie.r;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.SparseArray;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
class kt {
    private static final Interpolator j = new LinearInterpolator();
    private static SparseArray<WeakReference<Interpolator>> xt;

    kt() {
    }

    private static SparseArray<WeakReference<Interpolator>> j() {
        if (xt == null) {
            xt = new SparseArray<>();
        }
        return xt;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0262 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0273  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static <T> com.bytedance.adsdk.lottie.m.j<T> xt(com.bytedance.adsdk.lottie.m r23, android.util.JsonReader r24, float r25, com.bytedance.adsdk.lottie.r.nd<T> r26) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 706
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.lottie.r.kt.xt(com.bytedance.adsdk.lottie.m, android.util.JsonReader, float, com.bytedance.adsdk.lottie.r.nd):com.bytedance.adsdk.lottie.m.j");
    }

    private static WeakReference<Interpolator> j(int i) {
        WeakReference<Interpolator> weakReference;
        synchronized (kt.class) {
            weakReference = j().get(i);
        }
        return weakReference;
    }

    private static void j(int i, WeakReference<Interpolator> weakReference) {
        synchronized (kt.class) {
            xt.put(i, weakReference);
        }
    }

    static <T> com.bytedance.adsdk.lottie.m.j<T> j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar, float f, nd<T> ndVar, boolean z, boolean z2) throws IOException {
        if (z && z2) {
            return xt(mVar, jsonReader, f, ndVar);
        }
        if (z) {
            return j(mVar, jsonReader, f, ndVar);
        }
        return j(jsonReader, f, ndVar);
    }

    private static <T> com.bytedance.adsdk.lottie.m.j<T> j(com.bytedance.adsdk.lottie.m mVar, JsonReader jsonReader, float f, nd<T> ndVar) throws IOException {
        Interpolator interpolatorJ;
        jsonReader.beginObject();
        PointF pointFXt = null;
        PointF pointFXt2 = null;
        T tXt = null;
        T tXt2 = null;
        PointF pointFXt3 = null;
        PointF pointFXt4 = null;
        boolean z = false;
        float fNextDouble = 0.0f;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "e":
                    tXt = ndVar.xt(jsonReader, f);
                    break;
                case "h":
                    if (jsonReader.nextInt() != 1) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                    break;
                case "i":
                    pointFXt2 = mi.xt(jsonReader, 1.0f);
                    break;
                case "o":
                    pointFXt = mi.xt(jsonReader, 1.0f);
                    break;
                case "s":
                    tXt2 = ndVar.xt(jsonReader, f);
                    break;
                case "t":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "ti":
                    pointFXt4 = mi.xt(jsonReader, f);
                    break;
                case "to":
                    pointFXt3 = mi.xt(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (!z) {
            if (pointFXt != null && pointFXt2 != null) {
                interpolatorJ = j(pointFXt, pointFXt2);
            }
            com.bytedance.adsdk.lottie.m.j<T> jVar = new com.bytedance.adsdk.lottie.m.j<>(mVar, tXt2, tXt, interpolatorJ, fNextDouble, null);
            jVar.tl = pointFXt3;
            jVar.g = pointFXt4;
            return jVar;
        }
        tXt = tXt2;
        interpolatorJ = j;
        com.bytedance.adsdk.lottie.m.j<T> jVar2 = new com.bytedance.adsdk.lottie.m.j<>(mVar, tXt2, tXt, interpolatorJ, fNextDouble, null);
        jVar2.tl = pointFXt3;
        jVar2.g = pointFXt4;
        return jVar2;
    }

    private static Interpolator j(PointF pointF, PointF pointF2) {
        Interpolator linearInterpolator;
        pointF.x = com.bytedance.adsdk.lottie.up.tl.xt(pointF.x, -1.0f, 1.0f);
        pointF.y = com.bytedance.adsdk.lottie.up.tl.xt(pointF.y, -100.0f, 100.0f);
        pointF2.x = com.bytedance.adsdk.lottie.up.tl.xt(pointF2.x, -1.0f, 1.0f);
        float fXt = com.bytedance.adsdk.lottie.up.tl.xt(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fXt;
        int iJ = com.bytedance.adsdk.lottie.up.g.j(pointF.x, pointF.y, pointF2.x, fXt);
        WeakReference<Interpolator> weakReferenceJ = com.bytedance.adsdk.lottie.up.j() ? null : j(iJ);
        Interpolator interpolator = weakReferenceJ != null ? weakReferenceJ.get() : null;
        if (weakReferenceJ == null || interpolator == null) {
            try {
                linearInterpolator = com.bytedance.adsdk.lottie.i.j(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e) {
                if ("The Path cannot loop back on itself.".equals(e.getMessage())) {
                    linearInterpolator = com.bytedance.adsdk.lottie.i.j(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y);
                } else {
                    linearInterpolator = new LinearInterpolator();
                }
            }
            interpolator = linearInterpolator;
            if (!com.bytedance.adsdk.lottie.up.j()) {
                try {
                    j(iJ, (WeakReference<Interpolator>) new WeakReference(interpolator));
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        return interpolator;
    }

    private static <T> com.bytedance.adsdk.lottie.m.j<T> j(JsonReader jsonReader, float f, nd<T> ndVar) throws IOException {
        return new com.bytedance.adsdk.lottie.m.j<>(ndVar.xt(jsonReader, f));
    }
}
