package com.netease.nimlib.sdk.qchat.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum QChatKickOutReason {
    UNKNOWN(-1),
    KICK_BY_SAME_PLATFORM(1),
    KICK_BY_SERVER(2),
    KICK_BY_OTHER_PLATFORM(3);

    private int value;

    QChatKickOutReason(int i) {
        this.value = i;
    }

    public static QChatKickOutReason typeOfValue(int i) {
        for (QChatKickOutReason qChatKickOutReason : values()) {
            if (qChatKickOutReason.getValue() == i) {
                return qChatKickOutReason;
            }
        }
        return UNKNOWN;
    }

    public int getValue() {
        return this.value;
    }
}
