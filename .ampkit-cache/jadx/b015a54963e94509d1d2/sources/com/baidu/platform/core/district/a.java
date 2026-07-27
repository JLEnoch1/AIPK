package com.baidu.platform.core.district;

import anetwork.channel.util.RequestConstant;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.search.district.DistrictSearchOption;
import com.taobao.accs.utl.UtilityImpl;
import com.umeng.analytics.pro.bt;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.baidu.platform.base.c {
    a(DistrictSearchOption districtSearchOption) {
        a(districtSearchOption);
    }

    private void a(DistrictSearchOption districtSearchOption) {
        if (districtSearchOption == null) {
            return;
        }
        this.f5728c.a("qt", "con");
        this.f5728c.a("rp_format", BodyData.TYPE_JSON);
        this.f5728c.a("rp_filter", UtilityImpl.NET_TYPE_MOBILE);
        this.f5728c.a("area_res", RequestConstant.TRUE);
        this.f5728c.a("addr_identify", "1");
        this.f5728c.a("ie", "utf-8");
        this.f5728c.a("pn", "0");
        this.f5728c.a("rn", AgooConstants.ACK_REMOVE_PACKAGE);
        this.f5728c.a(bt.aD, districtSearchOption.mCityName);
        String str = districtSearchOption.mDistrictName;
        if (str == null || str.equals("")) {
            this.f5728c.a("wd", districtSearchOption.mCityName);
        } else {
            this.f5728c.a("wd", districtSearchOption.mDistrictName);
        }
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.b bVar) {
        return bVar.j();
    }
}
