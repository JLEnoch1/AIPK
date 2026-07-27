package com.baidu.mapapi.map;

import androidx.core.view.ViewCompat;
import com.baidu.mapapi.model.LatLng;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PrismOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f4818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<LatLng> f4819b;
    private BitmapDescriptor e;
    int g;
    int h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4820c = ViewCompat.MEASURED_STATE_MASK;
    private int d = ViewCompat.MEASURED_STATE_MASK;
    boolean f = true;

    public PrismOptions customSideImage(BitmapDescriptor bitmapDescriptor) {
        this.e = bitmapDescriptor;
        return this;
    }

    public BitmapDescriptor getCustomSideImage() {
        return this.e;
    }

    public float getHeight() {
        return this.f4818a;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    Overlay getOverlay() {
        Prism prism = new Prism();
        prism.d = this.f;
        prism.f4796c = this.g;
        prism.n = this.e;
        prism.g = this.f4818a;
        List<LatLng> list = this.f4819b;
        if (list == null || list.size() <= 3) {
            throw new IllegalStateException("BDMapSDKException: when you add prism, you must at least supply 4 points");
        }
        prism.j = this.f4819b;
        prism.m = this.d;
        prism.l = this.f4820c;
        return prism;
    }

    public List<LatLng> getPoints() {
        return this.f4819b;
    }

    public int getShowLevel() {
        return this.h;
    }

    public int getSideFaceColor() {
        return this.d;
    }

    public int getTopFaceColor() {
        return this.f4820c;
    }

    public int getZIndex() {
        return this.g;
    }

    public boolean isVisible() {
        return this.f;
    }

    public PrismOptions setHeight(float f) {
        this.f4818a = f;
        return this;
    }

    public PrismOptions setPoints(List<LatLng> list) {
        this.f4819b = list;
        return this;
    }

    public PrismOptions setShowLevel(int i) {
        this.h = i;
        return this;
    }

    public PrismOptions setSideFaceColor(int i) {
        this.d = i;
        return this;
    }

    public PrismOptions setTopFaceColor(int i) {
        this.f4820c = i;
        return this;
    }

    public PrismOptions visible(boolean z) {
        this.f = z;
        return this;
    }

    public PrismOptions zIndex(int i) {
        this.g = i;
        return this;
    }
}
