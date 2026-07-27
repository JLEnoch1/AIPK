package com.xiaomi.push.service;

import com.xiaomi.push.fa;
import com.xiaomi.push.fw;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes5.dex */
class bg extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private fa f19784a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private XMPushService f1071a;

    public bg(XMPushService xMPushService, fa faVar) {
        super(4);
        this.f1071a = xMPushService;
        this.f19784a = faVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "send a message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo469a() {
        try {
            fa faVar = this.f19784a;
            if (faVar != null) {
                this.f1071a.a(faVar);
            }
        } catch (fw e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f1071a.a(10, e);
        }
    }
}
