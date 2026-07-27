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
    */
    private void a() {
        AbstractPushManager abstractPushManagerA;
        AbstractPushManager abstractPushManagerA2;
        AbstractPushManager abstractPushManagerA3;
        AbstractPushManager abstractPushManagerA4;
        PushConfiguration pushConfiguration = this.f233a;
        if (pushConfiguration != null) {
            if (pushConfiguration.getOpenHmsPush()) {
                StringBuilder sb = new StringBuilder();
                sb.append("ASSEMBLE_PUSH : ");
                sb.append(" HW user switch : " + this.f233a.getOpenHmsPush() + " HW online switch : " + i.m211a(this.f232a, e.ASSEMBLE_PUSH_HUAWEI) + " HW isSupport : " + af.HUAWEI.equals(n.a(this.f232a)));
                com.xiaomi.channel.commonutils.logger.b.m148a(sb.toString());
            }
            if (this.f233a.getOpenHmsPush()) {
                Context context = this.f232a;
                e eVar = e.ASSEMBLE_PUSH_HUAWEI;
                if (i.m211a(context, eVar) && af.HUAWEI.equals(n.a(this.f232a))) {
                    if (!m207a(eVar)) {
                        a(eVar, aj.a(this.f232a, eVar));
                    }
                    com.xiaomi.channel.commonutils.logger.b.c("hw manager add to list");
                } else {
                    e eVar2 = e.ASSEMBLE_PUSH_HUAWEI;
                    if (m207a(eVar2) && (abstractPushManagerA = a(eVar2)) != null) {
                        m206a(eVar2);
                        abstractPushManagerA.unregister();
                    }
                }
            }
            if (this.f233a.getOpenFCMPush()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("ASSEMBLE_PUSH : ");
                sb2.append(" FCM user switch : " + this.f233a.getOpenFCMPush() + " FCM online switch : " + i.m211a(this.f232a, e.ASSEMBLE_PUSH_FCM) + " FCM isSupport : " + n.m214a(this.f232a));
                com.xiaomi.channel.commonutils.logger.b.m148a(sb2.toString());
            }
            if (this.f233a.getOpenFCMPush()) {
                Context context2 = this.f232a;
                e eVar3 = e.ASSEMBLE_PUSH_FCM;
                if (i.m211a(context2, eVar3) && n.m214a(this.f232a)) {
                    if (!m207a(eVar3)) {
                        a(eVar3, aj.a(this.f232a, eVar3));
                    }
                    com.xiaomi.channel.commonutils.logger.b.c("fcm manager add to list");
                } else {
                    e eVar4 = e.ASSEMBLE_PUSH_FCM;
                    if (m207a(eVar4) && (abstractPushManagerA2 = a(eVar4)) != null) {
                        m206a(eVar4);
                        abstractPushManagerA2.unregister();
                    }
                }
            }
            if (this.f233a.getOpenCOSPush()) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("ASSEMBLE_PUSH : ");
                sb3.append(" COS user switch : " + this.f233a.getOpenCOSPush() + " COS online switch : " + i.m211a(this.f232a, e.ASSEMBLE_PUSH_COS) + " COS isSupport : " + n.b(this.f232a));
                com.xiaomi.channel.commonutils.logger.b.m148a(sb3.toString());
            }
            if (this.f233a.getOpenCOSPush()) {
                Context context3 = this.f232a;
                e eVar5 = e.ASSEMBLE_PUSH_COS;
                if (i.m211a(context3, eVar5) && n.b(this.f232a)) {
                    a(eVar5, aj.a(this.f232a, eVar5));
                } else {
                    e eVar6 = e.ASSEMBLE_PUSH_COS;
                    if (m207a(eVar6) && (abstractPushManagerA3 = a(eVar6)) != null) {
                        m206a(eVar6);
                        abstractPushManagerA3.unregister();
                    }
                }
            }
            if (this.f233a.getOpenFTOSPush()) {
                Context context4 = this.f232a;
                e eVar7 = e.ASSEMBLE_PUSH_FTOS;
                if (i.m211a(context4, eVar7) && n.c(this.f232a)) {
                    a(eVar7, aj.a(this.f232a, eVar7));
                    return;
                }
            }
            e eVar8 = e.ASSEMBLE_PUSH_FTOS;
            if (!m207a(eVar8) || (abstractPushManagerA4 = a(eVar8)) == null) {
                return;
            }
            m206a(eVar8);
            abstractPushManagerA4.unregister();
        }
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
