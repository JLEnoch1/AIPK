package com.xiaomi.mipush.sdk;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.xiaomi.push.ai;
import com.xiaomi.push.ea;
import com.xiaomi.push.ec;
import com.xiaomi.push.hk;
import com.xiaomi.push.hp;
import com.xiaomi.push.ie;
import com.xiaomi.push.ip;
import com.xiaomi.push.iq;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class o {
    public static void a(Context context, Intent intent, Uri uri) {
        ea eaVarA;
        ec ecVar;
        if (context == null) {
            return;
        }
        an.a(context).m180a();
        if (ea.a(context.getApplicationContext()).m412a() == null) {
            ea.a(context.getApplicationContext()).a(b.m189a(context.getApplicationContext()).m190a(), context.getPackageName(), com.xiaomi.push.service.aq.a(context.getApplicationContext()).a(hk.AwakeInfoUploadWaySwitch.a(), 0), new c());
            com.xiaomi.push.service.aq.a(context).a(new q(102, "awake online config", context));
        }
        if ((context instanceof Activity) && intent != null) {
            eaVarA = ea.a(context.getApplicationContext());
            ecVar = ec.ACTIVITY;
        } else {
            if (!(context instanceof Service) || intent == null) {
                if (uri == null || TextUtils.isEmpty(uri.toString())) {
                    return;
                }
                ea.a(context.getApplicationContext()).a(ec.PROVIDER, context, (Intent) null, uri.toString());
                return;
            }
            if ("com.xiaomi.mipush.sdk.WAKEUP".equals(intent.getAction())) {
                eaVarA = ea.a(context.getApplicationContext());
                ecVar = ec.SERVICE_COMPONENT;
            } else {
                eaVarA = ea.a(context.getApplicationContext());
                ecVar = ec.SERVICE_ACTION;
            }
        }
        eaVarA.a(ecVar, context, intent, (String) null);
    }

    private static void a(Context context, ie ieVar) {
        boolean zA = com.xiaomi.push.service.aq.a(context).a(hk.AwakeAppPingSwitch.a(), false);
        int iA = com.xiaomi.push.service.aq.a(context).a(hk.AwakeAppPingFrequency.a(), 0);
        if (iA >= 0 && iA < 30) {
            com.xiaomi.channel.commonutils.logger.b.c("aw_ping: frquency need > 30s.");
            iA = 30;
        }
        boolean z = iA >= 0 ? zA : false;
        if (!com.xiaomi.push.l.m674a()) {
            a(context, ieVar, z, iA);
        } else if (z) {
            com.xiaomi.push.ai.a(context.getApplicationContext()).a((ai.a) new p(ieVar, context), iA);
        }
    }

    public static final <T extends iq<T, ?>> void a(Context context, T t, boolean z, int i) {
        byte[] bArrA = ip.a(t);
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m148a("send message fail, because msgBytes is null.");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("action_help_ping");
        intent.putExtra("extra_help_ping_switch", z);
        intent.putExtra("extra_help_ping_frequency", i);
        intent.putExtra("mipush_payload", bArrA);
        intent.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
        an.a(context).m181a(intent);
    }

    public static void a(Context context, String str) {
        com.xiaomi.channel.commonutils.logger.b.m148a("aw_ping : send aw_ping cmd and content to push service from 3rd app");
        HashMap map = new HashMap();
        map.put("awake_info", str);
        map.put("event_type", String.valueOf(AVMDLDataLoader.KeyIsEnableEventInfo));
        map.put("description", "ping message");
        ie ieVar = new ie();
        ieVar.b(b.m189a(context).m190a());
        ieVar.d(context.getPackageName());
        ieVar.c(hp.AwakeAppResponse.f652a);
        ieVar.a(com.xiaomi.push.service.at.a());
        ieVar.f793a = map;
        a(context, ieVar);
    }

    public static void a(Context context, String str, int i, String str2) {
        ie ieVar = new ie();
        ieVar.b(str);
        ieVar.a(new HashMap());
        ieVar.m604a().put("extra_aw_app_online_cmd", String.valueOf(i));
        ieVar.m604a().put("extra_help_aw_info", str2);
        ieVar.a(com.xiaomi.push.service.at.a());
        byte[] bArrA = ip.a(ieVar);
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m148a("send message fail, because msgBytes is null.");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("action_aw_app_logic");
        intent.putExtra("mipush_payload", bArrA);
        an.a(context).m181a(intent);
    }
}
