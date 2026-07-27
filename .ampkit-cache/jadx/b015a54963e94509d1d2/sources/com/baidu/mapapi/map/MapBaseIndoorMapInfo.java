package com.baidu.mapapi.map;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class MapBaseIndoorMapInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f4733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f4734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList<String> f4735c;

    public enum SwitchFloorError {
        SWITCH_OK,
        FLOOR_INFO_ERROR,
        FLOOR_OVERLFLOW,
        FOCUSED_ID_ERROR,
        SWITCH_ERROR
    }

    public MapBaseIndoorMapInfo() {
    }

    public String getCurFloor() {
        return this.f4734b;
    }

    public ArrayList<String> getFloors() {
        return this.f4735c;
    }

    public String getID() {
        return this.f4733a;
    }

    public MapBaseIndoorMapInfo(String str, String str2, ArrayList<String> arrayList) {
        this.f4733a = str;
        this.f4734b = str2;
        this.f4735c = arrayList;
    }

    public MapBaseIndoorMapInfo(MapBaseIndoorMapInfo mapBaseIndoorMapInfo) {
        this.f4733a = mapBaseIndoorMapInfo.f4733a;
        this.f4734b = mapBaseIndoorMapInfo.f4734b;
        this.f4735c = mapBaseIndoorMapInfo.f4735c;
    }
}
