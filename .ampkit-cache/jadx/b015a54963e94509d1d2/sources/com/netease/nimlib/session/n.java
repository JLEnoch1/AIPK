package com.netease.nimlib.session;

import com.netease.nimlib.sdk.msg.model.MsgPinOption;

/* JADX INFO: loaded from: classes4.dex */
public class n implements MsgPinOption {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f16718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f16719c;
    private final long d;

    public n(com.netease.nimlib.push.packet.b.c cVar) {
        this(cVar.c(1), cVar.c(2), cVar.e(3), cVar.e(4));
    }

    @Override // com.netease.nimlib.sdk.msg.model.MsgPinOption
    public String getAccount() {
        return this.f16717a;
    }

    @Override // com.netease.nimlib.sdk.msg.model.MsgPinOption
    public long getCreateTime() {
        return this.f16719c;
    }

    @Override // com.netease.nimlib.sdk.msg.model.MsgPinOption
    public String getExt() {
        return this.f16718b;
    }

    @Override // com.netease.nimlib.sdk.msg.model.MsgPinOption
    public long getUpdateTime() {
        return this.d;
    }

    public n(String str, String str2, long j, long j2) {
        this.f16717a = str;
        this.f16718b = str2;
        this.f16719c = j;
        this.d = j2;
    }
}
