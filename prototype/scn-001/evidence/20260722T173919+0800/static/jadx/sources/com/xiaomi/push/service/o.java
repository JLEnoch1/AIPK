package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.fw;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.XMPushService.a;
import com.xiaomi.push.service.av;
import java.util.Collection;

/* JADX INFO: loaded from: classes5.dex */
public class o extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private XMPushService f19834a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f1109a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f1110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f19836c;

    public o(XMPushService xMPushService, String str, String str2, String str3, byte[] bArr) {
        super(9);
        this.f19834a = xMPushService;
        this.f1109a = str;
        this.f1110a = bArr;
        this.f19835b = str2;
        this.f19836c = str3;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "register app";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo469a() {
        av.b next;
        l lVarA = m.a((Context) this.f19834a);
        if (lVarA == null) {
            try {
                lVarA = m.a(this.f19834a, this.f1109a, this.f19835b, this.f19836c);
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("fail to register push account. " + e);
            }
        }
        if (lVarA == null) {
            com.xiaomi.channel.commonutils.logger.b.d("no account for mipush");
            p.a(this.f19834a, ErrorCode.ERROR_AUTHERICATION_ERROR, "no account.");
            return;
        }
        Collection<av.b> collectionM739a = av.a().m739a("5");
        if (collectionM739a.isEmpty()) {
            next = lVarA.a(this.f19834a);
            y.a(this.f19834a, next);
            av.a().a(next);
        } else {
            next = collectionM739a.iterator().next();
        }
        if (!this.f19834a.m706c()) {
            this.f19834a.a(true);
            return;
        }
        try {
            av.c cVar = next.f1052a;
            if (cVar == av.c.binded) {
                y.a(this.f19834a, this.f1109a, this.f1110a);
            } else if (cVar == av.c.unbind) {
                XMPushService xMPushService = this.f19834a;
                xMPushService.getClass();
                xMPushService.a(xMPushService.new a(next));
            }
        } catch (fw e2) {
            com.xiaomi.channel.commonutils.logger.b.d("meet error, disconnect connection. " + e2);
            this.f19834a.a(10, e2);
        }
    }
}
