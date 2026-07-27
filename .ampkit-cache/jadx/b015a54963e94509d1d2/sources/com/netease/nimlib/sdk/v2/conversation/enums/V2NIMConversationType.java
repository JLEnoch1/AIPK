package com.netease.nimlib.sdk.v2.conversation.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum V2NIMConversationType {
    V2NIM_CONVERSATION_TYPE_UNKNOWN(0),
    V2NIM_CONVERSATION_TYPE_P2P(1),
    V2NIM_CONVERSATION_TYPE_TEAM(2),
    V2NIM_CONVERSATION_TYPE_SUPER_TEAM(3);

    private int value;

    V2NIMConversationType(int i) {
        this.value = i;
    }

    public static V2NIMConversationType typeOfValue(int i) {
        for (V2NIMConversationType v2NIMConversationType : values()) {
            if (v2NIMConversationType.value == i) {
                return v2NIMConversationType;
            }
        }
        return V2NIM_CONVERSATION_TYPE_UNKNOWN;
    }

    public int getValue() {
        return this.value;
    }
}
