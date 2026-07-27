package com.netease.nimlib.sdk.v2.chatroom.attachment;

import com.netease.nimlib.sdk.v2.chatroom.enums.V2NIMChatroomQueueChangeType;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface V2NIMChatroomQueueNotificationAttachment extends V2NIMChatroomNotificationAttachment {
    List<Map<String, String>> getKeyValues();

    V2NIMChatroomQueueChangeType getQueueChangeType();
}
