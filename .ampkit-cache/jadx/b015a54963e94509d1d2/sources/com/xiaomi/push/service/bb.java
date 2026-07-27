package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.dv;
import com.xiaomi.push.ea;
import com.xiaomi.push.ee;
import com.xiaomi.push.hd;
import com.xiaomi.push.hf;
import com.xiaomi.push.hp;
import com.xiaomi.push.ie;
import com.xiaomi.push.ip;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class bb implements ee {
    @Override // com.xiaomi.push.ee
    public void a(Context context, HashMap<String, String> map) {
        ie ieVar = new ie();
        ieVar.b(ea.a(context).m413a());
        ieVar.d(ea.a(context).b());
        ieVar.c(hp.AwakeAppResponse.f652a);
        ieVar.a(at.a());
        ieVar.f793a = map;
        byte[] bArrA = ip.a(y.a(ieVar.c(), ieVar.b(), ieVar, hf.Notification));
        if (!(context instanceof XMPushService)) {
            com.xiaomi.channel.commonutils.logger.b.m148a("MoleInfo : context is not correct in pushLayer " + ieVar.m603a());
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m148a("MoleInfo : send data directly in pushLayer " + ieVar.m603a());
        ((XMPushService) context).a(context.getPackageName(), bArrA, true);
    }

    @Override // com.xiaomi.push.ee
    public void b(Context context, HashMap<String, String> map) {
        hd hdVarA = hd.a(context);
        if (hdVarA != null) {
            hdVarA.a("category_awake_app", "wake_up_app", 1L, dv.a(map));
        }
    }

    @Override // com.xiaomi.push.ee
    public void c(Context context, HashMap<String, String> map) {
        com.xiaomi.channel.commonutils.logger.b.m148a("MoleInfo：\u3000" + dv.b(map));
    }
}
