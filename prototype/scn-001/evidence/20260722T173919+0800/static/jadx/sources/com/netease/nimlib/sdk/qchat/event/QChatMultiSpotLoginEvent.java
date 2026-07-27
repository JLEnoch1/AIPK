package com.netease.nimlib.sdk.qchat.event;

import com.netease.nimlib.sdk.qchat.enums.QChatMultiSpotNotifyType;
import com.netease.nimlib.sdk.qchat.model.QChatClient;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatMultiSpotLoginEvent extends Serializable {
    QChatMultiSpotNotifyType getNotifyType();

    QChatClient getOtherClient();
}
