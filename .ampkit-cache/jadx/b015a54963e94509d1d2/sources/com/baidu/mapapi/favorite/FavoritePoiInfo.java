package com.baidu.mapapi.favorite;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public class FavoritePoiInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f4600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f4601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    LatLng f4602c;
    String d;
    String e;
    String f;
    long g;

    public FavoritePoiInfo addr(String str) {
        this.d = str;
        return this;
    }

    public FavoritePoiInfo cityName(String str) {
        this.e = str;
        return this;
    }

    public String getAddr() {
        return this.d;
    }

    public String getCityName() {
        return this.e;
    }

    public String getID() {
        return this.f4600a;
    }

    public String getPoiName() {
        return this.f4601b;
    }

    public LatLng getPt() {
        return this.f4602c;
    }

    public long getTimeStamp() {
        return this.g;
    }

    public String getUid() {
        return this.f;
    }

    public FavoritePoiInfo poiName(String str) {
        this.f4601b = str;
        return this;
    }

    public FavoritePoiInfo pt(LatLng latLng) {
        this.f4602c = latLng;
        return this;
    }

    public FavoritePoiInfo uid(String str) {
        this.f = str;
        return this;
    }
}
