package com.bytedance.adsdk.lottie.r;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class wq implements nd<com.bytedance.adsdk.lottie.model.xt.ws> {
    public static final wq j = new wq();

    private wq() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    @Override // com.bytedance.adsdk.lottie.r.nd
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.bytedance.adsdk.lottie.model.xt.ws xt(JsonReader jsonReader, float f) throws IOException {
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
        }
        jsonReader.beginObject();
        List<PointF> listJ = null;
        List<PointF> listJ2 = null;
        List<PointF> listJ3 = null;
        boolean zNextBoolean = false;
        while (true) {
            if (!jsonReader.hasNext()) {
                jsonReader.endObject();
                if (jsonReader.peek() == JsonToken.END_ARRAY) {
                    jsonReader.endArray();
                }
                if (listJ == null || listJ2 == null || listJ3 == null) {
                    throw new IllegalArgumentException("Shape data was missing information.");
                }
                if (listJ.isEmpty()) {
                    return new com.bytedance.adsdk.lottie.model.xt.ws(new PointF(), false, Collections.emptyList());
                }
                int size = listJ.size();
                PointF pointF = listJ.get(0);
                ArrayList arrayList = new ArrayList(size);
                for (int i = 1; i < size; i++) {
                    PointF pointF2 = listJ.get(i);
                    int i2 = i - 1;
                    arrayList.add(new com.bytedance.adsdk.lottie.model.j(com.bytedance.adsdk.lottie.up.tl.j(listJ.get(i2), listJ3.get(i2)), com.bytedance.adsdk.lottie.up.tl.j(pointF2, listJ2.get(i)), pointF2));
                }
                if (zNextBoolean) {
                    PointF pointF3 = listJ.get(0);
                    int i3 = size - 1;
                    arrayList.add(new com.bytedance.adsdk.lottie.model.j(com.bytedance.adsdk.lottie.up.tl.j(listJ.get(i3), listJ3.get(i3)), com.bytedance.adsdk.lottie.up.tl.j(pointF3, listJ2.get(0)), pointF3));
                }
                return new com.bytedance.adsdk.lottie.model.xt.ws(pointF, zNextBoolean, arrayList);
            }
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "c":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "i":
                    listJ2 = mi.j(jsonReader, f);
                    break;
                case "o":
                    listJ3 = mi.j(jsonReader, f);
                    break;
                case "v":
                    listJ = mi.j(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
    }
}
