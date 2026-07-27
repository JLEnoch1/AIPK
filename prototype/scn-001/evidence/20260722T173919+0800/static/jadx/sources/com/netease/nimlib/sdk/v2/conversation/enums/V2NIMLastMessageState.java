package com.netease.nimlib.sdk.v2.conversation.enums;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public enum V2NIMLastMessageState {
    V2NIM_MESSAGE_STATE_DEFAULT(0),
    V2NIM_MESSAGE_STATE_REVOKED(1),
    V2NIM_LAST_MESSAGE_STATE_CLIENT_FILL(2);

    private final int value;

    V2NIMLastMessageState(int i) {
        this.value = i;
    }

    @NonNull
    public static V2NIMLastMessageState typeOfValue(int i) {
        for (V2NIMLastMessageState v2NIMLastMessageState : values()) {
            if (v2NIMLastMessageState.value == i) {
                return v2NIMLastMessageState;
            }
        }
        return V2NIM_MESSAGE_STATE_DEFAULT;
    }

    public int getValue() {
        return this.value;
    }
}
