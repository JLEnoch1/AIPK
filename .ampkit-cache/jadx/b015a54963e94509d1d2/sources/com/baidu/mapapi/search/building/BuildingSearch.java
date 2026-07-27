package com.baidu.mapapi.search.building;

import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.search.core.b;

/* JADX INFO: loaded from: classes.dex */
public class BuildingSearch extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4965b = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.baidu.platform.core.building.b f4964a = new com.baidu.platform.core.building.b();

    public static BuildingSearch newInstance() {
        BMapManager.init();
        return new BuildingSearch();
    }

    public void destroy() {
        if (this.f4965b) {
            return;
        }
        this.f4965b = true;
        this.f4964a.destroy();
        BMapManager.destroy();
    }

    public boolean requestBuilding(BuildingSearchOption buildingSearchOption) {
        if (this.f4964a == null) {
            throw new IllegalStateException("BDMapSDKException: BuildingSearch is null, please call newInstance() first.");
        }
        if (buildingSearchOption == null || buildingSearchOption.getLatLng() == null) {
            throw new IllegalStateException("BDMapSDKException: option or location can not be null");
        }
        return this.f4964a.searchBuilding(buildingSearchOption);
    }

    public void setOnGetBuildingSearchResultListener(OnGetBuildingSearchResultListener onGetBuildingSearchResultListener) {
        com.baidu.platform.core.building.b bVar = this.f4964a;
        if (bVar == null) {
            throw new IllegalStateException("BDMapSDKException: BuildingSearch is null, please call newInstance first.");
        }
        if (onGetBuildingSearchResultListener == null) {
            throw new IllegalArgumentException("BDMapSDKException: listener can not be null");
        }
        bVar.setOnBuildingSearchListener(onGetBuildingSearchResultListener);
    }
}
