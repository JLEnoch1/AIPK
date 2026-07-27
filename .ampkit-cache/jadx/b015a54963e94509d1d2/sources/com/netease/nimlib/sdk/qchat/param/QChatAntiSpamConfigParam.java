package com.netease.nimlib.sdk.qchat.param;

import com.netease.nimlib.sdk.qchat.model.QChatAntiSpamConfig;

/* JADX INFO: loaded from: classes4.dex */
abstract class QChatAntiSpamConfigParam {
    private QChatAntiSpamConfig antiSpamConfig;

    QChatAntiSpamConfigParam() {
    }

    public QChatAntiSpamConfig getAntiSpamConfig() {
        return this.antiSpamConfig;
    }

    public void setAntiSpamConfig(QChatAntiSpamConfig qChatAntiSpamConfig) {
        this.antiSpamConfig = qChatAntiSpamConfig;
    }
}
