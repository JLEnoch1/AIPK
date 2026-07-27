package com.huawei.hms.framework.network.grs.e;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.g.i;
import com.huawei.hms.framework.network.grs.h.e;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static final String f = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Map<String, Map<String, String>>> f12241a = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, Long> f12242b = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f12243c;
    private c d;
    private i e;

    public a(c cVar, c cVar2, i iVar) {
        this.d = cVar2;
        this.f12243c = cVar;
        this.e = iVar;
        iVar.a(this);
    }

    private void a(GrsBaseInfo grsBaseInfo, b bVar, Context context, String str) {
        Long l = this.f12242b.get(grsBaseInfo.getGrsParasKey(false, true, context));
        if (e.a(l)) {
            bVar.a(2);
            return;
        }
        if (e.a(l, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL)) {
            this.e.a(new com.huawei.hms.framework.network.grs.g.l.c(grsBaseInfo, context), null, str, this.d);
        }
        bVar.a(1);
    }

    private void a(GrsBaseInfo grsBaseInfo, String str, Context context) {
        if (e.a(this.f12242b.get(str), Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL)) {
            this.e.a(new com.huawei.hms.framework.network.grs.g.l.c(grsBaseInfo, context), null, null, this.d);
        }
    }

    public c a() {
        return this.f12243c;
    }

    public String a(GrsBaseInfo grsBaseInfo, String str, String str2, b bVar, Context context) {
        Map<String, String> mapA = a(grsBaseInfo, str, bVar, context);
        if (mapA == null) {
            return null;
        }
        return mapA.get(str2);
    }

    public Map<String, String> a(GrsBaseInfo grsBaseInfo, String str, b bVar, Context context) {
        Map<String, Map<String, String>> map = this.f12241a.get(grsBaseInfo.getGrsParasKey(false, true, context));
        if (map == null || map.isEmpty()) {
            return new HashMap();
        }
        a(grsBaseInfo, bVar, context, str);
        return map.get(str);
    }

    public void a(GrsBaseInfo grsBaseInfo, Context context) {
        String grsParasKey = grsBaseInfo.getGrsParasKey(false, true, context);
        this.f12243c.b(grsParasKey + "time", "0");
        this.f12242b.remove(grsParasKey + "time");
        this.f12241a.remove(grsParasKey);
        this.e.a(grsParasKey);
    }

    public void a(GrsBaseInfo grsBaseInfo, com.huawei.hms.framework.network.grs.g.e eVar, Context context, com.huawei.hms.framework.network.grs.g.l.c cVar) {
        if (eVar.e() == 2) {
            Logger.w(f, "update cache from server failed");
            return;
        }
        if (cVar.d().size() != 0) {
            this.f12243c.b("geoipCountryCode", eVar.i());
            this.f12243c.b("geoipCountryCodetime", eVar.a());
            return;
        }
        String grsParasKey = grsBaseInfo.getGrsParasKey(false, true, context);
        this.f12243c.b(grsParasKey, eVar.i());
        this.f12243c.b(grsParasKey + "time", eVar.a());
        this.f12241a.put(grsParasKey, com.huawei.hms.framework.network.grs.a.a(eVar.i()));
        this.f12242b.put(grsParasKey, Long.valueOf(Long.parseLong(eVar.a())));
    }

    public i b() {
        return this.e;
    }

    public void b(GrsBaseInfo grsBaseInfo, Context context) {
        String grsParasKey = grsBaseInfo.getGrsParasKey(false, true, context);
        String strA = this.f12243c.a(grsParasKey, "");
        String strA2 = this.f12243c.a(grsParasKey + "time", "0");
        long j = 0;
        if (!TextUtils.isEmpty(strA2) && strA2.matches("\\d+")) {
            try {
                j = Long.parseLong(strA2);
            } catch (NumberFormatException e) {
                Logger.w(f, "convert urlParamKey from String to Long catch NumberFormatException.", e);
            }
        }
        this.f12241a.put(grsParasKey, com.huawei.hms.framework.network.grs.a.a(strA));
        this.f12242b.put(grsParasKey, Long.valueOf(j));
        a(grsBaseInfo, grsParasKey, context);
    }

    public c c() {
        return this.d;
    }
}
