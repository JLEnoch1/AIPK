package com.bytedance.sdk.component.xt.j.xt;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.facebook.stetho.dumpapp.Framer;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements cw, xt, Cloneable, ByteChannel {
    private static final byte[] cw = {48, Framer.STDOUT_FRAME_PREFIX, Framer.STDERR_FRAME_PREFIX, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    m j;
    long xt;

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    public String cw() {
        try {
            return j(this.xt, oq.j);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        long j = this.xt;
        if (j != jVar.xt) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        m mVar = this.j;
        m mVar2 = jVar.j;
        int i = mVar.xt;
        int i2 = mVar2.xt;
        while (j2 < this.xt) {
            long jMin = Math.min(mVar.cw - i, mVar2.cw - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (mVar.j[i] != mVar2.j[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == mVar.cw) {
                mVar = mVar.m;
                i = mVar.xt;
            }
            if (i2 == mVar2.cw) {
                mVar2 = mVar2.m;
                i2 = mVar2.xt;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    public int hashCode() {
        m mVar = this.j;
        if (mVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = mVar.cw;
            for (int i3 = mVar.xt; i3 < i2; i3++) {
                i = (i * 31) + mVar.j[i3];
            }
            mVar = mVar.m;
        } while (mVar != this.j);
        return i;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public boolean j() {
        return this.xt == 0;
    }

    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public j clone() {
        j jVar = new j();
        if (this.xt == 0) {
            return jVar;
        }
        m mVarJ = this.j.j();
        jVar.j = mVarJ;
        mVarJ.ae = mVarJ;
        mVarJ.m = mVarJ;
        m mVar = this.j;
        while (true) {
            mVar = mVar.m;
            if (mVar == this.j) {
                jVar.xt = this.xt;
                return jVar;
            }
            jVar.j.ae.j(mVar.j());
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        m mVar = this.j;
        if (mVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), mVar.cw - mVar.xt);
        byteBuffer.put(mVar.j, mVar.xt, iMin);
        int i = mVar.xt + iMin;
        mVar.xt = i;
        this.xt -= (long) iMin;
        if (i == mVar.cw) {
            this.j = mVar.xt();
            ae.j(mVar);
        }
        return iMin;
    }

    public String toString() {
        return up().toString();
    }

    public final r up() {
        long j = this.xt;
        if (j <= 2147483647L) {
            return r((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.xt);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            m mVarCw = cw(1);
            int iMin = Math.min(i, 8192 - mVarCw.cw);
            byteBuffer.get(mVarCw.j, mVarCw.cw, iMin);
            i -= iMin;
            mVarCw.cw += iMin;
        }
        this.xt += (long) iRemaining;
        return iRemaining;
    }

    public byte xt() {
        long j = this.xt;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        m mVar = this.j;
        int i = mVar.xt;
        int i2 = mVar.cw;
        int i3 = i + 1;
        byte b2 = mVar.j[i];
        this.xt = j - 1;
        if (i3 == i2) {
            this.j = mVar.xt();
            ae.j(mVar);
        } else {
            mVar.xt = i3;
        }
        return b2;
    }

    public String j(long j, Charset charset) throws EOFException {
        oq.j(this.xt, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return "";
        }
        m mVar = this.j;
        int i = mVar.xt;
        if (((long) i) + j > mVar.cw) {
            return new String(j(j), charset);
        }
        String str = new String(mVar.j, i, (int) j, charset);
        int i2 = (int) (((long) mVar.xt) + j);
        mVar.xt = i2;
        this.xt -= j;
        if (i2 == mVar.cw) {
            this.j = mVar.xt();
            ae.j(mVar);
        }
        return str;
    }

    m cw(int i) {
        if (i > 0 && i <= 8192) {
            m mVar = this.j;
            if (mVar == null) {
                m mVarJ = ae.j();
                this.j = mVarJ;
                mVarJ.ae = mVarJ;
                mVarJ.m = mVarJ;
                return mVarJ;
            }
            m mVar2 = mVar.ae;
            return (mVar2.cw + i > 8192 || !mVar2.up) ? mVar2.j(ae.j()) : mVar2;
        }
        throw new IllegalArgumentException();
    }

    public final r r(int i) {
        if (i == 0) {
            return r.cw;
        }
        return new tl(this, i);
    }

    public j xt(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            oq.j(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                m mVarCw = cw(1);
                int iMin = Math.min(i3 - i, 8192 - mVarCw.cw);
                System.arraycopy(bArr, i, mVarCw.j, mVarCw.cw, iMin);
                i += iMin;
                mVarCw.cw += iMin;
            }
            this.xt += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    public byte[] j(long j) throws EOFException {
        oq.j(this.xt, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            j(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
    }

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

    public j xt(int i) {
        m mVarCw = cw(1);
        byte[] bArr = mVarCw.j;
        int i2 = mVarCw.cw;
        mVarCw.cw = i2 + 1;
        bArr[i2] = (byte) i;
        this.xt++;
        return this;
    }

    public int j(byte[] bArr, int i, int i2) {
        oq.j(bArr.length, i, i2);
        m mVar = this.j;
        if (mVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, mVar.cw - mVar.xt);
        System.arraycopy(mVar.j, mVar.xt, bArr, i, iMin);
        int i3 = mVar.xt + iMin;
        mVar.xt = i3;
        this.xt -= (long) iMin;
        if (i3 == mVar.cw) {
            this.j = mVar.xt();
            ae.j(mVar);
        }
        return iMin;
    }

    public j xt(long j) {
        if (j == 0) {
            return xt(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        m mVarCw = cw(iNumberOfTrailingZeros);
        byte[] bArr = mVarCw.j;
        int i = mVarCw.cw;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = cw[(int) (15 & j)];
            j >>>= 4;
        }
        mVarCw.cw += iNumberOfTrailingZeros;
        this.xt += (long) iNumberOfTrailingZeros;
        return this;
    }

    public j j(String str) {
        return j(str, 0, str.length());
    }

    public j j(String str, int i, int i2) {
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
                    m mVarCw = cw(1);
                    byte[] bArr = mVarCw.j;
                    int i3 = mVarCw.cw - i;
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
                    int i5 = mVarCw.cw;
                    int i6 = (i3 + i) - i5;
                    mVarCw.cw = i5 + i6;
                    this.xt += (long) i6;
                } else {
                    if (cCharAt2 < 2048) {
                        xt((cCharAt2 >> 6) | 192);
                        xt((cCharAt2 & '?') | 128);
                    } else if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                        int i7 = i + 1;
                        char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                        if (cCharAt2 <= 56319 && cCharAt3 >= 56320 && cCharAt3 <= 57343) {
                            int i8 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                            xt((i8 >> 18) | MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA);
                            xt(((i8 >> 12) & 63) | 128);
                            xt(((i8 >> 6) & 63) | 128);
                            xt((i8 & 63) | 128);
                            i += 2;
                        } else {
                            xt(63);
                            i = i7;
                        }
                    } else {
                        xt((cCharAt2 >> '\f') | 224);
                        xt(((cCharAt2 >> 6) & 63) | 128);
                        xt((cCharAt2 & '?') | 128);
                    }
                    i++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }

    public j j(int i) {
        if (i < 128) {
            xt(i);
        } else if (i < 2048) {
            xt((i >> 6) | 192);
            xt((i & 63) | 128);
        } else if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                xt(63);
            } else {
                xt((i >> 12) | 224);
                xt(((i >> 6) & 63) | 128);
                xt((i & 63) | 128);
            }
        } else if (i <= 1114111) {
            xt((i >> 18) | MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA);
            xt(((i >> 12) & 63) | 128);
            xt(((i >> 6) & 63) | 128);
            xt((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    public j j(String str, int i, int i2, Charset charset) {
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
                if (charset.equals(oq.j)) {
                    return j(str, i, i2);
                }
                byte[] bytes = str.substring(i, i2).getBytes(charset);
                return xt(bytes, 0, bytes.length);
            }
            throw new IllegalArgumentException("charset == null");
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }
}
