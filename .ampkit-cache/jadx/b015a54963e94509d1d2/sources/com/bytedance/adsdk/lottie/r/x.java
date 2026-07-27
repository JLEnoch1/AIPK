package com.bytedance.adsdk.lottie.r;

import android.util.JsonReader;
import com.bytedance.adsdk.lottie.model.xt.tl;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class x {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static com.bytedance.adsdk.lottie.model.xt.tl j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar) throws IOException {
        String strNextName;
        jsonReader.beginObject();
        tl.j jVar = null;
        com.bytedance.adsdk.lottie.model.j.tl tlVarUp = null;
        com.bytedance.adsdk.lottie.model.j.r rVarXt = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "o":
                    rVarXt = r.xt(jsonReader, mVar);
                    break;
                case "pt":
                    tlVarUp = r.up(jsonReader, mVar);
                    break;
                case "inv":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "mode":
                    String strNextString = jsonReader.nextString();
                    strNextString.hashCode();
                    switch (strNextString) {
                        case "a":
                            jVar = tl.j.MASK_MODE_ADD;
                            break;
                        case "i":
                            mVar.j("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            jVar = tl.j.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            jVar = tl.j.MASK_MODE_NONE;
                            break;
                        case "s":
                            jVar = tl.j.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            com.bytedance.adsdk.lottie.up.up.xt("Unknown mask mode " + strNextName + ". Defaulting to Add.");
                            jVar = tl.j.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.bytedance.adsdk.lottie.model.xt.tl(jVar, tlVarUp, rVarXt, zNextBoolean);
    }
}
