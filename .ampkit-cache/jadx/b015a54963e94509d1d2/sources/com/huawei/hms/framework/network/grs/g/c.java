package com.huawei.hms.framework.network.grs.g;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f12260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GrsBaseInfo f12261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.huawei.hms.framework.network.grs.e.a f12262c;

    public c(Context context, com.huawei.hms.framework.network.grs.e.a aVar, GrsBaseInfo grsBaseInfo) {
        this.f12260a = context;
        this.f12261b = grsBaseInfo;
        this.f12262c = aVar;
    }

    public String a(boolean z) {
        String strA;
        String strA2 = com.huawei.hms.framework.network.grs.a.a(this.f12262c.a().a("geoipCountryCode", ""), "geoip.countrycode", "ROOT");
        Logger.i("GeoipCountry", "geoIpCountry is: " + strA2);
        String strA3 = this.f12262c.a().a("geoipCountryCodetime", "0");
        long j = 0;
        if (!TextUtils.isEmpty(strA3) && strA3.matches("\\d+")) {
            try {
                j = Long.parseLong(strA3);
            } catch (NumberFormatException e) {
                Logger.w("GeoipCountry", "convert urlParamKey from String to Long catch NumberFormatException.", e);
            }
        }
        if (TextUtils.isEmpty(strA2) || com.huawei.hms.framework.network.grs.h.e.a(Long.valueOf(j))) {
            com.huawei.hms.framework.network.grs.g.l.c cVar = new com.huawei.hms.framework.network.grs.g.l.c(this.f12261b, this.f12260a);
            cVar.a("geoip.countrycode");
            com.huawei.hms.framework.network.grs.e.c cVarC = this.f12262c.c();
            if (cVarC != null) {
                try {
                    strA = j.a(cVarC.a("services", ""), cVar.c());
                } catch (JSONException e2) {
                    Logger.w("GeoipCountry", "getGeoipCountry merge services occure jsonException.", e2);
                    strA = null;
                }
                if (!TextUtils.isEmpty(strA)) {
                    cVarC.b("services", strA);
                }
            }
            if (z) {
                e eVarA = this.f12262c.b().a(cVar, "geoip.countrycode", cVarC);
                if (eVarA != null) {
                    strA2 = com.huawei.hms.framework.network.grs.a.a(eVarA.i(), "geoip.countrycode", "ROOT");
                }
                Logger.i("GeoipCountry", "sync request to query geoip.countrycode is:" + strA2);
            } else {
                Logger.i("GeoipCountry", "async request to query geoip.countrycode");
                this.f12262c.b().a(cVar, null, "geoip.countrycode", cVarC);
            }
        }
        return strA2;
    }
}
