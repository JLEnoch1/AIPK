package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.h;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class f1 extends v {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f3493i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f3494j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final short f3495k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f3496l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f3497m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f3498n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte[] f3499o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3500p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f3501q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f3502r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f3503s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f3504t;

    public f1() {
        this(150000L, 20000L, (short) 1024);
    }

    private int n(long j6) {
        return (int) ((j6 * ((long) this.f3668b.f3529a)) / 1000000);
    }

    private int o(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        do {
            iLimit -= 2;
            if (iLimit < byteBuffer.position()) {
                return byteBuffer.position();
            }
        } while (Math.abs((int) byteBuffer.getShort(iLimit)) <= this.f3495k);
        int i6 = this.f3496l;
        return ((iLimit / i6) * i6) + i6;
    }

    private int p(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position(); iPosition < byteBuffer.limit(); iPosition += 2) {
            if (Math.abs((int) byteBuffer.getShort(iPosition)) > this.f3495k) {
                int i6 = this.f3496l;
                return i6 * (iPosition / i6);
            }
        }
        return byteBuffer.limit();
    }

    private void r(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        m(iRemaining).put(byteBuffer).flip();
        if (iRemaining > 0) {
            this.f3503s = true;
        }
    }

    private void s(byte[] bArr, int i6) {
        m(i6).put(bArr, 0, i6).flip();
        if (i6 > 0) {
            this.f3503s = true;
        }
    }

    private void t(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iP = p(byteBuffer);
        int iPosition = iP - byteBuffer.position();
        byte[] bArr = this.f3498n;
        int length = bArr.length;
        int i6 = this.f3501q;
        int i7 = length - i6;
        if (iP < iLimit && iPosition < i7) {
            s(bArr, i6);
            this.f3501q = 0;
            this.f3500p = 0;
            return;
        }
        int iMin = Math.min(iPosition, i7);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f3498n, this.f3501q, iMin);
        int i8 = this.f3501q + iMin;
        this.f3501q = i8;
        byte[] bArr2 = this.f3498n;
        if (i8 == bArr2.length) {
            if (this.f3503s) {
                s(bArr2, this.f3502r);
                this.f3504t += (long) ((this.f3501q - (this.f3502r * 2)) / this.f3496l);
            } else {
                this.f3504t += (long) ((i8 - this.f3502r) / this.f3496l);
            }
            x(byteBuffer, this.f3498n, this.f3501q);
            this.f3501q = 0;
            this.f3500p = 2;
        }
        byteBuffer.limit(iLimit);
    }

    private void u(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f3498n.length));
        int iO = o(byteBuffer);
        if (iO == byteBuffer.position()) {
            this.f3500p = 1;
        } else {
            byteBuffer.limit(iO);
            r(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    private void v(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iP = p(byteBuffer);
        byteBuffer.limit(iP);
        this.f3504t += (long) (byteBuffer.remaining() / this.f3496l);
        x(byteBuffer, this.f3499o, this.f3502r);
        if (iP < iLimit) {
            s(this.f3499o, this.f3502r);
            this.f3500p = 0;
            byteBuffer.limit(iLimit);
        }
    }

    private void x(ByteBuffer byteBuffer, byte[] bArr, int i6) {
        int iMin = Math.min(byteBuffer.remaining(), this.f3502r);
        int i7 = this.f3502r - iMin;
        System.arraycopy(bArr, i6 - i7, this.f3499o, 0, i7);
        byteBuffer.position(byteBuffer.limit() - iMin);
        byteBuffer.get(this.f3499o, i7, iMin);
    }

    @Override // com.google.android.exoplayer2.audio.v, com.google.android.exoplayer2.audio.h
    public boolean e() {
        return this.f3497m;
    }

    @Override // com.google.android.exoplayer2.audio.h
    public void f(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !h()) {
            int i6 = this.f3500p;
            if (i6 == 0) {
                u(byteBuffer);
            } else if (i6 == 1) {
                t(byteBuffer);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException();
                }
                v(byteBuffer);
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.v
    public h.a i(h.a aVar) throws h.b {
        if (aVar.f3531c == 2) {
            return this.f3497m ? aVar : h.a.f3528e;
        }
        throw new h.b(aVar);
    }

    @Override // com.google.android.exoplayer2.audio.v
    protected void j() {
        if (this.f3497m) {
            this.f3496l = this.f3668b.f3532d;
            int iN = n(this.f3493i) * this.f3496l;
            if (this.f3498n.length != iN) {
                this.f3498n = new byte[iN];
            }
            int iN2 = n(this.f3494j) * this.f3496l;
            this.f3502r = iN2;
            if (this.f3499o.length != iN2) {
                this.f3499o = new byte[iN2];
            }
        }
        this.f3500p = 0;
        this.f3504t = 0L;
        this.f3501q = 0;
        this.f3503s = false;
    }

    @Override // com.google.android.exoplayer2.audio.v
    protected void k() {
        int i6 = this.f3501q;
        if (i6 > 0) {
            s(this.f3498n, i6);
        }
        if (this.f3503s) {
            return;
        }
        this.f3504t += (long) (this.f3502r / this.f3496l);
    }

    @Override // com.google.android.exoplayer2.audio.v
    protected void l() {
        this.f3497m = false;
        this.f3502r = 0;
        byte[] bArr = com.google.android.exoplayer2.util.s0.f4806f;
        this.f3498n = bArr;
        this.f3499o = bArr;
    }

    public long q() {
        return this.f3504t;
    }

    public void w(boolean z5) {
        this.f3497m = z5;
    }

    public f1(long j6, long j7, short s5) {
        com.google.android.exoplayer2.util.a.a(j7 <= j6);
        this.f3493i = j6;
        this.f3494j = j7;
        this.f3495k = s5;
        byte[] bArr = com.google.android.exoplayer2.util.s0.f4806f;
        this.f3498n = bArr;
        this.f3499o = bArr;
    }
}
