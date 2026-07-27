package com.netease.nimlib.sdk.v2.conversation.result;

import com.netease.nimlib.sdk.v2.V2NIMError;

/* JADX INFO: loaded from: classes4.dex */
public interface V2NIMConversationOperationResult {
    String getConversationId();

    V2NIMError getError();
}
