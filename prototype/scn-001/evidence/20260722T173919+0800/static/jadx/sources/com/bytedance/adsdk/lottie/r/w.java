package com.bytedance.adsdk.lottie.r;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class w implements nd<Integer> {
    public static final w j = new w();

    private w() {
    }

    @Override // com.bytedance.adsdk.lottie.r.nd
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Integer xt(JsonReader jsonReader, float f) throws IOException {
        return Integer.valueOf(Math.round(mi.xt(jsonReader) * f));
    }
}
