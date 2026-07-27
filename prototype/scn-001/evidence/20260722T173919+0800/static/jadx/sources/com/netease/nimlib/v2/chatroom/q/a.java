package com.netease.nimlib.v2.chatroom.q;

import com.netease.nimlib.chatroom.c.q;
import com.netease.nimlib.push.packet.b.c;

/* JADX INFO: loaded from: classes4.dex */
public class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f17083a;

    public a(com.netease.nimlib.v2.chatroom.a aVar, q qVar, com.netease.nimlib.biz.g.a aVar2) {
        super(aVar, qVar, aVar2);
        this.f17083a = qVar.d();
    }

    @Override // com.netease.nimlib.v2.chatroom.q.b, com.netease.nimlib.biz.g.d
    protected boolean a() {
        this.f17083a.a(5, 1);
        return super.a();
    }
}
