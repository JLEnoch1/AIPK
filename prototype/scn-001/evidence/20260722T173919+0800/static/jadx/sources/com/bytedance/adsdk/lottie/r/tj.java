package com.bytedance.adsdk.lottie.r;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class tj {
    static <T> List<com.bytedance.adsdk.lottie.m.j<T>> j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar, float f, nd<T> ndVar, boolean z) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            mVar.j("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals("k")) {
                jsonReader.skipValue();
            } else if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                if (jsonReader.peek() == JsonToken.NUMBER) {
                    arrayList.add(kt.j(jsonReader, mVar, f, ndVar, false, z));
                } else {
                    while (jsonReader.hasNext()) {
                        arrayList.add(kt.j(jsonReader, mVar, f, ndVar, true, z));
                    }
                }
                jsonReader.endArray();
            } else {
                arrayList.add(kt.j(jsonReader, mVar, f, ndVar, false, z));
            }
        }
        jsonReader.endObject();
        j(arrayList);
        return arrayList;
    }

    public static <T> void j(List<? extends com.bytedance.adsdk.lottie.m.j<T>> list) {
        int i;
        T t;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            com.bytedance.adsdk.lottie.m.j<T> jVar = list.get(i2);
            i2++;
            com.bytedance.adsdk.lottie.m.j<T> jVar2 = list.get(i2);
            jVar.ae = Float.valueOf(jVar2.m);
            if (jVar.xt == null && (t = jVar2.j) != null) {
                jVar.xt = t;
                if (jVar instanceof com.bytedance.adsdk.lottie.j.xt.g) {
                    ((com.bytedance.adsdk.lottie.j.xt.g) jVar).j();
                }
            }
        }
        com.bytedance.adsdk.lottie.m.j<T> jVar3 = list.get(i);
        if ((jVar3.j == null || jVar3.xt == null) && list.size() > 1) {
            list.remove(jVar3);
        }
    }
}
