package com.xiaomi.push;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.push.ai;

/* JADX INFO: loaded from: classes5.dex */
public class dn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile dn f19385a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f383a;

    private dn(Context context) {
        this.f383a = context;
    }

    private int a(int i) {
        return Math.max(60, i);
    }

    public static dn a(Context context) {
        if (f19385a == null) {
            synchronized (dn.class) {
                if (f19385a == null) {
                    f19385a = new dn(context);
                }
            }
        }
        return f19385a;
    }

    private void a(com.xiaomi.push.service.aq aqVar, ai aiVar, boolean z) {
        if (aqVar.a(hk.UploadSwitch.a(), true)) {
            ds dsVar = new ds(this.f383a);
            if (z) {
                aiVar.a((ai.a) dsVar, a(aqVar.a(hk.UploadFrequency.a(), RemoteMessageConst.DEFAULT_TTL)));
            } else {
                aiVar.m220a((ai.a) dsVar);
            }
        }
    }

    private boolean a() {
        try {
            Context applicationContext = this.f383a;
            if (!(applicationContext instanceof Application)) {
                applicationContext = applicationContext.getApplicationContext();
            }
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new dh(this.f383a, String.valueOf(System.currentTimeMillis() / 1000)));
            return true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        ai aiVarA = ai.a(this.f383a);
        com.xiaomi.push.service.aq aqVarA = com.xiaomi.push.service.aq.a(this.f383a);
        SharedPreferences sharedPreferences = this.f383a.getSharedPreferences("mipush_extra", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = sharedPreferences.getLong("first_try_ts", jCurrentTimeMillis);
        if (j == jCurrentTimeMillis) {
            sharedPreferences.edit().putLong("first_try_ts", jCurrentTimeMillis).commit();
        }
        if (Math.abs(jCurrentTimeMillis - j) < 172800000) {
            return;
        }
        a(aqVarA, aiVarA, false);
        if (aqVarA.a(hk.StorageCollectionSwitch.a(), true)) {
            int iA = a(aqVarA.a(hk.StorageCollectionFrequency.a(), RemoteMessageConst.DEFAULT_TTL));
            aiVarA.a(new dr(this.f383a, iA), iA, 0);
        }
        boolean zA = aqVarA.a(hk.AppIsInstalledCollectionSwitch.a(), false);
        String strA = aqVarA.a(hk.AppIsInstalledList.a(), (String) null);
        if (zA && !TextUtils.isEmpty(strA)) {
            int iA2 = a(aqVarA.a(hk.AppIsInstalledCollectionFrequency.a(), RemoteMessageConst.DEFAULT_TTL));
            aiVarA.a(new dp(this.f383a, iA2, strA), iA2, 0);
        }
        if (aqVarA.a(hk.ActivityTSSwitch.a(), false)) {
            a();
        }
        a(aqVarA, aiVarA, true);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m327a() {
        ai.a(this.f383a).a(new Cdo(this));
    }
}
