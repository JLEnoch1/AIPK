package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import defpackage.fk0;
import defpackage.ld2;

/* JADX INFO: loaded from: classes3.dex */
@fk0
public class NativeBlurFilter {
    static {
        ld2.a();
    }

    @fk0
    private static native void nativeIterativeBoxBlur(Bitmap bitmap, int i, int i2);
}
