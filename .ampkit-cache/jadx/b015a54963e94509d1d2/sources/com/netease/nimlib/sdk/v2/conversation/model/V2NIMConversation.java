package com.netease.nimlib.sdk.v2.conversation.model;

import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface V2NIMConversation extends Serializable {
    String getAvatar();

    String getConversationId();

    long getCreateTime();

    List<String> getGroupIds();

    V2NIMLastMessage getLastMessage();

    String getLocalExtension();

    String getName();

    String getServerExtension();

    long getSortOrder();

    V2NIMConversationType getType();

    int getUnreadCount();

    long getUpdateTime();

    boolean isMute();

    boolean isStickTop();
}
