package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.model.QChatMessage;

/* JADX INFO: loaded from: classes4.dex */
public class QChatQuickCommentParam {

    @NonNull
    private final QChatMessage commentMessage;
    private final int type;

    public QChatQuickCommentParam(@NonNull QChatMessage qChatMessage, int i) {
        this.commentMessage = qChatMessage;
        this.type = i;
    }

    public QChatMessage getCommentMessage() {
        return this.commentMessage;
    }

    public int getType() {
        return this.type;
    }
}
