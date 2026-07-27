package com.baidu.mapapi.map;

/* JADX INFO: loaded from: classes.dex */
public class MapCustomStyleOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4738b;

    public MapCustomStyleOptions customStyleId(String str) {
        this.f4738b = str;
        return this;
    }

    public String getCustomMapStyleId() {
        return this.f4738b;
    }

    public String getLocalCustomStyleFilePath() {
        return this.f4737a;
    }

    public MapCustomStyleOptions localCustomStylePath(String str) {
        this.f4737a = str;
        return this;
    }
}
