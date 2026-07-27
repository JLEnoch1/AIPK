package com.netease.nimlib.v2.l.c;

import com.qq.e.comm.managers.setting.GlobalSetting;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {28}, b = {GlobalSetting.NATIVE_UNIFIED_AD})
public class s extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f17429c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f17429c = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ V2GetConversationResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "property", this.f17429c);
        com.netease.nimlib.log.b.J("************ V2GetConversationResponse end ****************");
        return null;
    }

    public com.netease.nimlib.v2.conversation.b.c a() {
        return com.netease.nimlib.v2.conversation.b.c.a(this.f17429c);
    }
}
