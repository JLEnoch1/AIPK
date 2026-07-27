package com.netease.nimlib.sdk.v2.chatroom.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum V2NIMChatroomMemberRole {
    V2NIM_CHATROOM_MEMBER_ROLE_NORMAL(0),
    V2NIM_CHATROOM_MEMBER_ROLE_CREATOR(1),
    V2NIM_CHATROOM_MEMBER_ROLE_MANAGER(2),
    V2NIM_CHATROOM_MEMBER_ROLE_NORMAL_GUEST(3),
    V2NIM_CHATROOM_MEMBER_ROLE_ANONYMOUS_GUEST(4),
    V2NIM_CHATROOM_MEMBER_ROLE_VIRTUAL(5);

    private int value;

    V2NIMChatroomMemberRole(int i) {
        this.value = i;
    }

    public static V2NIMChatroomMemberRole typeOfValue(int i) {
        for (V2NIMChatroomMemberRole v2NIMChatroomMemberRole : values()) {
            if (v2NIMChatroomMemberRole.value == i) {
                return v2NIMChatroomMemberRole;
            }
        }
        return null;
    }

    public final int getValue() {
        return this.value;
    }
}
