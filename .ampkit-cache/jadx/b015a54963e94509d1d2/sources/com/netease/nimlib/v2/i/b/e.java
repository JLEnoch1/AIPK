package com.netease.nimlib.v2.i.b;

import com.netease.nimlib.sdk.v2.message.V2NIMMessagePin;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageRefer;

/* JADX INFO: loaded from: classes4.dex */
public class e implements V2NIMMessagePin {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V2NIMMessageRefer f17319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17321c;
    private final long d;
    private final long e;

    public e(V2NIMMessageRefer v2NIMMessageRefer, String str, String str2, long j, long j2) {
        this.f17319a = v2NIMMessageRefer;
        this.f17320b = str;
        this.f17321c = str2;
        this.d = j;
        this.e = j2;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessagePin
    public long getCreateTime() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessagePin
    public V2NIMMessageRefer getMessageRefer() {
        return this.f17319a;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessagePin
    public String getOperatorId() {
        return this.f17320b;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessagePin
    public String getServerExtension() {
        return this.f17321c;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessagePin
    public long getUpdateTime() {
        return this.e;
    }
}
