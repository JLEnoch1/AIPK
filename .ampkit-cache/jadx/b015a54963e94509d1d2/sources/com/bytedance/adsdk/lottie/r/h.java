package com.bytedance.adsdk.lottie.r;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class h {
    static com.bytedance.adsdk.lottie.model.xt.qv j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar) throws IOException {
        String strNextString = null;
        com.bytedance.adsdk.lottie.model.j.jy<PointF, PointF> jyVarXt = null;
        com.bytedance.adsdk.lottie.model.j.m mVarCw = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "p":
                    jyVarXt = j.xt(jsonReader, mVar);
                    break;
                case "r":
                    xtVarJ = r.j(jsonReader, mVar);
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
        return new com.bytedance.adsdk.lottie.model.xt.qv(strNextString, jyVarXt, mVarCw, xtVarJ, zNextBoolean);
    }
}
