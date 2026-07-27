package com.baidu.mapapi.search.route;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public class IndoorPlanNode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLng f5072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5073b;

    public IndoorPlanNode(LatLng latLng, String str) {
        this.f5072a = latLng;
        this.f5073b = str;
    }

    public String getFloor() {
        return this.f5073b;
    }

    public LatLng getLocation() {
        return this.f5072a;
    }
}
