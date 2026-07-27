package com.netease.nimlib.session;

import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.ThreadTalkHistory;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ab implements ThreadTalkHistory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IMMessageImpl f16675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f16677c;
    private final List<IMMessage> d;

    public ab(IMMessageImpl iMMessageImpl, long j, int i, List<IMMessageImpl> list) {
        this.f16675a = iMMessageImpl;
        this.f16676b = j;
        this.f16677c = i;
        this.d = new ArrayList(list);
    }

    @Override // com.netease.nimlib.sdk.msg.model.ThreadTalkHistory
    public int getReplyAmount() {
        return this.f16677c;
    }

    @Override // com.netease.nimlib.sdk.msg.model.ThreadTalkHistory
    public List<IMMessage> getReplyList() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.msg.model.ThreadTalkHistory
    public IMMessage getThread() {
        return this.f16675a;
    }

    @Override // com.netease.nimlib.sdk.msg.model.ThreadTalkHistory
    public long getTime() {
        return this.f16676b;
    }
}
