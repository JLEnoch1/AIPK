package com.xiaomi.push;

/* JADX INFO: loaded from: classes5.dex */
public final class jk extends jl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19686a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19687b;

    @Override // com.xiaomi.push.jl
    public int a() {
        return this.f19686a;
    }

    @Override // com.xiaomi.push.jl
    public int a(byte[] bArr, int i, int i2) {
        int iB = b();
        if (i2 > iB) {
            i2 = iB;
        }
        if (i2 > 0) {
            System.arraycopy(this.f961a, this.f19686a, bArr, i, i2);
            a(i2);
        }
        return i2;
    }

    @Override // com.xiaomi.push.jl
    public void a(int i) {
        this.f19686a += i;
    }

    public void a(byte[] bArr) {
        b(bArr, 0, bArr.length);
    }

    @Override // com.xiaomi.push.jl
    /* JADX INFO: renamed from: a */
    public void mo669a(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.xiaomi.push.jl
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] mo670a() {
        return this.f961a;
    }

    @Override // com.xiaomi.push.jl
    public int b() {
        return this.f19687b - this.f19686a;
    }

    public void b(byte[] bArr, int i, int i2) {
        this.f961a = bArr;
        this.f19686a = i;
        this.f19687b = i + i2;
    }
}
