package com.netease.nimlib.sdk.qchat.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum QChatChannelSearchSortEnum {
    ReorderWeight(0),
    CreateTime(1);

    private final int value;

    QChatChannelSearchSortEnum(int i) {
        this.value = i;
    }

    public static QChatChannelSearchSortEnum typeOfValue(int i) {
        for (QChatChannelSearchSortEnum qChatChannelSearchSortEnum : values()) {
            if (qChatChannelSearchSortEnum.getValue() == i) {
                return qChatChannelSearchSortEnum;
            }
        }
        return null;
    }

    public int getValue() {
        return this.value;
    }
}
