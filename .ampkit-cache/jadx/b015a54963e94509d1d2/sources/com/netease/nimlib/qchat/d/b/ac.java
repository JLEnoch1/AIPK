package com.netease.nimlib.qchat.d.b;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ac extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Long> f16241b;

    public ac(List<Long> list) {
        this.f16241b = list;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        List<Long> list = this.f16241b;
        if (list != null) {
            com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) list);
        }
        com.netease.nimlib.log.b.J("************ QChatGetChannelCategoriesRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "categoryIds", this.f16241b);
        com.netease.nimlib.log.b.J("************ QChatGetChannelCategoriesRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 112;
    }
}
