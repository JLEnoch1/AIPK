package com.bytedance.adsdk.lottie.r;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class m {
    static com.bytedance.adsdk.lottie.model.xt.xt j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar, int i) throws IOException {
        boolean z = i == 3;
        String strNextString = null;
        com.bytedance.adsdk.lottie.model.j.jy<PointF, PointF> jyVarXt = null;
        com.bytedance.adsdk.lottie.model.j.m mVarCw = null;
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
                case "s":
                    mVarCw = r.cw(jsonReader, mVar);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.lottie.model.xt.xt(strNextString, jyVarXt, mVarCw, z, zNextBoolean);
    }
}
