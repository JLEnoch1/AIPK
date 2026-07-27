package com.netease.nimlib.qchat.d.a;

/* JADX INFO: loaded from: classes4.dex */
public class by extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n() && (aVar instanceof com.netease.nimlib.qchat.d.c.ci)) {
            com.netease.nimlib.qchat.d.c.ci ciVar = (com.netease.nimlib.qchat.d.c.ci) aVar;
            com.netease.nimlib.qchat.d.a().a(ciVar.a().getQChatServerId(), ciVar.a().getQChatChannelId());
        }
    }
}
