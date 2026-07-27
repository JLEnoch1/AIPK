package com.xiaomi.push.service;

import com.xiaomi.push.ai;
import com.xiaomi.push.hf;
import com.xiaomi.push.ie;
import com.xiaomi.push.ip;
import java.lang.ref.WeakReference;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes5.dex */
public class b extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ie f19773a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private WeakReference<XMPushService> f1063a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f1064a;

    public b(ie ieVar, WeakReference<XMPushService> weakReference, boolean z) {
        this.f19773a = ieVar;
        this.f1063a = weakReference;
        this.f1064a = z;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public String mo263a() {
        return AgooConstants.REPORT_ENCRYPT_FAIL;
    }

    @Override // java.lang.Runnable
    public void run() {
        XMPushService xMPushService;
        WeakReference<XMPushService> weakReference = this.f1063a;
        if (weakReference == null || this.f19773a == null || (xMPushService = weakReference.get()) == null) {
            return;
        }
        this.f19773a.a(at.a());
        this.f19773a.a(false);
        com.xiaomi.channel.commonutils.logger.b.c("MoleInfo aw_ping : send aw_Ping msg " + this.f19773a.m603a());
        try {
            String strC = this.f19773a.c();
            xMPushService.a(strC, ip.a(y.a(strC, this.f19773a.b(), this.f19773a, hf.Notification)), this.f1064a);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("MoleInfo aw_ping : send help app ping error" + e.toString());
        }
    }
}
