package com.netease.nimlib.v2.i.b;

import com.netease.nimlib.sdk.v2.message.V2NIMMessageQuickComment;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageRefer;

/* JADX INFO: loaded from: classes4.dex */
public class g implements V2NIMMessageQuickComment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V2NIMMessageRefer f17324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f17326c;
    private final long d;
    private final String e;

    public g(V2NIMMessageRefer v2NIMMessageRefer, String str, long j, long j2, String str2) {
        this.f17324a = v2NIMMessageRefer;
        this.f17325b = str;
        this.f17326c = j;
        this.d = j2;
        this.e = str2;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageQuickComment
    public long getCreateTime() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageQuickComment
    public long getIndex() {
        return this.f17326c;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageQuickComment
    public V2NIMMessageRefer getMessageRefer() {
        return this.f17324a;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageQuickComment
    public String getOperatorId() {
        return this.f17325b;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageQuickComment
    public String getServerExtension() {
        return this.e;
    }
}
