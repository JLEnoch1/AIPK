package com.netease.nimlib.sdk.qchat.event;

import com.netease.nimlib.sdk.qchat.model.QChatUnreadInfo;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatUnreadInfoChangedEvent {
    List<QChatUnreadInfo> getLastUnreadInfos();

    List<QChatUnreadInfo> getUnreadInfos();
}
