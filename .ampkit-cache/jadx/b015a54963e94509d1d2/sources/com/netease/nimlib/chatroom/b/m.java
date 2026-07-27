package com.netease.nimlib.chatroom.b;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class m extends e {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar instanceof com.netease.nimlib.chatroom.d.b) {
            String strP = aVar.j().p();
            if (TextUtils.isEmpty(strP)) {
                com.netease.nimlib.log.c.b.a.d("RoomCdnNotifyHandler", "cancel update CdnHandler, roomId=" + strP);
                return;
            }
            com.netease.nimlib.push.packet.b.c cVarA = ((com.netease.nimlib.chatroom.d.b) aVar).a();
            if (!aVar.t()) {
                com.netease.nimlib.chatroom.a.b.d().a(strP, cVarA);
                return;
            }
            com.netease.nimlib.v2.chatroom.a aVarE = e(aVar);
            if (aVarE == null) {
                return;
            }
            com.netease.nimlib.v2.chatroom.c.b.c().a(aVarE, cVarA);
        }
    }
}
