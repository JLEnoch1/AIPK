package com.baidu.mapapi.search.recommendstop;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public class RecommendStopSearchOption {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f5060a = false;
    public LatLng mLocation;

    public LatLng getLocation() {
        return this.mLocation;
    }

    public boolean isNeedStationInfo() {
        return this.f5060a;
    }

    public RecommendStopSearchOption location(LatLng latLng) {
        this.mLocation = latLng;
        return this;
    }

    public RecommendStopSearchOption setNeedStationInfo(boolean z) {
        this.f5060a = z;
        return this;
    }
}
