package com.baidu.platform.core.route;

import android.text.TextUtils;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.base.LanguageType;
import com.baidu.mapapi.search.route.MassTransitRoutePlanOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes2.dex */
public class j extends com.baidu.platform.base.c {
    public j(MassTransitRoutePlanOption massTransitRoutePlanOption) {
        a(massTransitRoutePlanOption);
    }

    private void a(MassTransitRoutePlanOption massTransitRoutePlanOption) {
        LatLng location = massTransitRoutePlanOption.mFrom.getLocation();
        if (location != null) {
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                location = CoordTrans.gcjToBaidu(location);
            }
            this.f5728c.a(LiveConfigKey.ORIGIN, location.latitude + Constants.ACCEPT_TIME_SEPARATOR_SP + location.longitude);
        } else {
            this.f5728c.a(LiveConfigKey.ORIGIN, massTransitRoutePlanOption.mFrom.getName());
        }
        if (massTransitRoutePlanOption.mFrom.getCity() != null) {
            this.f5728c.a("origin_region", massTransitRoutePlanOption.mFrom.getCity());
        }
        if (!TextUtils.isEmpty(massTransitRoutePlanOption.mFrom.getPoiId())) {
            this.f5728c.a("origin_uid", massTransitRoutePlanOption.mFrom.getPoiId());
        }
        LatLng location2 = massTransitRoutePlanOption.mTo.getLocation();
        if (location2 != null) {
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                location2 = CoordTrans.gcjToBaidu(location2);
            }
            this.f5728c.a("destination", location2.latitude + Constants.ACCEPT_TIME_SEPARATOR_SP + location2.longitude);
        } else {
            this.f5728c.a("destination", massTransitRoutePlanOption.mTo.getName());
        }
        if (massTransitRoutePlanOption.mTo.getCity() != null) {
            this.f5728c.a("destination_region", massTransitRoutePlanOption.mTo.getCity());
        }
        if (!TextUtils.isEmpty(massTransitRoutePlanOption.mTo.getPoiId())) {
            this.f5728c.a("destination_uid", massTransitRoutePlanOption.mTo.getPoiId());
        }
        this.f5728c.a("tactics_incity", massTransitRoutePlanOption.mTacticsIncity.getInt() + "");
        this.f5728c.a("tactics_intercity", massTransitRoutePlanOption.mTacticsIntercity.getInt() + "");
        this.f5728c.a("trans_type_intercity", massTransitRoutePlanOption.mTransTypeIntercity.getInt() + "");
        this.f5728c.a("page_index", massTransitRoutePlanOption.mPageIndex + "");
        this.f5728c.a("page_size", massTransitRoutePlanOption.mPageSize + "");
        this.f5728c.a("coord_type", massTransitRoutePlanOption.mCoordType);
        this.f5728c.a("output", BodyData.TYPE_JSON);
        this.f5728c.a(RemoteMessageConst.FROM, "android_map_sdk");
        this.f5728c.a("sub_version", "151100");
        if (massTransitRoutePlanOption.mLanguageType == LanguageType.LanguageTypeEnglish) {
            this.f5728c.a("language", "en");
        }
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.b bVar) {
        return bVar.n();
    }
}
