package com.baidu.mapapi.search.bean.option;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public class LatLngBean {
    private double latitude;
    private double longitude;

    public LatLngBean(double d, double d2) {
        this.latitude = d;
        this.longitude = d2;
    }

    public LatLngBean(LatLng latLng) {
        if (latLng == null) {
            return;
        }
        this.latitude = latLng.latitude;
        this.longitude = latLng.longitude;
    }
}
