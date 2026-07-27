package com.netease.nimlib.qchat.d.b;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class al extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Long> f16250b;

    public al(List<Long> list) {
        this.f16250b = list;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        List<Long> list = this.f16250b;
        if (list != null) {
            com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) list);
        }
        com.netease.nimlib.log.b.J("************ QChatGetChannelsRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "channelIds", this.f16250b);
        com.netease.nimlib.log.b.J("************ QChatGetChannelsRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 51;
    }
}
