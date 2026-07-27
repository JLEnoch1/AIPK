package com.baidu.mapapi.search.core;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RecommendStationStopInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<RecommendStopInfo> f4987b;

    public List<RecommendStopInfo> getRecommendStopInfoList() {
        return this.f4987b;
    }

    public String getStationName() {
        return this.f4986a;
    }

    public void setRecommendStopInfoList(List<RecommendStopInfo> list) {
        this.f4987b = list;
    }

    public void setStationName(String str) {
        this.f4986a = str;
    }
}
