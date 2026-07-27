package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.h;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class e1 extends v {
    e1() {
    }

    @Override // com.google.android.exoplayer2.audio.h
    public void f(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i6 = iLimit - iPosition;
        int i7 = this.f3668b.f3531c;
        if (i7 == 3) {
            i6 *= 2;
        } else if (i7 == 4) {
            i6 /= 2;
        } else if (i7 != 268435456) {
            if (i7 != 536870912) {
                if (i7 != 805306368) {
                    throw new IllegalStateException();
                }
                i6 /= 2;
            } else {
                i6 /= 3;
                i6 *= 2;
            }
        }
        ByteBuffer byteBufferM = m(i6);
        int i8 = this.f3668b.f3531c;
        if (i8 == 3) {
            while (iPosition < iLimit) {
                byteBufferM.put((byte) 0);
                byteBufferM.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                iPosition++;
            }
        } else if (i8 == 4) {
            while (iPosition < iLimit) {
                short sQ = (short) (com.google.android.exoplayer2.util.s0.q(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferM.put((byte) (sQ & 255));
                byteBufferM.put((byte) ((sQ >> 8) & 255));
                iPosition += 4;
            }
        } else if (i8 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferM.put(byteBuffer.get(iPosition + 1));
                byteBufferM.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i8 == 536870912) {
            while (iPosition < iLimit) {
                byteBufferM.put(byteBuffer.get(iPosition + 1));
                byteBufferM.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else {
            if (i8 != 805306368) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                byteBufferM.put(byteBuffer.get(iPosition + 2));
                byteBufferM.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM.flip();
    }

    @Override // com.google.android.exoplayer2.audio.v
    public h.a i(h.a aVar) throws h.b {
        int i6 = aVar.f3531c;
        if (i6 == 3 || i6 == 2 || i6 == 268435456 || i6 == 536870912 || i6 == 805306368 || i6 == 4) {
            return i6 != 2 ? new h.a(aVar.f3529a, aVar.f3530b, 2) : h.a.f3528e;
        }
        throw new h.b(aVar);
    }
}
