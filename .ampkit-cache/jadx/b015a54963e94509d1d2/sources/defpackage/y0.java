package defpackage;

import androidx.annotation.Nullable;
import com.baidu.idl.face.platform.FaceEnvironment;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.v0;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f28248a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, FaceEnvironment.VALUE_CROP_WIDTH, 400, 400, 2048};

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f28249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f28250b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f28251c;
        public final int d;
        public final int e;

        private b(int i, int i2, int i3, int i4, int i5) {
            this.f28249a = i;
            this.f28251c = i2;
            this.f28250b = i3;
            this.d = i4;
            this.e = i5;
        }
    }

    public static void a(int i, cq2 cq2Var) {
        cq2Var.O(7);
        byte[] bArrE = cq2Var.e();
        bArrE[0] = -84;
        bArrE[1] = 64;
        bArrE[2] = -1;
        bArrE[3] = -1;
        bArrE[4] = (byte) ((i >> 16) & 255);
        bArrE[5] = (byte) ((i >> 8) & 255);
        bArrE[6] = (byte) (i & 255);
    }

    public static v0 b(cq2 cq2Var, String str, String str2, @Nullable DrmInitData drmInitData) {
        cq2Var.T(1);
        return new v0.b().U(str).g0("audio/ac4").J(2).h0(((cq2Var.F() & 32) >> 5) == 1 ? 48000 : 44100).O(drmInitData).X(str2).G();
    }

    public static int c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return d(new bq2(bArr)).e;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b d(bq2 bq2Var) {
        int i;
        int i2;
        int iH = bq2Var.h(16);
        int iH2 = bq2Var.h(16);
        if (iH2 == 65535) {
            iH2 = bq2Var.h(24);
            i = 7;
        } else {
            i = 4;
        }
        int i3 = iH2 + i;
        if (iH == 44097) {
            i3 += 2;
        }
        int i4 = i3;
        int iH3 = bq2Var.h(2);
        if (iH3 == 3) {
            iH3 += f(bq2Var, 2);
        }
        int i5 = iH3;
        int iH4 = bq2Var.h(10);
        if (bq2Var.g() && bq2Var.h(3) > 0) {
            bq2Var.r(2);
        }
        int i6 = bq2Var.g() ? 48000 : 44100;
        int iH5 = bq2Var.h(4);
        if (i6 == 44100 && iH5 == 13) {
            i2 = f28248a[iH5];
        } else if (i6 == 48000) {
            int[] iArr = f28248a;
            if (iH5 < iArr.length) {
                int i7 = iArr[iH5];
                int i8 = iH4 % 5;
                if (i8 == 1) {
                    if (iH5 == 3 || iH5 == 8) {
                        i7++;
                    }
                    i2 = i7;
                } else if (i8 == 2) {
                    if (iH5 == 8 || iH5 == 11) {
                    }
                    i2 = i7;
                } else if (i8 != 3) {
                    if (i8 == 4 && (iH5 == 3 || iH5 == 8 || iH5 == 11)) {
                    }
                    i2 = i7;
                }
            } else {
                i2 = 0;
            }
        }
        return new b(i5, 2, i6, i4, i2);
    }

    public static int e(byte[] bArr, int i) {
        int i2 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i3 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i3 == 65535) {
            i3 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i2 = 4;
        }
        if (i == 44097) {
            i2 += 2;
        }
        return i3 + i2;
    }

    private static int f(bq2 bq2Var, int i) {
        int i2 = 0;
        while (true) {
            int iH = i2 + bq2Var.h(i);
            if (!bq2Var.g()) {
                return iH;
            }
            i2 = (iH + 1) << i;
        }
    }
}
