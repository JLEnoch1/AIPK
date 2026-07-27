package com.netease.nimlib.v2.i.b.b;

import com.netease.nimlib.sdk.v2.message.V2NIMMessage;
import com.netease.nimlib.sdk.v2.message.result.V2NIMThreadMessageListResult;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c implements V2NIMThreadMessageListResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V2NIMMessage f17309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f17310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17311c;
    private final List<V2NIMMessage> d;

    public c(V2NIMMessage v2NIMMessage, long j, int i, List<V2NIMMessage> list) {
        this.f17309a = v2NIMMessage;
        this.f17310b = j;
        this.f17311c = i;
        this.d = list;
    }

    @Override // com.netease.nimlib.sdk.v2.message.result.V2NIMThreadMessageListResult
    public V2NIMMessage getMessage() {
        return this.f17309a;
    }

    @Override // com.netease.nimlib.sdk.v2.message.result.V2NIMThreadMessageListResult
    public int getReplyCount() {
        return this.f17311c;
    }

    @Override // com.netease.nimlib.sdk.v2.message.result.V2NIMThreadMessageListResult
    public List<V2NIMMessage> getReplyList() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.message.result.V2NIMThreadMessageListResult
    public long getTimestamp() {
        return this.f17310b;
    }

    public String toString() {
        return "V2NIMThreadMessageListResult{message=" + this.f17309a + ", timestamp=" + this.f17310b + ", replyCount=" + this.f17311c + ", replyList=" + this.d + '}';
    }
}
