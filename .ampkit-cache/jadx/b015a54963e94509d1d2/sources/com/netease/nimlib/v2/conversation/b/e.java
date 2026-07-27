package com.netease.nimlib.v2.conversation.b;

import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import com.netease.nimlib.sdk.v2.conversation.result.V2NIMConversationResult;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class e implements V2NIMConversationResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f17105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f17106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<V2NIMConversation> f17107c;

    public void a(long j) {
        this.f17105a = j;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.result.V2NIMConversationResult
    public List<V2NIMConversation> getConversationList() {
        return this.f17107c;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.result.V2NIMConversationResult
    public long getOffset() {
        return this.f17105a;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.result.V2NIMConversationResult
    public boolean isFinished() {
        return this.f17106b;
    }

    public String toString() {
        return "V2NIMConversationResultImpl{offset=" + this.f17105a + ", finished=" + this.f17106b + ", conversationList=" + com.netease.nimlib.o.f.c(this.f17107c, new f.b() { // from class: h35
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return ((V2NIMConversation) obj).getConversationId();
            }
        }) + "}";
    }

    public void a(boolean z) {
        this.f17106b = z;
    }

    public void a(List<V2NIMConversation> list) {
        this.f17107c = list;
    }
}
