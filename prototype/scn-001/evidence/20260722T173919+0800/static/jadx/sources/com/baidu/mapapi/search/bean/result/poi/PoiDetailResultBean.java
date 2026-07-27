package com.baidu.mapapi.search.bean.result.poi;

import com.baidu.mapapi.search.bean.option.LatLngBean;
import com.baidu.mapapi.search.bean.result.ResultBean;
import com.baidu.mapapi.search.core.PoiDetailInfo;
import com.baidu.mapapi.search.poi.PoiDetailResult;

/* JADX INFO: loaded from: classes.dex */
public class PoiDetailResultBean extends ResultBean {
    public String address;
    public String area;
    public String city;
    PoiDetailDetailResultBean detailInfo;
    String direction;
    int distance;
    public boolean hasDetailInfo;
    public String name;
    PoiDetailResultBean parentPOI;
    public String phone;
    public String province;

    /* JADX INFO: renamed from: pt, reason: collision with root package name */
    public LatLngBean f4960pt;
    public String streetID;
    public String tag;
    public String uid;
    String zipCode;

    public PoiDetailResultBean(PoiDetailInfo poiDetailInfo) {
        if (poiDetailInfo == null) {
            return;
        }
        this.name = poiDetailInfo.getName();
        this.address = poiDetailInfo.getAddress();
        this.area = poiDetailInfo.getArea();
        this.distance = poiDetailInfo.getDistance();
        this.phone = poiDetailInfo.getTelephone();
        this.uid = poiDetailInfo.getUid();
        this.province = poiDetailInfo.getProvince();
        this.f4960pt = new LatLngBean(poiDetailInfo.getLocation());
        this.city = poiDetailInfo.getCity();
        this.streetID = poiDetailInfo.getStreetId();
        this.tag = poiDetailInfo.getTag();
        this.detailInfo = new PoiDetailDetailResultBean(poiDetailInfo);
        this.hasDetailInfo = true;
    }

    public PoiDetailResultBean(PoiDetailResult poiDetailResult) {
        if (poiDetailResult == null) {
            return;
        }
        this.error = poiDetailResult.error;
        this.id = String.valueOf(poiDetailResult.hashCode());
        this.name = poiDetailResult.getName();
        this.address = poiDetailResult.getAddress();
        this.phone = poiDetailResult.getTelephone();
        this.f4960pt = new LatLngBean(poiDetailResult.getLocation());
        this.uid = poiDetailResult.getUid();
        this.tag = poiDetailResult.getTag();
        this.detailInfo = new PoiDetailDetailResultBean(poiDetailResult);
        this.hasDetailInfo = true;
        this.detailInfo = new PoiDetailDetailResultBean(poiDetailResult);
    }
}
