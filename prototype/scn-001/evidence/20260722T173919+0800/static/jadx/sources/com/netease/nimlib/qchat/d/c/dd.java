package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.sdk.qchat.enums.QChatPushMsgType;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"30"})
public class dd extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.qchat.model.t f16443c;
    private long d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f16443c = new com.netease.nimlib.qchat.model.t();
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ QChatSyncDndConfigNotify begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "property", cVarA);
            com.netease.nimlib.log.b.J("************ QChatSyncDndConfigNotify end ****************");
        }
        this.f16443c.setPushShowNoDetail(cVarA.d(1) == 2);
        this.f16443c.setNoDisturbOpen(cVarA.d(2) == 1);
        this.f16443c.a(cVarA.d(3));
        this.f16443c.b(cVarA.d(4));
        this.f16443c.c(cVarA.d(5));
        this.f16443c.d(cVarA.d(6));
        this.f16443c.setPushMsgType(QChatPushMsgType.typeOfValue(cVarA.d(7)));
        this.d = fVar.h();
        return null;
    }

    public long b() {
        return this.d;
    }

    public com.netease.nimlib.qchat.model.t a() {
        return this.f16443c;
    }
}
