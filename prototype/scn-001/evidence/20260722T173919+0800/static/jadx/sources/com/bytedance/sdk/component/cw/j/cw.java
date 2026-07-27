package com.bytedance.sdk.component.cw.j;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.core.location.LocationRequestCompat;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bykv.vk.component.ttvideo.player.C;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.facebook.stetho.dumpapp.Framer;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class cw implements r, up, Cloneable, ByteChannel {
    private static final byte[] cw = {48, Framer.STDOUT_FRAME_PREFIX, Framer.STDERR_FRAME_PREFIX, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    az j;
    long xt;

    @Override // com.bytedance.sdk.component.cw.j.w
    public void a_(cw cwVar, long j) {
        az azVar;
        if (cwVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (cwVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        tj.j(cwVar.xt, 0L, j);
        while (j > 0 && (azVar = cwVar.j) != null) {
            if (j < azVar.cw - azVar.xt) {
                az azVar2 = this.j;
                az azVar3 = azVar2 != null ? azVar2.ae : null;
                if (azVar3 != null && azVar3.up) {
                    if ((((long) azVar3.cw) + j) - ((long) (azVar3.r ? 0 : azVar3.xt)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        azVar.j(azVar3, (int) j);
                        cwVar.xt -= j;
                        this.xt += j;
                        return;
                    }
                }
                cwVar.j = azVar.j((int) j);
            }
            az azVar4 = cwVar.j;
            long j2 = azVar4.cw - azVar4.xt;
            cwVar.j = azVar4.xt();
            az azVar5 = this.j;
            if (azVar5 == null) {
                this.j = azVar4;
                azVar4.ae = azVar4;
                azVar4.m = azVar4;
            } else {
                azVar5.ae.j(azVar4).cw();
            }
            cwVar.xt -= j2;
            this.xt += j2;
            j -= j2;
        }
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public String av() throws EOFException {
        return up(LocationRequestCompat.PASSIVE_INTERVAL);
    }

    public String az() {
        try {
            return j(this.xt, tj.j);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.bytedance.sdk.component.cw.j.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.bytedance.sdk.component.cw.j.r, com.bytedance.sdk.component.cw.j.up
    public cw cw() {
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cw)) {
            return false;
        }
        cw cwVar = (cw) obj;
        long j = this.xt;
        if (j != cwVar.xt) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        az azVar = this.j;
        az azVar2 = cwVar.j;
        int i = azVar.xt;
        int i2 = azVar2.xt;
        while (j2 < this.xt) {
            long jMin = Math.min(azVar.cw - i, azVar2.cw - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (azVar.j[i] != azVar2.j[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == azVar.cw) {
                azVar = azVar.m;
                i = azVar.xt;
            }
            if (i2 == azVar2.cw) {
                azVar2 = azVar2.m;
                i2 = azVar2.xt;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.cw.j.r, com.bytedance.sdk.component.cw.j.w, java.io.Flushable
    public void flush() {
    }

    public int hashCode() {
        az azVar = this.j;
        if (azVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = azVar.cw;
            for (int i3 = azVar.xt; i3 < i2; i3++) {
                i = (i * 31) + azVar.j[i3];
            }
            azVar = azVar.m;
        } while (azVar != this.j);
        return i;
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public byte[] i() throws EOFException {
        try {
            return ae(this.xt);
        } catch (EOFException e) {
            throw e;
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public void j(long j) throws EOFException {
        if (this.xt < j) {
            throw new EOFException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009f A[EDGE_INSN: B:44:0x009f->B:38:0x009f BREAK  A[LOOP:0: B:5:0x000b->B:46:?], SYNTHETIC] */
    @Override // com.bytedance.sdk.component.cw.j.up
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long jy() {
        /*
            r15 = this;
            long r0 = r15.xt
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto La6
            r0 = 0
            r4 = r2
            r1 = 0
        Lb:
            com.bytedance.sdk.component.cw.j.az r6 = r15.j
            byte[] r7 = r6.j
            int r8 = r6.xt
            int r9 = r6.cw
        L13:
            if (r8 >= r9) goto L8b
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L22
            r11 = 57
            if (r10 > r11) goto L22
            int r11 = r10 + (-48)
            goto L3a
        L22:
            r11 = 97
            if (r10 < r11) goto L2f
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L2f
            int r11 = r10 + (-97)
        L2c:
            int r11 = r11 + 10
            goto L3a
        L2f:
            r11 = 65
            if (r10 < r11) goto L6f
            r11 = 70
            if (r10 > r11) goto L6f
            int r11 = r10 + (-65)
            goto L2c
        L3a:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L4a
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L13
        L4a:
            com.bytedance.sdk.component.cw.j.cw r0 = new com.bytedance.sdk.component.cw.j.cw
            r0.<init>()
            com.bytedance.sdk.component.cw.j.cw r0 = r0.qv(r4)
            com.bytedance.sdk.component.cw.j.cw r0 = r0.g(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Number too large: "
            r2.<init>(r3)
            java.lang.String r0 = r0.az()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L6f:
            if (r0 == 0) goto L73
            r1 = 1
            goto L8b
        L73:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.<init>(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L8b:
            if (r8 != r9) goto L97
            com.bytedance.sdk.component.cw.j.az r7 = r6.xt()
            r15.j = r7
            com.bytedance.sdk.component.cw.j.av.j(r6)
            goto L99
        L97:
            r6.xt = r8
        L99:
            if (r1 != 0) goto L9f
            com.bytedance.sdk.component.cw.j.az r6 = r15.j
            if (r6 != 0) goto Lb
        L9f:
            long r1 = r15.xt
            long r6 = (long) r0
            long r1 = r1 - r6
            r15.xt = r1
            return r4
        La6:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.cw.j.cw.jy():long");
    }

    public final m kt() {
        long j = this.xt;
        if (j <= 2147483647L) {
            return m((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.xt);
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public InputStream m() {
        return new InputStream() { // from class: com.bytedance.sdk.component.cw.j.cw.1
            @Override // java.io.InputStream
            public int available() {
                return (int) Math.min(cw.this.xt, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.InputStream
            public int read() {
                cw cwVar = cw.this;
                if (cwVar.xt > 0) {
                    return cwVar.tl() & 255;
                }
                return -1;
            }

            public String toString() {
                return cw.this + ".inputStream()";
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) {
                return cw.this.j(bArr, i, i2);
            }
        };
    }

    /* JADX INFO: renamed from: mi, reason: merged with bridge method [inline-methods] */
    public cw clone() {
        cw cwVar = new cw();
        if (this.xt == 0) {
            return cwVar;
        }
        az azVarJ = this.j.j();
        cwVar.j = azVarJ;
        azVarJ.ae = azVarJ;
        azVarJ.m = azVarJ;
        az azVar = this.j;
        while (true) {
            azVar = azVar.m;
            if (azVar == this.j) {
                cwVar.xt = this.xt;
                return cwVar;
            }
            cwVar.j.ae.j(azVar.j());
        }
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public int oq() {
        long j = this.xt;
        if (j < 4) {
            throw new IllegalStateException("size < 4: " + this.xt);
        }
        az azVar = this.j;
        int i = azVar.xt;
        int i2 = azVar.cw;
        if (i2 - i < 4) {
            return ((tl() & 255) << 24) | ((tl() & 255) << 16) | ((tl() & 255) << 8) | (tl() & 255);
        }
        byte[] bArr = azVar.j;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        this.xt = j - 4;
        if (i8 == i2) {
            this.j = azVar.xt();
            av.j(azVar);
        } else {
            azVar.xt = i8;
        }
        return i9;
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public cw tj() {
        return this;
    }

    public String r(long j) throws EOFException {
        return j(j, tj.j);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        az azVar = this.j;
        if (azVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), azVar.cw - azVar.xt);
        byteBuffer.put(azVar.j, azVar.xt, iMin);
        int i = azVar.xt + iMin;
        azVar.xt = i;
        this.xt -= (long) iMin;
        if (i == azVar.cw) {
            this.j = azVar.xt();
            av.j(azVar);
        }
        return iMin;
    }

    public String toString() {
        return kt().toString();
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public boolean up() {
        return this.xt == 0;
    }

    public final void w() {
        try {
            tl(this.xt);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            az azVarUp = up(1);
            int iMin = Math.min(i, 8192 - azVarUp.cw);
            byteBuffer.get(azVarUp.j, azVarUp.cw, iMin);
            i -= iMin;
            azVarUp.cw += iMin;
        }
        this.xt += (long) iRemaining;
        return iRemaining;
    }

    public m ws() throws EOFException {
        return new m(i());
    }

    public final long ae() {
        long j = this.xt;
        if (j == 0) {
            return 0L;
        }
        az azVar = this.j.ae;
        int i = azVar.cw;
        return (i >= 8192 || !azVar.up) ? j : j - ((long) (i - azVar.xt));
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public short g() {
        long j = this.xt;
        if (j < 2) {
            throw new IllegalStateException("size < 2: " + this.xt);
        }
        az azVar = this.j;
        int i = azVar.xt;
        int i2 = azVar.cw;
        if (i2 - i < 2) {
            return (short) (((tl() & 255) << 8) | (tl() & 255));
        }
        byte[] bArr = azVar.j;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
        this.xt = j - 2;
        if (i4 == i2) {
            this.j = azVar.xt();
            av.j(azVar);
        } else {
            azVar.xt = i4;
        }
        return (short) i5;
    }

    public final cw j(cw cwVar, long j, long j2) {
        if (cwVar == null) {
            throw new IllegalArgumentException("out == null");
        }
        tj.j(this.xt, j, j2);
        if (j2 == 0) {
            return this;
        }
        cwVar.xt += j2;
        az azVar = this.j;
        while (true) {
            int i = azVar.cw;
            int i2 = azVar.xt;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            azVar = azVar.m;
        }
        while (j2 > 0) {
            az azVarJ = azVar.j();
            int i3 = (int) (((long) azVarJ.xt) + j);
            azVarJ.xt = i3;
            azVarJ.cw = Math.min(i3 + ((int) j2), azVarJ.cw);
            az azVar2 = cwVar.j;
            if (azVar2 == null) {
                azVarJ.ae = azVarJ;
                azVarJ.m = azVarJ;
                cwVar.j = azVarJ;
            } else {
                azVar2.ae.j(azVarJ);
            }
            j2 -= (long) (azVarJ.cw - azVarJ.xt);
            azVar = azVar.m;
            j = 0;
        }
        return this;
    }

    String m(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (xt(j2) == 13) {
                String strR = r(j2);
                tl(2L);
                return strR;
            }
        }
        String strR2 = r(j);
        tl(1L);
        return strR2;
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public short qv() {
        return tj.j(g());
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public cw ae(int i) {
        az azVarUp = up(4);
        byte[] bArr = azVarUp.j;
        int i2 = azVarUp.cw;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        azVarUp.cw = i5 + 1;
        this.xt += 4;
        return this;
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public byte tl() {
        long j = this.xt;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        az azVar = this.j;
        int i = azVar.xt;
        int i2 = azVar.cw;
        int i3 = i + 1;
        byte b2 = azVar.j[i];
        this.xt = j - 1;
        if (i3 == i2) {
            this.j = azVar.xt();
            av.j(azVar);
        } else {
            azVar.xt = i3;
        }
        return b2;
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public String up(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: ".concat(String.valueOf(j)));
        }
        long j2 = LocationRequestCompat.PASSIVE_INTERVAL;
        if (j != LocationRequestCompat.PASSIVE_INTERVAL) {
            j2 = j + 1;
        }
        long j3 = j((byte) 10, 0L, j2);
        if (j3 != -1) {
            return m(j3);
        }
        if (j2 < xt() && xt(j2 - 1) == 13 && xt(j2) == 10) {
            return m(j2);
        }
        cw cwVar = new cw();
        j(cwVar, 0L, Math.min(32L, xt()));
        throw new EOFException("\\n not found: limit=" + Math.min(xt(), j) + " content=" + cwVar.ws().up() + (char) 8230);
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public int vl() {
        return tj.j(oq());
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public m cw(long j) throws EOFException {
        return new m(ae(j));
    }

    public final long xt() {
        return this.xt;
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    /* JADX INFO: renamed from: cw, reason: merged with bridge method [inline-methods] */
    public cw tl(int i) {
        az azVarUp = up(2);
        byte[] bArr = azVarUp.j;
        int i2 = azVarUp.cw;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        azVarUp.cw = i3 + 1;
        this.xt += 2;
        return this;
    }

    public final byte xt(long j) {
        int i;
        tj.j(this.xt, j, 1L);
        long j2 = this.xt;
        if (j2 - j > j) {
            az azVar = this.j;
            while (true) {
                int i2 = azVar.cw;
                int i3 = azVar.xt;
                long j3 = i2 - i3;
                if (j < j3) {
                    return azVar.j[i3 + ((int) j)];
                }
                j -= j3;
                azVar = azVar.m;
            }
        } else {
            long j4 = j - j2;
            try {
                az azVar2 = this.j;
                do {
                    azVar2 = azVar2.ae;
                    int i4 = azVar2.cw;
                    i = azVar2.xt;
                    j4 += (long) (i4 - i);
                } while (j4 < 0);
                return azVar2.j[i + ((int) j4)];
            } catch (NullPointerException unused) {
                return (byte) 0;
            }
        }
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public byte[] ae(long j) throws EOFException {
        tj.j(this.xt, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            j(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
    }

    public final m m(int i) {
        if (i == 0) {
            return m.xt;
        }
        return new i(this, i);
    }

    az up(int i) {
        if (i > 0 && i <= 8192) {
            az azVar = this.j;
            if (azVar == null) {
                az azVarJ = av.j();
                this.j = azVarJ;
                azVarJ.ae = azVarJ;
                azVarJ.m = azVarJ;
                return azVarJ;
            }
            az azVar2 = azVar.ae;
            return (azVar2.cw + i > 8192 || !azVar2.up) ? azVar2.j(av.j()) : azVar2;
        }
        throw new IllegalArgumentException();
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public void tl(long j) throws EOFException {
        az azVar;
        while (j > 0 && (azVar = this.j) != null) {
            int iMin = (int) Math.min(j, azVar.cw - azVar.xt);
            long j2 = iMin;
            this.xt -= j2;
            j -= j2;
            az azVar2 = this.j;
            int i = azVar2.xt + iMin;
            azVar2.xt = i;
            if (i == azVar2.cw) {
                this.j = azVar2.xt();
                av.j(azVar2);
            }
        }
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
    public cw cw(byte[] bArr) {
        if (bArr != null) {
            return cw(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public cw vl(long j) {
        boolean z;
        if (j == 0) {
            return g(48);
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return xt("-9223372036854775808");
            }
            z = true;
        } else {
            z = false;
        }
        if (j >= 100000000) {
            i = j < 1000000000000L ? j < 10000000000L ? j < C.NANOS_PER_SECOND ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) {
            i = j < C.MICROS_PER_SECOND ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i = 2;
        }
        if (z) {
            i++;
        }
        az azVarUp = up(i);
        byte[] bArr = azVarUp.j;
        int i2 = azVarUp.cw + i;
        while (j != 0) {
            i2--;
            bArr[i2] = cw[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = Framer.STDIN_FRAME_PREFIX;
        }
        azVarUp.cw += i;
        this.xt += (long) i;
        return this;
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public String j(Charset charset) {
        try {
            return j(this.xt, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
    public cw cw(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            tj.j(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                az azVarUp = up(1);
                int iMin = Math.min(i3 - i, 8192 - azVarUp.cw);
                System.arraycopy(bArr, i, azVarUp.j, azVarUp.cw, iMin);
                i += iMin;
                azVarUp.cw += iMin;
            }
            this.xt += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    /* JADX INFO: renamed from: oq, reason: merged with bridge method [inline-methods] */
    public cw qv(long j) {
        if (j == 0) {
            return g(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        az azVarUp = up(iNumberOfTrailingZeros);
        byte[] bArr = azVarUp.j;
        int i = azVarUp.cw;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = cw[(int) (15 & j)];
            j >>>= 4;
        }
        azVarUp.cw += iNumberOfTrailingZeros;
        this.xt += (long) iNumberOfTrailingZeros;
        return this;
    }

    public String j(long j, Charset charset) throws EOFException {
        tj.j(this.xt, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return "";
        }
        az azVar = this.j;
        int i = azVar.xt;
        if (((long) i) + j > azVar.cw) {
            return new String(ae(j), charset);
        }
        String str = new String(azVar.j, i, (int) j, charset);
        int i2 = (int) (((long) azVar.xt) + j);
        azVar.xt = i2;
        this.xt -= j;
        if (i2 == azVar.cw) {
            this.j = azVar.xt();
            av.j(azVar);
        }
        return str;
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
    public cw g(int i) {
        az azVarUp = up(1);
        byte[] bArr = azVarUp.j;
        int i2 = azVarUp.cw;
        azVarUp.cw = i2 + 1;
        bArr[i2] = (byte) i;
        this.xt++;
        return this;
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public void j(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iJ = j(bArr, i, bArr.length - i);
            if (iJ == -1) {
                throw new EOFException();
            }
            i += iJ;
        }
    }

    public int j(byte[] bArr, int i, int i2) {
        tj.j(bArr.length, i, i2);
        az azVar = this.j;
        if (azVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, azVar.cw - azVar.xt);
        System.arraycopy(azVar.j, azVar.xt, bArr, i, iMin);
        int i3 = azVar.xt + iMin;
        azVar.xt = i3;
        this.xt -= (long) iMin;
        if (i3 == azVar.cw) {
            this.j = azVar.xt();
            av.j(azVar);
        }
        return iMin;
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public cw xt(m mVar) {
        if (mVar != null) {
            mVar.j(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    @Override // com.bytedance.sdk.component.cw.j.r
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public cw xt(String str) {
        return j(str, 0, str.length());
    }

    public cw j(String str, int i, int i2) {
        char cCharAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
            }
            while (i < i2) {
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 < 128) {
                    az azVarUp = up(1);
                    byte[] bArr = azVarUp.j;
                    int i3 = azVarUp.cw - i;
                    int iMin = Math.min(i2, 8192 - i3);
                    int i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt2;
                    while (true) {
                        i = i4;
                        if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                            break;
                        }
                        i4 = i + 1;
                        bArr[i + i3] = (byte) cCharAt;
                    }
                    int i5 = azVarUp.cw;
                    int i6 = (i3 + i) - i5;
                    azVarUp.cw = i5 + i6;
                    this.xt += (long) i6;
                } else {
                    if (cCharAt2 < 2048) {
                        g((cCharAt2 >> 6) | 192);
                        g((cCharAt2 & '?') | 128);
                    } else if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                        int i7 = i + 1;
                        char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                        if (cCharAt2 <= 56319 && cCharAt3 >= 56320 && cCharAt3 <= 57343) {
                            int i8 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                            g((i8 >> 18) | MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA);
                            g(((i8 >> 12) & 63) | 128);
                            g(((i8 >> 6) & 63) | 128);
                            g((i8 & 63) | 128);
                            i += 2;
                        } else {
                            g(63);
                            i = i7;
                        }
                    } else {
                        g((cCharAt2 >> '\f') | 224);
                        g(((cCharAt2 >> 6) & 63) | 128);
                        g((cCharAt2 & '?') | 128);
                    }
                    i++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }

    public cw j(int i) {
        if (i < 128) {
            g(i);
        } else if (i < 2048) {
            g((i >> 6) | 192);
            g((i & 63) | 128);
        } else if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                g(63);
            } else {
                g((i >> 12) | 224);
                g(((i >> 6) & 63) | 128);
                g((i & 63) | 128);
            }
        } else if (i <= 1114111) {
            g((i >> 18) | MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA);
            g(((i >> 12) & 63) | 128);
            g(((i >> 6) & 63) | 128);
            g((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    public cw j(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
            }
            if (charset != null) {
                if (charset.equals(tj.j)) {
                    return j(str, i, i2);
                }
                byte[] bytes = str.substring(i, i2).getBytes(charset);
                return cw(bytes, 0, bytes.length);
            }
            throw new IllegalArgumentException("charset == null");
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }

    public long j(mi miVar) throws IOException {
        if (miVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long j2 = miVar.j(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (j2 == -1) {
                return j;
            }
            j += j2;
        }
    }

    @Override // com.bytedance.sdk.component.cw.j.mi
    public long j(cw cwVar, long j) {
        if (cwVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j >= 0) {
            long j2 = this.xt;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            cwVar.a_(this, j);
            return j;
        }
        throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public long j(byte b2) {
        return j(b2, 0L, LocationRequestCompat.PASSIVE_INTERVAL);
    }

    public long j(byte b2, long j, long j2) {
        az azVar;
        long j3 = 0;
        if (j >= 0 && j2 >= j) {
            long j4 = this.xt;
            long j5 = j2 > j4 ? j4 : j2;
            if (j == j5 || (azVar = this.j) == null) {
                return -1L;
            }
            if (j4 - j < j) {
                while (j4 > j) {
                    azVar = azVar.ae;
                    j4 -= (long) (azVar.cw - azVar.xt);
                }
            } else {
                while (true) {
                    long j6 = ((long) (azVar.cw - azVar.xt)) + j3;
                    if (j6 >= j) {
                        break;
                    }
                    azVar = azVar.m;
                    j3 = j6;
                }
                j4 = j3;
            }
            long j7 = j;
            while (j4 < j5) {
                byte[] bArr = azVar.j;
                int iMin = (int) Math.min(azVar.cw, (((long) azVar.xt) + j5) - j4);
                for (int i = (int) ((((long) azVar.xt) + j7) - j4); i < iMin; i++) {
                    if (bArr[i] == b2) {
                        return ((long) (i - azVar.xt)) + j4;
                    }
                }
                j4 += (long) (azVar.cw - azVar.xt);
                azVar = azVar.m;
                j7 = j4;
            }
            return -1L;
        }
        throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.xt), Long.valueOf(j), Long.valueOf(j2)));
    }

    @Override // com.bytedance.sdk.component.cw.j.up
    public boolean j(long j, m mVar) {
        return j(j, mVar, 0, mVar.ae());
    }

    public boolean j(long j, m mVar, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || this.xt - j < i2 || mVar.ae() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (xt(((long) i3) + j) != mVar.j(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.cw.j.w
    public kt j() {
        return kt.cw;
    }
}
