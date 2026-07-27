package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.hk;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class f implements AbstractPushManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile f f19240a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f232a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private PushConfiguration f233a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f235a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Map<e, AbstractPushManager> f234a = new HashMap();

    private f(Context context) {
        this.f232a = context.getApplicationContext();
    }

    public static f a(Context context) {
        if (f19240a == null) {
            synchronized (f.class) {
                if (f19240a == null) {
                    f19240a = new f(context);
                }
            }
        }
        return f19240a;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a() {
        /*
            Method dump skipped, instruction units count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.mipush.sdk.f.a():void");
    }

    public AbstractPushManager a(e eVar) {
        return this.f234a.get(eVar);
    }

    public void a(PushConfiguration pushConfiguration) {
        this.f233a = pushConfiguration;
        this.f235a = com.xiaomi.push.service.aq.a(this.f232a).a(hk.AggregatePushSwitch.a(), true);
        if (this.f233a.getOpenHmsPush() || this.f233a.getOpenFCMPush() || this.f233a.getOpenCOSPush()) {
            com.xiaomi.push.service.aq.a(this.f232a).a(new g(this, 101, "assemblePush"));
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m206a(e eVar) {
        this.f234a.remove(eVar);
    }

    public void a(e eVar, AbstractPushManager abstractPushManager) {
        if (abstractPushManager != null) {
            if (this.f234a.containsKey(eVar)) {
                this.f234a.remove(eVar);
            }
            this.f234a.put(eVar, abstractPushManager);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m207a(e eVar) {
        return this.f234a.containsKey(eVar);
    }

    public boolean b(e eVar) {
        int i = h.f19242a[eVar.ordinal()];
        boolean openCOSPush = false;
        if (i == 1) {
            PushConfiguration pushConfiguration = this.f233a;
            if (pushConfiguration != null) {
                return pushConfiguration.getOpenHmsPush();
            }
            return false;
        }
        if (i == 2) {
            PushConfiguration pushConfiguration2 = this.f233a;
            if (pushConfiguration2 != null) {
                return pushConfiguration2.getOpenFCMPush();
            }
            return false;
        }
        if (i == 3) {
            PushConfiguration pushConfiguration3 = this.f233a;
            if (pushConfiguration3 != null) {
                openCOSPush = pushConfiguration3.getOpenCOSPush();
            }
        } else if (i != 4) {
            return false;
        }
        PushConfiguration pushConfiguration4 = this.f233a;
        return pushConfiguration4 != null ? pushConfiguration4.getOpenFTOSPush() : openCOSPush;
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void register() {
        com.xiaomi.channel.commonutils.logger.b.m148a("ASSEMBLE_PUSH : assemble push register");
        if (this.f234a.size() <= 0) {
            a();
        }
        if (this.f234a.size() > 0) {
            for (AbstractPushManager abstractPushManager : this.f234a.values()) {
                if (abstractPushManager != null) {
                    abstractPushManager.register();
                }
            }
            i.m208a(this.f232a);
        }
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void unregister() {
        com.xiaomi.channel.commonutils.logger.b.m148a("ASSEMBLE_PUSH : assemble push unregister");
        for (AbstractPushManager abstractPushManager : this.f234a.values()) {
            if (abstractPushManager != null) {
                abstractPushManager.unregister();
            }
        }
        this.f234a.clear();
    }
}
