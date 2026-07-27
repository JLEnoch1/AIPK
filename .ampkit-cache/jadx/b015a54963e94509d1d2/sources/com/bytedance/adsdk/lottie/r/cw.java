package com.bytedance.adsdk.lottie.r;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    /* JADX WARN: Multi-variable type inference failed */
    private static boolean cw(com.bytedance.adsdk.lottie.model.j.xt xtVar) {
        if (xtVar != null) {
            return xtVar.xt() && ((Float) ((com.bytedance.adsdk.lottie.m.j) xtVar.cw().get(0)).j).floatValue() == 0.0f;
        }
        return true;
    }

    public static com.bytedance.adsdk.lottie.model.j.vl j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar) throws IOException {
        boolean z = jsonReader.peek() == JsonToken.BEGIN_OBJECT;
        if (z) {
            jsonReader.beginObject();
        }
        com.bytedance.adsdk.lottie.model.j.xt xtVar = null;
        com.bytedance.adsdk.lottie.model.j.up upVarJ = null;
        com.bytedance.adsdk.lottie.model.j.jy<PointF, PointF> jyVarXt = null;
        com.bytedance.adsdk.lottie.model.j.ae aeVarR = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ2 = null;
        com.bytedance.adsdk.lottie.model.j.r rVarXt = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ3 = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ4 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "a":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals("k")) {
                            upVarJ = j.j(jsonReader, mVar);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    continue;
                    break;
                case "o":
                    rVarXt = r.xt(jsonReader, mVar);
                    continue;
                    break;
                case "p":
                    jyVarXt = j.xt(jsonReader, mVar);
                    continue;
                    break;
                case "r":
                    break;
                case "s":
                    aeVarR = r.r(jsonReader, mVar);
                    continue;
                    break;
                case "eo":
                    xtVarJ4 = r.j(jsonReader, mVar, false);
                    continue;
                    break;
                case "rz":
                    mVar.j("Lottie doesn't support 3D layers.");
                    break;
                case "sa":
                    xtVarJ2 = r.j(jsonReader, mVar, false);
                    continue;
                    break;
                case "sk":
                    xtVarJ = r.j(jsonReader, mVar, false);
                    continue;
                    break;
                case "so":
                    xtVarJ3 = r.j(jsonReader, mVar, false);
                    continue;
                    break;
                default:
                    jsonReader.skipValue();
                    continue;
                    break;
            }
            com.bytedance.adsdk.lottie.model.j.xt xtVarJ5 = r.j(jsonReader, mVar, false);
            if (xtVarJ5.cw().isEmpty()) {
                xtVarJ5.cw().add(new com.bytedance.adsdk.lottie.m.j(mVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(mVar.ae())));
            } else if (((com.bytedance.adsdk.lottie.m.j) xtVarJ5.cw().get(0)).j == 0) {
                xtVarJ5.cw().set(0, new com.bytedance.adsdk.lottie.m.j(mVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(mVar.ae())));
            }
            xtVar = xtVarJ5;
        }
        if (z) {
            jsonReader.endObject();
        }
        if (j(upVarJ)) {
            upVarJ = null;
        }
        return new com.bytedance.adsdk.lottie.model.j.vl(upVarJ, j(jyVarXt) ? null : jyVarXt, j(aeVarR) ? null : aeVarR, j(xtVar) ? null : xtVar, rVarXt, xtVarJ3, xtVarJ4, xt(xtVarJ) ? null : xtVarJ, cw(xtVarJ2) ? null : xtVarJ2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean xt(com.bytedance.adsdk.lottie.model.j.xt xtVar) {
        if (xtVar != null) {
            return xtVar.xt() && ((Float) ((com.bytedance.adsdk.lottie.m.j) xtVar.cw().get(0)).j).floatValue() == 0.0f;
        }
        return true;
    }

    private static boolean j(com.bytedance.adsdk.lottie.model.j.up upVar) {
        if (upVar != null) {
            return upVar.xt() && upVar.cw().get(0).j.equals(0.0f, 0.0f);
        }
        return true;
    }

    private static boolean j(com.bytedance.adsdk.lottie.model.j.jy<PointF, PointF> jyVar) {
        if (jyVar != null) {
            return !(jyVar instanceof com.bytedance.adsdk.lottie.model.j.g) && jyVar.xt() && jyVar.cw().get(0).j.equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean j(com.bytedance.adsdk.lottie.model.j.xt xtVar) {
        if (xtVar != null) {
            return xtVar.xt() && ((Float) ((com.bytedance.adsdk.lottie.m.j) xtVar.cw().get(0)).j).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean j(com.bytedance.adsdk.lottie.model.j.ae aeVar) {
        if (aeVar != null) {
            return aeVar.xt() && ((com.bytedance.adsdk.lottie.m.r) ((com.bytedance.adsdk.lottie.m.j) aeVar.cw().get(0)).j).xt(1.0f, 1.0f);
        }
        return true;
    }
}
