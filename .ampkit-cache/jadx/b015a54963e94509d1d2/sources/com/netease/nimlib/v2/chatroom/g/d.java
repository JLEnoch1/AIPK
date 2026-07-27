package com.netease.nimlib.v2.chatroom.g;

import com.netease.nimlib.sdk.v2.chatroom.enums.V2NIMChatroomKickedReason;
import com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomKickedInfo;

/* JADX INFO: loaded from: classes4.dex */
public class d implements V2NIMChatroomKickedInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V2NIMChatroomKickedReason f17010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17011b;

    private d() {
        this(null, null);
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomKickedInfo
    public V2NIMChatroomKickedReason getKickedReason() {
        return this.f17010a;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomKickedInfo
    public String getServerExtension() {
        return this.f17011b;
    }

    public String toString() {
        return "V2NIMChatroomKickedInfo{kickedReason=" + this.f17010a + ", extension='" + this.f17011b + "'}";
    }

    public d(V2NIMChatroomKickedReason v2NIMChatroomKickedReason, String str) {
        this.f17010a = v2NIMChatroomKickedReason;
        this.f17011b = str;
    }
}
