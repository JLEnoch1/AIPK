package com.baidu.platform.core.aoi;

import com.baidu.mapapi.search.aoi.AoiSearchOption;
import com.baidu.mapapi.search.aoi.OnGetAoiSearchResultListener;
import com.baidu.platform.base.SearchType;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.baidu.platform.base.a implements IAoiSearch {
    private OnGetAoiSearchResultListener g;

    @Override // com.baidu.platform.core.aoi.IAoiSearch
    public void destroy() {
        this.f5718c.lock();
        this.g = null;
        this.f5718c.unlock();
    }

    @Override // com.baidu.platform.core.aoi.IAoiSearch
    public boolean searchAoi(AoiSearchOption aoiSearchOption) {
        a aVar = new a();
        aVar.a(SearchType.AOI_SEARCH);
        return a(new c(aoiSearchOption), this.g, aVar);
    }

    @Override // com.baidu.platform.core.aoi.IAoiSearch
    public void setOnAoiSearchListener(OnGetAoiSearchResultListener onGetAoiSearchResultListener) {
        this.f5718c.lock();
        this.g = onGetAoiSearchResultListener;
        this.f5718c.unlock();
    }
}
