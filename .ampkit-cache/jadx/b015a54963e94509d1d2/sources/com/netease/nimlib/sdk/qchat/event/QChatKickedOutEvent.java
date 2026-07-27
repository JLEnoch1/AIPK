package com.netease.nimlib.sdk.qchat.event;

import com.netease.nimlib.sdk.qchat.enums.QChatKickOutReason;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatKickedOutEvent extends Serializable {
    int getClientType();

    int getCustomClientType();

    String getExtension();

    QChatKickOutReason getKickReason();
}
