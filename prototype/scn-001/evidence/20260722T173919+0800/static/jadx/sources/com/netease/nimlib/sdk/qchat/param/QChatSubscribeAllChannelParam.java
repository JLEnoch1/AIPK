package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatSubscribeAllChannelParam {
    private static final String TAG = "QChatSubscribeAllChannelParam";

    @NonNull
    private final List<Long> serverIds;

    @NonNull
    private final QChatSubscribeType type;

    public QChatSubscribeAllChannelParam(@NonNull QChatSubscribeType qChatSubscribeType, @NonNull List<Long> list) {
        this.type = qChatSubscribeType;
        this.serverIds = new ArrayList(list);
    }

    @NonNull
    public List<Long> getServerIds() {
        return this.serverIds;
    }

    @NonNull
    public QChatSubscribeType getType() {
        return this.type;
    }

    public boolean isValid() {
        List<Long> list;
        QChatSubscribeType qChatSubscribeType = this.type;
        return (qChatSubscribeType == null || qChatSubscribeType.getValue() < QChatSubscribeType.CHANNEL_MSG.getValue() || this.type.getValue() > QChatSubscribeType.CHANNEL_MSG_UNREAD_STATUS.getValue() || (list = this.serverIds) == null || list.size() == 0) ? false : true;
    }
}
