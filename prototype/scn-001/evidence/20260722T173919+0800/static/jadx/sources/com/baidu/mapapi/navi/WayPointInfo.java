package com.baidu.mapapi.navi;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public class WayPointInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LatLng f4949b;

    public LatLng getLatLng() {
        return this.f4949b;
    }

    public String getWayPointName() {
        return this.f4948a;
    }

    public WayPointInfo setLatLng(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalStateException("BDMapSDKException: The latitude and longitude of the waypoint cannot be null");
        }
        this.f4949b = latLng;
        return this;
    }

    public WayPointInfo setWayPointName(String str) {
        this.f4948a = str;
        return this;
    }
}
