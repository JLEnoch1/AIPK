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
        To view partially-correct add '--show-bad-code' argument
    */
    public static y0.b d(defpackage.bq2 r11) {
        /*
            r0 = 16
            int r1 = r11.h(r0)
            int r0 = r11.h(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L18
            r0 = 24
            int r0 = r11.h(r0)
            r2 = 7
            goto L19
        L18:
            r2 = 4
        L19:
            int r0 = r0 + r2
            r2 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r2) goto L21
            int r0 = r0 + 2
        L21:
            r8 = r0
            r0 = 2
            int r1 = r11.h(r0)
            r2 = 3
            if (r1 != r2) goto L2f
            int r4 = f(r11, r0)
            int r1 = r1 + r4
        L2f:
            r5 = r1
            r1 = 10
            int r1 = r11.h(r1)
            boolean r4 = r11.g()
            if (r4 == 0) goto L45
            int r4 = r11.h(r2)
            if (r4 <= 0) goto L45
            r11.r(r0)
        L45:
            boolean r4 = r11.g()
            r6 = 48000(0xbb80, float:6.7262E-41)
            r7 = 44100(0xac44, float:6.1797E-41)
            if (r4 == 0) goto L55
            r9 = 48000(0xbb80, float:6.7262E-41)
            goto L58
        L55:
            r9 = 44100(0xac44, float:6.1797E-41)
        L58:
            int r11 = r11.h(r3)
            if (r9 != r7) goto L67
            r4 = 13
            if (r11 != r4) goto L67
            int[] r0 = defpackage.y0.f28248a
            r11 = r0[r11]
            goto L97
        L67:
            if (r9 != r6) goto L96
            int[] r4 = defpackage.y0.f28248a
            int r6 = r4.length
            if (r11 >= r6) goto L96
            r4 = r4[r11]
            int r1 = r1 % 5
            r6 = 8
            r7 = 1
            if (r1 == r7) goto L8c
            r7 = 11
            if (r1 == r0) goto L87
            if (r1 == r2) goto L8c
            if (r1 == r3) goto L80
            goto L91
        L80:
            if (r11 == r2) goto L93
            if (r11 == r6) goto L93
            if (r11 != r7) goto L91
            goto L93
        L87:
            if (r11 == r6) goto L93
            if (r11 != r7) goto L91
            goto L93
        L8c:
            if (r11 == r2) goto L93
            if (r11 != r6) goto L91
            goto L93
        L91:
            r11 = r4
            goto L97
        L93:
            int r4 = r4 + 1
            goto L91
        L96:
            r11 = 0
        L97:
            y0$b r0 = new y0$b
            r6 = 2
            r10 = 0
            r4 = r0
            r7 = r9
            r9 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y0.d(bq2):y0$b");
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
