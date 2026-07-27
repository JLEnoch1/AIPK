package com.cntrust.securecore.utils;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PushbackInputStream;

/* JADX INFO: loaded from: classes3.dex */
public class BASE64Decoder extends CharacterDecoder {
    private static final char[] pem_array = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
    private static final byte[] pem_convert_array = new byte[256];
    public byte[] decode_buffer = new byte[4];

    static {
        int i = 0;
        for (int i2 = 0; i2 < 255; i2++) {
            pem_convert_array[i2] = -1;
        }
        while (true) {
            char[] cArr = pem_array;
            if (i >= cArr.length) {
                return;
            }
            pem_convert_array[cArr[i]] = (byte) i;
            i++;
        }
    }

    @Override // com.cntrust.securecore.utils.CharacterDecoder
    public int bytesPerAtom() {
        return 4;
    }

    @Override // com.cntrust.securecore.utils.CharacterDecoder
    public int bytesPerLine() {
        return 72;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b4  */
    @Override // com.cntrust.securecore.utils.CharacterDecoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void decodeAtom(PushbackInputStream pushbackInputStream, OutputStream outputStream, int i) throws IOException {
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        if (i < 2) {
            throw new CEFormatException("BASE64Decoder: Not enough bytes for an atom.");
        }
        while (true) {
            int i2 = pushbackInputStream.read();
            byte b6 = -1;
            if (i2 == -1) {
                throw new CEStreamExhausted();
            }
            if (i2 != 10 && i2 != 13) {
                byte[] bArr = this.decode_buffer;
                bArr[0] = (byte) i2;
                if (readFully(pushbackInputStream, bArr, 1, i - 1) == -1) {
                    throw new CEStreamExhausted();
                }
                if (i > 3 && this.decode_buffer[3] == 61) {
                    i = 3;
                }
                if (i > 2 && this.decode_buffer[2] == 61) {
                    i = 2;
                }
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            b4 = -1;
                            b5 = -1;
                            b3 = -1;
                            if (i != 2) {
                                outputStream.write((byte) (((b3 >>> 4) & 3) | ((b6 << 2) & MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF)));
                                return;
                            } else if (i == 3) {
                                outputStream.write((byte) (((b6 << 2) & MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF) | (3 & (b3 >>> 4))));
                                outputStream.write((byte) (((b3 << 4) & MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA) | ((b4 >>> 2) & 15)));
                                return;
                            } else {
                                if (i != 4) {
                                    return;
                                }
                                outputStream.write((byte) (((b6 << 2) & MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF) | ((b3 >>> 4) & 3)));
                                outputStream.write((byte) (((b3 << 4) & MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA) | ((b4 >>> 2) & 15)));
                                outputStream.write((byte) (((b4 << 6) & 192) | (b5 & 63)));
                                return;
                            }
                        }
                        b6 = pem_convert_array[this.decode_buffer[3] & 255];
                    }
                    b2 = b6;
                    b6 = pem_convert_array[this.decode_buffer[2] & 255];
                } else {
                    b2 = -1;
                }
                byte[] bArr2 = pem_convert_array;
                byte[] bArr3 = this.decode_buffer;
                b3 = bArr2[bArr3[1] & 255];
                byte b7 = b2;
                b4 = b6;
                b6 = bArr2[bArr3[0] & 255];
                b5 = b7;
                if (i != 2) {
                }
            }
        }
    }
}
