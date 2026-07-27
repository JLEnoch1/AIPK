package com.netease.nimlib.push.packet.symmetry;

/* JADX INFO: loaded from: classes4.dex */
public enum SymmetryType {
    RC4(1),
    AES(2),
    SM4(4);

    private int value;

    SymmetryType(int i) {
        this.value = i;
    }

    public static SymmetryType value(int i) {
        for (SymmetryType symmetryType : values()) {
            if (symmetryType.value == i) {
                return symmetryType;
            }
        }
        return RC4;
    }

    public int getValue() {
        return this.value;
    }
}
