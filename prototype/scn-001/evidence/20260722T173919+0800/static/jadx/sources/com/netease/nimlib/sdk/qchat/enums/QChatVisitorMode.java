package com.netease.nimlib.sdk.qchat.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum QChatVisitorMode {
    VISIBLE(0),
    INVISIBLE(1),
    FOLLOW(2);

    private final int value;

    QChatVisitorMode(int i) {
        this.value = i;
    }

    public static QChatVisitorMode typeOfValue(int i) {
        for (QChatVisitorMode qChatVisitorMode : values()) {
            if (qChatVisitorMode.getValue() == i) {
                return qChatVisitorMode;
            }
        }
        return FOLLOW;
    }

    public int getValue() {
        return this.value;
    }
}
