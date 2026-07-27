package com.netease.nimlib.sdk.v2.chatroom.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum V2NIMChatroomQueueLevelMode {
    V2NIM_CHATROOM_QUEUE_LEVEL_MODE_ANY(0),
    V2NIM_CHATROOM_QUEUE_LEVEL_MODE_MANAGER(1);

    private int value;

    V2NIMChatroomQueueLevelMode(int i) {
        this.value = i;
    }

    public static V2NIMChatroomQueueLevelMode typeOfValue(int i) {
        for (V2NIMChatroomQueueLevelMode v2NIMChatroomQueueLevelMode : values()) {
            if (v2NIMChatroomQueueLevelMode.value == i) {
                return v2NIMChatroomQueueLevelMode;
            }
        }
        return null;
    }

    public final int getValue() {
        return this.value;
    }
}
