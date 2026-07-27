package com.baidu.platform.core.busline;

import com.baidu.mapapi.search.busline.BusLineSearchOption;
import com.umeng.analytics.pro.bt;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.baidu.platform.base.c {
    public b(BusLineSearchOption busLineSearchOption) {
        a(busLineSearchOption);
    }

    private void a(BusLineSearchOption busLineSearchOption) {
        this.f5728c.a("qt", "bsl");
        this.f5728c.a("rt_info", "1");
        this.f5728c.a("ie", "utf-8");
        this.f5728c.a("oue", "0");
        this.f5728c.a(bt.aD, busLineSearchOption.mCity);
        this.f5728c.a("uid", busLineSearchOption.mUid);
        this.f5728c.a("t", System.currentTimeMillis() + "");
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.b bVar) {
        return bVar.f();
    }
}
