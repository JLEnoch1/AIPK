package com.netease.nimlib.sdk.v2.auth.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum V2NIMLoginClientChange {
    V2NIM_LOGIN_CLIENT_CHANGE_LIST(1),
    V2NIM_LOGIN_CLIENT_CHANGE_LOGIN(2),
    V2NIM_LOGIN_CLIENT_CHANGE_LOGOUT(3);

    private final int value;

    V2NIMLoginClientChange(int i) {
        this.value = i;
    }

    public static V2NIMLoginClientChange typeOfValue(int i) {
        for (V2NIMLoginClientChange v2NIMLoginClientChange : values()) {
            if (v2NIMLoginClientChange.getValue() == i) {
                return v2NIMLoginClientChange;
            }
        }
        return null;
    }

    public final int getValue() {
        return this.value;
    }
}
