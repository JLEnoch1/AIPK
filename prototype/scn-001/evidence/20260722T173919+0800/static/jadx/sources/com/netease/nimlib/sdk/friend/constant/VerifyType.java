package com.netease.nimlib.sdk.friend.constant;

/* JADX INFO: loaded from: classes4.dex */
public enum VerifyType {
    DIRECT_ADD((byte) 1),
    VERIFY_REQUEST((byte) 2);

    private byte value;

    VerifyType(byte b2) {
        this.value = b2;
    }

    public static VerifyType verifyTypeOfValue(byte b2) {
        for (VerifyType verifyType : values()) {
            if (verifyType.getValue() == b2) {
                return verifyType;
            }
        }
        return null;
    }

    public byte getValue() {
        return this.value;
    }
}
