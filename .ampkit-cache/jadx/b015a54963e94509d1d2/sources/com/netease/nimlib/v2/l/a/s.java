package com.netease.nimlib.v2.l.a;

/* JADX INFO: loaded from: classes4.dex */
public class s extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.v2.l.c.s sVar = (com.netease.nimlib.v2.l.c.s) aVar;
        com.netease.nimlib.v2.conversation.cache.a.a().a(sVar.a());
        a(aVar, sVar.a());
    }
}
