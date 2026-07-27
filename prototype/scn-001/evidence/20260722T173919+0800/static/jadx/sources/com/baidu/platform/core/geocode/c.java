package com.baidu.platform.core.geocode;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.search.geocode.GeoCodeOption;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.baidu.platform.base.c {
    public c(GeoCodeOption geoCodeOption) {
        a(geoCodeOption);
    }

    private void a(GeoCodeOption geoCodeOption) {
        this.f5728c.a("city", geoCodeOption.mCity);
        this.f5728c.a("address", geoCodeOption.mAddress);
        this.f5728c.a("output", BodyData.TYPE_JSON);
        this.f5728c.a("ret_coordtype", "bd09ll");
        this.f5728c.a(RemoteMessageConst.FROM, "android_map_sdk");
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.b bVar) {
        return bVar.m();
    }
}
