package com.baidu.platform.comapi.bmsdk;

import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BmDrawItem extends BmObject {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f5739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected float f5740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f5741c;
    short d;
    private int e;
    private int f;
    long g;
    protected BmAnimation h;

    private BmDrawItem() {
        super(2, 0L);
        this.f5739a = 1;
        this.f5740b = 1.0f;
        this.f5741c = "";
        this.e = 4;
        this.f = 22;
        this.g = -1L;
        this.h = null;
    }

    private static native boolean nativeSetAnimation(long j, long j2);

    private static native boolean nativeSetClickable(long j, boolean z);

    private static native boolean nativeSetHoleClickable(long j, boolean z);

    private static native boolean nativeSetOpacity(long j, float f);

    private static native boolean nativeSetShowLevel(long j, int i, int i2);

    private static native boolean nativeSetVisibility(long j, int i);

    public long a() {
        return this.g;
    }

    public short b() {
        return this.d;
    }

    public boolean c(int i) {
        this.f5739a = i;
        return nativeSetVisibility(this.nativeInstance, i);
    }

    public void a(long j) {
        this.g = j;
    }

    public boolean b(int i) {
        return nativeSetShowLevel(this.nativeInstance, i, this.f);
    }

    public void a(short s) {
        this.d = s;
    }

    public boolean b(boolean z) {
        return nativeSetHoleClickable(this.nativeInstance, z);
    }

    public boolean a(int i, int i2) {
        this.e = i;
        this.f = i2;
        return nativeSetShowLevel(this.nativeInstance, i, i2);
    }

    public boolean a(int i) {
        return nativeSetShowLevel(this.nativeInstance, this.e, i);
    }

    public boolean a(float f) {
        this.f5740b = f;
        return nativeSetOpacity(this.nativeInstance, f);
    }

    public BmDrawItem(int i, long j) {
        super(i, j);
        this.f5739a = 1;
        this.f5740b = 1.0f;
        this.f5741c = "";
        this.e = 4;
        this.f = 22;
        this.g = -1L;
        this.h = null;
    }

    public boolean a(boolean z) {
        return nativeSetClickable(this.nativeInstance, z);
    }

    public boolean a(BmAnimation bmAnimation) {
        this.h = bmAnimation;
        return nativeSetAnimation(this.nativeInstance, bmAnimation == null ? 0L : bmAnimation.getNativeInstance());
    }
}
