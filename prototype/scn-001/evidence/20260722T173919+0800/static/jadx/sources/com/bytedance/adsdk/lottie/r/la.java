package com.bytedance.adsdk.lottie.r;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class la {
    static com.bytedance.adsdk.lottie.model.xt.vl j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar) throws IOException {
        String strNextString = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ2 = null;
        com.bytedance.adsdk.lottie.model.j.vl vlVarJ = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "c":
                    xtVarJ = r.j(jsonReader, mVar, false);
                    break;
                case "o":
                    xtVarJ2 = r.j(jsonReader, mVar, false);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "tr":
                    vlVarJ = cw.j(jsonReader, mVar);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.lottie.model.xt.vl(strNextString, xtVarJ, xtVarJ2, vlVarJ, zNextBoolean);
    }
}
