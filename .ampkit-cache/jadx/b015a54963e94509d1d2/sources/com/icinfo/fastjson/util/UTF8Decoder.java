package com.icinfo.fastjson.util;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.taobao.accs.data.Message;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;

/* JADX INFO: loaded from: classes4.dex */
public class UTF8Decoder extends CharsetDecoder {
    private static final Charset charset = Charset.forName("UTF-8");

    public UTF8Decoder() {
        super(charset, 1.0f, 1.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0091, code lost:
    
        return xflow(r13, r2, r6, r14, r8, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c9, code lost:
    
        return xflow(r13, r2, r6, r14, r8, 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x012f, code lost:
    
        return xflow(r13, r2, r6, r14, r8, 4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private CoderResult decodeArrayLoop(ByteBuffer byteBuffer, CharBuffer charBuffer) {
        int i;
        int i2;
        byte[] bArrArray = byteBuffer.array();
        int iPosition = byteBuffer.position() + byteBuffer.arrayOffset();
        int iLimit = byteBuffer.limit() + byteBuffer.arrayOffset();
        char[] cArrArray = charBuffer.array();
        int iPosition2 = charBuffer.position() + charBuffer.arrayOffset();
        int iLimit2 = charBuffer.limit() + charBuffer.arrayOffset();
        int iMin = Math.min(iLimit - iPosition, iLimit2 - iPosition2) + iPosition2;
        while (iPosition2 < iMin) {
            byte b2 = bArrArray[iPosition];
            if (b2 < 0) {
                break;
            }
            iPosition++;
            cArrArray[iPosition2] = (char) b2;
            iPosition2++;
        }
        loop1: while (true) {
            i = iPosition2;
            while (iPosition < iLimit) {
                byte b3 = bArrArray[iPosition];
                if (b3 < 0) {
                    if ((b3 >> 5) == -2) {
                        if (iLimit - iPosition < 2 || i >= iLimit2) {
                            break loop1;
                        }
                        byte b4 = bArrArray[iPosition + 1];
                        if (isMalformed2(b3, b4)) {
                            return malformed(byteBuffer, iPosition, charBuffer, i, 2);
                        }
                        i2 = i + 1;
                        cArrArray[i] = (char) (((b3 << 6) ^ b4) ^ 3968);
                        iPosition += 2;
                    } else if ((b3 >> 4) == -2) {
                        if (iLimit - iPosition < 3 || i >= iLimit2) {
                            break loop1;
                        }
                        byte b5 = bArrArray[iPosition + 1];
                        byte b6 = bArrArray[iPosition + 2];
                        if (isMalformed3(b3, b5, b6)) {
                            return malformed(byteBuffer, iPosition, charBuffer, i, 3);
                        }
                        i2 = i + 1;
                        cArrArray[i] = (char) ((((b3 << 12) ^ (b5 << 6)) ^ b6) ^ 8064);
                        iPosition += 3;
                    } else {
                        if ((b3 >> 3) != -2) {
                            return malformed(byteBuffer, iPosition, charBuffer, i, 1);
                        }
                        if (iLimit - iPosition < 4 || iLimit2 - i < 2) {
                            break loop1;
                        }
                        byte b7 = bArrArray[iPosition + 1];
                        byte b8 = bArrArray[iPosition + 2];
                        byte b9 = bArrArray[iPosition + 3];
                        int i3 = ((b3 & 7) << 18) | ((b7 & 63) << 12) | ((b8 & 63) << 6) | (b9 & 63);
                        if (isMalformed4(b7, b8, b9) || i3 < 65536 || i3 > 1114111) {
                            break loop1;
                        }
                        int i4 = i + 1;
                        int i5 = i3 - 65536;
                        cArrArray[i] = (char) (((i5 >> 10) & Message.EXT_HEADER_VALUE_MAX_LEN) | 55296);
                        i = i4 + 1;
                        cArrArray[i4] = (char) ((i5 & Message.EXT_HEADER_VALUE_MAX_LEN) | 56320);
                        iPosition += 4;
                    }
                    i = i2;
                } else {
                    if (i >= iLimit2) {
                        return xflow(byteBuffer, iPosition, iLimit, charBuffer, i, 1);
                    }
                    iPosition2 = i + 1;
                    cArrArray[i] = (char) b3;
                    iPosition++;
                }
            }
            return xflow(byteBuffer, iPosition, iLimit, charBuffer, i, 0);
        }
        return malformed(byteBuffer, iPosition, charBuffer, i, 4);
    }

    private static boolean isMalformed2(int i, int i2) {
        return (i & 30) == 0 || (i2 & 192) != 128;
    }

    private static boolean isMalformed3(int i, int i2, int i3) {
        return ((i != -32 || (i2 & 224) != 128) && (i2 & 192) == 128 && (i3 & 192) == 128) ? false : true;
    }

    private static boolean isMalformed4(int i, int i2, int i3) {
        return ((i & 192) == 128 && (i2 & 192) == 128 && (i3 & 192) == 128) ? false : true;
    }

    private static boolean isNotContinuation(int i) {
        return (i & 192) != 128;
    }

    private static CoderResult lookupN(ByteBuffer byteBuffer, int i) {
        for (int i2 = 1; i2 < i; i2++) {
            if (isNotContinuation(byteBuffer.get())) {
                return CoderResult.malformedForLength(i2);
            }
        }
        return CoderResult.malformedForLength(i);
    }

    private static CoderResult malformed(ByteBuffer byteBuffer, int i, CharBuffer charBuffer, int i2, int i3) {
        byteBuffer.position(i - byteBuffer.arrayOffset());
        CoderResult coderResultMalformedN = malformedN(byteBuffer, i3);
        byteBuffer.position(i);
        charBuffer.position(i2);
        return coderResultMalformedN;
    }

    public static CoderResult malformedN(ByteBuffer byteBuffer, int i) {
        int i2 = 1;
        if (i == 1) {
            byte b2 = byteBuffer.get();
            return (b2 >> 2) == -2 ? byteBuffer.remaining() < 4 ? CoderResult.UNDERFLOW : lookupN(byteBuffer, 5) : (b2 >> 1) == -2 ? byteBuffer.remaining() < 5 ? CoderResult.UNDERFLOW : lookupN(byteBuffer, 6) : CoderResult.malformedForLength(1);
        }
        if (i == 2) {
            return CoderResult.malformedForLength(1);
        }
        if (i != 3) {
            if (i != 4) {
                throw new IllegalStateException();
            }
            int i3 = byteBuffer.get() & 255;
            int i4 = byteBuffer.get() & 255;
            return (i3 > 244 || (i3 == 240 && (i4 < 144 || i4 > 191)) || ((i3 == 244 && (i4 & MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA) != 128) || isNotContinuation(i4))) ? CoderResult.malformedForLength(1) : isNotContinuation(byteBuffer.get()) ? CoderResult.malformedForLength(2) : CoderResult.malformedForLength(3);
        }
        byte b3 = byteBuffer.get();
        byte b4 = byteBuffer.get();
        if ((b3 != -32 || (b4 & 224) != 128) && !isNotContinuation(b4)) {
            i2 = 2;
        }
        return CoderResult.malformedForLength(i2);
    }

    private static CoderResult xflow(Buffer buffer, int i, int i2, Buffer buffer2, int i3, int i4) {
        buffer.position(i);
        buffer2.position(i3);
        return (i4 == 0 || i2 - i < i4) ? CoderResult.UNDERFLOW : CoderResult.OVERFLOW;
    }

    @Override // java.nio.charset.CharsetDecoder
    public CoderResult decodeLoop(ByteBuffer byteBuffer, CharBuffer charBuffer) {
        return decodeArrayLoop(byteBuffer, charBuffer);
    }
}
