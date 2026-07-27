package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.h;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class w extends v {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f3675i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f3676j;

    w() {
    }

    @Override // com.google.android.exoplayer2.audio.h
    public void f(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) com.google.android.exoplayer2.util.a.e(this.f3676j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferM = m(((iLimit - iPosition) / this.f3668b.f3532d) * this.f3669c.f3532d);
        while (iPosition < iLimit) {
            for (int i6 : iArr) {
                byteBufferM.putShort(byteBuffer.getShort((i6 * 2) + iPosition));
            }
            iPosition += this.f3668b.f3532d;
        }
        byteBuffer.position(iLimit);
        byteBufferM.flip();
    }

    @Override // com.google.android.exoplayer2.audio.v
    public h.a i(h.a aVar) throws h.b {
        int[] iArr = this.f3675i;
        if (iArr == null) {
            return h.a.f3528e;
        }
        if (aVar.f3531c != 2) {
            throw new h.b(aVar);
        }
        boolean z5 = aVar.f3530b != iArr.length;
        int i6 = 0;
        while (i6 < iArr.length) {
            int i7 = iArr[i6];
            if (i7 >= aVar.f3530b) {
                throw new h.b(aVar);
            }
            z5 |= i7 != i6;
            i6++;
        }
        return z5 ? new h.a(aVar.f3529a, iArr.length, 2) : h.a.f3528e;
    }

    @Override // com.google.android.exoplayer2.audio.v
    protected void j() {
        this.f3676j = this.f3675i;
    }

    @Override // com.google.android.exoplayer2.audio.v
    protected void l() {
        this.f3676j = null;
        this.f3675i = null;
    }

    public void n(int[] iArr) {
        this.f3675i = iArr;
    }
}
