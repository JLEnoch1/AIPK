package com.bytedance.adsdk.lottie.r;

import android.util.JsonReader;
import com.bytedance.adsdk.lottie.model.xt.w;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
class gx {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static com.bytedance.adsdk.lottie.model.xt.w j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar) throws IOException {
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ;
        ArrayList arrayList = new ArrayList();
        String strNextString = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVar = null;
        com.bytedance.adsdk.lottie.model.j.j jVarAe = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ2 = null;
        w.j jVar = null;
        w.xt xtVar2 = null;
        float fNextDouble = 0.0f;
        boolean zNextBoolean = false;
        com.bytedance.adsdk.lottie.model.j.r rVar = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "c":
                    jVarAe = r.ae(jsonReader, mVar);
                    continue;
                    break;
                case "d":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        String strNextString2 = null;
                        xtVarJ = null;
                        while (jsonReader.hasNext()) {
                            String strNextName2 = jsonReader.nextName();
                            strNextName2.hashCode();
                            if (strNextName2.equals("n")) {
                                strNextString2 = jsonReader.nextString();
                            } else if (strNextName2.equals("v")) {
                                xtVarJ = r.j(jsonReader, mVar);
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        strNextString2.hashCode();
                        switch (strNextString2) {
                            case "d":
                            case "g":
                                mVar.j(true);
                                arrayList.add(xtVarJ);
                                break;
                            case "o":
                                xtVar = xtVarJ;
                                break;
                        }
                    }
                    jsonReader.endArray();
                    if (arrayList.size() != 1) {
                        break;
                    } else {
                        arrayList.add(arrayList.get(0));
                        break;
                    }
                    break;
                case "o":
                    rVar = r.xt(jsonReader, mVar);
                    continue;
                    break;
                case "w":
                    xtVarJ2 = r.j(jsonReader, mVar);
                    continue;
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    continue;
                    break;
                case "lc":
                    jVar = w.j.values()[jsonReader.nextInt() - 1];
                    continue;
                    break;
                case "lj":
                    xtVar2 = w.xt.values()[jsonReader.nextInt() - 1];
                    continue;
                    break;
                case "ml":
                    fNextDouble = (float) jsonReader.nextDouble();
                    continue;
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    continue;
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (rVar == null) {
            rVar = new com.bytedance.adsdk.lottie.model.j.r(Collections.singletonList(new com.bytedance.adsdk.lottie.m.j(100)));
        }
        return new com.bytedance.adsdk.lottie.model.xt.w(strNextString, xtVar, arrayList, jVarAe, rVar, xtVarJ2, jVar, xtVar2, fNextDouble, zNextBoolean);
    }
}
