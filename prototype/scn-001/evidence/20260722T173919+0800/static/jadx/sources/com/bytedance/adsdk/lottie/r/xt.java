package com.bytedance.adsdk.lottie.r;

import android.util.JsonReader;
import com.umeng.analytics.pro.bt;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    public static com.bytedance.adsdk.lottie.model.j.qv j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.lottie.model.j.qv qvVarXt = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals(bt.at)) {
                qvVarXt = xt(jsonReader, mVar);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return qvVarXt == null ? new com.bytedance.adsdk.lottie.model.j.qv(null, null, null, null) : qvVarXt;
    }

    private static com.bytedance.adsdk.lottie.model.j.qv xt(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.lottie.model.j.j jVarAe = null;
        com.bytedance.adsdk.lottie.model.j.j jVarAe2 = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "t":
                    xtVarJ2 = r.j(jsonReader, mVar);
                    break;
                case "fc":
                    jVarAe = r.ae(jsonReader, mVar);
                    break;
                case "sc":
                    jVarAe2 = r.ae(jsonReader, mVar);
                    break;
                case "sw":
                    xtVarJ = r.j(jsonReader, mVar);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.bytedance.adsdk.lottie.model.j.qv(jVarAe, jVarAe2, xtVarJ, xtVarJ2);
    }
}
