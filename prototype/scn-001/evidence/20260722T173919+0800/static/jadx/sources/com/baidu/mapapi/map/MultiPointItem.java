package com.baidu.mapapi.map;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public final class MultiPointItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLng f4779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4780b;

    public MultiPointItem(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: MultiPointItem point can not be null");
        }
        this.f4779a = latLng;
    }

    public LatLng getPoint() {
        return this.f4779a;
    }

    public String getTitle() {
        return this.f4780b;
    }

    public void setTitle(String str) {
        this.f4780b = str;
    }
}
