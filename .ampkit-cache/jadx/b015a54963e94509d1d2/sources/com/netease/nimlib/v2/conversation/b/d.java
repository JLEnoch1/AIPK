package com.netease.nimlib.v2.conversation.b;

import com.netease.nimlib.sdk.v2.V2NIMError;
import com.netease.nimlib.sdk.v2.conversation.result.V2NIMConversationOperationResult;

/* JADX INFO: loaded from: classes4.dex */
public class d implements V2NIMConversationOperationResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V2NIMError f17104b;

    public d() {
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.result.V2NIMConversationOperationResult
    public String getConversationId() {
        return this.f17103a;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.result.V2NIMConversationOperationResult
    public V2NIMError getError() {
        return this.f17104b;
    }

    public d(String str, int i) {
        this.f17103a = str;
        this.f17104b = new com.netease.nimlib.v2.f.a(i);
    }
}
