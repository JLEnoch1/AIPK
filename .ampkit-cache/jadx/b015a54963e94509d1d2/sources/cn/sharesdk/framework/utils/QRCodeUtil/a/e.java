package cn.sharesdk.framework.utils.QRCodeUtil.a;

import cn.sharesdk.framework.utils.QRCodeUtil.WriterException;
import cn.sharesdk.framework.utils.QRCodeUtil.n;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[][] f2825a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[][] f2826b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[][] f2827c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS, -1}, new int[]{6, 34, 60, 86, 112, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME, -1}, new int[]{6, 30, 58, 86, 114, MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO, -1}, new int[]{6, 34, 62, 90, 118, MediaPlayer.MEDIA_PLAYER_OPTION_LAZY_SEEK, -1}, new int[]{6, 30, 54, 78, 102, 126, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA, 158}, new int[]{6, 32, 58, 84, 110, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH, 162}, new int[]{6, 26, 54, 82, 110, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME, 166}, new int[]{6, 30, 58, 86, 114, MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO, 170}};
    private static final int[][] d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    static void a(b bVar) {
        bVar.a((byte) -1);
    }

    static void b(n nVar, b bVar) throws WriterException {
        if (nVar.a() < 7) {
            return;
        }
        cn.sharesdk.framework.utils.QRCodeUtil.b bVar2 = new cn.sharesdk.framework.utils.QRCodeUtil.b();
        a(nVar, bVar2);
        int i = 17;
        for (int i2 = 0; i2 < 6; i2++) {
            for (int i3 = 0; i3 < 3; i3++) {
                boolean zA = bVar2.a(i);
                i--;
                bVar.a(i2, (bVar.a() - 11) + i3, zA);
                bVar.a((bVar.a() - 11) + i3, i2, zA);
            }
        }
    }

    private static boolean b(int i) {
        return i == -1;
    }

    private static void c(b bVar) throws WriterException {
        if (bVar.a(8, bVar.a() - 8) == 0) {
            throw new WriterException();
        }
        bVar.a(8, bVar.a() - 8, 1);
    }

    private static void d(int i, int i2, b bVar) {
        for (int i3 = 0; i3 < 7; i3++) {
            int[] iArr = f2825a[i3];
            for (int i4 = 0; i4 < 7; i4++) {
                bVar.a(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    static void a(cn.sharesdk.framework.utils.QRCodeUtil.b bVar, cn.sharesdk.framework.utils.QRCodeUtil.f fVar, n nVar, int i, b bVar2) throws WriterException {
        a(bVar2);
        a(nVar, bVar2);
        a(fVar, i, bVar2);
        b(nVar, bVar2);
        a(bVar, i, bVar2);
    }

    private static void d(b bVar) throws WriterException {
        int length = f2825a[0].length;
        d(0, 0, bVar);
        d(bVar.b() - length, 0, bVar);
        d(0, bVar.b() - length, bVar);
        a(0, 7, bVar);
        a(bVar.b() - 8, 7, bVar);
        a(0, bVar.b() - 8, bVar);
        b(7, 0, bVar);
        b((bVar.a() - 7) - 1, 0, bVar);
        b(7, bVar.a() - 7, bVar);
    }

    private static void c(int i, int i2, b bVar) {
        for (int i3 = 0; i3 < 5; i3++) {
            int[] iArr = f2826b[i3];
            for (int i4 = 0; i4 < 5; i4++) {
                bVar.a(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    private static void c(n nVar, b bVar) {
        if (nVar.a() < 2) {
            return;
        }
        int[] iArr = f2827c[nVar.a() - 1];
        for (int i : iArr) {
            if (i >= 0) {
                for (int i2 : iArr) {
                    if (i2 >= 0 && b(bVar.a(i2, i))) {
                        c(i2 - 2, i - 2, bVar);
                    }
                }
            }
        }
    }

    static void a(n nVar, b bVar) throws WriterException {
        d(bVar);
        c(bVar);
        c(nVar, bVar);
        b(bVar);
    }

    private static void b(b bVar) {
        int i = 8;
        while (i < bVar.b() - 8) {
            int i2 = i + 1;
            int i3 = i2 % 2;
            if (b(bVar.a(i, 6))) {
                bVar.a(i, 6, i3);
            }
            if (b(bVar.a(6, i))) {
                bVar.a(6, i, i3);
            }
            i = i2;
        }
    }

    static void a(cn.sharesdk.framework.utils.QRCodeUtil.f fVar, int i, b bVar) throws WriterException {
        cn.sharesdk.framework.utils.QRCodeUtil.b bVar2 = new cn.sharesdk.framework.utils.QRCodeUtil.b();
        a(fVar, i, bVar2);
        for (int i2 = 0; i2 < bVar2.a(); i2++) {
            boolean zA = bVar2.a((bVar2.a() - 1) - i2);
            int[] iArr = d[i2];
            bVar.a(iArr[0], iArr[1], zA);
            if (i2 < 8) {
                bVar.a((bVar.b() - i2) - 1, 8, zA);
            } else {
                bVar.a(8, (bVar.a() - 7) + (i2 - 8), zA);
            }
        }
    }

    private static void b(int i, int i2, b bVar) throws WriterException {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (b(bVar.a(i, i4))) {
                bVar.a(i, i4, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    static void a(cn.sharesdk.framework.utils.QRCodeUtil.b bVar, int i, b bVar2) throws WriterException {
        boolean zA;
        int iB = bVar2.b() - 1;
        int iA = bVar2.a() - 1;
        int i2 = 0;
        int i3 = -1;
        while (iB > 0) {
            if (iB == 6) {
                iB--;
            }
            while (iA >= 0 && iA < bVar2.a()) {
                for (int i4 = 0; i4 < 2; i4++) {
                    int i5 = iB - i4;
                    if (b(bVar2.a(i5, iA))) {
                        if (i2 < bVar.a()) {
                            zA = bVar.a(i2);
                            i2++;
                        } else {
                            zA = false;
                        }
                        if (i != -1 && d.a(i, i5, iA)) {
                            zA = !zA;
                        }
                        bVar2.a(i5, iA, zA);
                    }
                }
                iA += i3;
            }
            i3 = -i3;
            iA += i3;
            iB -= 2;
        }
        if (i2 == bVar.a()) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i2 + '/' + bVar.a());
    }

    static int a(int i) {
        return 32 - Integer.numberOfLeadingZeros(i);
    }

    static int a(int i, int i2) {
        if (i2 != 0) {
            int iA = a(i2);
            int iA2 = i << (iA - 1);
            while (a(iA2) >= iA) {
                iA2 ^= i2 << (a(iA2) - iA);
            }
            return iA2;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    static void a(cn.sharesdk.framework.utils.QRCodeUtil.f fVar, int i, cn.sharesdk.framework.utils.QRCodeUtil.b bVar) throws WriterException {
        if (f.b(i)) {
            int iA = (fVar.a() << 3) | i;
            bVar.a(iA, 5);
            bVar.a(a(iA, 1335), 10);
            cn.sharesdk.framework.utils.QRCodeUtil.b bVar2 = new cn.sharesdk.framework.utils.QRCodeUtil.b();
            bVar2.a(21522, 15);
            bVar.b(bVar2);
            if (bVar.a() == 15) {
                return;
            }
            throw new WriterException("should not happen but we got: " + bVar.a());
        }
        throw new WriterException("Invalid mask pattern");
    }

    static void a(n nVar, cn.sharesdk.framework.utils.QRCodeUtil.b bVar) throws WriterException {
        bVar.a(nVar.a(), 6);
        bVar.a(a(nVar.a(), 7973), 12);
        if (bVar.a() == 18) {
            return;
        }
        throw new WriterException("should not happen but we got: " + bVar.a());
    }

    private static void a(int i, int i2, b bVar) throws WriterException {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (b(bVar.a(i4, i2))) {
                bVar.a(i4, i2, 0);
            } else {
                throw new WriterException();
            }
        }
    }
}
