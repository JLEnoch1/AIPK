package com.netease.nimlib.v2.conversation.b;

import com.netease.nimlib.sdk.v2.conversation.V2NIMConversationGroupResult;
import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversationGroup;
import com.netease.nimlib.sdk.v2.conversation.result.V2NIMConversationOperationResult;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class b implements V2NIMConversationGroupResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private V2NIMConversationGroup f17098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<V2NIMConversationOperationResult> f17099b;

    public b() {
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationGroupResult
    public List<V2NIMConversationOperationResult> getFailedList() {
        return this.f17099b;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationGroupResult
    public V2NIMConversationGroup getGroup() {
        return this.f17098a;
    }

    public b(V2NIMConversationGroup v2NIMConversationGroup, List<V2NIMConversationOperationResult> list) {
        this.f17098a = v2NIMConversationGroup;
        this.f17099b = list;
    }
}
