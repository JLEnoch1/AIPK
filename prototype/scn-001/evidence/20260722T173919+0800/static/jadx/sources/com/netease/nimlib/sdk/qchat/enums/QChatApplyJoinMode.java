package com.netease.nimlib.sdk.qchat.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum QChatApplyJoinMode {
    AGREE_NEED_NOT(0),
    AGREE_NEED(1);

    private final int value;

    QChatApplyJoinMode(int i) {
        this.value = i;
    }

    public static QChatApplyJoinMode typeOfValue(int i) {
        for (QChatApplyJoinMode qChatApplyJoinMode : values()) {
            if (qChatApplyJoinMode.getValue() == i) {
                return qChatApplyJoinMode;
            }
        }
        return null;
    }

    public int getValue() {
        return this.value;
    }
}
