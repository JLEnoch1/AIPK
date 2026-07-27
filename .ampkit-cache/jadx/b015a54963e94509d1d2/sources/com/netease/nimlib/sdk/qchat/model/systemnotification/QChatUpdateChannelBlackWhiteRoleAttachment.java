package com.netease.nimlib.sdk.qchat.model.systemnotification;

import com.netease.nimlib.sdk.qchat.enums.QChatChannelBlackWhiteOperateType;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelBlackWhiteType;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatUpdateChannelBlackWhiteRoleAttachment extends QChatSystemNotificationAttachment {
    QChatChannelBlackWhiteOperateType getChannelBlackWhiteOperateType();

    Long getChannelBlackWhiteRoleId();

    QChatChannelBlackWhiteType getChannelBlackWhiteType();

    Long getChannelId();

    Long getServerId();
}
