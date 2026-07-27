package com.baidu.platform.comapi.bmsdk.animation;

/* JADX INFO: loaded from: classes2.dex */
public class BmScaleAnimation extends BmAnimation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f5757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f5758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f5759c;
    private float d;

    public BmScaleAnimation(float f, float f2, float f3, float f4) {
        super(81, nativeCreate());
        this.f5757a = f;
        this.f5758b = f2;
        this.f5759c = f3;
        this.d = f4;
        nativeBuildAnimation(this.nativeInstance, f, f2, f3, f4);
    }

    private static native boolean nativeBuildAnimation(long j, float f, float f2, float f3, float f4);

    private static native long nativeCreate();

    public BmScaleAnimation(float f, float f2) {
        super(81, nativeCreate());
        this.f5757a = f;
        this.f5758b = f2;
        this.f5759c = f;
        this.d = f2;
        nativeBuildAnimation(this.nativeInstance, f, f2, f, f2);
    }
}
