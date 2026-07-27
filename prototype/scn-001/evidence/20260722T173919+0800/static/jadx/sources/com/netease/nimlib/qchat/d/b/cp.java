package com.netease.nimlib.qchat.d.b;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class cp extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Long> f16319b;

    public cp(List<Long> list) {
        this.f16319b = list;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        List<Long> list = this.f16319b;
        if (list != null) {
            com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) list);
        }
        com.netease.nimlib.log.b.J("************ QChatServerMarkReadRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "serverIds", this.f16319b);
        com.netease.nimlib.log.b.J("************ QChatServerMarkReadRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 25;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 5;
    }
}
