package com.netease.nimlib.qchat.d.b;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class bq extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<String> f16287c;
    private String d;
    private com.netease.nimlib.push.packet.b.c e;

    public bq(long j, List<String> list, String str, com.netease.nimlib.push.packet.b.c cVar) {
        this.f16286b = j;
        this.f16287c = list;
        this.d = str;
        this.e = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16286b);
        List<String> list = this.f16287c;
        if (list != null) {
            com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) list);
        }
        String str = this.d;
        if (str != null) {
            bVar.a(str);
        }
        com.netease.nimlib.push.packet.b.c cVar = this.e;
        if (cVar != null) {
            bVar.a(cVar);
        }
        com.netease.nimlib.log.b.J("************ QChatInviteServerMembersRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "serverId = " + this.f16286b);
        com.netease.nimlib.log.b.a(b(), c(), "accids", this.f16287c);
        com.netease.nimlib.log.b.a(b(), c(), "postscript = " + this.d);
        com.netease.nimlib.log.b.a(b(), c(), "property = " + this.e);
        com.netease.nimlib.log.b.J("************ QChatInviteServerMembersRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 36;
    }
}
