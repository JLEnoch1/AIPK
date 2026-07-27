package defpackage;

import androidx.annotation.Nullable;
import com.baidu.idl.face.platform.utils.FileUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.v0;
import com.uc.crashsdk.export.LogType;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f26642a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f26643b = {48000, 44100, LogType.UNEXP_KNOWN_REASON};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f26644c = {24000, 22050, 16000};
    private static final int[] d = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_RENDER_TIME, 384, FileUtils.S_IRWXU, 512, 576, 640};
    private static final int[] f = {69, 87, 104, 121, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_BITRATE, 208, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_SIZE, MediaPlayer.MEDIA_PLAYER_OPTION_STOP_SOURCE_ASYNC, MediaPlayer.MEDIA_PLAYER_OPTION_ALWAYS_DO_AV_SYNC, TTAdConstant.LIVE_FEED_URL_CODE, 487, MediaPlayer.MEDIA_PLAYER_OPTION_CLIP_HEAACV2_FIRSTPTS_PACKET, 696, 835, 975, 1114, 1253, 1393};

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f26645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f26646b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f26647c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;

        private b(@Nullable String str, int i, int i2, int i3, int i4, int i5, int i6) {
            this.f26645a = str;
            this.f26646b = i;
            this.d = i2;
            this.f26647c = i3;
            this.e = i4;
            this.f = i5;
            this.g = i6;
        }
    }

    private static int a(int i, int i2, int i3) {
        return (i * i2) / (i3 * 32);
    }

    public static int b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i = iPosition; i <= iLimit; i++) {
            if ((p54.I(byteBuffer, i + 4) & (-2)) == -126718022) {
                return i - iPosition;
            }
        }
        return -1;
    }

    private static int c(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0) {
            return -1;
        }
        int[] iArr = f26643b;
        if (i >= iArr.length || i2 < 0) {
            return -1;
        }
        int[] iArr2 = f;
        if (i3 >= iArr2.length) {
            return -1;
        }
        int i4 = iArr[i];
        if (i4 == 44100) {
            return (iArr2[i3] + (i2 % 2)) * 2;
        }
        int i5 = e[i3];
        return i4 == 32000 ? i5 * 6 : i5 * 4;
    }

    public static v0 d(cq2 cq2Var, String str, String str2, @Nullable DrmInitData drmInitData) {
        bq2 bq2Var = new bq2();
        bq2Var.m(cq2Var);
        int i = f26643b[bq2Var.h(2)];
        bq2Var.r(8);
        int i2 = d[bq2Var.h(3)];
        if (bq2Var.h(1) != 0) {
            i2++;
        }
        int i3 = e[bq2Var.h(5)] * 1000;
        bq2Var.c();
        cq2Var.S(bq2Var.d());
        return new v0.b().U(str).g0("audio/ac3").J(i2).h0(i).O(drmInitData).X(str2).I(i3).b0(i3).G();
    }

    public static int e(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f26642a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static b f(bq2 bq2Var) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iE = bq2Var.e();
        bq2Var.r(40);
        boolean z = bq2Var.h(5) > 10;
        bq2Var.p(iE);
        int i13 = -1;
        if (z) {
            bq2Var.r(16);
            int iH = bq2Var.h(2);
            if (iH == 0) {
                i13 = 0;
            } else if (iH == 1) {
                i13 = 1;
            } else if (iH == 2) {
                i13 = 2;
            }
            bq2Var.r(3);
            int iH2 = (bq2Var.h(11) + 1) * 2;
            int iH3 = bq2Var.h(2);
            if (iH3 == 3) {
                i8 = f26644c[bq2Var.h(2)];
                i7 = 3;
                i9 = 6;
            } else {
                int iH4 = bq2Var.h(2);
                int i14 = f26642a[iH4];
                i7 = iH4;
                i8 = f26643b[iH3];
                i9 = i14;
            }
            int i15 = i9 * 256;
            int iA = a(iH2, i8, i9);
            int iH5 = bq2Var.h(3);
            boolean zG = bq2Var.g();
            int i16 = d[iH5] + (zG ? 1 : 0);
            bq2Var.r(10);
            if (bq2Var.g()) {
                bq2Var.r(8);
            }
            if (iH5 == 0) {
                bq2Var.r(5);
                if (bq2Var.g()) {
                    bq2Var.r(8);
                }
            }
            if (i13 == 1 && bq2Var.g()) {
                bq2Var.r(16);
            }
            if (bq2Var.g()) {
                if (iH5 > 2) {
                    bq2Var.r(2);
                }
                if ((iH5 & 1) == 0 || iH5 <= 2) {
                    i11 = 6;
                } else {
                    i11 = 6;
                    bq2Var.r(6);
                }
                if ((iH5 & 4) != 0) {
                    bq2Var.r(i11);
                }
                if (zG && bq2Var.g()) {
                    bq2Var.r(5);
                }
                if (i13 == 0) {
                    if (bq2Var.g()) {
                        i12 = 6;
                        bq2Var.r(6);
                    } else {
                        i12 = 6;
                    }
                    if (iH5 == 0 && bq2Var.g()) {
                        bq2Var.r(i12);
                    }
                    if (bq2Var.g()) {
                        bq2Var.r(i12);
                    }
                    int iH6 = bq2Var.h(2);
                    if (iH6 == 1) {
                        bq2Var.r(5);
                    } else if (iH6 == 2) {
                        bq2Var.r(12);
                    } else if (iH6 == 3) {
                        int iH7 = bq2Var.h(5);
                        if (bq2Var.g()) {
                            bq2Var.r(5);
                            if (bq2Var.g()) {
                                bq2Var.r(4);
                            }
                            if (bq2Var.g()) {
                                bq2Var.r(4);
                            }
                            if (bq2Var.g()) {
                                bq2Var.r(4);
                            }
                            if (bq2Var.g()) {
                                bq2Var.r(4);
                            }
                            if (bq2Var.g()) {
                                bq2Var.r(4);
                            }
                            if (bq2Var.g()) {
                                bq2Var.r(4);
                            }
                            if (bq2Var.g()) {
                                bq2Var.r(4);
                            }
                            if (bq2Var.g()) {
                                if (bq2Var.g()) {
                                    bq2Var.r(4);
                                }
                                if (bq2Var.g()) {
                                    bq2Var.r(4);
                                }
                            }
                        }
                        if (bq2Var.g()) {
                            bq2Var.r(5);
                            if (bq2Var.g()) {
                                bq2Var.r(7);
                                if (bq2Var.g()) {
                                    bq2Var.r(8);
                                }
                            }
                        }
                        bq2Var.r((iH7 + 2) * 8);
                        bq2Var.c();
                    }
                    if (iH5 < 2) {
                        if (bq2Var.g()) {
                            bq2Var.r(14);
                        }
                        if (iH5 == 0 && bq2Var.g()) {
                            bq2Var.r(14);
                        }
                    }
                    if (bq2Var.g()) {
                        if (i7 == 0) {
                            bq2Var.r(5);
                        } else {
                            for (int i17 = 0; i17 < i9; i17++) {
                                if (bq2Var.g()) {
                                    bq2Var.r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (bq2Var.g()) {
                bq2Var.r(5);
                if (iH5 == 2) {
                    bq2Var.r(4);
                }
                if (iH5 >= 6) {
                    bq2Var.r(2);
                }
                if (bq2Var.g()) {
                    bq2Var.r(8);
                }
                if (iH5 == 0 && bq2Var.g()) {
                    bq2Var.r(8);
                }
                if (iH3 < 3) {
                    bq2Var.q();
                }
            }
            if (i13 == 0 && i7 != 3) {
                bq2Var.q();
            }
            if (i13 == 2 && (i7 == 3 || bq2Var.g())) {
                i10 = 6;
                bq2Var.r(6);
            } else {
                i10 = 6;
            }
            str = (bq2Var.g() && bq2Var.h(i10) == 1 && bq2Var.h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i5 = i13;
            i6 = i15;
            i2 = iH2;
            i3 = i8;
            i = iA;
            i4 = i16;
        } else {
            bq2Var.r(32);
            int iH8 = bq2Var.h(2);
            String str2 = iH8 == 3 ? null : "audio/ac3";
            int iH9 = bq2Var.h(6);
            int i18 = e[iH9 / 2] * 1000;
            int iC = c(iH8, iH9);
            bq2Var.r(8);
            int iH10 = bq2Var.h(3);
            if ((iH10 & 1) != 0 && iH10 != 1) {
                bq2Var.r(2);
            }
            if ((iH10 & 4) != 0) {
                bq2Var.r(2);
            }
            if (iH10 == 2) {
                bq2Var.r(2);
            }
            int[] iArr = f26643b;
            str = str2;
            i = i18;
            i2 = iC;
            i3 = iH8 < iArr.length ? iArr[iH8] : -1;
            i4 = d[iH10] + (bq2Var.g() ? 1 : 0);
            i5 = -1;
            i6 = 1536;
        }
        return new b(str, i5, i4, i3, i2, i6, i);
    }

    public static int g(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b2 = bArr[4];
        return c((b2 & 192) >> 6, b2 & 63);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.exoplayer2.v0 h(defpackage.cq2 r7, java.lang.String r8, java.lang.String r9, @androidx.annotation.Nullable com.google.android.exoplayer2.drm.DrmInitData r10) {
        /*
            bq2 r0 = new bq2
            r0.<init>()
            r0.m(r7)
            r1 = 13
            int r1 = r0.h(r1)
            int r1 = r1 * 1000
            r2 = 3
            r0.r(r2)
            r3 = 2
            int r3 = r0.h(r3)
            int[] r4 = defpackage.u0.f26643b
            r3 = r4[r3]
            r4 = 10
            r0.r(r4)
            int[] r4 = defpackage.u0.d
            int r5 = r0.h(r2)
            r4 = r4[r5]
            r5 = 1
            int r6 = r0.h(r5)
            if (r6 == 0) goto L33
            int r4 = r4 + 1
        L33:
            r0.r(r2)
            r2 = 4
            int r2 = r0.h(r2)
            r0.r(r5)
            if (r2 <= 0) goto L4f
            r2 = 6
            r0.s(r2)
            int r2 = r0.h(r5)
            if (r2 == 0) goto L4c
            int r4 = r4 + 2
        L4c:
            r0.r(r5)
        L4f:
            int r2 = r0.b()
            r6 = 7
            if (r2 <= r6) goto L62
            r0.r(r6)
            int r2 = r0.h(r5)
            if (r2 == 0) goto L62
            java.lang.String r2 = "audio/eac3-joc"
            goto L64
        L62:
            java.lang.String r2 = "audio/eac3"
        L64:
            r0.c()
            int r0 = r0.d()
            r7.S(r0)
            com.google.android.exoplayer2.v0$b r7 = new com.google.android.exoplayer2.v0$b
            r7.<init>()
            com.google.android.exoplayer2.v0$b r7 = r7.U(r8)
            com.google.android.exoplayer2.v0$b r7 = r7.g0(r2)
            com.google.android.exoplayer2.v0$b r7 = r7.J(r4)
            com.google.android.exoplayer2.v0$b r7 = r7.h0(r3)
            com.google.android.exoplayer2.v0$b r7 = r7.O(r10)
            com.google.android.exoplayer2.v0$b r7 = r7.X(r9)
            com.google.android.exoplayer2.v0$b r7 = r7.b0(r1)
            com.google.android.exoplayer2.v0 r7 = r7.G()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u0.h(cq2, java.lang.String, java.lang.String, com.google.android.exoplayer2.drm.DrmInitData):com.google.android.exoplayer2.v0");
    }

    public static int i(ByteBuffer byteBuffer, int i) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i) + ((byteBuffer.get((byteBuffer.position() + i) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    public static int j(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b2 = bArr[7];
            if ((b2 & 254) == 186) {
                return 40 << ((bArr[(b2 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }
}
