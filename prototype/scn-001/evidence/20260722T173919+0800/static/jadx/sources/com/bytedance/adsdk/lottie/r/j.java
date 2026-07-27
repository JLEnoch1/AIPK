package com.bytedance.adsdk.lottie.r;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static com.bytedance.adsdk.lottie.model.j.up j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                arrayList.add(s.j(jsonReader, mVar));
            }
            jsonReader.endArray();
            tj.j(arrayList);
        } else {
            arrayList.add(new com.bytedance.adsdk.lottie.m.j(mi.xt(jsonReader, com.bytedance.adsdk.lottie.up.g.j())));
        }
        return new com.bytedance.adsdk.lottie.model.j.up(arrayList);
    }

    static com.bytedance.adsdk.lottie.model.j.jy<PointF, PointF> xt(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.lottie.model.j.up upVarJ = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ = null;
        com.bytedance.adsdk.lottie.model.j.xt xtVarJ2 = null;
        boolean z = false;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "k":
                    upVarJ = j(jsonReader, mVar);
                    break;
                case "x":
                    if (jsonReader.peek() != JsonToken.STRING) {
                        xtVarJ = r.j(jsonReader, mVar);
                        break;
                    } else {
                        z = true;
                        jsonReader.skipValue();
                        break;
                    }
                    break;
                case "y":
                    if (jsonReader.peek() != JsonToken.STRING) {
                        xtVarJ2 = r.j(jsonReader, mVar);
                        break;
                    } else {
                        z = true;
                        jsonReader.skipValue();
                        break;
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z) {
            mVar.j("Lottie doesn't support expressions.");
        }
        return upVarJ != null ? upVarJ : new com.bytedance.adsdk.lottie.model.j.g(xtVarJ, xtVarJ2);
    }
}
