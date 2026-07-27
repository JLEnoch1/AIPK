package com.baidu.mapapi.search.bean.option.poi;

import com.baidu.mapapi.search.poi.PoiIndoorOption;

/* JADX INFO: loaded from: classes.dex */
public class PoiIndoorSearchOptionBean {
    String floor;
    String indoorID;
    String keyword;
    int pageIndex;
    int pageSize;

    public PoiIndoorOption toPoiIndoorSearchOption() {
        PoiIndoorOption poiIndoorOption = new PoiIndoorOption();
        poiIndoorOption.bid = this.indoorID;
        poiIndoorOption.wd = this.keyword;
        poiIndoorOption.floor = this.floor;
        poiIndoorOption.currentPage = this.pageIndex;
        poiIndoorOption.pageSize = this.pageSize;
        return poiIndoorOption;
    }
}
