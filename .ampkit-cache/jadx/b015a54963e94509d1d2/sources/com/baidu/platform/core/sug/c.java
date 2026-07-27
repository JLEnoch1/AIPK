package com.baidu.platform.core.sug;

import anetwork.channel.util.RequestConstant;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.base.LanguageType;
import com.baidu.mapapi.search.sug.SuggestionSearchOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.comapi.map.MapController;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.baidu.platform.base.c {
    public c(SuggestionSearchOption suggestionSearchOption) {
        a(suggestionSearchOption);
    }

    private void a(SuggestionSearchOption suggestionSearchOption) {
        this.f5728c.a("query", suggestionSearchOption.mKeyword);
        this.f5728c.a("region", suggestionSearchOption.mCity);
        LatLng latLng = suggestionSearchOption.mLocation;
        if (latLng != null) {
            LatLng latLng2 = new LatLng(latLng.latitude, latLng.longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng2 = CoordTrans.gcjToBaidu(latLng2);
            }
            this.f5728c.a(MapController.LOCATION_LAYER_TAG, latLng2.latitude + Constants.ACCEPT_TIME_SEPARATOR_SP + latLng2.longitude);
        }
        boolean zBooleanValue = suggestionSearchOption.mCityLimit.booleanValue();
        String str = RequestConstant.TRUE;
        if (zBooleanValue) {
            this.f5728c.a("city_limit", RequestConstant.TRUE);
        } else {
            this.f5728c.a("city_limit", RequestConstant.FALSE);
        }
        if (suggestionSearchOption.mLanguageType == LanguageType.LanguageTypeEnglish) {
            this.f5728c.a("language", "en");
        }
        if (suggestionSearchOption.mHotWord) {
            this.f5728c.a("hotword", RequestConstant.TRUE);
        } else {
            this.f5728c.a("hotword", RequestConstant.FALSE);
        }
        this.f5728c.a(RemoteMessageConst.FROM, "android_map_sdk");
        this.f5728c.a("output", BodyData.TYPE_JSON);
        com.baidu.platform.util.a aVar = this.f5728c;
        if (!suggestionSearchOption.isExtendAdcode()) {
            str = RequestConstant.FALSE;
        }
        aVar.a("extensions_adcode", str);
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.b bVar) {
        return bVar.l();
    }
}
