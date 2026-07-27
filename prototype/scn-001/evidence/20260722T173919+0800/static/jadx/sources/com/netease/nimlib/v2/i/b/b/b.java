package com.netease.nimlib.v2.i.b.b;

import com.netease.nimlib.sdk.v2.message.V2NIMMessage;
import com.netease.nimlib.sdk.v2.message.result.V2NIMClientAntispamResult;
import com.netease.nimlib.sdk.v2.message.result.V2NIMSendMessageResult;

/* JADX INFO: loaded from: classes4.dex */
public class b implements V2NIMSendMessageResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V2NIMMessage f17306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final V2NIMClientAntispamResult f17308c;

    public b(V2NIMMessage v2NIMMessage, String str, V2NIMClientAntispamResult v2NIMClientAntispamResult) {
        this.f17306a = v2NIMMessage;
        this.f17307b = str;
        this.f17308c = v2NIMClientAntispamResult;
    }

    @Override // com.netease.nimlib.sdk.v2.message.result.V2NIMSendMessageResult
    public String getAntispamResult() {
        return this.f17307b;
    }

    @Override // com.netease.nimlib.sdk.v2.message.result.V2NIMSendMessageResult
    public V2NIMClientAntispamResult getClientAntispamResult() {
        return this.f17308c;
    }

    @Override // com.netease.nimlib.sdk.v2.message.result.V2NIMSendMessageResult
    public V2NIMMessage getMessage() {
        return this.f17306a;
    }

    public String toString() {
        return "V2NIMSendMessageResultImpl{message=" + this.f17306a + ", antispamResult='" + this.f17307b + "', clientAntispamResult='" + this.f17308c + "'}";
    }
}
