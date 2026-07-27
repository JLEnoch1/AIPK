package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ArrayList f4776a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f4777b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4779b;

        public a(int i6, int i7) {
            this.f4778a = i6;
            this.f4779b = i7;
        }
    }

    public static boolean a(String str, String str2) {
        a aVarG;
        int iD;
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/mp4a-latm":
                if (str2 != null && (aVarG = g(str2)) != null && (iD = com.google.android.exoplayer2.audio.a.d(aVarG.f4779b)) != 0 && iD != 16) {
                }
                break;
        }
        return false;
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : s0.M0(str)) {
            String strE = e(str2);
            if (strE != null && n(strE)) {
                return strE;
            }
        }
        return null;
    }

    private static String c(String str) {
        ArrayList arrayList = f4776a;
        if (arrayList.size() <= 0) {
            return null;
        }
        android.support.v4.media.a.a(arrayList.get(0));
        throw null;
    }

    public static int d(String str, String str2) {
        a aVarG;
        str.hashCode();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (aVarG = g(str2)) == null) {
                    return 0;
                }
                return com.google.android.exoplayer2.audio.a.d(aVarG.f4779b);
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    public static String e(String str) {
        a aVarG;
        String strF = null;
        if (str == null) {
            return null;
        }
        String strS0 = s0.S0(str.trim());
        if (strS0.startsWith("avc1") || strS0.startsWith("avc3")) {
            return "video/avc";
        }
        if (strS0.startsWith("hev1") || strS0.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (strS0.startsWith("dvav") || strS0.startsWith("dva1") || strS0.startsWith("dvhe") || strS0.startsWith("dvh1")) {
            return "video/dolby-vision";
        }
        if (strS0.startsWith("av01")) {
            return "video/av01";
        }
        if (strS0.startsWith("vp9") || strS0.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
        }
        if (strS0.startsWith("vp8") || strS0.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
        }
        if (!strS0.startsWith("mp4a")) {
            return (strS0.startsWith("ac-3") || strS0.startsWith("dac3")) ? "audio/ac3" : (strS0.startsWith("ec-3") || strS0.startsWith("dec3")) ? "audio/eac3" : strS0.startsWith("ec+3") ? "audio/eac3-joc" : (strS0.startsWith("ac-4") || strS0.startsWith("dac4")) ? "audio/ac4" : (strS0.startsWith("dtsc") || strS0.startsWith("dtse")) ? "audio/vnd.dts" : (strS0.startsWith("dtsh") || strS0.startsWith("dtsl")) ? "audio/vnd.dts.hd" : strS0.startsWith("opus") ? "audio/opus" : strS0.startsWith("vorbis") ? "audio/vorbis" : strS0.startsWith("flac") ? "audio/flac" : strS0.startsWith("stpp") ? "application/ttml+xml" : strS0.startsWith("wvtt") ? "text/vtt" : strS0.contains("cea708") ? "application/cea-708" : (strS0.contains("eia608") || strS0.contains("cea608")) ? "application/cea-608" : c(strS0);
        }
        if (strS0.startsWith("mp4a.") && (aVarG = g(strS0)) != null) {
            strF = f(aVarG.f4778a);
        }
        return strF == null ? "audio/mp4a-latm" : strF;
    }

    public static String f(int i6) {
        if (i6 == 32) {
            return "video/mp4v-es";
        }
        if (i6 == 33) {
            return "video/avc";
        }
        if (i6 == 35) {
            return "video/hevc";
        }
        if (i6 == 64) {
            return "audio/mp4a-latm";
        }
        if (i6 == 163) {
            return "video/wvc1";
        }
        if (i6 == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i6 == 165) {
            return "audio/ac3";
        }
        if (i6 == 166) {
            return "audio/eac3";
        }
        switch (i6) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return "video/mpeg2";
            case 102:
            case 103:
            case 104:
                return "audio/mp4a-latm";
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            default:
                switch (i6) {
                    case 169:
                    case 172:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    static a g(String str) {
        Matcher matcher = f4777b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String str2 = (String) com.google.android.exoplayer2.util.a.e(matcher.group(1));
        String strGroup = matcher.group(2);
        try {
            return new a(Integer.parseInt(str2, 16), strGroup != null ? Integer.parseInt(strGroup) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static String h(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : s0.M0(str)) {
            String strE = e(str2);
            if (strE != null && p(strE)) {
                return strE;
            }
        }
        return null;
    }

    private static String i(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    public static int j(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (n(str)) {
            return 1;
        }
        if (q(str)) {
            return 2;
        }
        if (p(str)) {
            return 3;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str)) {
            return 4;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 5;
        }
        return k(str);
    }

    private static int k(String str) {
        ArrayList arrayList = f4776a;
        if (arrayList.size() <= 0) {
            return -1;
        }
        android.support.v4.media.a.a(arrayList.get(0));
        throw null;
    }

    public static int l(String str) {
        return j(e(str));
    }

    public static String m(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : s0.M0(str)) {
            String strE = e(str2);
            if (strE != null && q(strE)) {
                return strE;
            }
        }
        return null;
    }

    public static boolean n(String str) {
        return "audio".equals(i(str));
    }

    public static boolean o(String str) {
        if (str == null) {
            return false;
        }
        return str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska");
    }

    public static boolean p(String str) {
        return "text".equals(i(str)) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    public static boolean q(String str) {
        return "video".equals(i(str));
    }

    public static String r(String str) {
        str.hashCode();
        switch (str) {
            case "audio/x-flac":
                return "audio/flac";
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mp3":
                return "audio/mpeg";
            default:
                return str;
        }
    }
}
