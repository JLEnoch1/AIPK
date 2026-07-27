package com.baidu.mapapi.search.bean;

import com.baidu.mapapi.search.geocode.ReverseGeoCodeResult;

/* JADX INFO: loaded from: classes.dex */
public class PoiRegionsInfoBean {
    public String regionDescription;
    public String regionName;
    public String regionTag;

    public PoiRegionsInfoBean(ReverseGeoCodeResult.PoiRegionsInfo poiRegionsInfo) {
        this.regionDescription = poiRegionsInfo.directionDesc;
        this.regionName = poiRegionsInfo.regionName;
        this.regionTag = poiRegionsInfo.regionTag;
    }
}
