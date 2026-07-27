package com.netease.nimlib.v2.j;

import com.netease.nimlib.sdk.v2.notification.V2NIMBroadcastNotification;

/* JADX INFO: loaded from: classes4.dex */
public class a implements V2NIMBroadcastNotification {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f17365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f17367c;
    private final String d;

    public a(long j, String str, long j2, String str2) {
        this.f17365a = j;
        this.f17366b = str;
        this.f17367c = j2;
        this.d = str2;
    }

    @Override // com.netease.nimlib.sdk.v2.notification.V2NIMBroadcastNotification
    public String getContent() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.notification.V2NIMBroadcastNotification
    public long getId() {
        return this.f17365a;
    }

    @Override // com.netease.nimlib.sdk.v2.notification.V2NIMBroadcastNotification
    public String getSenderId() {
        return this.f17366b;
    }

    @Override // com.netease.nimlib.sdk.v2.notification.V2NIMBroadcastNotification
    public long getTimestamp() {
        return this.f17367c;
    }
}
