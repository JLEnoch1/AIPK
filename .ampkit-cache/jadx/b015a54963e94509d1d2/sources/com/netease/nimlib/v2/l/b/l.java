package com.netease.nimlib.v2.l.b;

import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class l extends com.netease.nimlib.biz.d.a {
    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.log.b.J("************ V2GetConversationGroupListRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "null");
        com.netease.nimlib.log.b.J("************ V2GetConversationGroupListRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 28;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return ei.l;
    }
}
