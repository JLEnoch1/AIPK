package com.baidu.mapapi.navi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class WayPoint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<WayPointInfo> f4947a;

    public WayPoint(List<WayPointInfo> list) {
        if (list == null) {
            return;
        }
        this.f4947a = list;
    }

    public List<WayPointInfo> getViaPoints() {
        return this.f4947a;
    }
}
