package com.bytedance.adsdk.lottie.r;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.SparseArray;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.pro.bt;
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
    */
    private static <T> com.bytedance.adsdk.lottie.m.j<T> xt(com.bytedance.adsdk.lottie.m mVar, JsonReader jsonReader, float f, nd<T> ndVar) throws IOException {
        Interpolator interpolatorJ;
        Interpolator interpolatorJ2;
        T t;
        Interpolator interpolatorJ3;
        PointF pointF;
        com.bytedance.adsdk.lottie.m.j<T> jVar;
        float f2;
        PointF pointF2;
        PointF pointF3;
        T t2;
        String str;
        String str2;
        T t3;
        jsonReader.beginObject();
        PointF pointFXt = null;
        boolean z = false;
        PointF pointFXt2 = null;
        PointF pointFXt3 = null;
        PointF pointF4 = null;
        T tXt = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        PointF pointF7 = null;
        float fNextDouble = 0.0f;
        PointF pointFXt4 = null;
        T tXt2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            byte b2 = -1;
            switch (strNextName.hashCode()) {
                case 101:
                    if (strNextName.equals("e")) {
                        b2 = 0;
                    }
                    break;
                case 104:
                    if (strNextName.equals("h")) {
                        b2 = 1;
                    }
                    break;
                case 105:
                    if (strNextName.equals(bt.aA)) {
                        b2 = 2;
                    }
                    break;
                case 111:
                    if (strNextName.equals("o")) {
                        b2 = 3;
                    }
                    break;
                case 115:
                    if (strNextName.equals("s")) {
                        b2 = 4;
                    }
                    break;
                case 116:
                    if (strNextName.equals("t")) {
                        b2 = 5;
                    }
                    break;
                case 3701:
                    if (strNextName.equals("ti")) {
                        b2 = 6;
                    }
                    break;
                case 3707:
                    if (strNextName.equals(RemoteMessageConst.TO)) {
                        b2 = 7;
                    }
                    break;
            }
            String str3 = "y";
            String str4 = "x";
            switch (b2) {
                case 0:
                    f2 = fNextDouble;
                    tXt2 = ndVar.xt(jsonReader, f);
                    fNextDouble = f2;
                    break;
                case 1:
                    pointF2 = pointFXt;
                    f2 = fNextDouble;
                    pointF3 = pointFXt4;
                    t2 = tXt;
                    z = jsonReader.nextInt() == 1;
                    tXt = t2;
                    pointFXt4 = pointF3;
                    pointFXt = pointF2;
                    fNextDouble = f2;
                    break;
                case 2:
                    pointF2 = pointFXt;
                    f2 = fNextDouble;
                    pointF3 = pointFXt4;
                    t2 = tXt;
                    if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                        jsonReader.beginObject();
                        float fNextDouble2 = 0.0f;
                        float fNextDouble3 = 0.0f;
                        float fNextDouble4 = 0.0f;
                        float fNextDouble5 = 0.0f;
                        while (jsonReader.hasNext()) {
                            String strNextName2 = jsonReader.nextName();
                            strNextName2.hashCode();
                            if (strNextName2.equals(str4)) {
                                str = str3;
                                str2 = str4;
                                if (jsonReader.peek() == JsonToken.NUMBER) {
                                    fNextDouble4 = (float) jsonReader.nextDouble();
                                    fNextDouble2 = fNextDouble4;
                                } else {
                                    jsonReader.beginArray();
                                    fNextDouble2 = (float) jsonReader.nextDouble();
                                    fNextDouble4 = jsonReader.peek() == JsonToken.NUMBER ? (float) jsonReader.nextDouble() : fNextDouble2;
                                    jsonReader.endArray();
                                }
                            } else if (!strNextName2.equals(str3)) {
                                jsonReader.skipValue();
                            } else if (jsonReader.peek() == JsonToken.NUMBER) {
                                str = str3;
                                str2 = str4;
                                fNextDouble5 = (float) jsonReader.nextDouble();
                                fNextDouble3 = fNextDouble5;
                            } else {
                                str = str3;
                                str2 = str4;
                                jsonReader.beginArray();
                                fNextDouble3 = (float) jsonReader.nextDouble();
                                fNextDouble5 = jsonReader.peek() == JsonToken.NUMBER ? (float) jsonReader.nextDouble() : fNextDouble3;
                                jsonReader.endArray();
                            }
                            str3 = str;
                            str4 = str2;
                        }
                        PointF pointF8 = new PointF(fNextDouble2, fNextDouble3);
                        PointF pointF9 = new PointF(fNextDouble4, fNextDouble5);
                        jsonReader.endObject();
                        pointF7 = pointF9;
                        pointF6 = pointF8;
                    } else {
                        pointFXt3 = mi.xt(jsonReader, f);
                    }
                    tXt = t2;
                    pointFXt4 = pointF3;
                    pointFXt = pointF2;
                    fNextDouble = f2;
                    break;
                case 3:
                    pointF3 = pointFXt4;
                    pointF2 = pointFXt;
                    if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                        jsonReader.beginObject();
                        float fNextDouble6 = 0.0f;
                        float fNextDouble7 = 0.0f;
                        float fNextDouble8 = 0.0f;
                        float fNextDouble9 = 0.0f;
                        while (jsonReader.hasNext()) {
                            float f3 = fNextDouble;
                            String strNextName3 = jsonReader.nextName();
                            strNextName3.hashCode();
                            if (strNextName3.equals("x")) {
                                if (jsonReader.peek() == JsonToken.NUMBER) {
                                    t3 = tXt;
                                    fNextDouble8 = (float) jsonReader.nextDouble();
                                    fNextDouble6 = fNextDouble8;
                                } else {
                                    t3 = tXt;
                                    jsonReader.beginArray();
                                    fNextDouble6 = (float) jsonReader.nextDouble();
                                    fNextDouble8 = jsonReader.peek() == JsonToken.NUMBER ? (float) jsonReader.nextDouble() : fNextDouble6;
                                    jsonReader.endArray();
                                }
                                tXt = t3;
                            } else if (!strNextName3.equals("y")) {
                                jsonReader.skipValue();
                            } else if (jsonReader.peek() == JsonToken.NUMBER) {
                                fNextDouble9 = (float) jsonReader.nextDouble();
                                fNextDouble7 = fNextDouble9;
                            } else {
                                jsonReader.beginArray();
                                fNextDouble7 = (float) jsonReader.nextDouble();
                                fNextDouble9 = jsonReader.peek() == JsonToken.NUMBER ? (float) jsonReader.nextDouble() : fNextDouble7;
                                jsonReader.endArray();
                            }
                            fNextDouble = f3;
                        }
                        f2 = fNextDouble;
                        PointF pointF10 = new PointF(fNextDouble6, fNextDouble7);
                        PointF pointF11 = new PointF(fNextDouble8, fNextDouble9);
                        jsonReader.endObject();
                        pointF5 = pointF11;
                        pointF4 = pointF10;
                    } else {
                        f2 = fNextDouble;
                        pointFXt2 = mi.xt(jsonReader, f);
                    }
                    pointFXt4 = pointF3;
                    pointFXt = pointF2;
                    fNextDouble = f2;
                    break;
                case 4:
                    tXt = ndVar.xt(jsonReader, f);
                    break;
                case 5:
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case 6:
                    pointFXt = mi.xt(jsonReader, f);
                    break;
                case 7:
                    pointFXt4 = mi.xt(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        PointF pointF12 = pointFXt;
        float f4 = fNextDouble;
        PointF pointF13 = pointFXt4;
        T t4 = tXt;
        jsonReader.endObject();
        if (z) {
            tXt2 = t4;
        } else {
            if (pointFXt2 != null && pointFXt3 != null) {
                interpolatorJ3 = j(pointFXt2, pointFXt3);
                t = tXt2;
                interpolatorJ = null;
                interpolatorJ2 = null;
                if (interpolatorJ == null) {
                    pointF = pointF13;
                    jVar = new com.bytedance.adsdk.lottie.m.j<>(mVar, t4, t, interpolatorJ3, f4, null);
                }
                jVar.tl = pointF;
                jVar.g = pointF12;
                return jVar;
            }
            if (pointF4 != null && pointF5 != null && pointF6 != null && pointF7 != null) {
                interpolatorJ = j(pointF4, pointF6);
                interpolatorJ2 = j(pointF5, pointF7);
                t = tXt2;
                interpolatorJ3 = null;
                if (interpolatorJ == null || interpolatorJ2 == null) {
                    pointF = pointF13;
                    jVar = new com.bytedance.adsdk.lottie.m.j<>(mVar, t4, t, interpolatorJ3, f4, null);
                } else {
                    pointF = pointF13;
                    jVar = new com.bytedance.adsdk.lottie.m.j<>(mVar, t4, t, interpolatorJ, interpolatorJ2, f4, null);
                }
                jVar.tl = pointF;
                jVar.g = pointF12;
                return jVar;
            }
        }
        interpolatorJ3 = j;
        t = tXt2;
        interpolatorJ = null;
        interpolatorJ2 = null;
        if (interpolatorJ == null) {
        }
        jVar.tl = pointF;
        jVar.g = pointF12;
        return jVar;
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
