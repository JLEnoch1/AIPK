package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.log.c.b.a;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelMode;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelSyncMode;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelType;
import com.netease.nimlib.sdk.qchat.enums.QChatVisitorMode;
import com.netease.nimlib.sdk.qchat.model.QChatAntiSpamConfig;

/* JADX INFO: loaded from: classes4.dex */
public class QChatCreateChannelParam extends QChatAntiSpamConfigParam {
    private static final String TAG = "QChatCreateChannelParam";
    private Long categoryId;
    private String custom;

    @NonNull
    private final String name;

    @NonNull
    private final Long serverId;
    private QChatChannelSyncMode syncMode;
    private String topic;

    @NonNull
    private final Integer type;
    private QChatChannelMode viewMode;
    private QChatVisitorMode visitorMode;

    public QChatCreateChannelParam(long j, @NonNull String str, @NonNull QChatChannelType qChatChannelType) {
        if (qChatChannelType == null) {
            a.f(TAG, String.format("QChatCreateChannelParam QChatChannelType is %s", qChatChannelType));
        }
        this.serverId = Long.valueOf(j);
        this.name = str;
        this.type = Integer.valueOf(qChatChannelType.getValue());
    }

    @Override // com.netease.nimlib.sdk.qchat.param.QChatAntiSpamConfigParam
    public /* bridge */ /* synthetic */ QChatAntiSpamConfig getAntiSpamConfig() {
        return super.getAntiSpamConfig();
    }

    public Long getCategoryId() {
        return this.categoryId;
    }

    public String getCustom() {
        return this.custom;
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }

    public QChatChannelSyncMode getSyncMode() {
        return this.syncMode;
    }

    public String getTopic() {
        return this.topic;
    }

    @NonNull
    public Integer getType() {
        return this.type;
    }

    public QChatChannelMode getViewMode() {
        return this.viewMode;
    }

    public QChatVisitorMode getVisitorMode() {
        return this.visitorMode;
    }

    @Override // com.netease.nimlib.sdk.qchat.param.QChatAntiSpamConfigParam
    public /* bridge */ /* synthetic */ void setAntiSpamConfig(QChatAntiSpamConfig qChatAntiSpamConfig) {
        super.setAntiSpamConfig(qChatAntiSpamConfig);
    }

    public void setCategoryId(Long l) {
        this.categoryId = l;
    }

    public void setCustom(String str) {
        this.custom = str;
    }

    public void setSyncMode(QChatChannelSyncMode qChatChannelSyncMode) {
        this.syncMode = qChatChannelSyncMode;
    }

    public void setTopic(String str) {
        this.topic = str;
    }

    public void setViewMode(QChatChannelMode qChatChannelMode) {
        this.viewMode = qChatChannelMode;
    }

    public void setVisitorMode(QChatVisitorMode qChatVisitorMode) {
        this.visitorMode = qChatVisitorMode;
    }

    private QChatCreateChannelParam(long j, @NonNull String str, int i) {
        this.serverId = Long.valueOf(j);
        this.name = str;
        this.type = Integer.valueOf(i);
    }
}
