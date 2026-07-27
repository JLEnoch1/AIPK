package com.netease.nimlib.sdk.qchat.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum QChatInviteApplyRecordType {
    APPLY(1),
    INVITE(2),
    BE_INVITED(3),
    GENERATE_INVITE_CODE(4),
    JOIN_BY_INVITE_CODE(5);

    private int value;

    QChatInviteApplyRecordType(int i) {
        this.value = i;
    }

    public static QChatInviteApplyRecordType typeOfValue(int i) {
        for (QChatInviteApplyRecordType qChatInviteApplyRecordType : values()) {
            if (qChatInviteApplyRecordType.getValue() == i) {
                return qChatInviteApplyRecordType;
            }
        }
        return null;
    }

    public int getValue() {
        return this.value;
    }
}
