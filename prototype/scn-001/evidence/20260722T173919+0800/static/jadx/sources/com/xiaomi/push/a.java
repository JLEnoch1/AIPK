package com.xiaomi.push;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f19261a = new a(new byte[0]);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile int f244a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final byte[] f245a;

    private a(byte[] bArr) {
        this.f245a = bArr;
    }

    public static a a(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }

    public static a a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new a(bArr2);
    }

    public int a() {
        return this.f245a.length;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m215a() {
        byte[] bArr = this.f245a;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        byte[] bArr = this.f245a;
        int length = bArr.length;
        byte[] bArr2 = ((a) obj).f245a;
        if (length != bArr2.length) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i = this.f244a;
        if (i == 0) {
            byte[] bArr = this.f245a;
            int length = bArr.length;
            for (byte b2 : bArr) {
                length = (length * 31) + b2;
            }
            i = length == 0 ? 1 : length;
            this.f244a = i;
        }
        return i;
    }
}
