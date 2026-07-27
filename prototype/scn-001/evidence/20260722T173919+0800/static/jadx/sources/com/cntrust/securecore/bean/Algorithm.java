package com.cntrust.securecore.bean;

import defpackage.ko4;

/* JADX INFO: loaded from: classes3.dex */
public enum Algorithm {
    Unknown(0),
    SGD_SM4(1024),
    SGD_SM4_ECB(1025),
    SGD_SM4_CBC(SGD_SM4_CBC_ID),
    SGD_SM4_CFB(SGD_SM4_CFB_ID),
    SGD_SM4_OFB(SGD_SM4_OFB_ID),
    SGD_SM4_MAC(1040),
    SGD_SM1(256),
    SGD_SM1_ECB(257),
    SGD_SM1_CBC(258),
    SGD_SM1_CFB(260),
    SGD_SM1_OFB(264),
    SGD_SM1_MAC(272),
    SGD_SM2(SGD_SM2_ID),
    SGD_SM2_1(SGD_SM2_1_ID),
    SGD_SM2_2(SGD_SM2_2_ID),
    SGD_SM2_3(SGD_SM2_3_ID),
    SGD_SM3(1),
    SGD_SM3_SM3(131585);

    public static final byte ECC_COORDINATE_PREFIX = 4;
    public static final int MAX_IV_LENGTH = 16;
    public static final int MIN_SM2_CIPHER_BLOB_LENGTH = 97;
    public static final int SGD_SM1_CBC_ID = 258;
    public static final int SGD_SM1_CFB_ID = 260;
    public static final int SGD_SM1_ECB_ID = 267;
    public static final int SGD_SM1_ID = 256;
    public static final int SGD_SM1_MAC_ID = 272;
    public static final int SGD_SM1_OFB_ID = 264;
    public static final int SGD_SM2_1_ID = 131584;
    public static final int SGD_SM2_2_ID = 132096;
    public static final int SGD_SM2_3_ID = 133120;
    public static final int SGD_SM2_ID = 131328;
    public static final int SGD_SM3_ID = 1;
    public static final int SGD_SM4_CBC_ID = 1026;
    public static final int SGD_SM4_CFB_ID = 1028;
    public static final int SGD_SM4_ECB_ID = 1025;
    public static final int SGD_SM4_ID = 1024;
    public static final int SGD_SM4_MAC_ID = 1040;
    public static final int SGD_SM4_OFB_ID = 1032;
    public static final int SM2_ENCRYPTED_SM4_KEY_LENGTH = 113;
    public static final int SM2_PRI_KEY_LENGTH = 32;
    public static final int SM2_PUB_KEY_LENGTH = 64;
    public static final int SM2_PUB_KEY_LENGTH_HALF = 32;
    public static final int SM2_PUB_KEY_LENGTH_WITH_PREFIX = 65;
    public static final int SM2_SIGN_RESULT_LENGTH = 64;
    public static final int SM2_SIGN_RESULT_LENGTH_HALF = 32;
    public static final int SM3_HASH_LENGTH = 32;
    public static final int SM4_BLOCK_LENGTH = 16;
    public static final int SM4_KEY_LENGTH = 16;
    private int mValue;

    Algorithm(int i) {
        this.mValue = i;
    }

    public static Algorithm get(int i) {
        switch (i) {
            case 1:
                return SGD_SM3;
            case 1024:
                return SGD_SM4;
            case 1025:
                return SGD_SM4_ECB;
            case SGD_SM4_CBC_ID:
                return SGD_SM4_CBC;
            case SGD_SM4_CFB_ID:
                return SGD_SM4_CFB;
            case SGD_SM4_OFB_ID:
                return SGD_SM4_OFB;
            case 1040:
                return SGD_SM4_MAC;
            case SGD_SM2_ID:
                return SGD_SM2;
            case SGD_SM2_1_ID:
                return SGD_SM2_1;
            case SGD_SM2_2_ID:
                return SGD_SM2_2;
            case SGD_SM2_3_ID:
                return SGD_SM2_3;
            default:
                return Unknown;
        }
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder sbA = ko4.a("0x");
        sbA.append(Integer.toHexString(this.mValue));
        return sbA.toString();
    }

    public final int value() {
        return this.mValue;
    }
}
