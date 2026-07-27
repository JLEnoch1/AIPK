package com.bytedance.adsdk.lottie.r;

import android.graphics.Path;
import android.util.JsonReader;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
class av {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static com.bytedance.adsdk.lottie.model.xt.up j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar) throws IOException {
        int iNextInt;
        com.bytedance.adsdk.lottie.model.j.r rVarXt = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strNextString = null;
        com.bytedance.adsdk.lottie.model.xt.ae aeVar = null;
        com.bytedance.adsdk.lottie.model.j.cw cwVarJ = null;
        com.bytedance.adsdk.lottie.model.j.m mVarCw = null;
        com.bytedance.adsdk.lottie.model.j.m mVarCw2 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            iNextInt = -1;
            switch (strNextName) {
                case "e":
                    mVarCw2 = r.cw(jsonReader, mVar);
                    break;
                case "g":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals("k")) {
                            cwVarJ = r.j(jsonReader, mVar, iNextInt);
                        } else if (strNextName2.equals("p")) {
                            iNextInt = jsonReader.nextInt();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    break;
                case "o":
                    rVarXt = r.xt(jsonReader, mVar);
                    break;
                case "r":
                    fillType = jsonReader.nextInt() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case "s":
                    mVarCw = r.cw(jsonReader, mVar);
                    break;
                case "t":
                    aeVar = jsonReader.nextInt() == 1 ? com.bytedance.adsdk.lottie.model.xt.ae.LINEAR : com.bytedance.adsdk.lottie.model.xt.ae.RADIAL;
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
        return new com.bytedance.adsdk.lottie.model.xt.up(strNextString, aeVar, fillType, cwVarJ, rVarXt == null ? new com.bytedance.adsdk.lottie.model.j.r(Collections.singletonList(new com.bytedance.adsdk.lottie.m.j(100))) : rVarXt, mVarCw, mVarCw2, null, null, zNextBoolean);
    }
}
