package com.netease.nimlib.v2.chatroom.g;

import com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomMessage;
import com.netease.nimlib.sdk.v2.chatroom.result.V2NIMSendChatroomMessageResult;
import com.netease.nimlib.sdk.v2.message.result.V2NIMClientAntispamResult;

/* JADX INFO: loaded from: classes4.dex */
public class h implements V2NIMSendChatroomMessageResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private V2NIMChatroomMessage f17022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private V2NIMClientAntispamResult f17024c;

    public h() {
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.result.V2NIMSendChatroomMessageResult
    public String getAntispamResult() {
        return this.f17023b;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.result.V2NIMSendChatroomMessageResult
    public V2NIMClientAntispamResult getClientAntispamResult() {
        return this.f17024c;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.result.V2NIMSendChatroomMessageResult
    public V2NIMChatroomMessage getMessage() {
        return this.f17022a;
    }

    public h(V2NIMChatroomMessage v2NIMChatroomMessage, String str, V2NIMClientAntispamResult v2NIMClientAntispamResult) {
        this.f17022a = v2NIMChatroomMessage;
        this.f17023b = str;
        this.f17024c = v2NIMClientAntispamResult;
    }
}
