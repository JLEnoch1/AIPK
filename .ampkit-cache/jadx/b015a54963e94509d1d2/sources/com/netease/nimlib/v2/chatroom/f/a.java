package com.netease.nimlib.v2.chatroom.f;

import android.text.TextUtils;
import com.netease.nimlib.chatroom.b.e;

/* JADX INFO: loaded from: classes4.dex */
public class a extends e {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else if (aVar instanceof com.netease.nimlib.v2.chatroom.n.b) {
            com.netease.nimlib.v2.chatroom.g.e eVarA = com.netease.nimlib.v2.chatroom.g.e.a(((com.netease.nimlib.v2.chatroom.n.b) aVar).a());
            if (TextUtils.isEmpty(eVarA.getRoomId())) {
                eVarA.a(aVar.j().p());
            }
            a(aVar, null);
        }
    }
}
