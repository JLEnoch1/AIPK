package com.netease.nimlib.biz.f;

import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.redpacket.RedPacketService;

/* JADX INFO: loaded from: classes4.dex */
public class j extends com.netease.nimlib.i.k implements RedPacketService {
    @Override // com.netease.nimlib.sdk.redpacket.RedPacketService
    public InvocationFuture<String> getRedPacketAuthToken() {
        com.netease.nimlib.biz.d.d.l lVar = new com.netease.nimlib.biz.d.d.l();
        lVar.a(b());
        com.netease.nimlib.biz.i.a().a(lVar);
        return null;
    }
}
