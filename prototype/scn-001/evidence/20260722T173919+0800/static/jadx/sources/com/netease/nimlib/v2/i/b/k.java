package com.netease.nimlib.v2.i.b;

import com.netease.nimlib.sdk.v2.message.V2NIMMessageRefer;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageRevokeNotification;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageRevokeType;

/* JADX INFO: loaded from: classes4.dex */
public class k implements V2NIMMessageRevokeNotification {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V2NIMMessageRefer f17332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17334c;
    private final String d;
    private final V2NIMMessageRevokeType e;
    private final String f;

    public k(V2NIMMessageRefer v2NIMMessageRefer, String str, String str2, String str3, V2NIMMessageRevokeType v2NIMMessageRevokeType, String str4) {
        this.f17332a = v2NIMMessageRefer;
        this.f17333b = str;
        this.f17334c = str2;
        this.d = str3;
        this.e = v2NIMMessageRevokeType;
        this.f = str4;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageRevokeNotification
    public String getCallbackExtension() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageRevokeNotification
    public V2NIMMessageRefer getMessageRefer() {
        return this.f17332a;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageRevokeNotification
    public String getPostscript() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageRevokeNotification
    public String getRevokeAccountId() {
        return this.f17334c;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageRevokeNotification
    public V2NIMMessageRevokeType getRevokeType() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageRevokeNotification
    public String getServerExtension() {
        return this.f17333b;
    }

    public String toString() {
        return "V2NIMMessageRevokeNotificationImpl{messageRefer=" + this.f17332a + ", serverExtension='" + this.f17333b + "', revokeAccountId='" + this.f17334c + "', postscript='" + this.d + "', revokeType=" + this.e + ", callbackExtension='" + this.f + "'}";
    }
}
