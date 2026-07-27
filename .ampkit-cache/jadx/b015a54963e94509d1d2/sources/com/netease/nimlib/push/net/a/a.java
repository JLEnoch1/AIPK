package com.netease.nimlib.push.net.a;

/* JADX INFO: loaded from: classes4.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f15973a;

    a(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        this.f15973a = bArr2;
    }

    public byte[] a() {
        return this.f15973a;
    }

    public int b() {
        byte[] bArr = this.f15973a;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }
}
