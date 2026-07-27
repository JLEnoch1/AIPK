package com.bytedance.adsdk.lottie.r;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class s {
    static com.bytedance.adsdk.lottie.j.xt.g j(JsonReader jsonReader, com.bytedance.adsdk.lottie.m mVar) throws IOException {
        return new com.bytedance.adsdk.lottie.j.xt.g(mVar, kt.j(jsonReader, mVar, com.bytedance.adsdk.lottie.up.g.j(), a.j, jsonReader.peek() == JsonToken.BEGIN_OBJECT, false));
    }
}
