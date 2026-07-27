package com.baidu.platform.core.route;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.search.route.DrivingRoutePlanOption;
import com.baidu.mapapi.search.route.PlanNode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.qq.e.comm.managers.setting.GlobalSetting;
import com.taobao.accs.utl.UtilityImpl;
import com.umeng.analytics.pro.bt;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class d extends com.baidu.platform.base.c {
    d(DrivingRoutePlanOption drivingRoutePlanOption) {
        a(drivingRoutePlanOption);
    }

    private void a(DrivingRoutePlanOption drivingRoutePlanOption) {
        this.f5728c.a("qt", "cars");
        this.f5728c.a("sy", drivingRoutePlanOption.mPolicy.getInt() + "");
        this.f5728c.a("ie", "utf-8");
        this.f5728c.a("lrn", "20");
        this.f5728c.a("version", GlobalSetting.NATIVE_UNIFIED_AD);
        this.f5728c.a("extinfo", "32");
        this.f5728c.a("mrs", "1");
        this.f5728c.a("rp_format", BodyData.TYPE_JSON);
        this.f5728c.a("rp_filter", UtilityImpl.NET_TYPE_MOBILE);
        this.f5728c.a("route_traffic", drivingRoutePlanOption.mtrafficPolicy.getInt() + "");
        this.f5728c.a("sn", a(drivingRoutePlanOption.mFrom));
        this.f5728c.a("en", a(drivingRoutePlanOption.mTo));
        String str = drivingRoutePlanOption.mCityName;
        if (str != null) {
            this.f5728c.a(bt.aD, str);
        }
        PlanNode planNode = drivingRoutePlanOption.mFrom;
        if (planNode != null) {
            this.f5728c.a("sc", planNode.getCity());
        }
        PlanNode planNode2 = drivingRoutePlanOption.mTo;
        if (planNode2 != null) {
            this.f5728c.a("ec", planNode2.getCity());
        }
        List<PlanNode> list = drivingRoutePlanOption.mWayPoints;
        String str2 = new String();
        String str3 = new String();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                PlanNode planNode3 = list.get(i);
                if (planNode3 != null) {
                    str2 = str2 + a(planNode3);
                    str3 = str3 + planNode3.getCity();
                    if (i != list.size() - 1) {
                        String str4 = str2 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR;
                        str3 = str3 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR;
                        str2 = str4;
                    }
                }
            }
            this.f5728c.a("wp", str2);
            this.f5728c.a("wpc", str3);
        }
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.b bVar) {
        return bVar.a();
    }
}
