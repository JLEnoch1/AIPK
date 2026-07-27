package com.baidu.platform.comapi.bmsdk.animation;

/* JADX INFO: loaded from: classes2.dex */
public class BmRotateAnimation extends BmAnimation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f5755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f5756b;

    public BmRotateAnimation(float f, float f2) {
        super(84, nativeCreate());
        this.f5755a = f;
        this.f5756b = f2;
        nativeBuildAnimation(this.nativeInstance, f, f2);
    }

    private static native boolean nativeBuildAnimation(long j, float f, float f2);

    private static native long nativeCreate();
}
