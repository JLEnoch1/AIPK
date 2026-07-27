package com.baidu.platform.core.district;

import com.baidu.mapapi.search.district.DistrictSearchOption;
import com.baidu.mapapi.search.district.OnGetDistricSearchResultListener;
import com.baidu.platform.base.SearchType;

/* JADX INFO: loaded from: classes2.dex */
public class d extends com.baidu.platform.base.a implements IDistrictSearch {
    private OnGetDistricSearchResultListener g = null;

    @Override // com.baidu.platform.core.district.IDistrictSearch
    public void destroy() {
        this.f5718c.lock();
        this.g = null;
        this.f5718c.unlock();
    }

    @Override // com.baidu.platform.core.district.IDistrictSearch
    public boolean searchDistrict(DistrictSearchOption districtSearchOption) {
        b bVar = new b();
        bVar.a(SearchType.DISTRICT_SEARCH);
        return a(new a(districtSearchOption), this.g, bVar);
    }

    @Override // com.baidu.platform.core.district.IDistrictSearch
    public void setOnDistrictSearchListener(OnGetDistricSearchResultListener onGetDistricSearchResultListener) {
        this.f5718c.lock();
        this.g = onGetDistricSearchResultListener;
        this.f5718c.unlock();
    }
}
