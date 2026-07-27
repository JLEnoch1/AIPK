package com.netease.nimlib.sdk.qchat.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum QChatInviteApplyRecordStatus {
    INITIAL(0),
    ACCEPT(1),
    REJECT(2),
    ACCEPT_BY_OTHER(3),
    REJECT_BY_OTHER(4),
    AUTO_JOIN(5),
    EXPIRED(6);

    private int value;

    QChatInviteApplyRecordStatus(int i) {
        this.value = i;
    }

    public static QChatInviteApplyRecordStatus typeOfValue(int i) {
        for (QChatInviteApplyRecordStatus qChatInviteApplyRecordStatus : values()) {
            if (qChatInviteApplyRecordStatus.getValue() == i) {
                return qChatInviteApplyRecordStatus;
            }
        }
        return null;
    }

    public int getValue() {
        return this.value;
    }
}
