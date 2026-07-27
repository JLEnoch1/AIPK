package com.google.android.exoplayer2.mediacodec;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f3992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3994f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3995g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3996h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3997i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f3998j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f3999k;

    private j(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.f3989a = (String) com.google.android.exoplayer2.util.a.e(str);
        this.f3990b = str2;
        this.f3991c = str3;
        this.f3992d = codecCapabilities;
        this.f3996h = z5;
        this.f3997i = z6;
        this.f3998j = z7;
        boolean z10 = true;
        this.f3993e = (z8 || codecCapabilities == null || !g(codecCapabilities)) ? false : true;
        this.f3994f = codecCapabilities != null && r(codecCapabilities);
        if (!z9 && (codecCapabilities == null || !p(codecCapabilities))) {
            z10 = false;
        }
        this.f3995g = z10;
        this.f3999k = com.google.android.exoplayer2.util.q.q(str2);
    }

    private static int a(String str, String str2, int i6) {
        if (i6 > 1 || ((s0.f4801a >= 26 && i6 > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i6;
        }
        int i7 = "audio/ac3".equals(str2) ? 6 : "audio/eac3".equals(str2) ? 16 : 30;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 59);
        sb.append("AssumedMaxChannelAdjustment: ");
        sb.append(str);
        sb.append(", [");
        sb.append(i6);
        sb.append(" to ");
        sb.append(i7);
        sb.append("]");
        com.google.android.exoplayer2.util.n.h("MediaCodecInfo", sb.toString());
        return i7;
    }

    private static Point c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i6, int i7) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(s0.l(i6, widthAlignment) * widthAlignment, s0.l(i7, heightAlignment) * heightAlignment);
    }

    private static boolean d(MediaCodecInfo.VideoCapabilities videoCapabilities, int i6, int i7, double d6) {
        Point pointC = c(videoCapabilities, i6, i7);
        int i8 = pointC.x;
        int i9 = pointC.y;
        return (d6 == -1.0d || d6 < 1.0d) ? videoCapabilities.isSizeSupported(i8, i9) : videoCapabilities.areSizeAndRateSupported(i8, i9, Math.floor(d6));
    }

    private static final boolean e(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(s0.f4802b)) ? false : true;
    }

    private static boolean g(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return s0.f4801a >= 19 && h(codecCapabilities);
    }

    private static boolean h(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    private static boolean p(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return s0.f4801a >= 21 && q(codecCapabilities);
    }

    private static boolean q(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    private static boolean r(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return s0.f4801a >= 21 && s(codecCapabilities);
    }

    private static boolean s(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    private void u(String str) {
        String str2 = this.f3989a;
        String str3 = this.f3990b;
        String str4 = s0.f4805e;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 25 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
        sb.append("AssumedSupport [");
        sb.append(str);
        sb.append("] [");
        sb.append(str2);
        sb.append(", ");
        sb.append(str3);
        sb.append("] [");
        sb.append(str4);
        sb.append("]");
        com.google.android.exoplayer2.util.n.b("MediaCodecInfo", sb.toString());
    }

    private void v(String str) {
        String str2 = this.f3989a;
        String str3 = this.f3990b;
        String str4 = s0.f4805e;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 20 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
        sb.append("NoSupport [");
        sb.append(str);
        sb.append("] [");
        sb.append(str2);
        sb.append(", ");
        sb.append(str3);
        sb.append("] [");
        sb.append(str4);
        sb.append("]");
        com.google.android.exoplayer2.util.n.b("MediaCodecInfo", sb.toString());
    }

    public static j w(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        return new j(str, str2, str3, codecCapabilities, z5, z6, z7, z8, z9);
    }

    public Point b(int i6, int i7) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f3992d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return c(videoCapabilities, i6, i7);
    }

    public MediaCodecInfo.CodecProfileLevel[] f() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f3992d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    public boolean i(int i6) {
        String string;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f3992d;
        if (codecCapabilities == null) {
            string = "channelCount.caps";
        } else {
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                string = "channelCount.aCaps";
            } else {
                if (a(this.f3989a, this.f3990b, audioCapabilities.getMaxInputChannelCount()) >= i6) {
                    return true;
                }
                StringBuilder sb = new StringBuilder(33);
                sb.append("channelCount.support, ");
                sb.append(i6);
                string = sb.toString();
            }
        }
        v(string);
        return false;
    }

    public boolean j(int i6) {
        String string;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f3992d;
        if (codecCapabilities == null) {
            string = "sampleRate.caps";
        } else {
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                string = "sampleRate.aCaps";
            } else {
                if (audioCapabilities.isSampleRateSupported(i6)) {
                    return true;
                }
                StringBuilder sb = new StringBuilder(31);
                sb.append("sampleRate.support, ");
                sb.append(i6);
                string = sb.toString();
            }
        }
        v(string);
        return false;
    }

    public boolean k(com.google.android.exoplayer2.s0 s0Var) {
        String strE;
        String str;
        StringBuilder sb;
        String str2;
        String str3 = s0Var.f4181k;
        if (str3 == null || this.f3990b == null || (strE = com.google.android.exoplayer2.util.q.e(str3)) == null) {
            return true;
        }
        if (this.f3990b.equals(strE)) {
            Pair pairQ = x.q(s0Var);
            if (pairQ == null) {
                return true;
            }
            int iIntValue = ((Integer) pairQ.first).intValue();
            int iIntValue2 = ((Integer) pairQ.second).intValue();
            if (!this.f3999k && iIntValue != 42) {
                return true;
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : f()) {
                if (codecProfileLevel.profile == iIntValue && codecProfileLevel.level >= iIntValue2) {
                    return true;
                }
            }
            str = s0Var.f4181k;
            sb = new StringBuilder(String.valueOf(str).length() + 22 + strE.length());
            str2 = "codec.profileLevel, ";
        } else {
            str = s0Var.f4181k;
            sb = new StringBuilder(String.valueOf(str).length() + 13 + strE.length());
            str2 = "codec.mime ";
        }
        sb.append(str2);
        sb.append(str);
        sb.append(", ");
        sb.append(strE);
        v(sb.toString());
        return false;
    }

    public boolean l(com.google.android.exoplayer2.s0 s0Var) {
        int i6;
        if (!k(s0Var)) {
            return false;
        }
        if (!this.f3999k) {
            if (s0.f4801a >= 21) {
                int i7 = s0Var.B;
                if (i7 != -1 && !j(i7)) {
                    return false;
                }
                int i8 = s0Var.A;
                if (i8 != -1 && !i(i8)) {
                    return false;
                }
            }
            return true;
        }
        int i9 = s0Var.f4189s;
        if (i9 <= 0 || (i6 = s0Var.f4190t) <= 0) {
            return true;
        }
        if (s0.f4801a >= 21) {
            return t(i9, i6, s0Var.f4191u);
        }
        boolean z5 = i9 * i6 <= x.N();
        if (!z5) {
            int i10 = s0Var.f4189s;
            int i11 = s0Var.f4190t;
            StringBuilder sb = new StringBuilder(40);
            sb.append("legacyFrameSize, ");
            sb.append(i10);
            sb.append("x");
            sb.append(i11);
            v(sb.toString());
        }
        return z5;
    }

    public boolean m() {
        if (s0.f4801a >= 29 && "video/x-vnd.on2.vp9".equals(this.f3990b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : f()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean n(com.google.android.exoplayer2.s0 s0Var) {
        if (this.f3999k) {
            return this.f3993e;
        }
        Pair pairQ = x.q(s0Var);
        return pairQ != null && ((Integer) pairQ.first).intValue() == 42;
    }

    public boolean o(com.google.android.exoplayer2.s0 s0Var, com.google.android.exoplayer2.s0 s0Var2, boolean z5) {
        if (this.f3999k) {
            return ((String) com.google.android.exoplayer2.util.a.e(s0Var.f4184n)).equals(s0Var2.f4184n) && s0Var.f4192v == s0Var2.f4192v && (this.f3993e || (s0Var.f4189s == s0Var2.f4189s && s0Var.f4190t == s0Var2.f4190t)) && ((!z5 && s0Var2.f4196z == null) || s0.c(s0Var.f4196z, s0Var2.f4196z));
        }
        if ("audio/mp4a-latm".equals(this.f3990b) && ((String) com.google.android.exoplayer2.util.a.e(s0Var.f4184n)).equals(s0Var2.f4184n) && s0Var.A == s0Var2.A && s0Var.B == s0Var2.B) {
            Pair pairQ = x.q(s0Var);
            Pair pairQ2 = x.q(s0Var2);
            if (pairQ != null && pairQ2 != null) {
                return ((Integer) pairQ.first).intValue() == 42 && ((Integer) pairQ2.first).intValue() == 42;
            }
        }
        return false;
    }

    public boolean t(int i6, int i7, double d6) {
        String string;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f3992d;
        if (codecCapabilities == null) {
            string = "sizeAndRate.caps";
        } else {
            MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
            if (videoCapabilities == null) {
                string = "sizeAndRate.vCaps";
            } else {
                if (d(videoCapabilities, i6, i7, d6)) {
                    return true;
                }
                if (i6 < i7 && e(this.f3989a) && d(videoCapabilities, i7, i6, d6)) {
                    StringBuilder sb = new StringBuilder(69);
                    sb.append("sizeAndRate.rotated, ");
                    sb.append(i6);
                    sb.append("x");
                    sb.append(i7);
                    sb.append("x");
                    sb.append(d6);
                    u(sb.toString());
                    return true;
                }
                StringBuilder sb2 = new StringBuilder(69);
                sb2.append("sizeAndRate.support, ");
                sb2.append(i6);
                sb2.append("x");
                sb2.append(i7);
                sb2.append("x");
                sb2.append(d6);
                string = sb2.toString();
            }
        }
        v(string);
        return false;
    }

    public String toString() {
        return this.f3989a;
    }
}
