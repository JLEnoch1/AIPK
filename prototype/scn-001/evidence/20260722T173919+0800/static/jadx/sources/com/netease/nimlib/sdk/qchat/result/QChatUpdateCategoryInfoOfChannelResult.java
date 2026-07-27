package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatChannel;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateCategoryInfoOfChannelResult implements Serializable {
    private final QChatChannel channel;

    public QChatUpdateCategoryInfoOfChannelResult(QChatChannel qChatChannel) {
        this.channel = qChatChannel;
    }

    public QChatChannel getChannel() {
        return this.channel;
    }

    public String toString() {
        return "QChatUpdateCategoryInfoOfChannelResult{channel=" + this.channel + '}';
    }
}
