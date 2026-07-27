package com.bytedance.adsdk.lottie.r;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class qv {
    private com.bytedance.adsdk.lottie.model.j.xt cw;
    private com.bytedance.adsdk.lottie.model.j.j j;
    private com.bytedance.adsdk.lottie.model.j.xt r;
    private com.bytedance.adsdk.lottie.model.j.xt up;
    private com.bytedance.adsdk.lottie.model.j.xt xt;

    private void xt(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar) throws IOException {
        jsonReader.beginObject();
        String strNextString = "";
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("v")) {
                strNextString.hashCode();
                switch (strNextString) {
                    case "Distance":
                        this.r = r.j(jsonReader, mVar);
                        break;
                    case "Opacity":
                        this.xt = r.j(jsonReader, mVar, false);
                        break;
                    case "Direction":
                        this.cw = r.j(jsonReader, mVar, false);
                        break;
                    case "Shadow Color":
                        this.j = r.ae(jsonReader, mVar);
                        break;
                    case "Softness":
                        this.up = r.j(jsonReader, mVar);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            } else if (strNextName.equals("nm")) {
                strNextString = jsonReader.nextString();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }

    oq j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar) throws IOException {
        com.bytedance.adsdk.lottie.model.j.xt xtVar;
        com.bytedance.adsdk.lottie.model.j.xt xtVar2;
        com.bytedance.adsdk.lottie.model.j.xt xtVar3;
        com.bytedance.adsdk.lottie.model.j.xt xtVar4;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("ef")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    xt(jsonReader, mVar);
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        com.bytedance.adsdk.lottie.model.j.j jVar = this.j;
        if (jVar == null || (xtVar = this.xt) == null || (xtVar2 = this.cw) == null || (xtVar3 = this.r) == null || (xtVar4 = this.up) == null) {
            return null;
        }
        return new oq(jVar, xtVar, xtVar2, xtVar3, xtVar4);
    }
}
