package com.bytedance.adsdk.lottie.r;

import android.util.JsonReader;
import com.bytedance.adsdk.lottie.model.xt.mi;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class n {
    static com.bytedance.adsdk.lottie.model.xt.mi j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar) throws IOException {
        String strNextString = null;
        mi.j jVarJ = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ2 = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ3 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "e":
                    xtVarJ2 = r.j(jsonReader, mVar, false);
                    break;
                case "m":
                    jVarJ = mi.j.j(jsonReader.nextInt());
                    break;
                case "o":
                    xtVarJ3 = r.j(jsonReader, mVar, false);
                    break;
                case "s":
                    xtVarJ = r.j(jsonReader, mVar, false);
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
        return new com.bytedance.adsdk.lottie.model.xt.mi(strNextString, jVarJ, xtVarJ, xtVarJ2, xtVarJ3, zNextBoolean);
    }
}
