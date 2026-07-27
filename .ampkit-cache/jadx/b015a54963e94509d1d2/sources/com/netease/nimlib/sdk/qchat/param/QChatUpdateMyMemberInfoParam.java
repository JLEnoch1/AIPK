package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.model.QChatAntiSpamConfig;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateMyMemberInfoParam extends QChatAntiSpamConfigParam {
    private String avatar;
    private String custom;
    private String nick;

    @NonNull
    private final Long serverId;

    public QChatUpdateMyMemberInfoParam(long j) {
        this.serverId = Long.valueOf(j);
    }

    @Override // com.netease.nimlib.sdk.qchat.param.QChatAntiSpamConfigParam
    public /* bridge */ /* synthetic */ QChatAntiSpamConfig getAntiSpamConfig() {
        return super.getAntiSpamConfig();
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getCustom() {
        return this.custom;
    }

    public String getNick() {
        return this.nick;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }

    @Override // com.netease.nimlib.sdk.qchat.param.QChatAntiSpamConfigParam
    public /* bridge */ /* synthetic */ void setAntiSpamConfig(QChatAntiSpamConfig qChatAntiSpamConfig) {
        super.setAntiSpamConfig(qChatAntiSpamConfig);
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setCustom(String str) {
        this.custom = str;
    }

    public void setNick(String str) {
        this.nick = str;
    }
}
