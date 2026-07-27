package com.baidu.mapapi.utils.poi;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public class PoiParaOption {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f5160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f5161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    LatLng f5162c;
    int d;

    public PoiParaOption center(LatLng latLng) {
        this.f5162c = latLng;
        return this;
    }

    public LatLng getCenter() {
        return this.f5162c;
    }

    public String getKey() {
        return this.f5161b;
    }

    public int getRadius() {
        return this.d;
    }

    public String getUid() {
        return this.f5160a;
    }

    public PoiParaOption key(String str) {
        this.f5161b = str;
        return this;
    }

    public PoiParaOption radius(int i) {
        this.d = i;
        return this;
    }

    public PoiParaOption uid(String str) {
        this.f5160a = str;
        return this;
    }
}
