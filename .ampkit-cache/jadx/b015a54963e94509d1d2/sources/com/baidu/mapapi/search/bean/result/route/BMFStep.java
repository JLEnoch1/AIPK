package com.baidu.mapapi.search.bean.result.route;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RouteStep;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BMFStep {
    public int distance;
    public int duration;
    public String name;
    List<LatLng> points;
    public int pointsCount;

    public BMFStep(RouteStep routeStep) {
        if (routeStep == null) {
            return;
        }
        this.distance = routeStep.getDistance();
        this.duration = routeStep.getDuration();
        this.points = routeStep.getWayPoints();
        this.name = routeStep.getName();
    }
}
