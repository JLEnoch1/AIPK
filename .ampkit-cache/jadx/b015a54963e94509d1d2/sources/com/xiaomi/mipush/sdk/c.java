package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.dv;
import com.xiaomi.push.ea;
import com.xiaomi.push.ee;
import com.xiaomi.push.hf;
import com.xiaomi.push.hp;
import com.xiaomi.push.hs;
import com.xiaomi.push.ie;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class c implements ee {
    @Override // com.xiaomi.push.ee
    public void a(Context context, HashMap<String, String> map) {
        ie ieVar = new ie();
        ieVar.b(ea.a(context).m413a());
        ieVar.d(ea.a(context).b());
        ieVar.c(hp.AwakeAppResponse.f652a);
        ieVar.a(com.xiaomi.push.service.at.a());
        ieVar.f793a = map;
        an.a(context).a(ieVar, hf.Notification, true, (hs) null, true);
        com.xiaomi.channel.commonutils.logger.b.m148a("MoleInfo：\u3000send data in app layer");
    }

    @Override // com.xiaomi.push.ee
    public void b(Context context, HashMap<String, String> map) {
        MiTinyDataClient.upload("category_awake_app", "wake_up_app", 1L, dv.a(map));
        com.xiaomi.channel.commonutils.logger.b.m148a("MoleInfo：\u3000send data in app layer");
    }

    @Override // com.xiaomi.push.ee
    public void c(Context context, HashMap<String, String> map) {
        com.xiaomi.channel.commonutils.logger.b.m148a("MoleInfo：\u3000" + dv.b(map));
        String str = map.get("event_type");
        String str2 = map.get("awake_info");
        if (String.valueOf(1007).equals(str)) {
            o.a(context, str2);
        }
    }
}
