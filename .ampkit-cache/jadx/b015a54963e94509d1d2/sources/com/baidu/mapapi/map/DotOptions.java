package com.baidu.mapapi.map;

import android.os.Bundle;
import androidx.core.view.ViewCompat;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public final class DotOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLng f4684a;
    int d;
    Bundle f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4685b = ViewCompat.MEASURED_STATE_MASK;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4686c = 5;
    boolean e = true;

    public DotOptions center(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: dot center can not be null");
        }
        this.f4684a = latLng;
        return this;
    }

    public DotOptions color(int i) {
        this.f4685b = i;
        return this;
    }

    public DotOptions extraInfo(Bundle bundle) {
        this.f = bundle;
        return this;
    }

    public LatLng getCenter() {
        return this.f4684a;
    }

    public int getColor() {
        return this.f4685b;
    }

    public Bundle getExtraInfo() {
        return this.f;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    Overlay getOverlay() {
        Dot dot = new Dot();
        dot.d = this.e;
        dot.f4796c = this.d;
        dot.e = this.f;
        dot.h = this.f4685b;
        dot.g = this.f4684a;
        dot.i = this.f4686c;
        return dot;
    }

    public int getRadius() {
        return this.f4686c;
    }

    public int getZIndex() {
        return this.d;
    }

    public boolean isVisible() {
        return this.e;
    }

    public DotOptions radius(int i) {
        if (i > 0) {
            this.f4686c = i;
        }
        return this;
    }

    public DotOptions visible(boolean z) {
        this.e = z;
        return this;
    }

    public DotOptions zIndex(int i) {
        this.d = i;
        return this;
    }
}
