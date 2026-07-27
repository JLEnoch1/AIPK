package com.netease.nimlib.sdk.qchat.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum QChatInOutType {
    IN(1),
    OUT(2);

    private final int value;

    QChatInOutType(int i) {
        this.value = i;
    }

    public static QChatInOutType typeOfValue(int i) {
        for (QChatInOutType qChatInOutType : values()) {
            if (qChatInOutType.getValue() == i) {
                return qChatInOutType;
            }
        }
        return null;
    }

    public int getValue() {
        return this.value;
    }
}
