package com.cntrust.securecore.bean;

/* JADX INFO: loaded from: classes3.dex */
public enum ContainerType {
    NoKey(0),
    RSA(1),
    SM2_COOP(2),
    SM2_LOCAL(3);

    private int mType;

    ContainerType(int i) {
        this.mType = i;
    }

    public static ContainerType get(int i) {
        return i != 1 ? i != 2 ? i != 3 ? NoKey : SM2_LOCAL : SM2_COOP : RSA;
    }

    public final int value() {
        return this.mType;
    }
}
