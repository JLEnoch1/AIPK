package com.netease.nimlib.v2.i.b;

import com.netease.nimlib.sdk.v2.message.V2NIMMessageDeletedNotification;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageRefer;

/* JADX INFO: loaded from: classes4.dex */
public class c implements V2NIMMessageDeletedNotification {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V2NIMMessageRefer f17312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f17313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17314c;

    public c(V2NIMMessageRefer v2NIMMessageRefer, long j, String str) {
        this.f17312a = v2NIMMessageRefer;
        this.f17313b = j;
        this.f17314c = str;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageDeletedNotification
    public long getDeleteTime() {
        return this.f17313b;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageDeletedNotification
    public V2NIMMessageRefer getMessageRefer() {
        return this.f17312a;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageDeletedNotification
    public String getServerExtension() {
        return this.f17314c;
    }

    public String toString() {
        return "V2NIMMessageDeletedNotificationImpl{messageRefer=" + this.f17312a + ", deleteTime=" + this.f17313b + ", serverExtension='" + this.f17314c + "'}";
    }
}
