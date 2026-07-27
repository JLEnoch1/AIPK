package com.netease.nimlib.v2.i.b;

import com.netease.nimlib.sdk.v2.message.V2NIMClearHistoryNotification;

/* JADX INFO: loaded from: classes4.dex */
public class a implements V2NIMClearHistoryNotification {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f17268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17269c;

    public a(String str, long j, String str2) {
        this.f17267a = str;
        this.f17268b = j;
        this.f17269c = str2;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMClearHistoryNotification
    public String getConversationId() {
        return this.f17267a;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMClearHistoryNotification
    public long getDeleteTime() {
        return this.f17268b;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMClearHistoryNotification
    public String getServerExtension() {
        return this.f17269c;
    }

    public String toString() {
        return "V2NIMClearHistoryNotificationImpl{conversationId='" + this.f17267a + "', deleteTime=" + this.f17268b + ", serverExtension='" + this.f17269c + "'}";
    }
}
