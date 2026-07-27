package com.netease.nimlib.biz.e.l;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {8, 31}, b = {"4"})
public class z extends com.netease.nimlib.biz.e.f.j {
    @Override // com.netease.nimlib.biz.e.f.j, com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ TeamTalkListNotify begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "msgs", a());
            com.netease.nimlib.log.b.J("************ TeamTalkListNotify end ****************");
        }
        return super.a(fVar);
    }
}
