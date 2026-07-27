package com.baidu.mapapi.search.bean.option.route;

import com.baidu.mapapi.search.route.MassTransitRoutePlanOption;

/* JADX INFO: loaded from: classes.dex */
public class MassTransitRoutePlanOptionBean extends BaseRoutePlanOptionBean {
    int incityPolicy;
    int intercityPolicy;
    int intercityTransPolicy;
    int pageCapacity;
    int pageIndex;

    enum BMFMassTransitIncityPolicy {
        RECOMMEND,
        TRANSFER_FIRST,
        WALK_FIRST,
        NO_SUBWAY,
        TIME_FIRST,
        SUBWAY_FIRST
    }

    enum BMFMassTransitIntercityPolicy {
        TIME_FIRST,
        START_EARLY,
        PRICE_FIRST
    }

    enum BMFMassTransitIntercityTransPolicy {
        TRAIN_FIRST,
        PLANE_FIRST,
        BUS_FIRST
    }

    public MassTransitRoutePlanOption toOption() {
        MassTransitRoutePlanOption massTransitRoutePlanOption = new MassTransitRoutePlanOption();
        BMFRoutePlanNode bMFRoutePlanNode = this.from;
        massTransitRoutePlanOption.mFrom = bMFRoutePlanNode != null ? bMFRoutePlanNode.toPlanNode() : null;
        BMFRoutePlanNode bMFRoutePlanNode2 = this.to;
        massTransitRoutePlanOption.mTo = bMFRoutePlanNode2 != null ? bMFRoutePlanNode2.toPlanNode() : null;
        massTransitRoutePlanOption.pageIndex(this.pageIndex);
        massTransitRoutePlanOption.pageSize(this.pageCapacity);
        int i = this.incityPolicy;
        if (i >= 0 && i < MassTransitRoutePlanOption.TacticsIncity.values().length) {
            massTransitRoutePlanOption.mTacticsIncity = MassTransitRoutePlanOption.TacticsIncity.values()[this.incityPolicy];
        }
        int i2 = this.intercityPolicy;
        if (i2 >= 0 && i2 < MassTransitRoutePlanOption.TacticsIntercity.values().length) {
            massTransitRoutePlanOption.mTacticsIntercity = MassTransitRoutePlanOption.TacticsIntercity.values()[this.intercityPolicy];
        }
        int i3 = this.intercityTransPolicy;
        if (i3 >= 0 && i3 < MassTransitRoutePlanOption.TransTypeIntercity.values().length) {
            massTransitRoutePlanOption.mTransTypeIntercity = MassTransitRoutePlanOption.TransTypeIntercity.values()[this.intercityTransPolicy];
        }
        return massTransitRoutePlanOption;
    }
}
