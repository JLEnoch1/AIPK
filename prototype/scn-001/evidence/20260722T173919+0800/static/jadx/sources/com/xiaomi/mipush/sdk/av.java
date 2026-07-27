package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.ax;
import com.xiaomi.push.bm;
import com.xiaomi.push.hf;
import com.xiaomi.push.hp;
import com.xiaomi.push.hs;
import com.xiaomi.push.ie;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class av implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f19232a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ boolean f221a;

    av(Context context, boolean z) {
        this.f19232a = context;
        this.f221a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map<String, String> map;
        String strD;
        String str;
        com.xiaomi.channel.commonutils.logger.b.m148a("do sync info");
        ie ieVar = new ie(com.xiaomi.push.service.at.a(), false);
        b bVarM189a = b.m189a(this.f19232a);
        ieVar.c(hp.SyncInfo.f652a);
        ieVar.b(bVarM189a.m190a());
        ieVar.d(this.f19232a.getPackageName());
        HashMap map2 = new HashMap();
        ieVar.f793a = map2;
        Context context = this.f19232a;
        com.xiaomi.push.n.a(map2, "app_version", com.xiaomi.push.g.m475a(context, context.getPackageName()));
        Map<String, String> map3 = ieVar.f793a;
        Context context2 = this.f19232a;
        com.xiaomi.push.n.a(map3, Constants.EXTRA_KEY_APP_VERSION_CODE, Integer.toString(com.xiaomi.push.g.a(context2, context2.getPackageName())));
        com.xiaomi.push.n.a(ieVar.f793a, "push_sdk_vn", "3_8_5");
        com.xiaomi.push.n.a(ieVar.f793a, "push_sdk_vc", Integer.toString(30805));
        com.xiaomi.push.n.a(ieVar.f793a, "token", bVarM189a.b());
        com.xiaomi.push.i.a(this.f19232a, ieVar.f793a);
        if (!com.xiaomi.push.l.d()) {
            String strA = bm.a(com.xiaomi.push.i.f(this.f19232a));
            String strH = com.xiaomi.push.i.h(this.f19232a);
            if (!TextUtils.isEmpty(strH)) {
                strA = strA + Constants.ACCEPT_TIME_SEPARATOR_SP + strH;
            }
            if (!TextUtils.isEmpty(strA)) {
                com.xiaomi.push.n.a(ieVar.f793a, Constants.EXTRA_KEY_IMEI_MD5, strA);
            }
        }
        ax.a(this.f19232a).a(ieVar.f793a);
        com.xiaomi.push.n.a(ieVar.f793a, Constants.EXTRA_KEY_REG_ID, bVarM189a.m197c());
        com.xiaomi.push.n.a(ieVar.f793a, Constants.EXTRA_KEY_REG_SECRET, bVarM189a.d());
        com.xiaomi.push.n.a(ieVar.f793a, Constants.EXTRA_KEY_ACCEPT_TIME, MiPushClient.getAcceptTime(this.f19232a).replace(Constants.ACCEPT_TIME_SEPARATOR_SP, Constants.ACCEPT_TIME_SEPARATOR_SERVER));
        if (this.f221a) {
            com.xiaomi.push.n.a(ieVar.f793a, Constants.EXTRA_KEY_ALIASES_MD5, au.c(MiPushClient.getAllAlias(this.f19232a)));
            com.xiaomi.push.n.a(ieVar.f793a, Constants.EXTRA_KEY_TOPICS_MD5, au.c(MiPushClient.getAllTopic(this.f19232a)));
            map = ieVar.f793a;
            strD = au.c(MiPushClient.getAllUserAccount(this.f19232a));
            str = Constants.EXTRA_KEY_ACCOUNTS_MD5;
        } else {
            com.xiaomi.push.n.a(ieVar.f793a, Constants.EXTRA_KEY_ALIASES, au.d(MiPushClient.getAllAlias(this.f19232a)));
            com.xiaomi.push.n.a(ieVar.f793a, Constants.EXTRA_KEY_TOPICS, au.d(MiPushClient.getAllTopic(this.f19232a)));
            map = ieVar.f793a;
            strD = au.d(MiPushClient.getAllUserAccount(this.f19232a));
            str = Constants.EXTRA_KEY_ACCOUNTS;
        }
        com.xiaomi.push.n.a(map, str, strD);
        an.a(this.f19232a).a(ieVar, hf.Notification, false, (hs) null);
    }
}
