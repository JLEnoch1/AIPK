package com.baidu.b.c.d;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f3747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BigInteger f3748b;

    public e(byte[] bArr, byte[] bArr2) {
        this.f3747a = new BigInteger(bArr);
        this.f3748b = new BigInteger(bArr2);
    }

    @Override // com.baidu.b.c.d.d
    public BigInteger a() {
        return this.f3747a;
    }

    @Override // com.baidu.b.c.d.d
    public BigInteger b() {
        return this.f3748b;
    }
}
