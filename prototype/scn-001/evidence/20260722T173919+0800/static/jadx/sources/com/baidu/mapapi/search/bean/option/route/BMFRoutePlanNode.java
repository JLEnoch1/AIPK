package com.baidu.mapapi.search.bean.option.route;

import android.text.TextUtils;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.TransitResultNode;
import com.baidu.mapapi.search.route.PlanNode;

/* JADX INFO: loaded from: classes.dex */
public class BMFRoutePlanNode {
    public int cityID;
    public String cityName;
    public String name;

    /* JADX INFO: renamed from: pt, reason: collision with root package name */
    public LatLng f4957pt;
    public String uid;

    public BMFRoutePlanNode(TransitResultNode transitResultNode) {
        if (transitResultNode == null) {
            return;
        }
        this.cityID = transitResultNode.getCityId();
        this.cityName = transitResultNode.getCityName();
        this.name = transitResultNode.getSearchWord();
        this.f4957pt = transitResultNode.getLocation();
    }

    public PlanNode toPlanNode() {
        if (TextUtils.isEmpty(this.uid)) {
            LatLng latLng = this.f4957pt;
            if (latLng != null) {
                return PlanNode.withLocation(latLng);
            }
            if (!TextUtils.isEmpty(this.cityName) && !TextUtils.isEmpty(this.name)) {
                return PlanNode.withCityNameAndPlaceName(this.cityName.trim(), this.name.trim());
            }
            if (this.cityID >= 0 && !TextUtils.isEmpty(this.name)) {
                return PlanNode.withCityCodeAndPlaceName(this.cityID, this.name.trim());
            }
        } else {
            LatLng latLng2 = this.f4957pt;
            if (latLng2 != null) {
                return PlanNode.withLocationAndPoiId(latLng2, this.uid);
            }
            if (!TextUtils.isEmpty(this.cityName) && !TextUtils.isEmpty(this.name)) {
                return PlanNode.withCityNameAndPlaceNameAndPoiId(this.cityName.trim(), this.name.trim(), this.uid);
            }
            if (this.cityID >= 0 && !TextUtils.isEmpty(this.name)) {
                return PlanNode.withCityCodeAndPlaceNameAndPoiId(this.cityID, this.name.trim(), this.uid);
            }
        }
        return null;
    }

    public BMFRoutePlanNode(RouteNode routeNode) {
        if (routeNode == null) {
            return;
        }
        this.f4957pt = routeNode.getLocation();
        this.name = routeNode.getTitle();
    }
}
