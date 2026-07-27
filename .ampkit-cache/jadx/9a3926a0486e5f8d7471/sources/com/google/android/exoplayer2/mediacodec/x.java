package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.exoplayer2.util.s0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.dnsoverhttps.DnsOverHttps;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.ws.WebSocketProtocol;
import okio.Segment;
import okio.internal._BufferKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f4041a = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap f4042b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f4043c = -1;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f4045b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f4046c;

        public b(String str, boolean z5, boolean z6) {
            this.f4044a = str;
            this.f4045b = z5;
            this.f4046c = z6;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != b.class) {
                return false;
            }
            b bVar = (b) obj;
            return TextUtils.equals(this.f4044a, bVar.f4044a) && this.f4045b == bVar.f4045b && this.f4046c == bVar.f4046c;
        }

        public int hashCode() {
            return ((((this.f4044a.hashCode() + 31) * 31) + (this.f4045b ? 1231 : 1237)) * 31) + (this.f4046c ? 1231 : 1237);
        }
    }

    public static class c extends Exception {
        private c(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    private interface d {
        MediaCodecInfo a(int i6);

        boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        int c();

        boolean d(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean e();
    }

    private static final class e implements d {
        private e() {
        }

        @Override // com.google.android.exoplayer2.mediacodec.x.d
        public MediaCodecInfo a(int i6) {
            return MediaCodecList.getCodecInfoAt(i6);
        }

        @Override // com.google.android.exoplayer2.mediacodec.x.d
        public boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // com.google.android.exoplayer2.mediacodec.x.d
        public int c() {
            return MediaCodecList.getCodecCount();
        }

        @Override // com.google.android.exoplayer2.mediacodec.x.d
        public boolean d(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // com.google.android.exoplayer2.mediacodec.x.d
        public boolean e() {
            return false;
        }
    }

    private static final class f implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f4047a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private MediaCodecInfo[] f4048b;

        public f(boolean z5, boolean z6) {
            this.f4047a = (z5 || z6) ? 1 : 0;
        }

        private void f() {
            if (this.f4048b == null) {
                this.f4048b = new MediaCodecList(this.f4047a).getCodecInfos();
            }
        }

        @Override // com.google.android.exoplayer2.mediacodec.x.d
        public MediaCodecInfo a(int i6) {
            f();
            return this.f4048b[i6];
        }

        @Override // com.google.android.exoplayer2.mediacodec.x.d
        public boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // com.google.android.exoplayer2.mediacodec.x.d
        public int c() {
            f();
            return this.f4048b.length;
        }

        @Override // com.google.android.exoplayer2.mediacodec.x.d
        public boolean d(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // com.google.android.exoplayer2.mediacodec.x.d
        public boolean e() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface g {
        int a(Object obj);
    }

    private static boolean A(MediaCodecInfo mediaCodecInfo) {
        return s0.f4801a >= 29 && B(mediaCodecInfo);
    }

    private static boolean B(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    private static boolean C(MediaCodecInfo mediaCodecInfo, String str, boolean z5, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z5 && str.endsWith(".secure"))) {
            return false;
        }
        int i6 = s0.f4801a;
        if (i6 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i6 < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = s0.f4802b;
            if ("a70".equals(str3) || ("Xiaomi".equals(s0.f4803c) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i6 == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = s0.f4802b;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i6 == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = s0.f4802b;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i6 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(s0.f4803c))) {
            String str6 = s0.f4802b;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i6 <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(s0.f4803c)) {
            String str7 = s0.f4802b;
            if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i6 <= 19 && s0.f4802b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return ("audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    private static boolean D(MediaCodecInfo mediaCodecInfo) {
        return s0.f4801a >= 29 ? E(mediaCodecInfo) : !F(mediaCodecInfo);
    }

    private static boolean E(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    private static boolean F(MediaCodecInfo mediaCodecInfo) {
        if (s0.f4801a >= 29) {
            return G(mediaCodecInfo);
        }
        String strS0 = s0.S0(mediaCodecInfo.getName());
        if (strS0.startsWith("arc.")) {
            return false;
        }
        return strS0.startsWith("omx.google.") || strS0.startsWith("omx.ffmpeg.") || (strS0.startsWith("omx.sec.") && strS0.contains(".sw.")) || strS0.equals("omx.qcom.video.decoder.hevcswvdec") || strS0.startsWith("c2.android.") || strS0.startsWith("c2.google.") || !(strS0.startsWith("omx.") || strS0.startsWith("c2."));
    }

    private static boolean G(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    private static boolean H(MediaCodecInfo mediaCodecInfo) {
        if (s0.f4801a >= 29) {
            return I(mediaCodecInfo);
        }
        String strS0 = s0.S0(mediaCodecInfo.getName());
        return (strS0.startsWith("omx.google.") || strS0.startsWith("c2.android.") || strS0.startsWith("c2.google.")) ? false : true;
    }

    private static boolean I(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int J(j jVar) {
        String str = jVar.f3989a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (s0.f4801a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int K(j jVar) {
        return jVar.f3989a.startsWith("OMX.google") ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int L(com.google.android.exoplayer2.s0 s0Var, j jVar) {
        try {
            return jVar.l(s0Var) ? 1 : 0;
        } catch (c unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int M(g gVar, Object obj, Object obj2) {
        return gVar.a(obj2) - gVar.a(obj);
    }

    public static int N() {
        if (f4043c == -1) {
            int iMax = 0;
            j jVarR = r("video/avc", false, false);
            if (jVarR != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrF = jVarR.f();
                int length = codecProfileLevelArrF.length;
                int iMax2 = 0;
                while (iMax < length) {
                    iMax2 = Math.max(h(codecProfileLevelArrF[iMax].level), iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, s0.f4801a >= 21 ? 345600 : 172800);
            }
            f4043c = iMax;
        }
        return f4043c;
    }

    private static int O(int i6) {
        int i7 = 17;
        if (i6 != 17) {
            i7 = 20;
            if (i6 != 20) {
                i7 = 23;
                if (i6 != 23) {
                    i7 = 29;
                    if (i6 != 29) {
                        i7 = 39;
                        if (i6 != 39) {
                            i7 = 42;
                            if (i6 != 42) {
                                switch (i6) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i7;
    }

    private static void P(List list, final g gVar) {
        Collections.sort(list, new Comparator() { // from class: com.google.android.exoplayer2.mediacodec.w
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return x.M(gVar, obj, obj2);
            }
        });
    }

    private static int Q(int i6) {
        if (i6 == 10) {
            return 1;
        }
        if (i6 == 11) {
            return 2;
        }
        if (i6 == 20) {
            return 4;
        }
        if (i6 == 21) {
            return 8;
        }
        if (i6 == 30) {
            return 16;
        }
        if (i6 == 31) {
            return 32;
        }
        if (i6 == 40) {
            return 64;
        }
        if (i6 == 41) {
            return 128;
        }
        if (i6 == 50) {
            return 256;
        }
        if (i6 == 51) {
            return 512;
        }
        switch (i6) {
            case 60:
                return 2048;
            case 61:
                return _BufferKt.SEGMENTING_THRESHOLD;
            case 62:
                return Segment.SIZE;
            default:
                return -1;
        }
    }

    private static int R(int i6) {
        if (i6 == 0) {
            return 1;
        }
        if (i6 == 1) {
            return 2;
        }
        if (i6 != 2) {
            return i6 != 3 ? -1 : 8;
        }
        return 4;
    }

    private static void e(String str, List list) {
        if ("audio/raw".equals(str)) {
            if (s0.f4801a < 26 && s0.f4802b.equals("R9") && list.size() == 1 && ((j) list.get(0)).f3989a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(j.w("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            P(list, new g() { // from class: com.google.android.exoplayer2.mediacodec.t
                @Override // com.google.android.exoplayer2.mediacodec.x.g
                public final int a(Object obj) {
                    return x.J((j) obj);
                }
            });
        }
        int i6 = s0.f4801a;
        if (i6 < 21 && list.size() > 1) {
            String str2 = ((j) list.get(0)).f3989a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                P(list, new g() { // from class: com.google.android.exoplayer2.mediacodec.u
                    @Override // com.google.android.exoplayer2.mediacodec.x.g
                    public final int a(Object obj) {
                        return x.K((j) obj);
                    }
                });
            }
        }
        if (i6 >= 30 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((j) list.get(0)).f3989a)) {
            return;
        }
        list.add((j) list.remove(0));
    }

    private static int f(int i6) {
        switch (i6) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case 9:
                return 512;
            case 10:
                return Segment.SHARE_MINIMUM;
            case 11:
                return 2048;
            case 12:
                return _BufferKt.SEGMENTING_THRESHOLD;
            case 13:
                return Segment.SIZE;
            case 14:
                return Http2.INITIAL_MAX_FRAME_SIZE;
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                return 32768;
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                return DnsOverHttps.MAX_RESPONSE_SIZE;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case 19:
                return 524288;
            case 20:
                return 1048576;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    private static int g(int i6) {
        switch (i6) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i6) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i6) {
                            case 30:
                                return 256;
                            case 31:
                                return 512;
                            case 32:
                                return Segment.SHARE_MINIMUM;
                            default:
                                switch (i6) {
                                    case 40:
                                        return 2048;
                                    case 41:
                                        return _BufferKt.SEGMENTING_THRESHOLD;
                                    case 42:
                                        return Segment.SIZE;
                                    default:
                                        switch (i6) {
                                            case 50:
                                                return Http2.INITIAL_MAX_FRAME_SIZE;
                                            case 51:
                                                return 32768;
                                            case 52:
                                                return DnsOverHttps.MAX_RESPONSE_SIZE;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    private static int h(int i6) {
        if (i6 == 1 || i6 == 2) {
            return 25344;
        }
        switch (i6) {
            case 8:
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
            case 32:
                return 101376;
            case WebSocketProtocol.B0_FLAG_RSV1 /* 64 */:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case Segment.SHARE_MINIMUM /* 1024 */:
                return 1310720;
            case 2048:
            case _BufferKt.SEGMENTING_THRESHOLD /* 4096 */:
                return 2097152;
            case Segment.SIZE /* 8192 */:
                return 2228224;
            case Http2.INITIAL_MAX_FRAME_SIZE /* 16384 */:
                return 5652480;
            case 32768:
            case DnsOverHttps.MAX_RESPONSE_SIZE /* 65536 */:
                return 9437184;
            default:
                return -1;
        }
    }

    private static int i(int i6) {
        if (i6 == 66) {
            return 1;
        }
        if (i6 == 77) {
            return 2;
        }
        if (i6 == 88) {
            return 4;
        }
        if (i6 == 100) {
            return 8;
        }
        if (i6 == 110) {
            return 16;
        }
        if (i6 != 122) {
            return i6 != 244 ? -1 : 64;
        }
        return 32;
    }

    private static boolean j(String str) {
        if (s0.f4801a <= 22) {
            String str2 = s0.f4804d;
            if (("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                return true;
            }
        }
        return false;
    }

    private static Integer k(String str) {
        int i6;
        if (str == null) {
            return null;
        }
        switch (str) {
            case "01":
                return 1;
            case "02":
                return 2;
            case "03":
                return 4;
            case "04":
                return 8;
            case "05":
                i6 = 16;
                break;
            case "06":
                i6 = 32;
                break;
            case "07":
                i6 = 64;
                break;
            case "08":
                i6 = 128;
                break;
            case "09":
                i6 = 256;
                break;
            default:
                return null;
        }
        return Integer.valueOf(i6);
    }

    private static Integer l(String str) {
        int i6;
        if (str == null) {
            return null;
        }
        switch (str) {
            case "00":
                return 1;
            case "01":
                return 2;
            case "02":
                return 4;
            case "03":
                return 8;
            case "04":
                i6 = 16;
                break;
            case "05":
                i6 = 32;
                break;
            case "06":
                i6 = 64;
                break;
            case "07":
                i6 = 128;
                break;
            case "08":
                i6 = 256;
                break;
            case "09":
                i6 = 512;
                break;
            default:
                return null;
        }
        return Integer.valueOf(i6);
    }

    private static Pair m(String str, String[] strArr) {
        int iO;
        if (strArr.length != 3) {
            String strValueOf = String.valueOf(str);
            com.google.android.exoplayer2.util.n.h("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(strValueOf) : new String("Ignoring malformed MP4A codec string: "));
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(com.google.android.exoplayer2.util.q.f(Integer.parseInt(strArr[1], 16))) && (iO = O(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair(Integer.valueOf(iO), 0);
            }
        } catch (NumberFormatException unused) {
            String strValueOf2 = String.valueOf(str);
            com.google.android.exoplayer2.util.n.h("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(strValueOf2) : new String("Ignoring malformed MP4A codec string: "));
        }
        return null;
    }

    private static Pair n(String str, String[] strArr, s2.b bVar) {
        StringBuilder sb;
        int i6;
        String string;
        if (strArr.length < 4) {
            String strValueOf = String.valueOf(str);
            com.google.android.exoplayer2.util.n.h("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(strValueOf) : new String("Ignoring malformed AV1 codec string: "));
            return null;
        }
        try {
            int i7 = Integer.parseInt(strArr[1]);
            int i8 = Integer.parseInt(strArr[2].substring(0, 2));
            int i9 = Integer.parseInt(strArr[3]);
            if (i7 != 0) {
                sb = new StringBuilder(32);
                sb.append("Unknown AV1 profile: ");
                sb.append(i7);
            } else {
                if (i9 != 8 && i9 != 10) {
                    StringBuilder sb2 = new StringBuilder(34);
                    sb2.append("Unknown AV1 bit depth: ");
                    sb2.append(i9);
                    string = sb2.toString();
                    com.google.android.exoplayer2.util.n.h("MediaCodecUtil", string);
                    return null;
                }
                int i10 = i9 != 8 ? (bVar == null || !(bVar.f13442d != null || (i6 = bVar.f13441c) == 7 || i6 == 6)) ? 2 : _BufferKt.SEGMENTING_THRESHOLD : 1;
                int iF = f(i8);
                if (iF != -1) {
                    return new Pair(Integer.valueOf(i10), Integer.valueOf(iF));
                }
                sb = new StringBuilder(30);
                sb.append("Unknown AV1 level: ");
                sb.append(i8);
            }
            string = sb.toString();
            com.google.android.exoplayer2.util.n.h("MediaCodecUtil", string);
            return null;
        } catch (NumberFormatException unused) {
            String strValueOf2 = String.valueOf(str);
            com.google.android.exoplayer2.util.n.h("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(strValueOf2) : new String("Ignoring malformed AV1 codec string: "));
            return null;
        }
    }

    private static Pair o(String str, String[] strArr) {
        int i6;
        int i7;
        String string;
        if (strArr.length < 2) {
            String strValueOf = String.valueOf(str);
            com.google.android.exoplayer2.util.n.h("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf) : new String("Ignoring malformed AVC codec string: "));
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i7 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i6 = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    String strValueOf2 = String.valueOf(str);
                    com.google.android.exoplayer2.util.n.h("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf2) : new String("Ignoring malformed AVC codec string: "));
                    return null;
                }
                int i8 = Integer.parseInt(strArr[1]);
                i6 = Integer.parseInt(strArr[2]);
                i7 = i8;
            }
            int i9 = i(i7);
            if (i9 == -1) {
                StringBuilder sb = new StringBuilder(32);
                sb.append("Unknown AVC profile: ");
                sb.append(i7);
                string = sb.toString();
            } else {
                int iG = g(i6);
                if (iG != -1) {
                    return new Pair(Integer.valueOf(i9), Integer.valueOf(iG));
                }
                StringBuilder sb2 = new StringBuilder(30);
                sb2.append("Unknown AVC level: ");
                sb2.append(i6);
                string = sb2.toString();
            }
            com.google.android.exoplayer2.util.n.h("MediaCodecUtil", string);
            return null;
        } catch (NumberFormatException unused) {
            String strValueOf3 = String.valueOf(str);
            com.google.android.exoplayer2.util.n.h("MediaCodecUtil", strValueOf3.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf3) : new String("Ignoring malformed AVC codec string: "));
            return null;
        }
    }

    private static String p(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair q(com.google.android.exoplayer2.s0 s0Var) {
        String str = s0Var.f4181k;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(s0Var.f4184n)) {
            return w(s0Var.f4181k, strArrSplit);
        }
        String str2 = strArrSplit[0];
        str2.hashCode();
        switch (str2) {
            case "av01":
                return n(s0Var.f4181k, strArrSplit, s0Var.f4196z);
            case "avc1":
            case "avc2":
                return o(s0Var.f4181k, strArrSplit);
            case "hev1":
            case "hvc1":
                return x(s0Var.f4181k, strArrSplit);
            case "mp4a":
                return m(s0Var.f4181k, strArrSplit);
            case "vp09":
                return y(s0Var.f4181k, strArrSplit);
            default:
                return null;
        }
    }

    public static j r(String str, boolean z5, boolean z6) {
        List listS = s(str, z5, z6);
        if (listS.isEmpty()) {
            return null;
        }
        return (j) listS.get(0);
    }

    public static synchronized List s(String str, boolean z5, boolean z6) {
        b bVar = new b(str, z5, z6);
        HashMap map = f4042b;
        List list = (List) map.get(bVar);
        if (list != null) {
            return list;
        }
        int i6 = s0.f4801a;
        ArrayList arrayListT = t(bVar, i6 >= 21 ? new f(z5, z6) : new e());
        if (z5 && arrayListT.isEmpty() && 21 <= i6 && i6 <= 23) {
            arrayListT = t(bVar, new e());
            if (!arrayListT.isEmpty()) {
                String str2 = ((j) arrayListT.get(0)).f3989a;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 63 + String.valueOf(str2).length());
                sb.append("MediaCodecList API didn't list secure decoder for: ");
                sb.append(str);
                sb.append(". Assuming: ");
                sb.append(str2);
                com.google.android.exoplayer2.util.n.h("MediaCodecUtil", sb.toString());
            }
        }
        e(str, arrayListT);
        List listUnmodifiableList = Collections.unmodifiableList(arrayListT);
        map.put(bVar, listUnmodifiableList);
        return listUnmodifiableList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ArrayList t(b bVar, d dVar) throws c {
        String strP;
        String str;
        String str2;
        int i6;
        boolean z5;
        int i7;
        try {
            ArrayList arrayList = new ArrayList();
            String str3 = bVar.f4044a;
            boolean zE = dVar.e();
            int i8 = 0;
            for (int iC = dVar.c(); i8 < iC; iC = i7) {
                MediaCodecInfo mediaCodecInfoA = dVar.a(i8);
                if (A(mediaCodecInfoA)) {
                    i6 = i8;
                    z5 = zE;
                    i7 = iC;
                } else {
                    String name = mediaCodecInfoA.getName();
                    if (C(mediaCodecInfoA, name, zE, str3) && (strP = p(mediaCodecInfoA, name, str3)) != null) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoA.getCapabilitiesForType(strP);
                            boolean zD = dVar.d("tunneled-playback", strP, capabilitiesForType);
                            boolean zB = dVar.b("tunneled-playback", strP, capabilitiesForType);
                            boolean z6 = bVar.f4046c;
                            if ((z6 || !zB) && (!z6 || zD)) {
                                boolean zD2 = dVar.d("secure-playback", strP, capabilitiesForType);
                                boolean zB2 = dVar.b("secure-playback", strP, capabilitiesForType);
                                boolean z7 = bVar.f4045b;
                                if ((z7 || !zB2) && (!z7 || zD2)) {
                                    boolean zD3 = D(mediaCodecInfoA);
                                    boolean zF = F(mediaCodecInfoA);
                                    boolean zH = H(mediaCodecInfoA);
                                    boolean zJ = j(name);
                                    if (!(zE && bVar.f4045b == zD2) && (zE || bVar.f4045b)) {
                                        str = strP;
                                        str2 = name;
                                        i6 = i8;
                                        z5 = zE;
                                        i7 = iC;
                                        if (!z5 && zD2) {
                                            arrayList.add(j.w(String.valueOf(str2).concat(".secure"), str3, str, capabilitiesForType, zD3, zF, zH, zJ, true));
                                            return arrayList;
                                        }
                                    } else {
                                        str = strP;
                                        str2 = name;
                                        i6 = i8;
                                        z5 = zE;
                                        i7 = iC;
                                        try {
                                            arrayList.add(j.w(name, str3, strP, capabilitiesForType, zD3, zF, zH, zJ, false));
                                        } catch (Exception e6) {
                                            e = e6;
                                            if (s0.f4801a > 23 || arrayList.isEmpty()) {
                                                String str4 = str2;
                                                StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 25 + str.length());
                                                sb.append("Failed to query codec ");
                                                sb.append(str4);
                                                sb.append(" (");
                                                sb.append(str);
                                                sb.append(")");
                                                com.google.android.exoplayer2.util.n.c("MediaCodecUtil", sb.toString());
                                                throw e;
                                            }
                                            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 46);
                                            sb2.append("Skipping codec ");
                                            sb2.append(str2);
                                            sb2.append(" (failed to query capabilities)");
                                            com.google.android.exoplayer2.util.n.c("MediaCodecUtil", sb2.toString());
                                        }
                                    }
                                }
                            }
                        } catch (Exception e7) {
                            e = e7;
                            str = strP;
                            str2 = name;
                            i6 = i8;
                            z5 = zE;
                            i7 = iC;
                        }
                    }
                }
                i8 = i6 + 1;
                zE = z5;
            }
            return arrayList;
        } catch (Exception e8) {
            throw new c(e8);
        }
    }

    public static List u(List list, final com.google.android.exoplayer2.s0 s0Var) {
        ArrayList arrayList = new ArrayList(list);
        P(arrayList, new g() { // from class: com.google.android.exoplayer2.mediacodec.v
            @Override // com.google.android.exoplayer2.mediacodec.x.g
            public final int a(Object obj) {
                return x.L(s0Var, (j) obj);
            }
        });
        return arrayList;
    }

    public static j v() {
        return r("audio/raw", false, false);
    }

    private static Pair w(String str, String[] strArr) {
        if (strArr.length < 3) {
            String strValueOf = String.valueOf(str);
            com.google.android.exoplayer2.util.n.h("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(strValueOf) : new String("Ignoring malformed Dolby Vision codec string: "));
            return null;
        }
        Matcher matcher = f4041a.matcher(strArr[1]);
        if (!matcher.matches()) {
            String strValueOf2 = String.valueOf(str);
            com.google.android.exoplayer2.util.n.h("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(strValueOf2) : new String("Ignoring malformed Dolby Vision codec string: "));
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numL = l(strGroup);
        if (numL == null) {
            String strValueOf3 = String.valueOf(strGroup);
            com.google.android.exoplayer2.util.n.h("MediaCodecUtil", strValueOf3.length() != 0 ? "Unknown Dolby Vision profile string: ".concat(strValueOf3) : new String("Unknown Dolby Vision profile string: "));
            return null;
        }
        String str2 = strArr[2];
        Integer numK = k(str2);
        if (numK != null) {
            return new Pair(numL, numK);
        }
        String strValueOf4 = String.valueOf(str2);
        com.google.android.exoplayer2.util.n.h("MediaCodecUtil", strValueOf4.length() != 0 ? "Unknown Dolby Vision level string: ".concat(strValueOf4) : new String("Unknown Dolby Vision level string: "));
        return null;
    }

    private static Pair x(String str, String[] strArr) {
        if (strArr.length < 4) {
            String strValueOf = String.valueOf(str);
            com.google.android.exoplayer2.util.n.h("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(strValueOf) : new String("Ignoring malformed HEVC codec string: "));
            return null;
        }
        int i6 = 1;
        Matcher matcher = f4041a.matcher(strArr[1]);
        if (!matcher.matches()) {
            String strValueOf2 = String.valueOf(str);
            com.google.android.exoplayer2.util.n.h("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(strValueOf2) : new String("Ignoring malformed HEVC codec string: "));
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            if (!"2".equals(strGroup)) {
                String strValueOf3 = String.valueOf(strGroup);
                com.google.android.exoplayer2.util.n.h("MediaCodecUtil", strValueOf3.length() != 0 ? "Unknown HEVC profile string: ".concat(strValueOf3) : new String("Unknown HEVC profile string: "));
                return null;
            }
            i6 = 2;
        }
        String str2 = strArr[3];
        Integer numZ = z(str2);
        if (numZ != null) {
            return new Pair(Integer.valueOf(i6), numZ);
        }
        String strValueOf4 = String.valueOf(str2);
        com.google.android.exoplayer2.util.n.h("MediaCodecUtil", strValueOf4.length() != 0 ? "Unknown HEVC level string: ".concat(strValueOf4) : new String("Unknown HEVC level string: "));
        return null;
    }

    private static Pair y(String str, String[] strArr) {
        String string;
        if (strArr.length < 3) {
            String strValueOf = String.valueOf(str);
            com.google.android.exoplayer2.util.n.h("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(strValueOf) : new String("Ignoring malformed VP9 codec string: "));
            return null;
        }
        try {
            int i6 = Integer.parseInt(strArr[1]);
            int i7 = Integer.parseInt(strArr[2]);
            int iR = R(i6);
            if (iR == -1) {
                StringBuilder sb = new StringBuilder(32);
                sb.append("Unknown VP9 profile: ");
                sb.append(i6);
                string = sb.toString();
            } else {
                int iQ = Q(i7);
                if (iQ != -1) {
                    return new Pair(Integer.valueOf(iR), Integer.valueOf(iQ));
                }
                StringBuilder sb2 = new StringBuilder(30);
                sb2.append("Unknown VP9 level: ");
                sb2.append(i7);
                string = sb2.toString();
            }
            com.google.android.exoplayer2.util.n.h("MediaCodecUtil", string);
            return null;
        } catch (NumberFormatException unused) {
            String strValueOf2 = String.valueOf(str);
            com.google.android.exoplayer2.util.n.h("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(strValueOf2) : new String("Ignoring malformed VP9 codec string: "));
            return null;
        }
    }

    private static Integer z(String str) {
        int i6;
        if (str == null) {
            return null;
        }
        switch (str) {
            case "H30":
                return 2;
            case "H60":
                return 8;
            case "H63":
                i6 = 32;
                break;
            case "H90":
                i6 = 128;
                break;
            case "H93":
                i6 = 512;
                break;
            case "L30":
                return 1;
            case "L60":
                return 4;
            case "L63":
                return 16;
            case "L90":
                i6 = 64;
                break;
            case "L93":
                i6 = 256;
                break;
            case "H120":
                i6 = 2048;
                break;
            case "H123":
                i6 = Segment.SIZE;
                break;
            case "H150":
                i6 = 32768;
                break;
            case "H153":
                i6 = 131072;
                break;
            case "H156":
                i6 = 524288;
                break;
            case "H180":
                i6 = 2097152;
                break;
            case "H183":
                i6 = 8388608;
                break;
            case "H186":
                i6 = 33554432;
                break;
            case "L120":
                i6 = Segment.SHARE_MINIMUM;
                break;
            case "L123":
                i6 = _BufferKt.SEGMENTING_THRESHOLD;
                break;
            case "L150":
                i6 = Http2.INITIAL_MAX_FRAME_SIZE;
                break;
            case "L153":
                i6 = DnsOverHttps.MAX_RESPONSE_SIZE;
                break;
            case "L156":
                i6 = 262144;
                break;
            case "L180":
                i6 = 1048576;
                break;
            case "L183":
                i6 = 4194304;
                break;
            case "L186":
                i6 = Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
                break;
            default:
                return null;
        }
        return Integer.valueOf(i6);
    }
}
