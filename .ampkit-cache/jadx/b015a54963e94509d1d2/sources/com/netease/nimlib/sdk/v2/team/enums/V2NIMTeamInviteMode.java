package com.netease.nimlib.sdk.v2.team.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum V2NIMTeamInviteMode {
    V2NIM_TEAM_INVITE_MODE_MANAGER(0),
    V2NIM_TEAM_INVITE_MODE_ALL(1);

    private int value;

    V2NIMTeamInviteMode(int i) {
        this.value = i;
    }

    public static V2NIMTeamInviteMode typeOfValue(int i) {
        for (V2NIMTeamInviteMode v2NIMTeamInviteMode : values()) {
            if (v2NIMTeamInviteMode.value == i) {
                return v2NIMTeamInviteMode;
            }
        }
        return null;
    }

    public int getValue() {
        return this.value;
    }
}
