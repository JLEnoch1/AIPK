package com.baidu.mapapi.map;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MultiPointOption extends OverlayOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<MultiPointItem> f4781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BitmapDescriptor f4782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4783c;
    private int d;
    private float e = 0.5f;
    private float f = 0.5f;
    private boolean g = true;
    private boolean h = true;

    public float getAnchorX() {
        return this.e;
    }

    public float getAnchorY() {
        return this.f;
    }

    public BitmapDescriptor getIcon() {
        return this.f4782b;
    }

    public List<MultiPointItem> getMultiPointItems() {
        return this.f4781a;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    Overlay getOverlay() {
        MultiPoint multiPoint = new MultiPoint();
        multiPoint.h = this.f4782b;
        List<MultiPointItem> list = this.f4781a;
        if (list == null) {
            throw new IllegalStateException("BDMapSDKException: when you add mMultiPointItems, you must set the mMultiPointItems");
        }
        multiPoint.g = list;
        multiPoint.j = this.d;
        multiPoint.i = this.f4783c;
        multiPoint.k = this.e;
        multiPoint.l = this.f;
        multiPoint.d = this.g;
        multiPoint.m = this.h;
        return multiPoint;
    }

    public int getPointSizeHeight() {
        return this.d;
    }

    public int getPointSizeWidth() {
        return this.f4783c;
    }

    public boolean isVisible() {
        return this.g;
    }

    public MultiPointOption setAnchor(float f, float f2) {
        if (f >= 0.0f && f <= 1.0f && f2 >= 0.0f && f2 <= 1.0f) {
            this.e = f;
            this.f = f2;
        }
        return this;
    }

    public MultiPointOption setClickable(boolean z) {
        this.h = z;
        return this;
    }

    public MultiPointOption setIcon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            throw new IllegalArgumentException("BDMapSDKException: MultiPoint icon can not be null");
        }
        if (this.f4783c == 0) {
            this.f4783c = bitmapDescriptor.getBitmap().getWidth();
        }
        if (this.d == 0) {
            this.d = bitmapDescriptor.getBitmap().getHeight();
        }
        this.f4782b = bitmapDescriptor;
        return this;
    }

    public MultiPointOption setMultiPointItems(List<MultiPointItem> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: multiPointItems list can not be null");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: multiPointItems list can not contains null");
        }
        this.f4781a = list;
        return this;
    }

    public MultiPointOption setPointSize(int i, int i2) {
        if (this.f4783c <= 0 || this.d <= 0) {
            throw new IllegalArgumentException("BDMapSDKException: MultiPoint setPointSize can not be 0 Or can't less than 0");
        }
        this.f4783c = i;
        this.d = i2;
        return this;
    }

    public MultiPointOption visible(boolean z) {
        this.g = z;
        return this;
    }
}
