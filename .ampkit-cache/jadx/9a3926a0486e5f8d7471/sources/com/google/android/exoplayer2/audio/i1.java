package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.h;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class i1 extends v {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3550i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3551j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f3552k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f3553l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f3554m = com.google.android.exoplayer2.util.s0.f4806f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f3555n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f3556o;

    @Override // com.google.android.exoplayer2.audio.v, com.google.android.exoplayer2.audio.h
    public ByteBuffer a() {
        int i6;
        if (super.d() && (i6 = this.f3555n) > 0) {
            m(i6).put(this.f3554m, 0, this.f3555n).flip();
            this.f3555n = 0;
        }
        return super.a();
    }

    @Override // com.google.android.exoplayer2.audio.v, com.google.android.exoplayer2.audio.h
    public boolean d() {
        return super.d() && this.f3555n == 0;
    }

    @Override // com.google.android.exoplayer2.audio.h
    public void f(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i6 = iLimit - iPosition;
        if (i6 == 0) {
            return;
        }
        int iMin = Math.min(i6, this.f3553l);
        this.f3556o += (long) (iMin / this.f3668b.f3532d);
        this.f3553l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f3553l > 0) {
            return;
        }
        int i7 = i6 - iMin;
        int length = (this.f3555n + i7) - this.f3554m.length;
        ByteBuffer byteBufferM = m(length);
        int iR = com.google.android.exoplayer2.util.s0.r(length, 0, this.f3555n);
        byteBufferM.put(this.f3554m, 0, iR);
        int iR2 = com.google.android.exoplayer2.util.s0.r(length - iR, 0, i7);
        byteBuffer.limit(byteBuffer.position() + iR2);
        byteBufferM.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i8 = i7 - iR2;
        int i9 = this.f3555n - iR;
        this.f3555n = i9;
        byte[] bArr = this.f3554m;
        System.arraycopy(bArr, iR, bArr, 0, i9);
        byteBuffer.get(this.f3554m, this.f3555n, i8);
        this.f3555n += i8;
        byteBufferM.flip();
    }

    @Override // com.google.android.exoplayer2.audio.v
    public h.a i(h.a aVar) throws h.b {
        if (aVar.f3531c != 2) {
            throw new h.b(aVar);
        }
        this.f3552k = true;
        return (this.f3550i == 0 && this.f3551j == 0) ? h.a.f3528e : aVar;
    }

    @Override // com.google.android.exoplayer2.audio.v
    protected void j() {
        if (this.f3552k) {
            this.f3552k = false;
            int i6 = this.f3551j;
            int i7 = this.f3668b.f3532d;
            this.f3554m = new byte[i6 * i7];
            this.f3553l = this.f3550i * i7;
        }
        this.f3555n = 0;
    }

    @Override // com.google.android.exoplayer2.audio.v
    protected void k() {
        if (this.f3552k) {
            int i6 = this.f3555n;
            if (i6 > 0) {
                this.f3556o += (long) (i6 / this.f3668b.f3532d);
            }
            this.f3555n = 0;
        }
    }

    @Override // com.google.android.exoplayer2.audio.v
    protected void l() {
        this.f3554m = com.google.android.exoplayer2.util.s0.f4806f;
    }

    public long n() {
        return this.f3556o;
    }

    public void o() {
        this.f3556o = 0L;
    }

    public void p(int i6, int i7) {
        this.f3550i = i6;
        this.f3551j = i7;
    }
}
