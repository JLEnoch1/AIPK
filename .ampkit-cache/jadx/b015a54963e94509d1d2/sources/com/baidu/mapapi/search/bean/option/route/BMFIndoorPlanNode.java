package com.baidu.mapapi.search.bean.option.route;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.route.IndoorPlanNode;

/* JADX INFO: loaded from: classes.dex */
public class BMFIndoorPlanNode {
    String floor;

    /* JADX INFO: renamed from: pt, reason: collision with root package name */
    LatLng f4956pt;

    public IndoorPlanNode toIndoorPlanNode() {
        return new IndoorPlanNode(this.f4956pt, this.floor);
    }
}
