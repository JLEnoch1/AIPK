package com.xiaomi.push;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.push.du;
import com.xiaomi.push.service.av;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
class ez {
    public static void a(av.b bVar, String str, fl flVar) {
        String strA;
        du.c cVar = new du.c();
        if (!TextUtils.isEmpty(bVar.f19758c)) {
            cVar.a(bVar.f19758c);
        }
        if (!TextUtils.isEmpty(bVar.e)) {
            cVar.d(bVar.e);
        }
        if (!TextUtils.isEmpty(bVar.f)) {
            cVar.e(bVar.f);
        }
        cVar.b(bVar.f1056a ? "1" : "0");
        if (TextUtils.isEmpty(bVar.d)) {
            cVar.c("XIAOMI-SASL");
        } else {
            cVar.c(bVar.d);
        }
        fa faVar = new fa();
        faVar.c(bVar.f1057b);
        faVar.a(Integer.parseInt(bVar.g));
        faVar.b(bVar.f1054a);
        faVar.a("BIND", (String) null);
        faVar.a(faVar.e());
        com.xiaomi.channel.commonutils.logger.b.m148a("[Slim]: bind id=" + faVar.e());
        HashMap map = new HashMap();
        map.put("challenge", str);
        map.put("token", bVar.f19758c);
        map.put("chid", bVar.g);
        map.put(RemoteMessageConst.FROM, bVar.f1057b);
        map.put("id", faVar.e());
        map.put(RemoteMessageConst.TO, "xiaomi.com");
        if (bVar.f1056a) {
            map.put("kick", "1");
        } else {
            map.put("kick", "0");
        }
        if (TextUtils.isEmpty(bVar.e)) {
            map.put("client_attrs", "");
        } else {
            map.put("client_attrs", bVar.e);
        }
        if (TextUtils.isEmpty(bVar.f)) {
            map.put("cloud_attrs", "");
        } else {
            map.put("cloud_attrs", bVar.f);
        }
        if (bVar.d.equals("XIAOMI-PASS") || bVar.d.equals("XMPUSH-PASS")) {
            strA = bk.a(bVar.d, null, map, bVar.h);
        } else {
            bVar.d.equals("XIAOMI-SASL");
            strA = null;
        }
        cVar.f(strA);
        faVar.a(cVar.m410a(), (String) null);
        flVar.b(faVar);
    }

    public static void a(String str, String str2, fl flVar) {
        fa faVar = new fa();
        faVar.c(str2);
        faVar.a(Integer.parseInt(str));
        faVar.a("UBND", (String) null);
        flVar.b(faVar);
    }
}
