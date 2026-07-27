package com.bytedance.sdk.component.cw.xt.j.up;

import androidx.core.view.PointerIconCompat;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.umeng.analytics.pro.ei;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class qv {
    private final j r = new j();
    private static final int[] j = {8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW, PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW, 4090, 8185, 21, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, 2042, PointerIconCompat.TYPE_ZOOM_IN, PointerIconCompat.TYPE_ZOOM_OUT, MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN, 2043, 250, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR, 32764, 32, 4091, 1020, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF, 115, MediaPlayer.MEDIA_PLAYER_OPTION_ACCURATE_LAYOUT, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, 116, 117, 40, 41, 42, 7, 43, 118, 44, 8, 9, 45, 119, 120, 121, 122, 123, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};
    private static final byte[] xt = {ei.k, 23, 28, 28, 28, 28, 28, 28, 28, 24, 30, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 28, 6, 10, 10, 12, ei.k, 6, 8, 11, 10, 10, 8, 11, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, ei.m, 6, 12, 10, ei.k, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, ei.k, 19, ei.k, ei.l, 6, ei.m, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, ei.m, 11, ei.l, ei.k, 28, 20, 22, 20, 20, 22, 22, 22, 23, 22, 23, 23, 23, 23, 23, 24, 23, 24, 24, 22, 23, 24, 23, 23, 23, 23, 21, 22, 23, 22, 23, 23, 24, 22, 21, 20, 22, 22, 23, 23, 21, 23, 22, 22, 24, 21, 22, 23, 23, 21, 21, 22, 21, 23, 22, 23, 23, 20, 22, 22, 22, 23, 22, 22, 23, 26, 26, 20, 19, 22, 23, 22, 25, 26, 26, 26, 27, 27, 26, 24, 25, 19, 21, 26, 27, 27, 26, 27, 24, 21, 21, 26, 26, 28, 27, 27, 27, 20, 24, 20, 21, 22, 21, 21, 23, 22, 22, 25, 25, 24, 24, 26, 23, 26, 27, 26, 26, 27, 27, 27, 27, 27, 28, 27, 27, 27, 27, 27, 26};
    private static final qv cw = new qv();

    private qv() {
        xt();
    }

    public static qv j() {
        return cw;
    }

    private void xt() {
        int i = 0;
        while (true) {
            byte[] bArr = xt;
            if (i >= bArr.length) {
                return;
            }
            j(i, j[i], bArr[i]);
            i++;
        }
    }

    void j(com.bytedance.sdk.component.cw.j.m mVar, com.bytedance.sdk.component.cw.j.r rVar) throws IOException {
        long j2 = 0;
        int i = 0;
        for (int i2 = 0; i2 < mVar.ae(); i2++) {
            int iJ = mVar.j(i2) & 255;
            int i3 = j[iJ];
            byte b2 = xt[iJ];
            j2 = (j2 << b2) | ((long) i3);
            i += b2;
            while (i >= 8) {
                i -= 8;
                rVar.g((int) (j2 >> i));
            }
        }
        if (i > 0) {
            rVar.g((int) ((j2 << (8 - i)) | ((long) (255 >>> i))));
        }
    }

    private static final class j {
        final int cw;
        final j[] j;
        final int xt;

        j() {
            this.j = new j[256];
            this.xt = 0;
            this.cw = 0;
        }

        j(int i, int i2) {
            this.j = null;
            this.xt = i;
            int i3 = i2 & 7;
            this.cw = i3 == 0 ? 8 : i3;
        }
    }

    int j(com.bytedance.sdk.component.cw.j.m mVar) {
        long j2 = 0;
        for (int i = 0; i < mVar.ae(); i++) {
            j2 += (long) xt[mVar.j(i) & 255];
        }
        return (int) ((j2 + 7) >> 3);
    }

    byte[] j(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        j jVar = this.r;
        int i = 0;
        int i2 = 0;
        for (byte b2 : bArr) {
            i = (i << 8) | (b2 & 255);
            i2 += 8;
            while (i2 >= 8) {
                jVar = jVar.j[(i >>> (i2 - 8)) & 255];
                if (jVar.j == null) {
                    byteArrayOutputStream.write(jVar.xt);
                    i2 -= jVar.cw;
                    jVar = this.r;
                } else {
                    i2 -= 8;
                }
            }
        }
        while (i2 > 0) {
            j jVar2 = jVar.j[(i << (8 - i2)) & 255];
            if (jVar2.j != null || jVar2.cw > i2) {
                break;
            }
            byteArrayOutputStream.write(jVar2.xt);
            i2 -= jVar2.cw;
            jVar = this.r;
        }
        return byteArrayOutputStream.toByteArray();
    }

    private void j(int i, int i2, byte b2) {
        j jVar = new j(i, b2);
        j jVar2 = this.r;
        while (b2 > 8) {
            b2 = (byte) (b2 - 8);
            int i3 = (i2 >>> b2) & 255;
            j[] jVarArr = jVar2.j;
            if (jVarArr != null) {
                if (jVarArr[i3] == null) {
                    jVarArr[i3] = new j();
                }
                jVar2 = jVar2.j[i3];
            } else {
                throw new IllegalStateException("invalid dictionary: prefix not unique");
            }
        }
        int i4 = 8 - b2;
        int i5 = (i2 << i4) & 255;
        int i6 = 1 << i4;
        for (int i7 = i5; i7 < i5 + i6; i7++) {
            jVar2.j[i7] = jVar;
        }
    }
}
