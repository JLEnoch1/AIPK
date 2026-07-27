package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.h;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class a1 extends v {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f3445i = Float.floatToIntBits(Float.NaN);

    a1() {
    }

    private static void n(int i6, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (((double) i6) * 4.656612875245797E-10d));
        if (iFloatToIntBits == f3445i) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // com.google.android.exoplayer2.audio.h
    public void f(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferM;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i6 = iLimit - iPosition;
        int i7 = this.f3668b.f3531c;
        if (i7 == 536870912) {
            byteBufferM = m((i6 / 3) * 4);
            while (iPosition < iLimit) {
                n(((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24), byteBufferM);
                iPosition += 3;
            }
        } else {
            if (i7 != 805306368) {
                throw new IllegalStateException();
            }
            byteBufferM = m(i6);
            while (iPosition < iLimit) {
                n((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24), byteBufferM);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM.flip();
    }

    @Override // com.google.android.exoplayer2.audio.v
    public h.a i(h.a aVar) throws h.b {
        int i6 = aVar.f3531c;
        if (com.google.android.exoplayer2.util.s0.m0(i6)) {
            return i6 != 4 ? new h.a(aVar.f3529a, aVar.f3530b, 4) : h.a.f3528e;
        }
        throw new h.b(aVar);
    }
}
