package com.baidu.mapapi.search.bean.result.route;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RouteNode;

/* JADX INFO: loaded from: classes.dex */
public class BMFRouteNode {
    LatLng location;
    String title;
    String uid;

    public BMFRouteNode(RouteNode routeNode) {
        if (routeNode == null) {
            return;
        }
        this.uid = routeNode.getUid();
        this.location = routeNode.getLocation();
        this.title = routeNode.getTitle();
    }
}
