package com.netease.nimlib.sdk.qchat.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum QChatRoleType {
    EVERYONE(1),
    CUSTOM(2);

    private int value;

    QChatRoleType(int i) {
        this.value = i;
    }

    public static QChatRoleType typeOfValue(int i) {
        for (QChatRoleType qChatRoleType : values()) {
            if (qChatRoleType.getValue() == i) {
                return qChatRoleType;
            }
        }
        return null;
    }

    public int getValue() {
        return this.value;
    }
}
