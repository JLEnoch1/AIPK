package com.bytedance.adsdk.lottie.r;

import android.util.JsonReader;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class up {
    static com.bytedance.adsdk.lottie.model.xt.j j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar) throws IOException {
        com.bytedance.adsdk.lottie.model.xt.j jVar = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("ef")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    com.bytedance.adsdk.lottie.model.xt.j jVarXt = xt(jsonReader, mVar);
                    if (jVarXt != null) {
                        jVar = jVarXt;
                    }
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        return jVar;
    }

    private static com.bytedance.adsdk.lottie.model.xt.j xt(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.lottie.model.xt.j jVar = null;
        while (true) {
            boolean z = false;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                if (strNextName.equals("v")) {
                    if (z) {
                        jVar = new com.bytedance.adsdk.lottie.model.xt.j(r.j(jsonReader, mVar));
                    } else {
                        jsonReader.skipValue();
                    }
                } else if (!strNextName.equals(MapBundleKey.MapObjKey.OBJ_TYPE)) {
                    jsonReader.skipValue();
                } else if (jsonReader.nextInt() == 0) {
                    z = true;
                }
            }
            jsonReader.endObject();
            return jVar;
        }
    }
}
