package com.xiaomi.push.service;

import com.xiaomi.push.gx;
import com.xiaomi.push.service.XMPushService.d;

/* JADX INFO: loaded from: classes5.dex */
class bf {
    private static int d = 300000;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private XMPushService f1070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19782b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19783c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19781a = 500;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f1069a = 0;

    public bf(XMPushService xMPushService) {
        this.f1070a = xMPushService;
    }

    private int a() {
        double d2;
        if (this.f19782b > 8) {
            return 300000;
        }
        double dRandom = (Math.random() * 2.0d) + 1.0d;
        int i = this.f19782b;
        if (i > 4) {
            d2 = 60000.0d;
        } else {
            if (i <= 1) {
                if (this.f1069a == 0) {
                    return 0;
                }
                if (System.currentTimeMillis() - this.f1069a >= 310000) {
                    this.f19781a = 1000;
                    this.f19783c = 0;
                    return 0;
                }
                int i2 = this.f19781a;
                int i3 = d;
                if (i2 >= i3) {
                    return i2;
                }
                int i4 = this.f19783c + 1;
                this.f19783c = i4;
                if (i4 >= 4) {
                    return i3;
                }
                this.f19781a = (int) (((double) i2) * 1.5d);
                return i2;
            }
            d2 = 10000.0d;
        }
        return (int) (dRandom * d2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m749a() {
        this.f1069a = System.currentTimeMillis();
        this.f1070a.a(1);
        this.f19782b = 0;
    }

    public void a(boolean z) {
        if (!this.f1070a.m702a()) {
            com.xiaomi.channel.commonutils.logger.b.c("should not reconnect as no client or network.");
            return;
        }
        if (z) {
            if (!this.f1070a.m703a(1)) {
                this.f19782b++;
            }
            this.f1070a.a(1);
            XMPushService xMPushService = this.f1070a;
            xMPushService.getClass();
            xMPushService.a(xMPushService.new d());
            return;
        }
        if (this.f1070a.m703a(1)) {
            return;
        }
        int iA = a();
        this.f19782b++;
        com.xiaomi.channel.commonutils.logger.b.m148a("schedule reconnect in " + iA + "ms");
        XMPushService xMPushService2 = this.f1070a;
        xMPushService2.getClass();
        xMPushService2.a(xMPushService2.new d(), (long) iA);
        if (this.f19782b == 2 && gx.m501a().m506a()) {
            ag.b();
        }
        if (this.f19782b == 3) {
            ag.a();
        }
    }
}
