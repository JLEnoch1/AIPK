package com.netease.nimlib.sdk.qchat.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum QChatSearchServerTypeEnum {
    undefined(-1),
    Square(1),
    Personal(2);

    private final int value;

    QChatSearchServerTypeEnum(int i) {
        this.value = i;
    }

    public static QChatSearchServerTypeEnum typeOfValue(int i) {
        for (QChatSearchServerTypeEnum qChatSearchServerTypeEnum : values()) {
            if (qChatSearchServerTypeEnum.getValue() == i) {
                return qChatSearchServerTypeEnum;
            }
        }
        return undefined;
    }

    public int getValue() {
        return this.value;
    }
}
