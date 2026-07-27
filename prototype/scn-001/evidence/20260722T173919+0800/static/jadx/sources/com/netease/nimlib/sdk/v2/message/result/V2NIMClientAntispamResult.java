package com.netease.nimlib.sdk.v2.message.result;

import com.netease.nimlib.sdk.v2.message.enums.V2NIMClientAntispamOperateType;

/* JADX INFO: loaded from: classes4.dex */
public interface V2NIMClientAntispamResult {
    V2NIMClientAntispamOperateType getOperateType();

    String getReplacedText();
}
