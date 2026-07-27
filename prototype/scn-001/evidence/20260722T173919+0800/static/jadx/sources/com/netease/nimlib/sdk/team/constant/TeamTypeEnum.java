package com.netease.nimlib.sdk.team.constant;

/* JADX INFO: loaded from: classes4.dex */
public enum TeamTypeEnum {
    Normal(0),
    Advanced(1);

    private int value;

    TeamTypeEnum(int i) {
        this.value = i;
    }

    public static TeamTypeEnum typeOfValue(int i) {
        for (TeamTypeEnum teamTypeEnum : values()) {
            if (teamTypeEnum.value == i) {
                return teamTypeEnum;
            }
        }
        return Normal;
    }

    public int getValue() {
        return this.value;
    }
}
