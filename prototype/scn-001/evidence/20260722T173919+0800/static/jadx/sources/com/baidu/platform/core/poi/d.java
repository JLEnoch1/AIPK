package com.baidu.platform.core.poi;

import android.util.Log;
import anetwork.channel.util.RequestConstant;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.search.base.LanguageType;
import com.baidu.mapapi.search.poi.PoiDetailSearchOption;

/* JADX INFO: loaded from: classes2.dex */
public class d extends com.baidu.platform.base.c {
    d(PoiDetailSearchOption poiDetailSearchOption) {
        a(poiDetailSearchOption);
    }

    private void a(PoiDetailSearchOption poiDetailSearchOption) {
        if (poiDetailSearchOption == null) {
            Log.e(d.class.getSimpleName(), "Option is null");
            return;
        }
        if (!poiDetailSearchOption.isSearchByUids()) {
            poiDetailSearchOption.poiUids(poiDetailSearchOption.getUid());
        }
        if (poiDetailSearchOption.mLanguageType == LanguageType.LanguageTypeEnglish) {
            this.f5728c.a("language", "en");
        }
        com.baidu.platform.util.a aVar = this.f5728c;
        boolean zIsShowPhoto = poiDetailSearchOption.isShowPhoto();
        String str = RequestConstant.TRUE;
        aVar.a("photo_show", zIsShowPhoto ? RequestConstant.TRUE : RequestConstant.FALSE);
        this.f5728c.a("uids", poiDetailSearchOption.getUids());
        com.baidu.platform.util.a aVar2 = this.f5728c;
        if (!poiDetailSearchOption.isExtendAdcode()) {
            str = RequestConstant.FALSE;
        }
        aVar2.a("extensions_adcode", str);
        this.f5728c.a("output", BodyData.TYPE_JSON);
        this.f5728c.a("scope", "2");
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.b bVar) {
        return bVar.v();
    }
}
