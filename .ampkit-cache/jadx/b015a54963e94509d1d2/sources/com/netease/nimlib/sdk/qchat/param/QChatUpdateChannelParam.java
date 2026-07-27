package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelMode;
import com.netease.nimlib.sdk.qchat.enums.QChatVisitorMode;
import com.netease.nimlib.sdk.qchat.model.QChatAntiSpamConfig;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateChannelParam extends QChatAntiSpamConfigParam {

    @NonNull
    private final Long channelId;
    private String custom;
    private String name;
    private String topic;
    private QChatChannelMode viewMode;
    private QChatVisitorMode visitorMode;

    public QChatUpdateChannelParam(long j) {
        this.channelId = Long.valueOf(j);
    }

    @Override // com.netease.nimlib.sdk.qchat.param.QChatAntiSpamConfigParam
    public /* bridge */ /* synthetic */ QChatAntiSpamConfig getAntiSpamConfig() {
        return super.getAntiSpamConfig();
    }

    @NonNull
    public Long getChannelId() {
        return this.channelId;
    }

    public String getCustom() {
        return this.custom;
    }

    public String getName() {
        return this.name;
    }

    public String getTopic() {
        return this.topic;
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

    public void setCustom(String str) {
        this.custom = str;
    }

    public void setName(String str) {
        this.name = str;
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
}
