package com.netease.nimlib.chatroom.c;

import android.text.TextUtils;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomTagsInfo;

/* JADX INFO: loaded from: classes4.dex */
public class v extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14928b;

    public v(ChatRoomTagsInfo chatRoomTagsInfo) {
        this.f14928b = a(chatRoomTagsInfo);
    }

    private com.netease.nimlib.push.packet.b.c a(ChatRoomTagsInfo chatRoomTagsInfo) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        String tags = chatRoomTagsInfo.getTags();
        if (!TextUtils.isEmpty(tags)) {
            cVar.a(1, tags);
        }
        String notifyTargetTags = chatRoomTagsInfo.getNotifyTargetTags();
        if (!TextUtils.isEmpty(notifyTargetTags)) {
            cVar.a(2, notifyTargetTags);
        }
        Boolean needNotify = chatRoomTagsInfo.getNeedNotify();
        if (needNotify != null) {
            cVar.a(3, needNotify.booleanValue() ? 1 : 0);
        }
        String ext = chatRoomTagsInfo.getExt();
        if (!TextUtils.isEmpty(ext)) {
            cVar.a(4, ext);
        }
        return cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 34;
    }

    public v(com.netease.nimlib.push.packet.b.c cVar) {
        this.f14928b = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14928b);
        com.netease.nimlib.log.b.J("************ UpdateChatRoomTagRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f14928b);
        com.netease.nimlib.log.b.J("************ UpdateChatRoomTagRequest end ****************");
        return bVar;
    }
}
