package com.netease.nimlib.push.packet.a.a.c;

/* JADX INFO: loaded from: classes4.dex */
public class j implements com.netease.nimlib.push.packet.a.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f16079a;

    public j(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public byte[] a() {
        return this.f16079a;
    }

    public j(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        this.f16079a = bArr2;
        System.arraycopy(bArr, i, bArr2, 0, i2);
    }
}
