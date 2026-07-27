package com.netease.nimlib.push.packet.a.a.a;

import com.netease.nimlib.push.packet.a.c.d;
import com.netease.nimlib.push.packet.a.c.e;

/* JADX INFO: loaded from: classes4.dex */
public class b extends a {
    private static final int[] e = new int[64];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f16044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f16045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16046c;
    private int[] d;

    static {
        int i;
        int i2 = 0;
        while (true) {
            if (i2 >= 16) {
                break;
            }
            e[i2] = (2043430169 >>> (32 - i2)) | (2043430169 << i2);
            i2++;
        }
        for (i = 16; i < 64; i++) {
            int i3 = i % 32;
            e[i] = (2055708042 >>> (32 - i3)) | (2055708042 << i3);
        }
    }

    public b() {
        this.f16044a = new int[8];
        this.f16045b = new int[16];
        this.d = new int[68];
        c();
    }

    private int a(int i) {
        return (i ^ ((i << 9) | (i >>> 23))) ^ ((i << 17) | (i >>> 15));
    }

    private int a(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    private void a(b bVar) {
        int[] iArr = bVar.f16044a;
        int[] iArr2 = this.f16044a;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
        int[] iArr3 = bVar.f16045b;
        int[] iArr4 = this.f16045b;
        System.arraycopy(iArr3, 0, iArr4, 0, iArr4.length);
        this.f16046c = bVar.f16046c;
    }

    private int b(int i) {
        return (i ^ ((i << 15) | (i >>> 17))) ^ ((i << 23) | (i >>> 9));
    }

    private int b(int i, int i2, int i3) {
        return (i & i3) | (i & i2) | (i2 & i3);
    }

    private int c(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    private int d(int i, int i2, int i3) {
        return ((~i) & i3) | (i2 & i);
    }

    @Override // com.netease.nimlib.push.packet.a.a.e
    public int a() {
        return 32;
    }

    @Override // com.netease.nimlib.push.packet.a.a.a.a
    protected void b(byte[] bArr, int i) {
        int i2 = (bArr[i] & 255) << 24;
        int i3 = i + 1;
        int i4 = i2 | ((bArr[i3] & 255) << 16);
        int i5 = i3 + 1;
        int i6 = (bArr[i5 + 1] & 255) | i4 | ((bArr[i5] & 255) << 8);
        int[] iArr = this.f16045b;
        int i7 = this.f16046c;
        iArr[i7] = i6;
        int i8 = i7 + 1;
        this.f16046c = i8;
        if (i8 >= 16) {
            d();
        }
    }

    @Override // com.netease.nimlib.push.packet.a.a.a.a
    public void c() {
        super.c();
        int[] iArr = this.f16044a;
        iArr[0] = 1937774191;
        iArr[1] = 1226093241;
        iArr[2] = 388252375;
        iArr[3] = -628488704;
        iArr[4] = -1452330820;
        iArr[5] = 372324522;
        iArr[6] = -477237683;
        iArr[7] = -1325724082;
        this.f16046c = 0;
    }

    @Override // com.netease.nimlib.push.packet.a.a.a.a
    protected void d() {
        int i;
        int i2 = 0;
        while (true) {
            if (i2 >= 16) {
                break;
            }
            this.d[i2] = this.f16045b[i2];
            i2++;
        }
        for (int i3 = 16; i3 < 68; i3++) {
            int[] iArr = this.d;
            int i4 = iArr[i3 - 3];
            int i5 = iArr[i3 - 13];
            iArr[i3] = (b(((i4 >>> 17) | (i4 << 15)) ^ (iArr[i3 - 16] ^ iArr[i3 - 9])) ^ ((i5 >>> 25) | (i5 << 7))) ^ this.d[i3 - 6];
        }
        int[] iArr2 = this.f16044a;
        int i6 = iArr2[0];
        int i7 = iArr2[1];
        int i8 = iArr2[2];
        int i9 = iArr2[3];
        int iA = iArr2[4];
        int i10 = iArr2[5];
        int i11 = iArr2[6];
        int i12 = iArr2[7];
        int i13 = i11;
        int i14 = 0;
        for (i = 16; i14 < i; i = 16) {
            int i15 = (i6 << 12) | (i6 >>> 20);
            int i16 = i15 + iA + e[i14];
            int i17 = (i16 << 7) | (i16 >>> 25);
            int[] iArr3 = this.d;
            int i18 = iArr3[i14];
            int i19 = i18 ^ iArr3[i14 + 4];
            int iA2 = a(i6, i7, i8) + i9;
            int iC = c(iA, i10, i13) + i12 + i17 + i18;
            int i20 = (i7 << 9) | (i7 >>> 23);
            int i21 = (i10 << 19) | (i10 >>> 13);
            i14++;
            i10 = iA;
            iA = a(iC);
            i9 = i8;
            i8 = i20;
            i12 = i13;
            i13 = i21;
            i7 = i6;
            i6 = iA2 + (i17 ^ i15) + i19;
        }
        int i22 = i12;
        int iA3 = iA;
        int i23 = i13;
        int i24 = i9;
        int i25 = i8;
        int i26 = i7;
        int i27 = i6;
        int i28 = 16;
        while (i28 < 64) {
            int i29 = (i27 << 12) | (i27 >>> 20);
            int i30 = i29 + iA3 + e[i28];
            int i31 = (i30 << 7) | (i30 >>> 25);
            int[] iArr4 = this.d;
            int i32 = iArr4[i28];
            int i33 = i32 ^ iArr4[i28 + 4];
            int iB = b(i27, i26, i25) + i24;
            int iD = d(iA3, i10, i23) + i22 + i31 + i32;
            int i34 = (i10 << 19) | (i10 >>> 13);
            i28++;
            i10 = iA3;
            iA3 = a(iD);
            i24 = i25;
            i25 = (i26 >>> 23) | (i26 << 9);
            i26 = i27;
            i27 = iB + (i31 ^ i29) + i33;
            i22 = i23;
            i23 = i34;
        }
        int[] iArr5 = this.f16044a;
        iArr5[0] = i27 ^ iArr5[0];
        iArr5[1] = iArr5[1] ^ i26;
        iArr5[2] = iArr5[2] ^ i25;
        iArr5[3] = iArr5[3] ^ i24;
        iArr5[4] = iArr5[4] ^ iA3;
        iArr5[5] = iArr5[5] ^ i10;
        iArr5[6] = i23 ^ iArr5[6];
        iArr5[7] = iArr5[7] ^ i22;
        this.f16046c = 0;
    }

    @Override // com.netease.nimlib.push.packet.a.c.d
    public d e() {
        return new b(this);
    }

    @Override // com.netease.nimlib.push.packet.a.c.d
    public void a(d dVar) {
        b bVar = (b) dVar;
        super.a((a) bVar);
        a(bVar);
    }

    public b(b bVar) {
        super(bVar);
        this.f16044a = new int[8];
        this.f16045b = new int[16];
        this.d = new int[68];
        a(bVar);
    }

    @Override // com.netease.nimlib.push.packet.a.a.e
    public int a(byte[] bArr, int i) {
        b();
        e.a(this.f16044a, bArr, i);
        c();
        return 32;
    }

    @Override // com.netease.nimlib.push.packet.a.a.a.a
    protected void a(long j) {
        int i = this.f16046c;
        if (i > 14) {
            this.f16045b[i] = 0;
            this.f16046c = i + 1;
            d();
        }
        while (true) {
            int i2 = this.f16046c;
            if (i2 < 14) {
                this.f16045b[i2] = 0;
                this.f16046c = i2 + 1;
            } else {
                int[] iArr = this.f16045b;
                int i3 = i2 + 1;
                iArr[i2] = (int) (j >>> 32);
                this.f16046c = i3 + 1;
                iArr[i3] = (int) j;
                return;
            }
        }
    }
}
