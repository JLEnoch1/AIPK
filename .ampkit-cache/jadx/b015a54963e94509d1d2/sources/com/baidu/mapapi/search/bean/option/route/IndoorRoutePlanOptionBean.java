package com.baidu.mapapi.search.bean.option.route;

import com.baidu.mapapi.search.route.IndoorRoutePlanOption;

/* JADX INFO: loaded from: classes.dex */
public class IndoorRoutePlanOptionBean {
    BMFIndoorPlanNode from;
    BMFIndoorPlanNode to;

    public IndoorRoutePlanOption toOption() {
        IndoorRoutePlanOption indoorRoutePlanOption = new IndoorRoutePlanOption();
        BMFIndoorPlanNode bMFIndoorPlanNode = this.from;
        indoorRoutePlanOption.mFrom = bMFIndoorPlanNode != null ? bMFIndoorPlanNode.toIndoorPlanNode() : null;
        BMFIndoorPlanNode bMFIndoorPlanNode2 = this.to;
        indoorRoutePlanOption.mTo = bMFIndoorPlanNode2 != null ? bMFIndoorPlanNode2.toIndoorPlanNode() : null;
        return indoorRoutePlanOption;
    }
}
