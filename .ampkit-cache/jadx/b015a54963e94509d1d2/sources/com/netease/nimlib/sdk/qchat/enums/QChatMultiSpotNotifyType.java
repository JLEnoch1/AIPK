package com.netease.nimlib.sdk.qchat.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum QChatMultiSpotNotifyType {
    QCHAT_IN((byte) 1),
    QCHAT_OUT((byte) 2);

    private byte value;

    QChatMultiSpotNotifyType(byte b2) {
        this.value = b2;
    }

    public static QChatMultiSpotNotifyType typeOfValue(int i) {
        for (QChatMultiSpotNotifyType qChatMultiSpotNotifyType : values()) {
            if (qChatMultiSpotNotifyType.getValue() == i) {
                return qChatMultiSpotNotifyType;
            }
        }
        return null;
    }

    public byte getValue() {
        return this.value;
    }
}
