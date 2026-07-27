package com.netease.nimlib.sdk.qchat.enums;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public enum QChatRoleOption {
    ALLOW(1),
    DENY(-1),
    INHERIT(0);

    private int value;

    QChatRoleOption(int i) {
        this.value = i;
    }

    public static QChatRoleOption typeOfName(String str) {
        for (QChatRoleOption qChatRoleOption : values()) {
            if (TextUtils.equals(qChatRoleOption.name(), str)) {
                return qChatRoleOption;
            }
        }
        return null;
    }

    public static QChatRoleOption typeOfValue(int i) {
        for (QChatRoleOption qChatRoleOption : values()) {
            if (qChatRoleOption.getValue() == i) {
                return qChatRoleOption;
            }
        }
        return null;
    }

    public int getValue() {
        return this.value;
    }
}
