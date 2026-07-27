package com.baidu.platform.core.geocode;

import android.text.TextUtils;
import anetwork.channel.util.RequestConstant;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.base.LanguageType;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.comapi.map.MapController;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes2.dex */
public class e extends com.baidu.platform.base.c {
    public e(ReverseGeoCodeOption reverseGeoCodeOption) {
        a(reverseGeoCodeOption);
    }

    private void a(ReverseGeoCodeOption reverseGeoCodeOption) {
        if (reverseGeoCodeOption.getLocation() != null) {
            LatLng latLng = new LatLng(reverseGeoCodeOption.getLocation().latitude, reverseGeoCodeOption.getLocation().longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng = CoordTrans.gcjToBaidu(latLng);
            }
            this.f5728c.a(MapController.LOCATION_LAYER_TAG, latLng.latitude + Constants.ACCEPT_TIME_SEPARATOR_SP + latLng.longitude);
        }
        if (reverseGeoCodeOption.getLanguage() == LanguageType.LanguageTypeEnglish) {
            this.f5728c.a("language", "en");
        } else {
            this.f5728c.a("language", "zh-CN");
        }
        this.f5728c.a("coordtype", "bd09ll");
        this.f5728c.a("page_index", String.valueOf(reverseGeoCodeOption.getPageNum()));
        this.f5728c.a("page_size", String.valueOf(reverseGeoCodeOption.getPageSize()));
        this.f5728c.a("pois", "1");
        this.f5728c.a("extensions_poi", "1");
        this.f5728c.a("extensions_town", RequestConstant.TRUE);
        if (reverseGeoCodeOption.getExtensionsRoad()) {
            this.f5728c.a("extensions_road", RequestConstant.TRUE);
        } else {
            this.f5728c.a("extensions_road", RequestConstant.FALSE);
        }
        String poiType = reverseGeoCodeOption.getPoiType();
        if (!TextUtils.isEmpty(poiType)) {
            this.f5728c.a("poi_types", poiType);
        }
        this.f5728c.a("output", "jsonaes");
        this.f5728c.a(RemoteMessageConst.FROM, "android_map_sdk");
        this.f5728c.a("latest_admin", String.valueOf(reverseGeoCodeOption.getLatestAdmin()));
        this.f5728c.a("radius", String.valueOf(reverseGeoCodeOption.getRadius()));
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.b bVar) {
        return bVar.s();
    }
}
