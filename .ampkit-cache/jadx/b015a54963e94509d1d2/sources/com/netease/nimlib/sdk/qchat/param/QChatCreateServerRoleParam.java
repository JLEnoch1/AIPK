package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleType;
import com.netease.nimlib.sdk.qchat.model.QChatAntiSpamConfig;

/* JADX INFO: loaded from: classes4.dex */
public class QChatCreateServerRoleParam extends QChatAntiSpamConfigParam {
    private String extension;
    private String icon;

    @NonNull
    private final String name;
    private Long priority;

    @NonNull
    private final Long serverId;

    @NonNull
    private final QChatRoleType type;

    public QChatCreateServerRoleParam(long j, @NonNull String str, @NonNull QChatRoleType qChatRoleType) {
        this.serverId = Long.valueOf(j);
        this.name = str;
        this.type = qChatRoleType;
    }

    @Override // com.netease.nimlib.sdk.qchat.param.QChatAntiSpamConfigParam
    public /* bridge */ /* synthetic */ QChatAntiSpamConfig getAntiSpamConfig() {
        return super.getAntiSpamConfig();
    }

    public String getExtension() {
        return this.extension;
    }

    public String getIcon() {
        return this.icon;
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    public Long getPriority() {
        return this.priority;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }

    @NonNull
    public QChatRoleType getType() {
        return this.type;
    }

    @Override // com.netease.nimlib.sdk.qchat.param.QChatAntiSpamConfigParam
    public /* bridge */ /* synthetic */ void setAntiSpamConfig(QChatAntiSpamConfig qChatAntiSpamConfig) {
        super.setAntiSpamConfig(qChatAntiSpamConfig);
    }

    public void setExtension(String str) {
        this.extension = str;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setPriority(Long l) {
        this.priority = l;
    }
}
