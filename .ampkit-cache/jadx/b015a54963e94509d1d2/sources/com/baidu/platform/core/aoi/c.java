package com.baidu.platform.core.aoi;

import android.text.TextUtils;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.aoi.AoiSearchOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.pro.f;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.baidu.platform.base.c {
    public c(AoiSearchOption aoiSearchOption) {
        a(aoiSearchOption);
    }

    private void a(AoiSearchOption aoiSearchOption) {
        if (aoiSearchOption == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList<LatLng> latLngList = aoiSearchOption.getLatLngList();
        if (latLngList != null && latLngList.size() > 0) {
            for (int i = 0; i < latLngList.size(); i++) {
                LatLng latLngGcjToBaidu = latLngList.get(i);
                if (latLngGcjToBaidu != null) {
                    if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                        latLngGcjToBaidu = CoordTrans.gcjToBaidu(latLngGcjToBaidu);
                    }
                    sb.append(latLngGcjToBaidu.longitude);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(latLngGcjToBaidu.latitude);
                    if (latLngList.size() - 1 == i) {
                        break;
                    } else {
                        sb.append(";");
                    }
                }
            }
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.f5728c.a(f.B, string);
        this.f5728c.a("coordtype", "bd09ll");
        this.f5728c.a(RemoteMessageConst.FROM, "android_map_sdk");
        this.f5728c.a("output", BodyData.TYPE_JSON);
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.b bVar) {
        return bVar.t();
    }
}
