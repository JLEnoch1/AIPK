package com.baidu.platform.comapi.bmsdk.style;

import com.baidu.platform.comapi.bmsdk.BmObject;

/* JADX INFO: loaded from: classes2.dex */
public class BmTextStyle extends BmObject implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5781c;
    private int d;
    private int e;

    public BmTextStyle() {
        super(54, nativeCreate());
        this.f5779a = -13421773;
        this.f5780b = 22;
        this.f5781c = 0;
        this.d = 0;
        this.e = 0;
    }

    private static native long nativeCreate();

    private static native boolean nativeSetBorderColor(long j, int i);

    private static native boolean nativeSetBorderWidth(long j, int i);

    private static native boolean nativeSetFontOption(long j, int i);

    private static native boolean nativeSetTextColor(long j, int i);

    private static native boolean nativeSetTextSize(long j, int i);

    public boolean a(int i) {
        this.f5781c = i;
        return nativeSetBorderColor(this.nativeInstance, a.a(i));
    }

    public boolean b(int i) {
        this.d = i;
        return nativeSetBorderWidth(this.nativeInstance, i);
    }

    public boolean c(int i) {
        this.e = i;
        return nativeSetFontOption(this.nativeInstance, i);
    }

    public boolean d(int i) {
        this.f5779a = i;
        return nativeSetTextColor(this.nativeInstance, a.a(i));
    }

    public boolean e(int i) {
        this.f5780b = i;
        return nativeSetTextSize(this.nativeInstance, i);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BmTextStyle clone() {
        BmTextStyle bmTextStyle = new BmTextStyle();
        bmTextStyle.d(this.f5779a);
        bmTextStyle.e(this.f5780b);
        bmTextStyle.a(this.f5781c);
        bmTextStyle.b(this.d);
        bmTextStyle.c(this.e);
        return bmTextStyle;
    }
}
