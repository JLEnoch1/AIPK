package com.netease.nimlib.v2.l.c;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {28}, b = {"25"})
public class d extends h {
    @Override // com.netease.nimlib.v2.l.c.h, com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ " + a() + " begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.J("************ " + a() + " end ****************");
        return null;
    }

    @Override // com.netease.nimlib.v2.l.c.h
    public String a() {
        return "V2ClearConversationUnreadByGroupResponse";
    }
}
