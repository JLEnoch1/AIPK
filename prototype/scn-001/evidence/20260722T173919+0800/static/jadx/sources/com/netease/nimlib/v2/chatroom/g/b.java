package com.netease.nimlib.v2.chatroom.g;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomInfo;
import com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomMember;
import com.netease.nimlib.sdk.v2.chatroom.result.V2NIMChatroomEnterResult;

/* JADX INFO: loaded from: classes4.dex */
public class b implements V2NIMChatroomEnterResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final V2NIMChatroomInfo f17004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final V2NIMChatroomMember f17005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final com.netease.nimlib.push.packet.b.c f17006c;

    public b(@NonNull V2NIMChatroomInfo v2NIMChatroomInfo, @NonNull V2NIMChatroomMember v2NIMChatroomMember, @Nullable com.netease.nimlib.push.packet.b.c cVar) {
        this.f17004a = v2NIMChatroomInfo;
        this.f17005b = v2NIMChatroomMember;
        this.f17006c = cVar;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.result.V2NIMChatroomEnterResult
    @NonNull
    public V2NIMChatroomInfo getChatroom() {
        return this.f17004a;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.result.V2NIMChatroomEnterResult
    @NonNull
    public V2NIMChatroomMember getSelfMember() {
        return this.f17005b;
    }

    public String toString() {
        return "V2NIMChatroomEnterResultImpl{chatroom=" + this.f17004a + ", selfMember=" + this.f17005b + ", cdnInfoProperty=" + this.f17006c + '}';
    }
}
