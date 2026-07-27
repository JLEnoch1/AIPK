package com.netease.nimlib.sdk.qchat.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatMessageCache extends Serializable {
    QChatMessage getMessage();

    QChatMessageQuickCommentDetail getMessageQuickCommentDetail();

    QChatMessage getReplyMessage();

    QChatMessage getThreadMessage();
}
