package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.model.QChatMessage;

/* JADX INFO: loaded from: classes4.dex */
public class QChatResendMessageParam {

    @NonNull
    private final QChatMessage message;

    public QChatResendMessageParam(@NonNull QChatMessage qChatMessage) {
        this.message = qChatMessage;
    }

    @NonNull
    public QChatMessage getMessage() {
        return this.message;
    }
}
