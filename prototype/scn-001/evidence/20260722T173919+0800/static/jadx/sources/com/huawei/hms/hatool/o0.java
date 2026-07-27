package com.huawei.hms.hatool;

/* JADX INFO: loaded from: classes4.dex */
public class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f12379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12380b = 0;

    public o0(int i) {
        this.f12379a = null;
        this.f12379a = new byte[i];
    }

    public void a(byte[] bArr, int i) {
        if (i <= 0) {
            return;
        }
        byte[] bArr2 = this.f12379a;
        int length = bArr2.length;
        int i2 = this.f12380b;
        if (length - i2 >= i) {
            System.arraycopy(bArr, 0, bArr2, i2, i);
        } else {
            byte[] bArr3 = new byte[(bArr2.length + i) << 1];
            System.arraycopy(bArr2, 0, bArr3, 0, i2);
            System.arraycopy(bArr, 0, bArr3, this.f12380b, i);
            this.f12379a = bArr3;
        }
        this.f12380b += i;
    }

    public byte[] a() {
        int i = this.f12380b;
        if (i <= 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.f12379a, 0, bArr, 0, i);
        return bArr;
    }

    public int b() {
        return this.f12380b;
    }
}
