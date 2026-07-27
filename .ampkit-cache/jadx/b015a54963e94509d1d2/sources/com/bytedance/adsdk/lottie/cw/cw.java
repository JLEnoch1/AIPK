package com.bytedance.adsdk.lottie.cw;

import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public enum cw {
    JSON(".json"),
    ZIP(".zip");

    public final String cw;

    cw(String str) {
        this.cw = str;
    }

    public String j() {
        return ".temp" + this.cw;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.cw;
    }
}
