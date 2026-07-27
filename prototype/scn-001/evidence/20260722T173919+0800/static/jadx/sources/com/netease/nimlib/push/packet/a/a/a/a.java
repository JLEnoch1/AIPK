package com.netease.nimlib.push.packet.a.a.a;

import com.netease.nimlib.push.packet.a.a.f;
import com.netease.nimlib.push.packet.a.c.d;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements f, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f16041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f16043c;

    protected a() {
        this.f16041a = new byte[4];
        this.f16042b = 0;
    }

    protected abstract void a(long j);

    protected void a(a aVar) {
        byte[] bArr = aVar.f16041a;
        System.arraycopy(bArr, 0, this.f16041a, 0, bArr.length);
        this.f16042b = aVar.f16042b;
        this.f16043c = aVar.f16043c;
    }

    public void b() {
        long j = this.f16043c << 3;
        a((byte) -128);
        while (this.f16042b != 0) {
            a((byte) 0);
        }
        a(j);
        d();
    }

    protected abstract void b(byte[] bArr, int i);

    public void c() {
        this.f16043c = 0L;
        this.f16042b = 0;
        int i = 0;
        while (true) {
            byte[] bArr = this.f16041a;
            if (i >= bArr.length) {
                return;
            }
            bArr[i] = 0;
            i++;
        }
    }

    protected abstract void d();

    protected a(a aVar) {
        this.f16041a = new byte[4];
        a(aVar);
    }

    public void a(byte b2) {
        byte[] bArr = this.f16041a;
        int i = this.f16042b;
        int i2 = i + 1;
        this.f16042b = i2;
        bArr[i] = b2;
        if (i2 == bArr.length) {
            b(bArr, 0);
            this.f16042b = 0;
        }
        this.f16043c++;
    }

    @Override // com.netease.nimlib.push.packet.a.a.e
    public void a(byte[] bArr, int i, int i2) {
        int i3 = 0;
        int iMax = Math.max(0, i2);
        if (this.f16042b != 0) {
            int i4 = 0;
            while (true) {
                if (i4 >= iMax) {
                    i3 = i4;
                    break;
                }
                byte[] bArr2 = this.f16041a;
                int i5 = this.f16042b;
                int i6 = i5 + 1;
                this.f16042b = i6;
                int i7 = i4 + 1;
                bArr2[i5] = bArr[i4 + i];
                if (i6 == 4) {
                    b(bArr2, 0);
                    this.f16042b = 0;
                    i3 = i7;
                    break;
                }
                i4 = i7;
            }
        }
        int i8 = ((iMax - i3) & (-4)) + i3;
        while (i3 < i8) {
            b(bArr, i + i3);
            i3 += 4;
        }
        while (i3 < iMax) {
            byte[] bArr3 = this.f16041a;
            int i9 = this.f16042b;
            this.f16042b = i9 + 1;
            bArr3[i9] = bArr[i3 + i];
            i3++;
        }
        this.f16043c += (long) iMax;
    }
}
