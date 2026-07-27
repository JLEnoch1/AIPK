package com.netease.nimlib.v2.i.b;

import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.MessageKey;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageRefer;

/* JADX INFO: loaded from: classes4.dex */
public interface j extends V2NIMMessageRefer {
    long g();

    SessionTypeEnum getConversationTypeV1();

    MessageKey h();
}
