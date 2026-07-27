package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatChannel;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatSearchChannelByPageResult extends QChatGetByPageWithCursorResult implements Serializable {
    private final List<QChatChannel> channels;

    public QChatSearchChannelByPageResult(String str, List<QChatChannel> list) {
        super(str);
        this.channels = list;
    }

    public List<QChatChannel> getChannels() {
        return this.channels;
    }

    @Override // com.netease.nimlib.sdk.qchat.result.QChatGetByPageWithCursorResult, com.netease.nimlib.sdk.qchat.result.QChatGetByPageResult
    public String toString() {
        return "QChatSearchChannelByPageResult{hasMore=" + this.hasMore + ", nextTimeTag=" + this.nextTimeTag + ", cursor='" + this.cursor + "', channels=" + this.channels + '}';
    }

    public QChatSearchChannelByPageResult(boolean z, long j, String str, List<QChatChannel> list) {
        super(z, j, str);
        this.channels = list;
    }
}
