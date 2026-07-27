package com.bytedance.sdk.component.xt.j.xt;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class tl extends r {
    final transient byte[][] ae;
    final transient int[] tl;

    tl(j jVar, int i) {
        super(null);
        oq.j(jVar.xt, 0L, i);
        m mVar = jVar.j;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = mVar.cw;
            int i6 = mVar.xt;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            mVar = mVar.m;
        }
        this.ae = new byte[i4][];
        this.tl = new int[i4 * 2];
        m mVar2 = jVar.j;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.ae;
            bArr[i7] = mVar2.j;
            int i8 = mVar2.cw;
            int i9 = mVar2.xt;
            i2 += i8 - i9;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.tl;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            mVar2.r = true;
            i7++;
            mVar2 = mVar2.m;
        }
    }

    private r up() {
        return new r(r());
    }

    @Override // com.bytedance.sdk.component.xt.j.xt.r
    public int cw() {
        return this.tl[this.ae.length - 1];
    }

    @Override // com.bytedance.sdk.component.xt.j.xt.r
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (rVar.cw() == cw() && j(0, rVar, 0, cw())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.xt.j.xt.r
    public int hashCode() {
        int i = this.up;
        if (i != 0) {
            return i;
        }
        int length = this.ae.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < length) {
            byte[] bArr = this.ae[i2];
            int[] iArr = this.tl;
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
        this.up = i4;
        return i4;
    }

    @Override // com.bytedance.sdk.component.xt.j.xt.r
    public String j() {
        return up().j();
    }

    @Override // com.bytedance.sdk.component.xt.j.xt.r
    public byte[] r() {
        int[] iArr = this.tl;
        byte[][] bArr = this.ae;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.tl;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.ae[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // com.bytedance.sdk.component.xt.j.xt.r
    public String toString() {
        return up().toString();
    }

    @Override // com.bytedance.sdk.component.xt.j.xt.r
    public String xt() {
        return up().xt();
    }

    private int xt(int i) {
        int iBinarySearch = Arrays.binarySearch(this.tl, 0, this.ae.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    @Override // com.bytedance.sdk.component.xt.j.xt.r
    public r j(int i, int i2) {
        return up().j(i, i2);
    }

    @Override // com.bytedance.sdk.component.xt.j.xt.r
    public byte j(int i) {
        oq.j(this.tl[this.ae.length - 1], i, 1L);
        int iXt = xt(i);
        int i2 = iXt == 0 ? 0 : this.tl[iXt - 1];
        int[] iArr = this.tl;
        byte[][] bArr = this.ae;
        return bArr[iXt][(i - i2) + iArr[bArr.length + iXt]];
    }

    @Override // com.bytedance.sdk.component.xt.j.xt.r
    public boolean j(int i, r rVar, int i2, int i3) {
        if (i < 0 || i > cw() - i3) {
            return false;
        }
        int iXt = xt(i);
        while (i3 > 0) {
            int i4 = iXt == 0 ? 0 : this.tl[iXt - 1];
            int iMin = Math.min(i3, ((this.tl[iXt] - i4) + i4) - i);
            int[] iArr = this.tl;
            byte[][] bArr = this.ae;
            if (!rVar.j(i2, bArr[iXt], (i - i4) + iArr[bArr.length + iXt], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iXt++;
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.xt.j.xt.r
    public boolean j(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > cw() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iXt = xt(i);
        while (i3 > 0) {
            int i4 = iXt == 0 ? 0 : this.tl[iXt - 1];
            int iMin = Math.min(i3, ((this.tl[iXt] - i4) + i4) - i);
            int[] iArr = this.tl;
            byte[][] bArr2 = this.ae;
            if (!oq.j(bArr2[iXt], (i - i4) + iArr[bArr2.length + iXt], bArr, i2, iMin)) {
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
