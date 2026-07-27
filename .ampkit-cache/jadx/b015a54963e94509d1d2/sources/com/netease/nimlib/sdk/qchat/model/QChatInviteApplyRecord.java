package com.netease.nimlib.sdk.qchat.model;

import com.netease.nimlib.sdk.qchat.enums.QChatInviteApplyRecordStatus;
import com.netease.nimlib.sdk.qchat.enums.QChatInviteApplyRecordType;
import com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatInviteApplyRecordData;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatInviteApplyRecord extends Serializable {
    String getAccid();

    long getCreateTime();

    QChatInviteApplyRecordData getData();

    long getExpireTime();

    long getRecordId();

    long getRequestId();

    long getServerId();

    QChatInviteApplyRecordStatus getStatus();

    QChatInviteApplyRecordType getType();

    long getUpdateTime();
}
