package com.bytedance.adsdk.lottie.r;

import android.graphics.PointF;
import android.util.JsonReader;
import com.bytedance.adsdk.lottie.model.xt.oq;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class p {
    static com.bytedance.adsdk.lottie.model.xt.oq j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar, int i) throws IOException {
        boolean z = i == 3;
        String strNextString = null;
        oq.j jVarJ = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ = null;
        com.bytedance.adsdk.lottie.model.j.jy<PointF, PointF> jyVarXt = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ2 = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ3 = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ4 = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ5 = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ6 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "d":
                    if (jsonReader.nextInt() != 3) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                    break;
                case "p":
                    jyVarXt = j.xt(jsonReader, mVar);
                    break;
                case "r":
                    xtVarJ2 = r.j(jsonReader, mVar, false);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ir":
                    xtVarJ3 = r.j(jsonReader, mVar);
                    break;
                case "is":
                    xtVarJ5 = r.j(jsonReader, mVar, false);
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "or":
                    xtVarJ4 = r.j(jsonReader, mVar);
                    break;
                case "os":
                    xtVarJ6 = r.j(jsonReader, mVar, false);
                    break;
                case "pt":
                    xtVarJ = r.j(jsonReader, mVar, false);
                    break;
                case "sy":
                    jVarJ = oq.j.j(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.lottie.model.xt.oq(strNextString, jVarJ, xtVarJ, jyVarXt, xtVarJ2, xtVarJ3, xtVarJ4, xtVarJ5, xtVarJ6, zNextBoolean, z);
    }
}
