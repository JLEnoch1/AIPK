package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.model.QChatMessageRefer;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetMessageHistoryByIdsParam {

    @NonNull
    private final Long channelId;

    @NonNull
    private final List<QChatMessageRefer> messageReferList;

    @NonNull
    private final Long serverId;

    public QChatGetMessageHistoryByIdsParam(long j, long j2, @NonNull List<QChatMessageRefer> list) {
        this.serverId = Long.valueOf(j);
        this.channelId = Long.valueOf(j2);
        this.messageReferList = list;
    }

    @NonNull
    public Long getChannelId() {
        return this.channelId;
    }

    @NonNull
    public List<QChatMessageRefer> getMessageReferList() {
        return this.messageReferList;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }
}
