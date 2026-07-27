package com.xiaomi.push;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class jj extends jl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19685a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private it f960a;

    public jj(int i) {
        this.f960a = new it(i);
    }

    @Override // com.xiaomi.push.jl
    public int a(byte[] bArr, int i, int i2) {
        byte[] bArrM654a = this.f960a.m654a();
        if (i2 > this.f960a.a() - this.f19685a) {
            i2 = this.f960a.a() - this.f19685a;
        }
        if (i2 > 0) {
            System.arraycopy(bArrM654a, this.f19685a, bArr, i, i2);
            this.f19685a += i2;
        }
        return i2;
    }

    @Override // com.xiaomi.push.jl
    /* JADX INFO: renamed from: a */
    public void mo669a(byte[] bArr, int i, int i2) throws IOException {
        this.f960a.write(bArr, i, i2);
    }

    public int a_() {
        return this.f960a.size();
    }
}
