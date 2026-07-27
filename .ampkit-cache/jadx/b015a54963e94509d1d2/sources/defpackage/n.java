package defpackage;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.ParserException;
import com.uc.crashsdk.export.LogType;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f24447a = {96000, 88200, 64000, 48000, 44100, LogType.UNEXP_KNOWN_REASON, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f24448b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f24449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f24450b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f24451c;

        private b(int i, int i2, String str) {
            this.f24449a = i;
            this.f24450b = i2;
            this.f24451c = str;
        }
    }

    public static byte[] a(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        int i5 = -1;
        while (true) {
            int[] iArr = f24447a;
            if (i4 >= iArr.length) {
                break;
            }
            if (i == iArr[i4]) {
                i5 = i4;
            }
            i4++;
        }
        int i6 = -1;
        while (true) {
            int[] iArr2 = f24448b;
            if (i3 >= iArr2.length) {
                break;
            }
            if (i2 == iArr2[i3]) {
                i6 = i3;
            }
            i3++;
        }
        if (i != -1 && i6 != -1) {
            return b(2, i5, i6);
        }
        throw new IllegalArgumentException("Invalid sample rate or number of channels: " + i + ", " + i2);
    }

    public static byte[] b(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & 128) | ((i3 << 3) & 120))};
    }

    private static int c(bq2 bq2Var) {
        int iH = bq2Var.h(5);
        return iH == 31 ? bq2Var.h(6) + 32 : iH;
    }

    private static int d(bq2 bq2Var) throws ParserException {
        int iH = bq2Var.h(4);
        if (iH == 15) {
            if (bq2Var.b() >= 24) {
                return bq2Var.h(24);
            }
            throw ParserException.createForMalformedContainer("AAC header insufficient data", null);
        }
        if (iH < 13) {
            return f24447a[iH];
        }
        throw ParserException.createForMalformedContainer("AAC header wrong Sampling Frequency Index", null);
    }

    public static b e(bq2 bq2Var, boolean z) throws ParserException {
        int iC = c(bq2Var);
        int iD = d(bq2Var);
        int iH = bq2Var.h(4);
        String str = "mp4a.40." + iC;
        if (iC == 5 || iC == 29) {
            iD = d(bq2Var);
            iC = c(bq2Var);
            if (iC == 22) {
                iH = bq2Var.h(4);
            }
        }
        if (z) {
            if (iC != 1 && iC != 2 && iC != 3 && iC != 4 && iC != 6 && iC != 7 && iC != 17) {
                switch (iC) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw ParserException.createForUnsupportedContainerFeature("Unsupported audio object type: " + iC);
                }
            }
            g(bq2Var, iC, iH);
            switch (iC) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iH2 = bq2Var.h(2);
                    if (iH2 == 2 || iH2 == 3) {
                        throw ParserException.createForUnsupportedContainerFeature("Unsupported epConfig: " + iH2);
                    }
                    break;
            }
        }
        int i = f24448b[iH];
        if (i != -1) {
            return new b(iD, i, str);
        }
        throw ParserException.createForMalformedContainer(null, null);
    }

    public static b f(byte[] bArr) throws ParserException {
        return e(new bq2(bArr), false);
    }

    private static void g(bq2 bq2Var, int i, int i2) {
        if (bq2Var.g()) {
            yy1.i("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (bq2Var.g()) {
            bq2Var.r(14);
        }
        boolean zG = bq2Var.g();
        if (i2 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i == 6 || i == 20) {
            bq2Var.r(3);
        }
        if (zG) {
            if (i == 22) {
                bq2Var.r(16);
            }
            if (i == 17 || i == 19 || i == 20 || i == 23) {
                bq2Var.r(3);
            }
            bq2Var.r(1);
        }
    }
}
