package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeType;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class cq extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Long> f16321c;

    public cq(QChatSubscribeType qChatSubscribeType, List<Long> list) {
        this.f16320b = qChatSubscribeType.getValue();
        this.f16321c = list;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16320b);
        List<Long> list = this.f16321c;
        if (list != null) {
            com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) list);
        }
        com.netease.nimlib.log.b.J("************ QChatSubscribeAllChannelRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "type = " + this.f16320b);
        com.netease.nimlib.log.b.a(b(), c(), "serverIds", this.f16321c);
        com.netease.nimlib.log.b.J("************ QChatSubscribeAllChannelRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 25;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 7;
    }

    public int d() {
        return this.f16320b;
    }
}
