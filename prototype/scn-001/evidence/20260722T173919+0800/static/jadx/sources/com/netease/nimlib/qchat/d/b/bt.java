package com.netease.nimlib.qchat.d.b;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class bt extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<String> f16291c;

    public bt(long j, List<String> list) {
        this.f16290b = j;
        this.f16291c = list;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16290b);
        List<String> list = this.f16291c;
        if (list != null) {
            com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) list);
        }
        com.netease.nimlib.log.b.J("************ QChatKickServerMembersRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "serverId = " + this.f16290b);
        com.netease.nimlib.log.b.a(b(), c(), "accids", this.f16291c);
        com.netease.nimlib.log.b.J("************ QChatKickServerMembersRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 42;
    }
}
