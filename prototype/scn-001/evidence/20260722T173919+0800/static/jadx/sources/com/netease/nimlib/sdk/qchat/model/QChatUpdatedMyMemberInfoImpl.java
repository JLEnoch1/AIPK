package com.netease.nimlib.sdk.qchat.model;

import androidx.annotation.Nullable;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdatedMyMemberInfo;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdatedMyMemberInfoImpl implements QChatUpdatedMyMemberInfo {
    private final String avatar;
    private final boolean avatarChanged;
    private final String nick;
    private final boolean nickChanged;
    private final long serverId;

    public QChatUpdatedMyMemberInfoImpl(long j, String str, boolean z, String str2, boolean z2) {
        this.serverId = j;
        this.nick = str;
        this.nickChanged = z;
        this.avatar = str2;
        this.avatarChanged = z2;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdatedMyMemberInfo
    @Nullable
    public String getAvatar() {
        return this.avatar;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdatedMyMemberInfo
    @Nullable
    public String getNick() {
        return this.nick;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdatedMyMemberInfo
    public long getServerId() {
        return this.serverId;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdatedMyMemberInfo
    @Nullable
    public boolean isAvatarChanged() {
        return this.avatarChanged;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdatedMyMemberInfo
    @Nullable
    public boolean isNickChanged() {
        return this.nickChanged;
    }

    public String toString() {
        return "QChatUpdatedMyMemberInfoImpl{serverId=" + this.serverId + ", nick='" + this.nick + "', nickChanged=" + this.nickChanged + ", avatar='" + this.avatar + "', avatarChanged=" + this.avatarChanged + '}';
    }
}
