package com.netease.nimlib.v2.chatroom.f;

import com.netease.nimlib.biz.c.h;
import com.netease.nimlib.chatroom.b.l;
import com.netease.nimlib.push.packet.c.f;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.netease.nimlib.biz.c.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.v2.chatroom.a f17000b;

    public c(com.netease.nimlib.v2.chatroom.a aVar, com.netease.nimlib.c.b.b bVar, h hVar) {
        super(new l(), bVar, hVar);
        this.f17000b = aVar;
    }

    @Override // com.netease.nimlib.biz.c.b
    protected com.netease.nimlib.biz.e.a a(com.netease.nimlib.push.packet.a aVar, f fVar) {
        com.netease.nimlib.biz.e.a aVarA = super.a(aVar, fVar);
        if (aVarA != null) {
            aVarA.a(this.f17000b);
        }
        return aVarA;
    }
}
