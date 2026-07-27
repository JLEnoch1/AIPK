package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelBlackWhiteType;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetExistingChannelBlackWhiteMembersParam {

    @NonNull
    private final List<String> accids;

    @NonNull
    private final Long channelId;

    @NonNull
    private final Long serverId;

    @NonNull
    private final QChatChannelBlackWhiteType type;

    public QChatGetExistingChannelBlackWhiteMembersParam(@NonNull Long l, @NonNull Long l2, @NonNull QChatChannelBlackWhiteType qChatChannelBlackWhiteType, @NonNull List<String> list) {
        this.serverId = l;
        this.channelId = l2;
        this.type = qChatChannelBlackWhiteType;
        this.accids = list;
    }

    @NonNull
    public List<String> getAccids() {
        return this.accids;
    }

    @NonNull
    public Long getChannelId() {
        return this.channelId;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }

    @NonNull
    public QChatChannelBlackWhiteType getType() {
        return this.type;
    }
}
