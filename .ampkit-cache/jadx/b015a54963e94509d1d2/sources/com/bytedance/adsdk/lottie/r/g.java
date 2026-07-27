package com.bytedance.adsdk.lottie.r;

import android.graphics.PointF;
import android.util.JsonReader;
import com.bytedance.adsdk.lottie.model.xt;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class g implements nd<com.bytedance.adsdk.lottie.model.xt> {
    public static final g j = new g();

    private g() {
    }

    @Override // com.bytedance.adsdk.lottie.r.nd
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.lottie.model.xt xt(JsonReader jsonReader, float f) throws IOException {
        xt.j jVar = xt.j.CENTER;
        jsonReader.beginObject();
        xt.j jVar2 = jVar;
        String strNextString = null;
        String strNextString2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fNextDouble = 0.0f;
        int iNextInt = 0;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        int iJ = 0;
        int iJ2 = 0;
        float fNextDouble4 = 0.0f;
        boolean zNextBoolean = true;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "f":
                    strNextString2 = jsonReader.nextString();
                    break;
                case "j":
                    int iNextInt2 = jsonReader.nextInt();
                    jVar2 = xt.j.CENTER;
                    if (iNextInt2 <= jVar2.ordinal() && iNextInt2 >= 0) {
                        jVar2 = xt.j.values()[iNextInt2];
                        break;
                    } else {
                        break;
                    }
                    break;
                case "s":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "t":
                    strNextString = jsonReader.nextString();
                    break;
                case "fc":
                    iJ = mi.j(jsonReader);
                    break;
                case "lh":
                    fNextDouble2 = (float) jsonReader.nextDouble();
                    break;
                case "ls":
                    fNextDouble3 = (float) jsonReader.nextDouble();
                    break;
                case "of":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ps":
                    jsonReader.beginArray();
                    PointF pointF3 = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
                    jsonReader.endArray();
                    pointF = pointF3;
                    break;
                case "sc":
                    iJ2 = mi.j(jsonReader);
                    break;
                case "sw":
                    fNextDouble4 = (float) jsonReader.nextDouble();
                    break;
                case "sz":
                    jsonReader.beginArray();
                    PointF pointF4 = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
                    jsonReader.endArray();
                    pointF2 = pointF4;
                    break;
                case "tr":
                    iNextInt = jsonReader.nextInt();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.bytedance.adsdk.lottie.model.xt(strNextString, strNextString2, fNextDouble, jVar2, iNextInt, fNextDouble2, fNextDouble3, iJ, iJ2, fNextDouble4, zNextBoolean, pointF, pointF2);
    }
}
