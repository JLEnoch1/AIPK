package com.netease.nimlib.sdk.qchat.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum QChatDimension {
    CHANNEL(1),
    SERVER(2),
    CHANNEL_CATEGORY(3);

    private int value;

    QChatDimension(int i) {
        this.value = i;
    }

    public static QChatDimension typeOfValue(int i) {
        for (QChatDimension qChatDimension : values()) {
            if (qChatDimension.getValue() == i) {
                return qChatDimension;
            }
        }
        return null;
    }

    public int getValue() {
        return this.value;
    }
}
