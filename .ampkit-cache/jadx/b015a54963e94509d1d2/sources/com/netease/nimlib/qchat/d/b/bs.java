package com.netease.nimlib.qchat.d.b;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class bs extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f16289b;

    public bs(List<String> list) {
        this.f16289b = new ArrayList(list);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) this.f16289b);
        com.netease.nimlib.log.b.J("************ QChatKickOtherClientsRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "deviceIds", this.f16289b);
        com.netease.nimlib.log.b.J("************ QChatKickOtherClientsRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 9;
    }
}
