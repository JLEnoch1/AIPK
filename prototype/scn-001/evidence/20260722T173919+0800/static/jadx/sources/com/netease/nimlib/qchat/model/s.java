package com.netease.nimlib.qchat.model;

import com.netease.nimlib.sdk.qchat.model.QChatMessageThreadInfo;

/* JADX INFO: loaded from: classes4.dex */
public class s implements QChatMessageThreadInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f16595c;
    private final long d;

    public s(int i, long j, long j2, long j3) {
        this.f16593a = i;
        this.f16594b = j;
        this.f16595c = j2;
        this.d = j3;
    }

    public long a() {
        return this.f16595c;
    }

    public long b() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMessageThreadInfo
    public long getLastMsgTime() {
        return this.f16594b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMessageThreadInfo
    public int getTotal() {
        return this.f16593a;
    }
}
