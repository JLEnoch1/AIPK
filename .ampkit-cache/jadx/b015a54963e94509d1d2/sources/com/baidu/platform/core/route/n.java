package com.baidu.platform.core.route;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.search.route.TransitRoutePlanOption;
import com.taobao.accs.utl.UtilityImpl;
import com.umeng.analytics.pro.bt;

/* JADX INFO: loaded from: classes2.dex */
public class n extends com.baidu.platform.base.c {
    public n(TransitRoutePlanOption transitRoutePlanOption) {
        a(transitRoutePlanOption);
    }

    private void a(TransitRoutePlanOption transitRoutePlanOption) {
        this.f5728c.a("qt", "bus");
        this.f5728c.a("sy", transitRoutePlanOption.mPolicy.getInt() + "");
        this.f5728c.a("ie", "utf-8");
        this.f5728c.a("lrn", "20");
        this.f5728c.a("version", "3");
        this.f5728c.a("rp_format", BodyData.TYPE_JSON);
        this.f5728c.a("rp_filter", UtilityImpl.NET_TYPE_MOBILE);
        this.f5728c.a("ic_info", "2");
        this.f5728c.a("exptype", "depall");
        this.f5728c.a("sn", a(transitRoutePlanOption.mFrom));
        this.f5728c.a("en", a(transitRoutePlanOption.mTo));
        String str = transitRoutePlanOption.mCityName;
        if (str != null) {
            this.f5728c.a(bt.aD, str);
        }
        if (TransitRoutePlanOption.TransitPolicy.EBUS_NO_SUBWAY == transitRoutePlanOption.mPolicy) {
            this.f5728c.a("f", "[0,2,4,7,5,8,9,10,11]");
        }
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.b bVar) {
        return bVar.w();
    }
}
