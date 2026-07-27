package com.netease.nimlib.chatroom.b;

import android.text.TextUtils;
import com.netease.nimlib.chatroom.d.aa;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomTagsUpdateEventImpl;

/* JADX INFO: loaded from: classes4.dex */
public class r extends e {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar instanceof aa) {
            String strP = aVar.j().p();
            if (TextUtils.isEmpty(strP)) {
                return;
            }
            ChatRoomTagsUpdateEventImpl chatRoomTagsUpdateEventImpl = new ChatRoomTagsUpdateEventImpl(strP, ((aa) aVar).a());
            if (aVar.t()) {
                com.netease.nimlib.v2.chatroom.j.a.b(f(aVar), chatRoomTagsUpdateEventImpl.getTags());
            } else {
                com.netease.nimlib.chatroom.l.a(chatRoomTagsUpdateEventImpl);
            }
        }
    }
}
