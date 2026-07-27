package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.s0;
import java.nio.ByteBuffer;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f3459a = {2002, 2000, 1920, 1601, 1600, WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY, 1000, 960, 800, 800, 480, 400, 400, 2048};

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3462c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3463d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f3464e;

        private b(int i6, int i7, int i8, int i9, int i10) {
            this.f3460a = i6;
            this.f3462c = i7;
            this.f3461b = i8;
            this.f3463d = i9;
            this.f3464e = i10;
        }
    }

    public static void a(int i6, com.google.android.exoplayer2.util.y yVar) {
        yVar.I(7);
        byte[] bArrC = yVar.c();
        bArrC[0] = -84;
        bArrC[1] = 64;
        bArrC[2] = -1;
        bArrC[3] = -1;
        bArrC[4] = (byte) ((i6 >> 16) & 255);
        bArrC[5] = (byte) ((i6 >> 8) & 255);
        bArrC[6] = (byte) (i6 & 255);
    }

    public static com.google.android.exoplayer2.s0 b(com.google.android.exoplayer2.util.y yVar, String str, String str2, com.google.android.exoplayer2.drm.k kVar) {
        yVar.N(1);
        return new s0.b().S(str).e0("audio/ac4").H(2).f0(((yVar.A() & 32) >> 5) == 1 ? 48000 : 44100).L(kVar).V(str2).E();
    }

    public static int c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return d(new com.google.android.exoplayer2.util.x(bArr)).f3464e;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b d(com.google.android.exoplayer2.util.x xVar) {
        int i6;
        int i7;
        int iH = xVar.h(16);
        int iH2 = xVar.h(16);
        if (iH2 == 65535) {
            iH2 = xVar.h(24);
            i6 = 7;
        } else {
            i6 = 4;
        }
        int i8 = iH2 + i6;
        if (iH == 44097) {
            i8 += 2;
        }
        int i9 = i8;
        int iH3 = xVar.h(2);
        if (iH3 == 3) {
            iH3 += f(xVar, 2);
        }
        int i10 = iH3;
        int iH4 = xVar.h(10);
        if (xVar.g() && xVar.h(3) > 0) {
            xVar.r(2);
        }
        int i11 = xVar.g() ? 48000 : 44100;
        int iH5 = xVar.h(4);
        if (i11 == 44100 && iH5 == 13) {
            i7 = f3459a[iH5];
        } else if (i11 == 48000) {
            int[] iArr = f3459a;
            if (iH5 < iArr.length) {
                int i12 = iArr[iH5];
                int i13 = iH4 % 5;
                if (i13 == 1) {
                    if (iH5 == 3 || iH5 == 8) {
                        i12++;
                    }
                    i7 = i12;
                } else if (i13 == 2) {
                    if (iH5 == 8 || iH5 == 11) {
                    }
                    i7 = i12;
                } else if (i13 != 3) {
                    if (i13 == 4 && (iH5 == 3 || iH5 == 8 || iH5 == 11)) {
                    }
                    i7 = i12;
                }
            } else {
                i7 = 0;
            }
        }
        return new b(i10, 2, i11, i9, i7);
    }

    public static int e(byte[] bArr, int i6) {
        int i7 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i8 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i8 == 65535) {
            i8 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i7 = 4;
        }
        if (i6 == 44097) {
            i7 += 2;
        }
        return i8 + i7;
    }

    private static int f(com.google.android.exoplayer2.util.x xVar, int i6) {
        int i7 = 0;
        while (true) {
            int iH = i7 + xVar.h(i6);
            if (!xVar.g()) {
                return iH;
            }
            i7 = (iH + 1) << i6;
        }
    }
}
