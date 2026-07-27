package com.baidu.mapapi.search.bean.result.sugesstion;

import com.baidu.mapapi.search.core.PoiChildrenInfo;

/* JADX INFO: loaded from: classes.dex */
public class PoiChildrenInfoBean {
    public String name;
    public String showName;
    public String uid;

    public PoiChildrenInfoBean(PoiChildrenInfo poiChildrenInfo) {
        if (poiChildrenInfo == null) {
            return;
        }
        this.uid = poiChildrenInfo.getUid();
        this.name = poiChildrenInfo.getName();
        this.showName = poiChildrenInfo.getShowName();
    }
}
