package com.baidu.mapapi.search.bean.result.recommend;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RecommendStopInfo;

/* JADX INFO: loaded from: classes.dex */
public class RecommendStopInfoBean {
    public String address;
    public float distance;
    public LatLng location;
    public String name;
    public String uid;

    public RecommendStopInfoBean(RecommendStopInfo recommendStopInfo) {
        if (recommendStopInfo == null) {
            return;
        }
        this.name = recommendStopInfo.getName();
        this.location = recommendStopInfo.getLocation();
        this.distance = (float) recommendStopInfo.getDistance();
        this.uid = recommendStopInfo.getId();
        this.address = recommendStopInfo.getAddress();
    }
}
