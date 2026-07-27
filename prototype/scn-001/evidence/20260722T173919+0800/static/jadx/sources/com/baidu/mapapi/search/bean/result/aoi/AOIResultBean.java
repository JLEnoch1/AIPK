package com.baidu.mapapi.search.bean.result.aoi;

import com.baidu.mapapi.search.aoi.AoiResult;
import com.baidu.mapapi.search.bean.result.ResultBean;
import com.baidu.mapapi.search.core.AoiInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AOIResultBean extends ResultBean {
    public List<AOIInfo> aoiInfoList = new ArrayList();

    public AOIResultBean(AoiResult aoiResult) {
        if (aoiResult != null) {
            List<AoiInfo> aoiList = aoiResult.getAoiList();
            if (aoiList != null && aoiList.size() > 0) {
                Iterator<AoiInfo> it = aoiList.iterator();
                while (it.hasNext()) {
                    this.aoiInfoList.add(new AOIInfo(it.next()));
                }
            }
            this.error = aoiResult.error;
            this.id = String.valueOf(aoiResult.hashCode());
        }
    }
}
