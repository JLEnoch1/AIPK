package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.model.QChatChannelIdInfo;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetUserChannelPushConfigsParam {

    @NonNull
    private final List<QChatChannelIdInfo> channelIdInfos;

    public QChatGetUserChannelPushConfigsParam(@NonNull List<QChatChannelIdInfo> list) {
        this.channelIdInfos = list;
    }

    @NonNull
    public List<QChatChannelIdInfo> getChannelIdInfos() {
        return this.channelIdInfos;
    }
}
