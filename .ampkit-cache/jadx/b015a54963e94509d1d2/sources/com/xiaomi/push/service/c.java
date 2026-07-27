package com.xiaomi.push.service;

import com.xiaomi.push.fa;
import com.xiaomi.push.fw;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes5.dex */
class c extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private XMPushService f19804a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fa[] f1088a;

    public c(XMPushService xMPushService, fa[] faVarArr) {
        super(4);
        this.f19804a = xMPushService;
        this.f1088a = faVarArr;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "batch send message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo469a() {
        try {
            fa[] faVarArr = this.f1088a;
            if (faVarArr != null) {
                this.f19804a.a(faVarArr);
            }
        } catch (fw e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f19804a.a(10, e);
        }
    }
}
