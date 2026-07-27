package com.netease.nimlib.v2.i.b.b;

import com.netease.nimlib.sdk.msg.model.LocalAntiSpamResult;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMClientAntispamOperateType;
import com.netease.nimlib.sdk.v2.message.result.V2NIMClientAntispamResult;

/* JADX INFO: loaded from: classes4.dex */
public class a implements V2NIMClientAntispamResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V2NIMClientAntispamOperateType f17304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17305b;

    public a(V2NIMClientAntispamOperateType v2NIMClientAntispamOperateType, String str) {
        this.f17304a = v2NIMClientAntispamOperateType;
        this.f17305b = str;
    }

    public static a a(LocalAntiSpamResult localAntiSpamResult, String str) {
        if (localAntiSpamResult == null) {
            return null;
        }
        V2NIMClientAntispamOperateType v2NIMClientAntispamOperateTypeTypeOfValue = V2NIMClientAntispamOperateType.typeOfValue(localAntiSpamResult.getOperator());
        return v2NIMClientAntispamOperateTypeTypeOfValue == V2NIMClientAntispamOperateType.V2NIM_CLIENT_ANTISPAM_OPERATE_REPLACE ? new a(v2NIMClientAntispamOperateTypeTypeOfValue, localAntiSpamResult.getContent()) : new a(v2NIMClientAntispamOperateTypeTypeOfValue, str);
    }

    @Override // com.netease.nimlib.sdk.v2.message.result.V2NIMClientAntispamResult
    public V2NIMClientAntispamOperateType getOperateType() {
        return this.f17304a;
    }

    @Override // com.netease.nimlib.sdk.v2.message.result.V2NIMClientAntispamResult
    public String getReplacedText() {
        return this.f17305b;
    }

    public String toString() {
        return "V2NIMClientAntispamResultImpl{operateType=" + this.f17304a + ", replacedText='" + this.f17305b + "'}";
    }
}
