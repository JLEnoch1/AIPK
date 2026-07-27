package com.netease.nimlib.sdk.qchat.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum QChatSystemMessageToType {
    SERVER(1),
    CHANNEL(2),
    SERVER_ACCIDS(3),
    CHANNEL_ACCIDS(4),
    ACCIDS(5);

    private int value;

    QChatSystemMessageToType(int i) {
        this.value = i;
    }

    public static QChatSystemMessageToType typeOfValue(int i) {
        for (QChatSystemMessageToType qChatSystemMessageToType : values()) {
            if (qChatSystemMessageToType.getValue() == i) {
                return qChatSystemMessageToType;
            }
        }
        return null;
    }

    public int getValue() {
        return this.value;
    }
}
