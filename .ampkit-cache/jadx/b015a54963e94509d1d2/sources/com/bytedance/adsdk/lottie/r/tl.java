package com.bytedance.adsdk.lottie.r;

import android.util.JsonReader;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.analytics.pro.ei;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class tl {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static com.bytedance.adsdk.lottie.model.xt.cw j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar) throws IOException {
        com.bytedance.adsdk.lottie.model.xt.cw cwVarJ;
        String strNextString;
        jsonReader.beginObject();
        byte b2 = 2;
        int iNextInt = 2;
        while (true) {
            cwVarJ = null;
            if (!jsonReader.hasNext()) {
                strNextString = null;
                break;
            }
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals("d")) {
                if (strNextName.equals(MapBundleKey.MapObjKey.OBJ_TYPE)) {
                    strNextString = jsonReader.nextString();
                    break;
                }
                jsonReader.skipValue();
            } else {
                iNextInt = jsonReader.nextInt();
            }
        }
        if (strNextString == null) {
            return null;
        }
        switch (strNextString.hashCode()) {
            case 3239:
                b2 = !strNextString.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                if (strNextString.equals("fl")) {
                    b2 = 1;
                    break;
                }
                break;
            case 3295:
                if (!strNextString.equals("gf")) {
                }
                break;
            case 3307:
                if (strNextString.equals("gr")) {
                    b2 = 3;
                    break;
                }
                break;
            case 3308:
                if (strNextString.equals("gs")) {
                    b2 = 4;
                    break;
                }
                break;
            case 3488:
                if (strNextString.equals("mm")) {
                    b2 = 5;
                    break;
                }
                break;
            case 3633:
                if (strNextString.equals("rc")) {
                    b2 = 6;
                    break;
                }
                break;
            case 3634:
                if (strNextString.equals("rd")) {
                    b2 = 7;
                    break;
                }
                break;
            case 3646:
                if (strNextString.equals("rp")) {
                    b2 = 8;
                    break;
                }
                break;
            case 3669:
                if (strNextString.equals("sh")) {
                    b2 = 9;
                    break;
                }
                break;
            case 3679:
                if (strNextString.equals("sr")) {
                    b2 = 10;
                    break;
                }
                break;
            case 3681:
                if (strNextString.equals("st")) {
                    b2 = 11;
                    break;
                }
                break;
            case 3705:
                if (strNextString.equals("tm")) {
                    b2 = 12;
                    break;
                }
                break;
            case 3710:
                if (strNextString.equals("tr")) {
                    b2 = ei.k;
                    break;
                }
                break;
        }
        switch (b2) {
            case 0:
                cwVarJ = m.j(jsonReader, mVar, iNextInt);
                break;
            case 1:
                cwVarJ = uf.j(jsonReader, mVar);
                break;
            case 2:
                cwVarJ = av.j(jsonReader, mVar);
                break;
            case 3:
                cwVarJ = ed.j(jsonReader, mVar);
                break;
            case 4:
                cwVarJ = i.j(jsonReader, mVar);
                break;
            case 5:
                cwVarJ = ch.j(jsonReader);
                mVar.j("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                cwVarJ = h.j(jsonReader, mVar);
                break;
            case 7:
                cwVarJ = gq.j(jsonReader, mVar);
                break;
            case 8:
                cwVarJ = la.j(jsonReader, mVar);
                break;
            case 9:
                cwVarJ = c.j(jsonReader, mVar);
                break;
            case 10:
                cwVarJ = p.j(jsonReader, mVar, iNextInt);
                break;
            case 11:
                cwVarJ = gx.j(jsonReader, mVar);
                break;
            case 12:
                cwVarJ = n.j(jsonReader, mVar);
                break;
            case 13:
                cwVarJ = cw.j(jsonReader, mVar);
                break;
            default:
                com.bytedance.adsdk.lottie.up.up.xt("Unknown shape type ".concat(strNextString));
                break;
        }
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return cwVarJ;
    }
}
