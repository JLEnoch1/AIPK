package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.ai;
import com.xiaomi.push.hf;
import com.xiaomi.push.hl;
import com.xiaomi.push.hp;
import com.xiaomi.push.hs;
import com.xiaomi.push.hx;
import com.xiaomi.push.ie;
import com.xiaomi.push.ip;

/* JADX INFO: loaded from: classes5.dex */
public class ad extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f19211a;

    public ad(Context context) {
        this.f19211a = context;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public String mo263a() {
        return "2";
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.push.service.aq aqVarA = com.xiaomi.push.service.aq.a(this.f19211a);
        hx hxVar = new hx();
        hxVar.a(com.xiaomi.push.service.ar.a(aqVarA, hl.MISC_CONFIG));
        hxVar.b(com.xiaomi.push.service.ar.a(aqVarA, hl.PLUGIN_CONFIG));
        ie ieVar = new ie("-1", false);
        ieVar.c(hp.DailyCheckClientConfig.f652a);
        ieVar.a(ip.a(hxVar));
        an.a(this.f19211a).a(ieVar, hf.Notification, (hs) null);
    }
}
