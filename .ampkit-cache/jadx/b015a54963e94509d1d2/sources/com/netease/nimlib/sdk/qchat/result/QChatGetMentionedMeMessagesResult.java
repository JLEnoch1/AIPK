package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetMentionedMeMessagesResult extends QChatGetByPageResult implements Serializable {
    private final List<QChatMessage> messages;

    public QChatGetMentionedMeMessagesResult(List<QChatMessage> list) {
        this.messages = list;
    }

    public List<QChatMessage> getMessages() {
        return this.messages;
    }

    @Override // com.netease.nimlib.sdk.qchat.result.QChatGetByPageResult
    public String toString() {
        return "QChatGetMentionedMessagesResult{hasMore=" + this.hasMore + ", nextTimeTag=" + this.nextTimeTag + ", messages=" + this.messages + '}';
    }

    public QChatGetMentionedMeMessagesResult(boolean z, long j, List<QChatMessage> list) {
        super(z, j);
        this.messages = list;
    }
}
