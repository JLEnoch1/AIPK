package com.netease.nimlib.chatroom.b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.i
    protected com.netease.nimlib.biz.d.a b(com.netease.nimlib.biz.e.a aVar) {
        return aVar.t() ? e(aVar).a(aVar) : com.netease.nimlib.chatroom.d.e().a(aVar);
    }

    protected String d(com.netease.nimlib.biz.e.a aVar) {
        com.netease.nimlib.v2.chatroom.a aVarE = e(aVar);
        return aVarE == null ? "" : aVarE.n();
    }

    protected com.netease.nimlib.v2.chatroom.a e(com.netease.nimlib.biz.e.a aVar) {
        Object objU = aVar.u();
        if (objU instanceof com.netease.nimlib.v2.chatroom.a) {
            return (com.netease.nimlib.v2.chatroom.a) objU;
        }
        return null;
    }

    protected int f(com.netease.nimlib.biz.e.a aVar) {
        com.netease.nimlib.v2.chatroom.a aVarE = e(aVar);
        if (aVarE == null) {
            return 0;
        }
        return aVarE.a();
    }
}
