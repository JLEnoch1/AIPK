package com.baidu.mapapi.search.bean.result.poi;

import com.baidu.mapapi.search.bean.option.LatLngBean;
import com.baidu.mapapi.search.core.PoiChildrenInfo;

/* JADX INFO: loaded from: classes.dex */
public class PoiDetailChildrenInfoReaultBean {
    String address;
    String name;

    /* JADX INFO: renamed from: pt, reason: collision with root package name */
    public LatLngBean f4959pt;
    public String showName;
    public String tag;
    public String uid;

    public PoiDetailChildrenInfoReaultBean(PoiChildrenInfo poiChildrenInfo) {
        if (poiChildrenInfo == null) {
            return;
        }
        this.address = poiChildrenInfo.getAddress();
        this.name = poiChildrenInfo.getName();
        this.f4959pt = new LatLngBean(poiChildrenInfo.getLocation());
        this.showName = poiChildrenInfo.getShowName();
        this.tag = poiChildrenInfo.getTag();
        this.uid = poiChildrenInfo.getUid();
    }
}
