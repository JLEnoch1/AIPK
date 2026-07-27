package com.google.android.exoplayer2.mediacodec;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.v0;
import defpackage.ea0;
import defpackage.eb2;
import defpackage.mf;
import defpackage.p54;
import defpackage.yy1;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9556c;

    @Nullable
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    private final boolean k;

    @RequiresApi(29)
    private static final class a {
        @DoNotInline
        public static int a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
            List supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
            if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty() || k.C()) {
                return 0;
            }
            MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(i, i2, (int) d);
            for (int i3 = 0; i3 < supportedPerformancePoints.size(); i3++) {
                if (((MediaCodecInfo.VideoCapabilities.PerformancePoint) supportedPerformancePoints.get(i3)).covers(performancePoint)) {
                    return 2;
                }
            }
            return 1;
        }
    }

    @VisibleForTesting
    k(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.f9554a = (String) mf.e(str);
        this.f9555b = str2;
        this.f9556c = str3;
        this.d = codecCapabilities;
        this.h = z;
        this.i = z2;
        this.j = z3;
        this.e = z4;
        this.f = z5;
        this.g = z6;
        this.k = eb2.s(str2);
    }

    private static boolean A(String str) {
        return p54.d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    private static boolean B(String str) {
        if (p54.f25124a <= 22) {
            String str2 = p54.d;
            if (("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean C() {
        String str = p54.f25125b;
        if (!str.equals("sabrina") && !str.equals("boreal")) {
            String str2 = p54.d;
            if (!str2.startsWith("Lenovo TB-X605") && !str2.startsWith("Lenovo TB-X606") && !str2.startsWith("Lenovo TB-X616")) {
                return false;
            }
        }
        return true;
    }

    private static boolean D(String str, int i) {
        if ("video/hevc".equals(str) && 2 == i) {
            String str2 = p54.f25125b;
            if ("sailfish".equals(str2) || "marlin".equals(str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean E(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(p54.f25125b)) ? false : true;
    }

    public static k F(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new k(str, str2, str3, codecCapabilities, z, z2, z3, (z4 || codecCapabilities == null || !i(codecCapabilities) || B(str)) ? false : true, codecCapabilities != null && u(codecCapabilities), z5 || (codecCapabilities != null && s(codecCapabilities)));
    }

    private static int b(String str, String str2, int i) {
        if (i > 1 || ((p54.f25124a >= 26 && i > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i;
        }
        int i2 = "audio/ac3".equals(str2) ? 6 : "audio/eac3".equals(str2) ? 16 : 30;
        yy1.i("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i + " to " + i2 + "]");
        return i2;
    }

    @RequiresApi(21)
    private static Point d(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(p54.l(i, widthAlignment) * widthAlignment, p54.l(i2, heightAlignment) * heightAlignment);
    }

    @RequiresApi(21)
    private static boolean e(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Point pointD = d(videoCapabilities, i, i2);
        int i3 = pointD.x;
        int i4 = pointD.y;
        return (d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i3, i4) : videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
    }

    private static MediaCodecInfo.CodecProfileLevel[] g(@Nullable MediaCodecInfo.CodecCapabilities codecCapabilities) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int iIntValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
        int i = iIntValue >= 180000000 ? 1024 : iIntValue >= 120000000 ? 512 : iIntValue >= 60000000 ? 256 : iIntValue >= 30000000 ? 128 : iIntValue >= 18000000 ? 64 : iIntValue >= 12000000 ? 32 : iIntValue >= 7200000 ? 16 : iIntValue >= 3600000 ? 8 : iIntValue >= 1800000 ? 4 : iIntValue >= 800000 ? 2 : 1;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    private static boolean i(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return p54.f25124a >= 19 && j(codecCapabilities);
    }

    @RequiresApi(19)
    private static boolean j(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    private boolean m(v0 v0Var, boolean z) {
        Pair<Integer, Integer> pairQ = MediaCodecUtil.q(v0Var);
        if (pairQ == null) {
            return true;
        }
        int iIntValue = ((Integer) pairQ.first).intValue();
        int iIntValue2 = ((Integer) pairQ.second).intValue();
        if ("video/dolby-vision".equals(v0Var.l)) {
            if (!"video/avc".equals(this.f9555b)) {
                iIntValue = "video/hevc".equals(this.f9555b) ? 2 : 8;
            }
            iIntValue2 = 0;
        }
        if (!this.k && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrH = h();
        if (p54.f25124a <= 23 && "video/x-vnd.on2.vp9".equals(this.f9555b) && codecProfileLevelArrH.length == 0) {
            codecProfileLevelArrH = g(this.d);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrH) {
            if (codecProfileLevel.profile == iIntValue && ((codecProfileLevel.level >= iIntValue2 || !z) && !D(this.f9555b, iIntValue))) {
                return true;
            }
        }
        y("codec.profileLevel, " + v0Var.i + ", " + this.f9556c);
        return false;
    }

    private boolean q(v0 v0Var) {
        return this.f9555b.equals(v0Var.l) || this.f9555b.equals(MediaCodecUtil.m(v0Var));
    }

    private static boolean s(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return p54.f25124a >= 21 && t(codecCapabilities);
    }

    @RequiresApi(21)
    private static boolean t(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    private static boolean u(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return p54.f25124a >= 21 && v(codecCapabilities);
    }

    @RequiresApi(21)
    private static boolean v(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    private void x(String str) {
        yy1.b("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.f9554a + ", " + this.f9555b + "] [" + p54.e + "]");
    }

    private void y(String str) {
        yy1.b("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f9554a + ", " + this.f9555b + "] [" + p54.e + "]");
    }

    private static boolean z(String str) {
        return "audio/opus".equals(str);
    }

    @Nullable
    @RequiresApi(21)
    public Point c(int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return d(videoCapabilities, i, i2);
    }

    public ea0 f(v0 v0Var, v0 v0Var2) {
        int i = !p54.c(v0Var.l, v0Var2.l) ? 8 : 0;
        if (this.k) {
            if (v0Var.t != v0Var2.t) {
                i |= 1024;
            }
            if (!this.e && (v0Var.q != v0Var2.q || v0Var.r != v0Var2.r)) {
                i |= 512;
            }
            if (!p54.c(v0Var.x, v0Var2.x)) {
                i |= 2048;
            }
            if (A(this.f9554a) && !v0Var.g(v0Var2)) {
                i |= 2;
            }
            if (i == 0) {
                return new ea0(this.f9554a, v0Var, v0Var2, v0Var.g(v0Var2) ? 3 : 2, 0);
            }
        } else {
            if (v0Var.y != v0Var2.y) {
                i |= 4096;
            }
            if (v0Var.z != v0Var2.z) {
                i |= 8192;
            }
            if (v0Var.A != v0Var2.A) {
                i |= 16384;
            }
            if (i == 0 && "audio/mp4a-latm".equals(this.f9555b)) {
                Pair<Integer, Integer> pairQ = MediaCodecUtil.q(v0Var);
                Pair<Integer, Integer> pairQ2 = MediaCodecUtil.q(v0Var2);
                if (pairQ != null && pairQ2 != null) {
                    int iIntValue = ((Integer) pairQ.first).intValue();
                    int iIntValue2 = ((Integer) pairQ2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new ea0(this.f9554a, v0Var, v0Var2, 3, 0);
                    }
                }
            }
            if (!v0Var.g(v0Var2)) {
                i |= 32;
            }
            if (z(this.f9555b)) {
                i |= 2;
            }
            if (i == 0) {
                return new ea0(this.f9554a, v0Var, v0Var2, 1, 0);
            }
        }
        return new ea0(this.f9554a, v0Var, v0Var2, 0, i);
    }

    public MediaCodecInfo.CodecProfileLevel[] h() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    @RequiresApi(21)
    public boolean k(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            y("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            y("channelCount.aCaps");
            return false;
        }
        if (b(this.f9554a, this.f9555b, audioCapabilities.getMaxInputChannelCount()) >= i) {
            return true;
        }
        y("channelCount.support, " + i);
        return false;
    }

    @RequiresApi(21)
    public boolean l(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            y("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            y("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i)) {
            return true;
        }
        y("sampleRate.support, " + i);
        return false;
    }

    public boolean n(v0 v0Var) {
        return q(v0Var) && m(v0Var, false);
    }

    public boolean o(v0 v0Var) throws MediaCodecUtil.DecoderQueryException {
        int i;
        if (!q(v0Var) || !m(v0Var, true)) {
            return false;
        }
        if (!this.k) {
            if (p54.f25124a >= 21) {
                int i2 = v0Var.z;
                if (i2 != -1 && !l(i2)) {
                    return false;
                }
                int i3 = v0Var.y;
                if (i3 != -1 && !k(i3)) {
                    return false;
                }
            }
            return true;
        }
        int i4 = v0Var.q;
        if (i4 <= 0 || (i = v0Var.r) <= 0) {
            return true;
        }
        if (p54.f25124a >= 21) {
            return w(i4, i, v0Var.s);
        }
        boolean z = i4 * i <= MediaCodecUtil.N();
        if (!z) {
            y("legacyFrameSize, " + v0Var.q + "x" + v0Var.r);
        }
        return z;
    }

    public boolean p() {
        if (p54.f25124a >= 29 && "video/x-vnd.on2.vp9".equals(this.f9555b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : h()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean r(v0 v0Var) {
        if (this.k) {
            return this.e;
        }
        Pair<Integer, Integer> pairQ = MediaCodecUtil.q(v0Var);
        return pairQ != null && ((Integer) pairQ.first).intValue() == 42;
    }

    public String toString() {
        return this.f9554a;
    }

    @RequiresApi(21)
    public boolean w(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            y("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            y("sizeAndRate.vCaps");
            return false;
        }
        if (p54.f25124a >= 29) {
            int iA = a.a(videoCapabilities, i, i2, d);
            if (iA == 2) {
                return true;
            }
            if (iA == 1) {
                y("sizeAndRate.cover, " + i + "x" + i2 + "@" + d);
                return false;
            }
        }
        if (!e(videoCapabilities, i, i2, d)) {
            if (i >= i2 || !E(this.f9554a) || !e(videoCapabilities, i2, i, d)) {
                y("sizeAndRate.support, " + i + "x" + i2 + "@" + d);
                return false;
            }
            x("sizeAndRate.rotated, " + i + "x" + i2 + "@" + d);
        }
        return true;
    }
}
