package com.baidu.platform.core.building;

import com.baidu.mapapi.search.building.BuildingSearchOption;
import com.baidu.mapapi.search.building.OnGetBuildingSearchResultListener;
import com.baidu.platform.base.SearchType;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.baidu.platform.base.a implements IBuildingSearch {
    private OnGetBuildingSearchResultListener g;

    @Override // com.baidu.platform.core.building.IBuildingSearch
    public void destroy() {
        this.f5718c.lock();
        this.g = null;
        this.f5718c.unlock();
    }

    @Override // com.baidu.platform.core.building.IBuildingSearch
    public boolean searchBuilding(BuildingSearchOption buildingSearchOption) {
        a aVar = new a();
        aVar.a(SearchType.BUILDING_SEARCH);
        return a(new c(buildingSearchOption), this.g, aVar);
    }

    @Override // com.baidu.platform.core.building.IBuildingSearch
    public void setOnBuildingSearchListener(OnGetBuildingSearchResultListener onGetBuildingSearchResultListener) {
        this.f5718c.lock();
        this.g = onGetBuildingSearchResultListener;
        this.f5718c.unlock();
    }
}
