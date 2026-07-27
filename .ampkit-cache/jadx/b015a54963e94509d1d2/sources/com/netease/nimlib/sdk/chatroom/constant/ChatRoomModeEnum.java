package com.netease.nimlib.sdk.chatroom.constant;

/* JADX INFO: loaded from: classes4.dex */
public enum ChatRoomModeEnum {
    ALL(0),
    DEPENDENT(1),
    INDEPENDENT(2);

    private int value;

    ChatRoomModeEnum(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
