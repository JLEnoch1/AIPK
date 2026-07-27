package com.baidu.platform.comapi.bmsdk.animation;

import com.baidu.platform.comapi.bmsdk.b;

/* JADX INFO: loaded from: classes2.dex */
public class BmTranslateAnimation extends BmAnimation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f5760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f5761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f5762c;
    private double d;

    public BmTranslateAnimation(b bVar, b bVar2) {
        super(82, nativeCreate());
        double d = bVar.f5763a;
        this.f5760a = d;
        double d2 = bVar2.f5763a;
        this.f5761b = d2;
        double d3 = bVar.f5764b;
        this.f5762c = d3;
        double d4 = bVar2.f5764b;
        this.d = d4;
        nativeBuildAnimation(this.nativeInstance, d, d2, d3, d4);
    }

    private static native boolean nativeBuildAnimation(long j, double d, double d2, double d3, double d4);

    private static native long nativeCreate();
}
