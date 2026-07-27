package com.bytedance.adsdk.lottie.r;

import android.util.JsonReader;
import com.bytedance.adsdk.lottie.model.xt.w;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
class i {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static com.bytedance.adsdk.lottie.model.xt.m j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar) throws IOException {
        boolean z;
        com.bytedance.adsdk.lottie.model.j.xt xtVar;
        float f;
        w.j jVar;
        w.xt xtVar2;
        ArrayList arrayList = new ArrayList();
        String strNextString = null;
        com.bytedance.adsdk.lottie.model.xt.ae aeVar = null;
        com.bytedance.adsdk.lottie.model.j.cw cwVarJ = null;
        com.bytedance.adsdk.lottie.model.j.m mVarCw = null;
        com.bytedance.adsdk.lottie.model.j.m mVarCw2 = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ = null;
        w.j jVar2 = null;
        w.xt xtVar3 = null;
        float fNextDouble = 0.0f;
        com.bytedance.adsdk.lottie.model.j.xt xtVar4 = null;
        boolean zNextBoolean = false;
        com.bytedance.adsdk.lottie.model.j.r rVar = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            z = zNextBoolean;
            xtVar = xtVar4;
            f = fNextDouble;
            switch (strNextName) {
                case "d":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        String strNextString2 = null;
                        com.bytedance.adsdk.lottie.model.j.xt xtVarJ2 = null;
                        while (jsonReader.hasNext()) {
                            w.xt xtVar5 = xtVar3;
                            String strNextName2 = jsonReader.nextName();
                            strNextName2.hashCode();
                            w.j jVar3 = jVar2;
                            if (strNextName2.equals("n")) {
                                strNextString2 = jsonReader.nextString();
                            } else if (strNextName2.equals("v")) {
                                xtVarJ2 = r.j(jsonReader, mVar);
                            } else {
                                jsonReader.skipValue();
                            }
                            xtVar3 = xtVar5;
                            jVar2 = jVar3;
                        }
                        w.j jVar4 = jVar2;
                        w.xt xtVar6 = xtVar3;
                        jsonReader.endObject();
                        if (strNextString2.equals("o")) {
                            xtVar = xtVarJ2;
                            xtVar3 = xtVar6;
                            jVar2 = jVar4;
                        } else {
                            if (strNextString2.equals("d") || strNextString2.equals("g")) {
                                mVar.j(true);
                                arrayList.add(xtVarJ2);
                            }
                            xtVar3 = xtVar6;
                            jVar2 = jVar4;
                        }
                    }
                    jVar = jVar2;
                    xtVar2 = xtVar3;
                    jsonReader.endArray();
                    if (arrayList.size() != 1) {
                        xtVar4 = xtVar;
                        zNextBoolean = z;
                        xtVar3 = xtVar2;
                        fNextDouble = f;
                        jVar2 = jVar;
                        break;
                    } else {
                        arrayList.add(arrayList.get(0));
                        zNextBoolean = z;
                        xtVar4 = xtVar;
                        xtVar3 = xtVar2;
                        fNextDouble = f;
                        jVar2 = jVar;
                        break;
                    }
                    break;
                case "e":
                    mVarCw2 = r.cw(jsonReader, mVar);
                    zNextBoolean = z;
                    xtVar4 = xtVar;
                    fNextDouble = f;
                    break;
                case "g":
                    jsonReader.beginObject();
                    int iNextInt = -1;
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.hashCode();
                        if (strNextName3.equals("k")) {
                            cwVarJ = r.j(jsonReader, mVar, iNextInt);
                        } else if (strNextName3.equals("p")) {
                            iNextInt = jsonReader.nextInt();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    zNextBoolean = z;
                    xtVar4 = xtVar;
                    fNextDouble = f;
                    break;
                case "o":
                    rVar = r.xt(jsonReader, mVar);
                    zNextBoolean = z;
                    xtVar4 = xtVar;
                    fNextDouble = f;
                    break;
                case "s":
                    mVarCw = r.cw(jsonReader, mVar);
                    zNextBoolean = z;
                    xtVar4 = xtVar;
                    fNextDouble = f;
                    break;
                case "t":
                    aeVar = jsonReader.nextInt() == 1 ? com.bytedance.adsdk.lottie.model.xt.ae.LINEAR : com.bytedance.adsdk.lottie.model.xt.ae.RADIAL;
                    zNextBoolean = z;
                    xtVar4 = xtVar;
                    fNextDouble = f;
                    break;
                case "w":
                    xtVarJ = r.j(jsonReader, mVar);
                    zNextBoolean = z;
                    xtVar4 = xtVar;
                    fNextDouble = f;
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    xtVar4 = xtVar;
                    fNextDouble = f;
                    break;
                case "lc":
                    jVar2 = w.j.values()[jsonReader.nextInt() - 1];
                    zNextBoolean = z;
                    xtVar4 = xtVar;
                    fNextDouble = f;
                    break;
                case "lj":
                    xtVar3 = w.xt.values()[jsonReader.nextInt() - 1];
                    zNextBoolean = z;
                    xtVar4 = xtVar;
                    fNextDouble = f;
                    break;
                case "ml":
                    fNextDouble = (float) jsonReader.nextDouble();
                    zNextBoolean = z;
                    xtVar4 = xtVar;
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    zNextBoolean = z;
                    xtVar4 = xtVar;
                    fNextDouble = f;
                    break;
                default:
                    jsonReader.skipValue();
                    jVar = jVar2;
                    xtVar2 = xtVar3;
                    xtVar4 = xtVar;
                    zNextBoolean = z;
                    xtVar3 = xtVar2;
                    fNextDouble = f;
                    jVar2 = jVar;
                    break;
            }
        }
        w.j jVar5 = jVar2;
        w.xt xtVar7 = xtVar3;
        float f2 = fNextDouble;
        com.bytedance.adsdk.lottie.model.j.xt xtVar8 = xtVar4;
        boolean z2 = zNextBoolean;
        if (rVar == null) {
            rVar = new com.bytedance.adsdk.lottie.model.j.r(Collections.singletonList(new com.bytedance.adsdk.lottie.m.j(100)));
        }
        return new com.bytedance.adsdk.lottie.model.xt.m(strNextString, aeVar, cwVarJ, rVar, mVarCw, mVarCw2, xtVarJ, jVar5, xtVar7, f2, arrayList, xtVar8, z2);
    }
}
