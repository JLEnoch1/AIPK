package com.netease.nimlib.v2.i.b.a;

import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageLocationAttachment;

/* JADX INFO: loaded from: classes4.dex */
public class f implements V2NIMMessageLocationAttachment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f17289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f17290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17291c;

    public f(double d, double d2, String str) {
        this.f17289a = d;
        this.f17290b = d2;
        this.f17291c = str;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageLocationAttachment
    public String getAddress() {
        return this.f17291c;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageLocationAttachment
    public double getLatitude() {
        return this.f17289a;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageLocationAttachment
    public double getLongitude() {
        return this.f17290b;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment
    public String getRaw() {
        return com.netease.nimlib.v2.i.a.b.a(this);
    }
}
