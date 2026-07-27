package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;

/* JADX INFO: loaded from: classes.dex */
public final class GroundOverlayOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BitmapDescriptor f4698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LatLng f4699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4700c;
    private int d;
    private LatLngBounds g;
    int j;
    Bundle l;
    private float e = 0.5f;
    private float f = 0.5f;
    private float h = 1.0f;
    private boolean i = false;
    boolean k = true;

    public GroundOverlayOptions anchor(float f, float f2) {
        if (f >= 0.0f && f <= 1.0f && f2 >= 0.0f && f2 <= 1.0f) {
            this.e = f;
            this.f = f2;
        }
        return this;
    }

    public GroundOverlayOptions dimensions(int i) {
        if (i <= 0) {
            this.f4700c = 0;
            this.d = 0;
            return this;
        }
        this.f4700c = i;
        this.d = Integer.MAX_VALUE;
        return this;
    }

    public GroundOverlayOptions extraInfo(Bundle bundle) {
        this.l = bundle;
        return this;
    }

    public float getAnchorX() {
        return this.e;
    }

    public float getAnchorY() {
        return this.f;
    }

    public LatLngBounds getBounds() {
        return this.g;
    }

    public Bundle getExtraInfo() {
        return this.l;
    }

    public int getHeight() {
        int i = this.d;
        return i == Integer.MAX_VALUE ? (int) ((this.f4700c * this.f4698a.f4672a.getHeight()) / this.f4698a.f4672a.getWidth()) : i;
    }

    public BitmapDescriptor getImage() {
        return this.f4698a;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    Overlay getOverlay() {
        LatLng latLng;
        int i;
        GroundOverlay groundOverlay = new GroundOverlay();
        groundOverlay.d = this.k;
        groundOverlay.f4796c = this.j;
        groundOverlay.e = this.l;
        BitmapDescriptor bitmapDescriptor = this.f4698a;
        if (bitmapDescriptor == null) {
            throw new IllegalStateException("BDMapSDKException: when you add ground overlay, you must set the image");
        }
        groundOverlay.h = bitmapDescriptor;
        LatLngBounds latLngBounds = this.g;
        if (latLngBounds == null && (latLng = this.f4699b) != null) {
            int i2 = this.f4700c;
            if (i2 <= 0 || (i = this.d) <= 0) {
                throw new IllegalArgumentException("BDMapSDKException: when you add ground overlay, the width and height must greater than 0");
            }
            groundOverlay.i = latLng;
            groundOverlay.l = this.e;
            groundOverlay.m = this.f;
            groundOverlay.j = i2;
            groundOverlay.k = i;
            groundOverlay.g = 2;
        } else {
            if (this.f4699b != null || latLngBounds == null) {
                throw new IllegalStateException("BDMapSDKException: when you add ground overlay, you must set one of position or bounds");
            }
            groundOverlay.n = latLngBounds;
            groundOverlay.g = 1;
        }
        groundOverlay.o = this.h;
        groundOverlay.q = this.i;
        return groundOverlay;
    }

    public LatLng getPosition() {
        return this.f4699b;
    }

    public float getTransparency() {
        return this.h;
    }

    public int getWidth() {
        return this.f4700c;
    }

    public int getZIndex() {
        return this.j;
    }

    public GroundOverlayOptions image(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            throw new IllegalArgumentException("BDMapSDKException: image can not be null");
        }
        this.f4698a = bitmapDescriptor;
        return this;
    }

    public boolean isVisible() {
        return this.k;
    }

    public GroundOverlayOptions position(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: position can not be null");
        }
        this.f4699b = latLng;
        return this;
    }

    public GroundOverlayOptions positionFromBounds(LatLngBounds latLngBounds) {
        if (latLngBounds == null) {
            throw new IllegalArgumentException("BDMapSDKException: bounds can not be null");
        }
        this.g = latLngBounds;
        return this;
    }

    public GroundOverlayOptions setClickable(boolean z) {
        this.i = z;
        return this;
    }

    public GroundOverlayOptions transparency(float f) {
        if (f <= 1.0f && f >= 0.0f) {
            this.h = f;
        }
        return this;
    }

    public GroundOverlayOptions visible(boolean z) {
        this.k = z;
        return this;
    }

    public GroundOverlayOptions zIndex(int i) {
        this.j = i;
        return this;
    }

    public GroundOverlayOptions dimensions(int i, int i2) {
        if (i > 0 && i2 > 0) {
            this.f4700c = i;
            this.d = i2;
            return this;
        }
        this.f4700c = 0;
        this.d = 0;
        return this;
    }
}
