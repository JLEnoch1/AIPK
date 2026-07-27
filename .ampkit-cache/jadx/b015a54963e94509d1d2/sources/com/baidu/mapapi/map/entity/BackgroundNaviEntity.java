package com.baidu.mapapi.map.entity;

import com.baidu.mapapi.model.LatLng;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class BackgroundNaviEntity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<LatLng> f4918a;

    public ArrayList<LatLng> getRouteShapePoints() {
        return this.f4918a;
    }

    public void setRouteShapePoints(ArrayList<LatLng> arrayList) {
        this.f4918a = arrayList;
    }
}
