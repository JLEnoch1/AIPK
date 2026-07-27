package com.baidu.platform.core.route;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.search.route.PlanNode;
import com.baidu.mapapi.search.route.WalkingRoutePlanOption;
import com.taobao.accs.utl.UtilityImpl;

/* JADX INFO: loaded from: classes2.dex */
public class p extends com.baidu.platform.base.c {
    public p(WalkingRoutePlanOption walkingRoutePlanOption) {
        a(walkingRoutePlanOption);
    }

    private void a(WalkingRoutePlanOption walkingRoutePlanOption) {
        this.f5728c.a("qt", "walk2");
        this.f5728c.a("sn", a(walkingRoutePlanOption.mFrom));
        this.f5728c.a("en", a(walkingRoutePlanOption.mTo));
        PlanNode planNode = walkingRoutePlanOption.mFrom;
        if (planNode != null) {
            this.f5728c.a("sc", planNode.getCity());
        }
        PlanNode planNode2 = walkingRoutePlanOption.mTo;
        if (planNode2 != null) {
            this.f5728c.a("ec", planNode2.getCity());
        }
        this.f5728c.a("ie", "utf-8");
        this.f5728c.a("lrn", "20");
        this.f5728c.a("version", "3");
        this.f5728c.a("rp_format", BodyData.TYPE_JSON);
        this.f5728c.a("rp_filter", UtilityImpl.NET_TYPE_MOBILE);
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.b bVar) {
        return bVar.i();
    }
}
