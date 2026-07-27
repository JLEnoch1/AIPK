package com.netease.nimlib.v2.l.a;

/* JADX INFO: loaded from: classes4.dex */
public class aa extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            com.netease.nimlib.v2.l.c.ab abVar = (com.netease.nimlib.v2.l.c.ab) aVar;
            com.netease.nimlib.v2.conversation.cache.b.a().a(abVar.a(), abVar.c());
            com.netease.nimlib.log.c.b.a.d("V2SyncConversationNotifyHandler", "processResponse: isFullSync = " + abVar.c() + ", nextCursor = " + abVar.b());
        }
    }
}
