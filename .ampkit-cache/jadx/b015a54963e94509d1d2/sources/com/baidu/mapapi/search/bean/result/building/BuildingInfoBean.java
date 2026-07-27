package com.baidu.mapapi.search.bean.result.building;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.bean.option.LatLngBean;
import com.baidu.mapapi.search.core.BuildingInfo;

/* JADX INFO: loaded from: classes.dex */
public class BuildingInfoBean {
    public int accuracy;
    public LatLngBean center;
    public double height;
    public String paths;

    public BuildingInfoBean(BuildingInfo buildingInfo) {
        if (buildingInfo == null) {
            return;
        }
        this.height = buildingInfo.getHeight();
        this.paths = buildingInfo.getGeom();
        LatLng center = buildingInfo.getCenter();
        if (center != null) {
            this.center = new LatLngBean(center.latitude, center.longitude);
        }
        this.accuracy = buildingInfo.getAccuracy();
    }
}
