package com.netease.nimlib.push.packet.symmetry;

import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f16160a = new byte[256];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16162c;

    public a(byte[] bArr) throws NullPointerException {
        for (int i = 0; i < 256; i++) {
            this.f16160a[i] = (byte) i;
        }
        this.f16161b = 0;
        this.f16162c = 0;
        if (bArr == null || bArr.length == 0) {
            throw null;
        }
        int length = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            int i4 = bArr[length] & 255;
            byte[] bArr2 = this.f16160a;
            byte b2 = bArr2[i3];
            i2 = (i4 + (b2 & 255) + i2) & 255;
            bArr2[i3] = bArr2[i2];
            bArr2[i2] = b2;
            length = (length + 1) % bArr.length;
        }
    }

    public static byte[] a() {
        byte[] bArr = new byte[16];
        new Random().nextBytes(bArr);
        return bArr;
    }

    @Override // com.netease.nimlib.push.packet.symmetry.c
    public byte[] b(byte[] bArr, int i, int i2) {
        a(bArr, i, i2);
        return null;
    }

    @Override // com.netease.nimlib.push.packet.symmetry.c
    public byte[] c(byte[] bArr, int i, int i2) {
        a(bArr, i, i2);
        return null;
    }

    public int a(byte[] bArr, int i, int i2) {
        int i3;
        if (bArr == null || i < 0 || i2 < 0 || (i3 = i + i2) > bArr.length) {
            throw new IllegalArgumentException("illegal rc4 transform arguments");
        }
        while (i < i3) {
            bArr[i] = a(bArr[i]);
            i++;
        }
        return i2;
    }

    private byte a(byte b2) {
        int i = (this.f16161b + 1) & 255;
        this.f16161b = i;
        byte[] bArr = this.f16160a;
        byte b3 = bArr[i];
        int i2 = ((b3 & 255) + this.f16162c) & 255;
        this.f16162c = i2;
        bArr[i] = bArr[i2];
        bArr[i2] = b3;
        return (byte) (b2 ^ bArr[((bArr[i] & 255) + (b3 & 255)) & 255]);
    }
}
