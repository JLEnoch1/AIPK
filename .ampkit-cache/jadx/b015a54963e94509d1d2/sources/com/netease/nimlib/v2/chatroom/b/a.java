package com.netease.nimlib.v2.chatroom.b;

import com.netease.nimlib.v2.a.c;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.v2.a.c {
    public a(c.a aVar) {
        super(aVar);
    }

    @Override // com.netease.nimlib.v2.a.c
    public long g() {
        long j = ((((long) this.f16839c.get()) % 3) + 1) * 1000;
        com.netease.nimlib.log.c.b.a.d("NetworkKeeperV2Chatroom", String.format("getV2ReconnectDelay %s %s", Long.valueOf(j), this.f16839c));
        this.f16839c.incrementAndGet();
        return j;
    }
}
