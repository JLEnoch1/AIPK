package com.bytedance.adsdk.lottie.r;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class vl implements nd<Float> {
    public static final vl j = new vl();

    private vl() {
    }

    @Override // com.bytedance.adsdk.lottie.r.nd
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Float xt(JsonReader jsonReader, float f) throws IOException {
        return Float.valueOf(mi.xt(jsonReader) * f);
    }
}
