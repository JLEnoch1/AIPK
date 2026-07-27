package com.netease.nimlib.v2.i.a;

import com.netease.nimlib.sdk.msg.constant.MsgDirectionEnum;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.MessageKey;
import com.netease.nimlib.session.ac;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface a extends Serializable {
    String getAttachmentText();

    String getCallbackExtension();

    SessionTypeEnum getConversationTypeV1();

    long getCreateTime();

    MsgDirectionEnum getDirect();

    String getEnv();

    String getLocalExtensionStr();

    String getMessageClientId();

    long getMessageId();

    MessageKey getMessageKey();

    MsgTypeEnum getMessageTypeV1();

    String getPushContent(String str);

    long getQuickCommentUpdateTime();

    String getReceiverId();

    String getSenderId();

    String getServerIdString();

    long getServerIdV1();

    String getSessionId();

    MsgStatusEnum getStatus();

    String getText();

    ac getTimeConsumingStatistics();

    boolean isEnableUnreadCount();

    boolean isForcePush();

    boolean isInBlackList();

    boolean isPushEnabled();

    boolean isPushNickEnable();

    boolean needMsgAck();

    void setCallbackExtension(String str);

    void setInBlackList(boolean z);

    void setServerId(long j);

    void setStatus(MsgStatusEnum msgStatusEnum);

    void setTime(long j);

    void setTimeConsumingStatistics(ac acVar);

    void setYidunAntiSpamRes(String str);
}
