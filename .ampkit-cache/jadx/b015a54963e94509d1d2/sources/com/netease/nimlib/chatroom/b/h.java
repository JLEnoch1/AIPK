package com.netease.nimlib.chatroom.b;

/* JADX INFO: loaded from: classes4.dex */
public class h extends e {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            if (!aVar.t()) {
                com.netease.nimlib.chatroom.d.e().a(aVar.j().p(), aVar);
                return;
            }
            com.netease.nimlib.v2.chatroom.a aVarE = e(aVar);
            if (aVarE == null) {
                return;
            }
            aVarE.b(aVar);
        }
    }
}
