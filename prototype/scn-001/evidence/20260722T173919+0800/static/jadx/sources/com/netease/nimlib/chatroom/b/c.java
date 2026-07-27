package com.netease.nimlib.chatroom.b;

/* JADX INFO: loaded from: classes4.dex */
public class c extends e {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        com.netease.nimlib.chatroom.d.s sVar = (com.netease.nimlib.chatroom.d.s) aVar;
        if (!aVar.t()) {
            com.netease.nimlib.chatroom.d.e().a(sVar);
            return;
        }
        com.netease.nimlib.v2.chatroom.a aVarE = e(aVar);
        if (aVarE == null) {
            return;
        }
        aVarE.a(sVar);
    }
}
