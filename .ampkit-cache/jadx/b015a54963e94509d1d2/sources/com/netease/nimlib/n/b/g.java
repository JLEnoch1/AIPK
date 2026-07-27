package com.netease.nimlib.n.b;

/* JADX INFO: loaded from: classes4.dex */
public enum g {
    UNKNOWN(0),
    LBS(1),
    FCS(2),
    NOS(3),
    S3(4),
    HTTP_DNS(5),
    LINK(6),
    AB_TEST(7),
    CDN(8);

    private final int j;

    g(int i) {
        this.j = i;
    }

    public int a() {
        return this.j;
    }
}
