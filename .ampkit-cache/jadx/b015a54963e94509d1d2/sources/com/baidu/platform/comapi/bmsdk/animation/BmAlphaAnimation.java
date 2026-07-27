package com.baidu.platform.comapi.bmsdk.animation;

/* JADX INFO: loaded from: classes2.dex */
public class BmAlphaAnimation extends BmAnimation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f5753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f5754b;

    public BmAlphaAnimation(float f, float f2) {
        super(83, nativeCreate());
        this.f5753a = f;
        this.f5754b = f2;
        nativeBuildAnimation(this.nativeInstance, f, f2);
    }

    private static native boolean nativeBuildAnimation(long j, float f, float f2);

    private static native long nativeCreate();
}
