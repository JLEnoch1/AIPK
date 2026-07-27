package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.s0;
import java.nio.ByteBuffer;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f3446a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f3447b = {48000, 44100, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f3448c = {24000, 22050, 16000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f3449d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f3450e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f3451f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: com.google.android.exoplayer2.audio.b$b, reason: collision with other inner class name */
    public static final class C0036b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3453b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3454c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3455d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f3456e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f3457f;

        private C0036b(String str, int i6, int i7, int i8, int i9, int i10) {
            this.f3452a = str;
            this.f3453b = i6;
            this.f3455d = i7;
            this.f3454c = i8;
            this.f3456e = i9;
            this.f3457f = i10;
        }
    }

    public static int a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i6 = iPosition; i6 <= iLimit; i6++) {
            if ((com.google.android.exoplayer2.util.s0.H(byteBuffer, i6 + 4) & (-2)) == -126718022) {
                return i6 - iPosition;
            }
        }
        return -1;
    }

    private static int b(int i6, int i7) {
        int i8 = i7 / 2;
        if (i6 < 0) {
            return -1;
        }
        int[] iArr = f3447b;
        if (i6 >= iArr.length || i7 < 0) {
            return -1;
        }
        int[] iArr2 = f3451f;
        if (i8 >= iArr2.length) {
            return -1;
        }
        int i9 = iArr[i6];
        if (i9 == 44100) {
            return (iArr2[i8] + (i7 % 2)) * 2;
        }
        int i10 = f3450e[i8];
        return i9 == 32000 ? i10 * 6 : i10 * 4;
    }

    public static com.google.android.exoplayer2.s0 c(com.google.android.exoplayer2.util.y yVar, String str, String str2, com.google.android.exoplayer2.drm.k kVar) {
        int i6 = f3447b[(yVar.A() & 192) >> 6];
        int iA = yVar.A();
        int i7 = f3449d[(iA & 56) >> 3];
        if ((iA & 4) != 0) {
            i7++;
        }
        return new s0.b().S(str).e0("audio/ac3").H(i7).f0(i6).L(kVar).V(str2).E();
    }

    public static int d(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f3446a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static C0036b e(com.google.android.exoplayer2.util.x xVar) {
        String str;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int iH;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int iE = xVar.e();
        xVar.r(40);
        boolean z5 = xVar.h(5) > 10;
        xVar.p(iE);
        int i16 = -1;
        if (z5) {
            xVar.r(16);
            int iH2 = xVar.h(2);
            if (iH2 == 0) {
                i16 = 0;
            } else if (iH2 == 1) {
                i16 = 1;
            } else if (iH2 == 2) {
                i16 = 2;
            }
            xVar.r(3);
            int iH3 = (xVar.h(11) + 1) * 2;
            int iH4 = xVar.h(2);
            if (iH4 == 3) {
                i12 = f3448c[xVar.h(2)];
                iH = 3;
                i11 = 6;
            } else {
                iH = xVar.h(2);
                i11 = f3446a[iH];
                i12 = f3447b[iH4];
            }
            int i17 = i11 * 256;
            int iH5 = xVar.h(3);
            boolean zG = xVar.g();
            int i18 = f3449d[iH5] + (zG ? 1 : 0);
            xVar.r(10);
            if (xVar.g()) {
                xVar.r(8);
            }
            if (iH5 == 0) {
                xVar.r(5);
                if (xVar.g()) {
                    xVar.r(8);
                }
            }
            if (i16 == 1 && xVar.g()) {
                xVar.r(16);
            }
            if (xVar.g()) {
                if (iH5 > 2) {
                    xVar.r(2);
                }
                if ((iH5 & 1) == 0 || iH5 <= 2) {
                    i14 = 6;
                } else {
                    i14 = 6;
                    xVar.r(6);
                }
                if ((iH5 & 4) != 0) {
                    xVar.r(i14);
                }
                if (zG && xVar.g()) {
                    xVar.r(5);
                }
                if (i16 == 0) {
                    if (xVar.g()) {
                        i15 = 6;
                        xVar.r(6);
                    } else {
                        i15 = 6;
                    }
                    if (iH5 == 0 && xVar.g()) {
                        xVar.r(i15);
                    }
                    if (xVar.g()) {
                        xVar.r(i15);
                    }
                    int iH6 = xVar.h(2);
                    if (iH6 == 1) {
                        xVar.r(5);
                    } else if (iH6 == 2) {
                        xVar.r(12);
                    } else if (iH6 == 3) {
                        int iH7 = xVar.h(5);
                        if (xVar.g()) {
                            xVar.r(5);
                            if (xVar.g()) {
                                xVar.r(4);
                            }
                            if (xVar.g()) {
                                xVar.r(4);
                            }
                            if (xVar.g()) {
                                xVar.r(4);
                            }
                            if (xVar.g()) {
                                xVar.r(4);
                            }
                            if (xVar.g()) {
                                xVar.r(4);
                            }
                            if (xVar.g()) {
                                xVar.r(4);
                            }
                            if (xVar.g()) {
                                xVar.r(4);
                            }
                            if (xVar.g()) {
                                if (xVar.g()) {
                                    xVar.r(4);
                                }
                                if (xVar.g()) {
                                    xVar.r(4);
                                }
                            }
                        }
                        if (xVar.g()) {
                            xVar.r(5);
                            if (xVar.g()) {
                                xVar.r(7);
                                if (xVar.g()) {
                                    xVar.r(8);
                                }
                            }
                        }
                        xVar.r((iH7 + 2) * 8);
                        xVar.c();
                    }
                    if (iH5 < 2) {
                        if (xVar.g()) {
                            xVar.r(14);
                        }
                        if (iH5 == 0 && xVar.g()) {
                            xVar.r(14);
                        }
                    }
                    if (xVar.g()) {
                        if (iH == 0) {
                            xVar.r(5);
                        } else {
                            for (int i19 = 0; i19 < i11; i19++) {
                                if (xVar.g()) {
                                    xVar.r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (xVar.g()) {
                xVar.r(5);
                if (iH5 == 2) {
                    xVar.r(4);
                }
                if (iH5 >= 6) {
                    xVar.r(2);
                }
                if (xVar.g()) {
                    xVar.r(8);
                }
                if (iH5 == 0 && xVar.g()) {
                    xVar.r(8);
                }
                if (iH4 < 3) {
                    xVar.q();
                }
            }
            if (i16 == 0 && iH != 3) {
                xVar.q();
            }
            if (i16 == 2 && (iH == 3 || xVar.g())) {
                i13 = 6;
                xVar.r(6);
            } else {
                i13 = 6;
            }
            str = (xVar.g() && xVar.h(i13) == 1 && xVar.h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i9 = i16;
            i10 = i17;
            i6 = iH3;
            i7 = i12;
            i8 = i18;
        } else {
            xVar.r(32);
            int iH8 = xVar.h(2);
            String str2 = iH8 == 3 ? null : "audio/ac3";
            int iB = b(iH8, xVar.h(6));
            xVar.r(8);
            int iH9 = xVar.h(3);
            if ((iH9 & 1) != 0 && iH9 != 1) {
                xVar.r(2);
            }
            if ((iH9 & 4) != 0) {
                xVar.r(2);
            }
            if (iH9 == 2) {
                xVar.r(2);
            }
            int[] iArr = f3447b;
            str = str2;
            i6 = iB;
            i7 = iH8 < iArr.length ? iArr[iH8] : -1;
            i8 = f3449d[iH9] + (xVar.g() ? 1 : 0);
            i9 = -1;
            i10 = 1536;
        }
        return new C0036b(str, i9, i8, i7, i6, i10);
    }

    public static int f(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b6 = bArr[4];
        return b((b6 & 192) >> 6, b6 & Utf8.REPLACEMENT_BYTE);
    }

    public static com.google.android.exoplayer2.s0 g(com.google.android.exoplayer2.util.y yVar, String str, String str2, com.google.android.exoplayer2.drm.k kVar) {
        yVar.N(2);
        int i6 = f3447b[(yVar.A() & 192) >> 6];
        int iA = yVar.A();
        int i7 = f3449d[(iA & 14) >> 1];
        if ((iA & 1) != 0) {
            i7++;
        }
        if (((yVar.A() & 30) >> 1) > 0 && (2 & yVar.A()) != 0) {
            i7 += 2;
        }
        return new s0.b().S(str).e0((yVar.a() <= 0 || (yVar.A() & 1) == 0) ? "audio/eac3" : "audio/eac3-joc").H(i7).f0(i6).L(kVar).V(str2).E();
    }

    public static int h(ByteBuffer byteBuffer, int i6) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i6) + ((byteBuffer.get((byteBuffer.position() + i6) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    public static int i(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b6 = bArr[7];
            if ((b6 & 254) == 186) {
                return 40 << ((bArr[(b6 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }
}
