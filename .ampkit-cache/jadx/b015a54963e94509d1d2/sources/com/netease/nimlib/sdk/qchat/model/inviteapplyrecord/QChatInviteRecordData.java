package com.netease.nimlib.sdk.qchat.model.inviteapplyrecord;

import com.netease.nimlib.sdk.qchat.model.QChatInvitedUserInfo;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatInviteRecordData extends QChatInviteApplyRecordData {
    String getInvitePostscript();

    List<QChatInvitedUserInfo> getInvitedUsers();
}
