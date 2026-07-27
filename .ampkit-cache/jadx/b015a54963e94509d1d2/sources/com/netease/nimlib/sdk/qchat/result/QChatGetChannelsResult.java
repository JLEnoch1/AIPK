package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatChannel;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetChannelsResult implements Serializable {
    private final List<QChatChannel> channels;

    public QChatGetChannelsResult(List<QChatChannel> list) {
        this.channels = list;
    }

    public List<QChatChannel> getChannels() {
        return this.channels;
    }

    public String toString() {
        return "QChatGetChannelsResult{channels=" + this.channels + '}';
    }
}
