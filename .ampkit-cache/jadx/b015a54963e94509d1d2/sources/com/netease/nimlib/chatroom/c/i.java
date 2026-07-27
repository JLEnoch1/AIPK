package com.netease.nimlib.chatroom.c;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class i extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f14912b;

    public i(List<String> list) {
        this.f14912b = list;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) this.f14912b);
        com.netease.nimlib.log.b.J("************ GetMemberRoleListRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "accounts", this.f14912b);
        com.netease.nimlib.log.b.J("************ GetMemberRoleListRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 16;
    }
}
