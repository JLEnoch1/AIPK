package com.baidu.mapapi.utils.route;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public class RouteParaOption {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LatLng f5164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LatLng f5165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f5166c;
    String d;
    String e;
    String f;
    String g;
    EBusStrategyType h = EBusStrategyType.bus_recommend_way;

    public enum EBusStrategyType {
        bus_time_first,
        bus_transfer_little,
        bus_walk_little,
        bus_no_subway,
        bus_recommend_way
    }

    public RouteParaOption busStrategyType(EBusStrategyType eBusStrategyType) {
        this.h = eBusStrategyType;
        return this;
    }

    public RouteParaOption cityName(String str) {
        this.e = str;
        return this;
    }

    public RouteParaOption endName(String str) {
        this.d = str;
        return this;
    }

    public RouteParaOption endPoiId(String str) {
        this.g = str;
        return this;
    }

    public RouteParaOption endPoint(LatLng latLng) {
        this.f5165b = latLng;
        return this;
    }

    public EBusStrategyType getBusStrategyType() {
        return this.h;
    }

    public String getCityName() {
        return this.e;
    }

    public String getEndName() {
        return this.d;
    }

    public String getEndPoiId() {
        return this.g;
    }

    public LatLng getEndPoint() {
        return this.f5165b;
    }

    public String getStartName() {
        return this.f5166c;
    }

    public String getStartPoiId() {
        return this.f;
    }

    public LatLng getStartPoint() {
        return this.f5164a;
    }

    public RouteParaOption startName(String str) {
        this.f5166c = str;
        return this;
    }

    public RouteParaOption startPoiId(String str) {
        this.f = str;
        return this;
    }

    public RouteParaOption startPoint(LatLng latLng) {
        this.f5164a = latLng;
        return this;
    }
}
