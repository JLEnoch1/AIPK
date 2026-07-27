package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import defpackage.fk0;
import defpackage.ld2;

/* JADX INFO: loaded from: classes3.dex */
@fk0
public class NativeRoundingFilter {
    static {
        ld2.a();
    }

    @fk0
    private static native void nativeToCircleFilter(Bitmap bitmap, boolean z);

    @fk0
    private static native void nativeToCircleWithBorderFilter(Bitmap bitmap, int i, int i2, boolean z);
}
