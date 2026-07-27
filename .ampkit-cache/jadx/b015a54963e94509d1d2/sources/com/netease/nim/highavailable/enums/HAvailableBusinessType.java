package com.netease.nim.highavailable.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum HAvailableBusinessType {
    BIZ_LBS(0),
    BIZ_FCS(1);

    private int value;

    HAvailableBusinessType(int i) {
        this.value = i;
    }

    public static HAvailableBusinessType typeOfValue(int i) {
        for (HAvailableBusinessType hAvailableBusinessType : values()) {
            if (hAvailableBusinessType.getValue() == i) {
                return hAvailableBusinessType;
            }
        }
        return null;
    }

    public int getValue() {
        return this.value;
    }
}
