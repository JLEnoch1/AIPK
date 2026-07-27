package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatGenerateInviteCodeResult;

/* JADX INFO: loaded from: classes4.dex */
public class r extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n() || !(aVar instanceof com.netease.nimlib.qchat.d.c.w)) {
            a(aVar, null);
        } else {
            com.netease.nimlib.push.packet.b.c cVarA = ((com.netease.nimlib.qchat.d.c.w) aVar).a();
            a(aVar, new QChatGenerateInviteCodeResult(cVarA.e(1), cVarA.e(2), cVarA.c(3), cVarA.e(4)));
        }
    }
}
