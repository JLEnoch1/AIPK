package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import com.netease.nimlib.sdk.qchat.model.QChatMessageQueryOption;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetThreadMessagesParam {

    @NonNull
    private final QChatMessage message;
    private final QChatMessageQueryOption messageQueryOption;

    public QChatGetThreadMessagesParam(@NonNull QChatMessage qChatMessage, QChatMessageQueryOption qChatMessageQueryOption) {
        this.message = qChatMessage;
        this.messageQueryOption = qChatMessageQueryOption;
    }

    @NonNull
    public QChatMessage getMessage() {
        return this.message;
    }

    public QChatMessageQueryOption getMessageQueryOption() {
        return this.messageQueryOption;
    }
}
