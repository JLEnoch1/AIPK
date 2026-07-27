package com.netease.nimlib.v2.i.b;

import com.netease.nimlib.sdk.v2.message.V2NIMP2PMessageReadReceipt;

/* JADX INFO: loaded from: classes4.dex */
public class l implements V2NIMP2PMessageReadReceipt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f17336b;

    public l(String str, long j) {
        this.f17335a = str;
        this.f17336b = j;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMP2PMessageReadReceipt
    public String getConversationId() {
        return this.f17335a;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMP2PMessageReadReceipt
    public long getTimestamp() {
        return this.f17336b;
    }

    public String toString() {
        return "V2NIMP2PMessageReadReceiptImpl{conversationId='" + this.f17335a + "', timestamp=" + this.f17336b + '}';
    }
}
