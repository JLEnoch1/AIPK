package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes5.dex */
public final class eo extends ep {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f18471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18473c;

    public eo() {
    }

    public void a(byte[] bArr) {
        c(bArr, 0, bArr.length);
    }

    @Override // com.umeng.analytics.pro.ep
    public boolean a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.ep
    public void b() throws eq {
    }

    @Override // com.umeng.analytics.pro.ep
    public void b(byte[] bArr, int i, int i2) throws eq {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.umeng.analytics.pro.ep
    public void c() {
    }

    public void c(byte[] bArr, int i, int i2) {
        this.f18471a = bArr;
        this.f18472b = i;
        this.f18473c = i + i2;
    }

    public void e() {
        this.f18471a = null;
    }

    @Override // com.umeng.analytics.pro.ep
    public byte[] f() {
        return this.f18471a;
    }

    @Override // com.umeng.analytics.pro.ep
    public int g() {
        return this.f18472b;
    }

    @Override // com.umeng.analytics.pro.ep
    public int h() {
        return this.f18473c - this.f18472b;
    }

    public eo(byte[] bArr) {
        a(bArr);
    }

    @Override // com.umeng.analytics.pro.ep
    public int a(byte[] bArr, int i, int i2) throws eq {
        int iH = h();
        if (i2 > iH) {
            i2 = iH;
        }
        if (i2 > 0) {
            System.arraycopy(this.f18471a, this.f18472b, bArr, i, i2);
            a(i2);
        }
        return i2;
    }

    public eo(byte[] bArr, int i, int i2) {
        c(bArr, i, i2);
    }

    @Override // com.umeng.analytics.pro.ep
    public void a(int i) {
        this.f18472b += i;
    }
}
