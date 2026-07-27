package com.baidu.platform.comapi.bmsdk.style;

import com.baidu.platform.comapi.bmsdk.BmObject;

/* JADX INFO: loaded from: classes2.dex */
public class BmSurfaceStyle extends BmObject {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BmBitmapResource f5778c;

    public BmSurfaceStyle() {
        super(53, nativeCreate());
        this.f5776a = 0;
        this.f5777b = 0;
        this.f5778c = null;
    }

    private static native long nativeCreate();

    private static native boolean nativeSetBitmapResource(long j, long j2);

    private static native boolean nativeSetBmpResId(long j, int i);

    private static native boolean nativeSetColor(long j, int i);

    public boolean a(int i) {
        this.f5777b = i;
        return nativeSetColor(this.nativeInstance, a.a(i));
    }

    public boolean a(BmBitmapResource bmBitmapResource) {
        this.f5778c = bmBitmapResource;
        this.f5776a = 0;
        return nativeSetBitmapResource(this.nativeInstance, bmBitmapResource.getNativeInstance());
    }
}
