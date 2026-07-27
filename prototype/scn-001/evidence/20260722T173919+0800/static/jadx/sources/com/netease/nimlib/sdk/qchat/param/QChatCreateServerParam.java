package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.sdk.qchat.enums.QChatApplyJoinMode;
import com.netease.nimlib.sdk.qchat.enums.QChatInviteMode;
import com.netease.nimlib.sdk.qchat.model.QChatAntiSpamConfig;

/* JADX INFO: loaded from: classes4.dex */
public class QChatCreateServerParam extends QChatAntiSpamConfigParam {
    private String custom;
    private String icon;

    @NonNull
    private final String name;

    @Nullable
    private Integer searchType;

    @NonNull
    private QChatInviteMode inviteMode = QChatInviteMode.AGREE_NEED;

    @NonNull
    private QChatApplyJoinMode applyJoinMode = QChatApplyJoinMode.AGREE_NEED_NOT;
    private boolean searchEnable = true;

    public QChatCreateServerParam(@NonNull String str) {
        this.name = str;
    }

    @Override // com.netease.nimlib.sdk.qchat.param.QChatAntiSpamConfigParam
    public /* bridge */ /* synthetic */ QChatAntiSpamConfig getAntiSpamConfig() {
        return super.getAntiSpamConfig();
    }

    @NonNull
    public QChatApplyJoinMode getApplyJoinMode() {
        return this.applyJoinMode;
    }

    public String getCustom() {
        return this.custom;
    }

    public String getIcon() {
        return this.icon;
    }

    @NonNull
    public QChatInviteMode getInviteMode() {
        return this.inviteMode;
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    public boolean getSearchEnable() {
        return this.searchEnable;
    }

    @Nullable
    public Integer getSearchType() {
        return this.searchType;
    }

    @Override // com.netease.nimlib.sdk.qchat.param.QChatAntiSpamConfigParam
    public /* bridge */ /* synthetic */ void setAntiSpamConfig(QChatAntiSpamConfig qChatAntiSpamConfig) {
        super.setAntiSpamConfig(qChatAntiSpamConfig);
    }

    public void setApplyJoinMode(@NonNull QChatApplyJoinMode qChatApplyJoinMode) {
        this.applyJoinMode = qChatApplyJoinMode;
    }

    public void setCustom(String str) {
        this.custom = str;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setInviteMode(@NonNull QChatInviteMode qChatInviteMode) {
        this.inviteMode = qChatInviteMode;
    }

    public void setSearchEnable(boolean z) {
        this.searchEnable = z;
    }

    public void setSearchType(@Nullable Integer num) {
        this.searchType = num;
    }
}
