package com.netease.nimlib.sdk.v2.auth.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum V2NIMDataSyncLevel {
    V2NIM_DATA_SYNC_TYPE_LEVEL_FULL(0),
    V2NIM_DATA_SYNC_TYPE_LEVEL_BASIC(1);

    private final int value;

    V2NIMDataSyncLevel(int i) {
        this.value = i;
    }

    public static V2NIMDataSyncLevel typeOfValue(int i) {
        for (V2NIMDataSyncLevel v2NIMDataSyncLevel : values()) {
            if (v2NIMDataSyncLevel.getValue() == i) {
                return v2NIMDataSyncLevel;
            }
        }
        return null;
    }

    public final int getValue() {
        return this.value;
    }
}
