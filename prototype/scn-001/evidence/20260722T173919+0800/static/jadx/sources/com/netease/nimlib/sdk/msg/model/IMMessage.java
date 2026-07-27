package com.netease.nimlib.sdk.msg.model;

import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.v2.i.a.a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface IMMessage extends NIMMessage, a {
    Serializable getRealMsgObj();

    MessageRobotInfo getRobotInfo();

    @Override // com.netease.nimlib.v2.i.a.a
    String getSessionId();

    SessionTypeEnum getSessionType();

    void setRobotInfo(MessageRobotInfo messageRobotInfo);
}
