package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.p26;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class f0 extends g0 {
    private final byte[] d;
    private final int e;
    private int f;

    f0(byte[] bArr, int i, int i2) {
        super(null);
        int length = bArr.length;
        if (((length - i2) | i2) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i2)));
        }
        this.d = bArr;
        this.f = 0;
        this.e = i2;
    }

    public final void D(byte[] bArr, int i, int i2) throws IOException {
        try {
            System.arraycopy(bArr, i, this.d, this.f, i2);
            this.f += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), Integer.valueOf(i2)), e);
        }
    }

    public final void E(String str) throws IOException {
        int i = this.f;
        try {
            int iA = g0.a(str.length() * 3);
            int iA2 = g0.a(str.length());
            if (iA2 != iA) {
                w(w2.e(str));
                byte[] bArr = this.d;
                int i2 = this.f;
                this.f = w2.d(str, bArr, i2, this.e - i2);
                return;
            }
            int i3 = i + iA2;
            this.f = i3;
            int iD = w2.d(str, this.d, i3, this.e - i3);
            this.f = i;
            w((iD - i) - iA2);
            this.f = iD;
        } catch (zzhd e) {
            this.f = i;
            d(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzdl(e2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    public final int f() {
        return this.e - this.f;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    public final void g(byte b2) throws IOException {
        try {
            byte[] bArr = this.d;
            int i = this.f;
            this.f = i + 1;
            bArr[i] = b2;
        } catch (IndexOutOfBoundsException e) {
            throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    public final void h(int i, boolean z) throws IOException {
        w(i << 3);
        g(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    public final void i(int i, zzdf zzdfVar) throws IOException {
        w((i << 3) | 2);
        w(zzdfVar.zzd());
        zzdfVar.zzm(this);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    public final void j(int i, int i2) throws IOException {
        w((i << 3) | 5);
        k(i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    public final void k(int i) throws IOException {
        try {
            byte[] bArr = this.d;
            int i2 = this.f;
            int i3 = i2 + 1;
            bArr[i2] = (byte) (i & 255);
            int i4 = i3 + 1;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i4 + 1;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.f = i5 + 1;
            bArr[i5] = (byte) ((i >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    public final void l(int i, long j) throws IOException {
        w((i << 3) | 1);
        m(j);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    public final void m(long j) throws IOException {
        try {
            byte[] bArr = this.d;
            int i = this.f;
            int i2 = i + 1;
            bArr[i] = (byte) (((int) j) & 255);
            int i3 = i2 + 1;
            bArr[i2] = (byte) (((int) (j >> 8)) & 255);
            int i4 = i3 + 1;
            bArr[i3] = (byte) (((int) (j >> 16)) & 255);
            int i5 = i4 + 1;
            bArr[i4] = (byte) (((int) (j >> 24)) & 255);
            int i6 = i5 + 1;
            bArr[i5] = (byte) (((int) (j >> 32)) & 255);
            int i7 = i6 + 1;
            bArr[i6] = (byte) (((int) (j >> 40)) & 255);
            int i8 = i7 + 1;
            bArr[i7] = (byte) (((int) (j >> 48)) & 255);
            this.f = i8 + 1;
            bArr[i8] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    public final void n(int i, int i2) throws IOException {
        w(i << 3);
        o(i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    public final void o(int i) throws IOException {
        if (i >= 0) {
            w(i);
        } else {
            y(i);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    public final void p(byte[] bArr, int i, int i2) throws IOException {
        D(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    final void q(int i, p26 p26Var, a2 a2Var) throws IOException {
        w((i << 3) | 2);
        w(((u) p26Var).h(a2Var));
        a2Var.H(p26Var, this.f10799a);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    public final void r(int i, p26 p26Var) throws IOException {
        w(11);
        v(2, i);
        w(26);
        w(p26Var.a());
        p26Var.b(this);
        w(12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    public final void s(int i, zzdf zzdfVar) throws IOException {
        w(11);
        v(2, i);
        i(3, zzdfVar);
        w(12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    public final void t(int i, String str) throws IOException {
        w((i << 3) | 2);
        E(str);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    public final void u(int i, int i2) throws IOException {
        w((i << 3) | i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    public final void v(int i, int i2) throws IOException {
        w(i << 3);
        w(i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    public final void w(int i) throws IOException {
        while ((i & (-128)) != 0) {
            try {
                byte[] bArr = this.d;
                int i2 = this.f;
                this.f = i2 + 1;
                bArr[i2] = (byte) ((i | 128) & 255);
                i >>>= 7;
            } catch (IndexOutOfBoundsException e) {
                throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }
        byte[] bArr2 = this.d;
        int i3 = this.f;
        this.f = i3 + 1;
        bArr2[i3] = (byte) i;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    public final void x(int i, long j) throws IOException {
        w(i << 3);
        y(j);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0
    public final void y(long j) throws IOException {
        if (!g0.f10798c || this.e - this.f < 10) {
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr = this.d;
                    int i = this.f;
                    this.f = i + 1;
                    bArr[i] = (byte) ((((int) j) | 128) & 255);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
                }
            }
            byte[] bArr2 = this.d;
            int i2 = this.f;
            this.f = i2 + 1;
            bArr2[i2] = (byte) j;
            return;
        }
        while (true) {
            int i3 = (int) j;
            if ((j & (-128)) == 0) {
                byte[] bArr3 = this.d;
                int i4 = this.f;
                this.f = i4 + 1;
                r2.s(bArr3, i4, (byte) i3);
                return;
            }
            byte[] bArr4 = this.d;
            int i5 = this.f;
            this.f = i5 + 1;
            r2.s(bArr4, i5, (byte) ((i3 | 128) & 255));
            j >>>= 7;
        }
    }
}
