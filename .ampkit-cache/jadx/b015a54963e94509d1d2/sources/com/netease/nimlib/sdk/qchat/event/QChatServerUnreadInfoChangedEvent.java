package com.netease.nimlib.sdk.qchat.event;

import com.netease.nimlib.sdk.qchat.model.QChatServerUnreadInfo;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatServerUnreadInfoChangedEvent {
    List<QChatServerUnreadInfo> getServerUnreadInfos();
}
