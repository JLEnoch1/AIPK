package com.bytedance.sdk.component.cw.j;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class i extends m {
    final transient int[] ae;
    final transient byte[][] m;

    i(cw cwVar, int i) {
        super(null);
        tj.j(cwVar.xt, 0L, i);
        az azVar = cwVar.j;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = azVar.cw;
            int i6 = azVar.xt;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            azVar = azVar.m;
        }
        this.m = new byte[i4][];
        this.ae = new int[i4 * 2];
        az azVar2 = cwVar.j;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.m;
            bArr[i7] = azVar2.j;
            int i8 = azVar2.cw;
            int i9 = azVar2.xt;
            i2 += i8 - i9;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.ae;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            azVar2.r = true;
            i7++;
            azVar2 = azVar2.m;
        }
    }

    private m g() {
        return new m(tl());
    }

    @Override // com.bytedance.sdk.component.cw.j.m
    public int ae() {
        return this.ae[this.m.length - 1];
    }

    @Override // com.bytedance.sdk.component.cw.j.m
    public m cw() {
        return g().cw();
    }

    @Override // com.bytedance.sdk.component.cw.j.m
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (mVar.ae() == ae() && j(0, mVar, 0, ae())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.cw.j.m
    public int hashCode() {
        int i = this.r;
        if (i != 0) {
            return i;
        }
        int length = this.m.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < length) {
            byte[] bArr = this.m[i2];
            int[] iArr = this.ae;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i3) + i5;
            while (i5 < i7) {
                i4 = (i4 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i3 = i6;
        }
        this.r = i4;
        return i4;
    }

    @Override // com.bytedance.sdk.component.cw.j.m
    public String j() {
        return g().j();
    }

    @Override // com.bytedance.sdk.component.cw.j.m
    public m m() {
        return g().m();
    }

    @Override // com.bytedance.sdk.component.cw.j.m
    public m r() {
        return g().r();
    }

    @Override // com.bytedance.sdk.component.cw.j.m
    public byte[] tl() {
        int[] iArr = this.ae;
        byte[][] bArr = this.m;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.ae;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.m[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // com.bytedance.sdk.component.cw.j.m
    public String toString() {
        return g().toString();
    }

    @Override // com.bytedance.sdk.component.cw.j.m
    public String up() {
        return g().up();
    }

    @Override // com.bytedance.sdk.component.cw.j.m
    public String xt() {
        return g().xt();
    }

    private int xt(int i) {
        int iBinarySearch = Arrays.binarySearch(this.ae, 0, this.m.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    @Override // com.bytedance.sdk.component.cw.j.m
    public m j(int i, int i2) {
        return g().j(i, i2);
    }

    @Override // com.bytedance.sdk.component.cw.j.m
    public byte j(int i) {
        tj.j(this.ae[this.m.length - 1], i, 1L);
        int iXt = xt(i);
        int i2 = iXt == 0 ? 0 : this.ae[iXt - 1];
        int[] iArr = this.ae;
        byte[][] bArr = this.m;
        return bArr[iXt][(i - i2) + iArr[bArr.length + iXt]];
    }

    @Override // com.bytedance.sdk.component.cw.j.m
    void j(cw cwVar) {
        int length = this.m.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.ae;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            az azVar = new az(this.m[i], i3, (i3 + i4) - i2, true, false);
            az azVar2 = cwVar.j;
            if (azVar2 == null) {
                azVar.ae = azVar;
                azVar.m = azVar;
                cwVar.j = azVar;
            } else {
                azVar2.ae.j(azVar);
            }
            i++;
            i2 = i4;
        }
        cwVar.xt += (long) i2;
    }

    @Override // com.bytedance.sdk.component.cw.j.m
    public boolean j(int i, m mVar, int i2, int i3) {
        if (i < 0 || i > ae() - i3) {
            return false;
        }
        int iXt = xt(i);
        while (i3 > 0) {
            int i4 = iXt == 0 ? 0 : this.ae[iXt - 1];
            int iMin = Math.min(i3, ((this.ae[iXt] - i4) + i4) - i);
            int[] iArr = this.ae;
            byte[][] bArr = this.m;
            if (!mVar.j(i2, bArr[iXt], (i - i4) + iArr[bArr.length + iXt], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iXt++;
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.cw.j.m
    public boolean j(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > ae() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iXt = xt(i);
        while (i3 > 0) {
            int i4 = iXt == 0 ? 0 : this.ae[iXt - 1];
            int iMin = Math.min(i3, ((this.ae[iXt] - i4) + i4) - i);
            int[] iArr = this.ae;
            byte[][] bArr2 = this.m;
            if (!tj.j(bArr2[iXt], (i - i4) + iArr[bArr2.length + iXt], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iXt++;
        }
        return true;
    }
}
