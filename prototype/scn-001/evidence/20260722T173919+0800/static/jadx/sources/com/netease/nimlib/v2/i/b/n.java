package com.netease.nimlib.v2.i.b;

import com.netease.nimlib.sdk.v2.message.V2NIMTeamMessageReadReceipt;

/* JADX INFO: loaded from: classes4.dex */
public class n implements V2NIMTeamMessageReadReceipt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17342c;
    private final int d;
    private final int e;
    private final String f;

    public n(String str, String str2, String str3, int i, int i2, String str4) {
        this.f17340a = str;
        this.f17341b = str2;
        this.f17342c = str3;
        this.d = i;
        this.e = i2;
        this.f = str4;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMTeamMessageReadReceipt
    public String getConversationId() {
        return this.f17340a;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMTeamMessageReadReceipt
    public String getLatestReadAccount() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMTeamMessageReadReceipt
    public String getMessageClientId() {
        return this.f17342c;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMTeamMessageReadReceipt
    public String getMessageServerId() {
        return this.f17341b;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMTeamMessageReadReceipt
    public int getReadCount() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMTeamMessageReadReceipt
    public int getUnreadCount() {
        return this.e;
    }

    public String toString() {
        return "V2NIMTeamMessageReadReceiptImpl{conversationId='" + this.f17340a + "', messageServerId='" + this.f17341b + "', messageClientId='" + this.f17342c + "', readCount=" + this.d + ", unreadCount=" + this.e + ", latestReadAccount='" + this.f + "'}";
    }
}
