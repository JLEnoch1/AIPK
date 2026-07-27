package com.netease.nimlib.qchat.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class bx extends com.netease.nimlib.biz.d.a {
    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.log.b.J("************ QChatLogoutRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "");
        com.netease.nimlib.log.b.J("************ QChatLogoutRequest end ****************");
        return null;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 4;
    }
}
