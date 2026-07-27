package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import androidx.annotation.Nullable;
import anet.channel.request.Request;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.rtsp.m;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.umeng.analytics.pro.ei;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.lq1;
import defpackage.mf;
import defpackage.p54;
import defpackage.r34;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f9966a = Pattern.compile("([A-Z_]+) (.*) RTSP/1\\.0");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f9967b = Pattern.compile("RTSP/1\\.0 (\\d+) (.+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f9968c = Pattern.compile("Content-Length:\\s?(\\d+)", 2);
    private static final Pattern d = Pattern.compile("([\\w$\\-_.+]+)(?:;\\s?timeout=(\\d+))?");
    private static final Pattern e = Pattern.compile("Digest realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\",\\s?(?:domain=\"(.+)\",\\s?)?nonce=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"(?:,\\s?opaque=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\")?");
    private static final Pattern f = Pattern.compile("Basic realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"");
    private static final String g = new String(new byte[]{10});
    private static final String h = new String(new byte[]{ei.k, 10});

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f9970b;

        public a(String str, String str2) {
            this.f9969a = str;
            this.f9970b = str2;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f9972b;

        public b(String str, long j) {
            this.f9971a = str;
            this.f9972b = j;
        }
    }

    public static byte[] a(List<String> list) {
        return lq1.h(h).d(list).getBytes(t.g);
    }

    private static String b(int i) {
        if (i == 200) {
            return "OK";
        }
        if (i == 461) {
            return "Unsupported Transport";
        }
        if (i == 500) {
            return "Internal Server Error";
        }
        if (i == 505) {
            return "RTSP Version Not Supported";
        }
        if (i == 301) {
            return "Move Permanently";
        }
        if (i == 302) {
            return "Move Temporarily";
        }
        if (i == 400) {
            return "Bad Request";
        }
        if (i == 401) {
            return "Unauthorized";
        }
        if (i == 404) {
            return "Not Found";
        }
        if (i == 405) {
            return "Method Not Allowed";
        }
        switch (i) {
            case MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_VIDEO_FIRSTSEG_CONNECT_TIME /* 454 */:
                return "Session Not Found";
            case MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_REQ_FINISH_TIME /* 455 */:
                return "Method Not Valid In This State";
            case MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME /* 456 */:
                return "Header Field Not Valid";
            case MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_DNS_TIME /* 457 */:
                return "Invalid Range";
            default:
                throw new IllegalArgumentException();
        }
    }

    public static byte[] c(String str) {
        return str.getBytes(t.g);
    }

    public static boolean d(List<String> list) {
        return f9967b.matcher(list.get(0)).matches();
    }

    public static boolean e(String str) {
        return f9966a.matcher(str).matches() || f9967b.matcher(str).matches();
    }

    public static long f(String str) throws ParserException {
        try {
            Matcher matcher = f9968c.matcher(str);
            if (matcher.find()) {
                return Long.parseLong((String) mf.e(matcher.group(1)));
            }
            return -1L;
        } catch (NumberFormatException e2) {
            throw ParserException.createForMalformedManifest(str, e2);
        }
    }

    public static int g(String str) throws ParserException {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e2) {
            throw ParserException.createForMalformedManifest(str, e2);
        }
    }

    private static int h(String str) {
        str.hashCode();
        switch (str) {
            case "RECORD":
                return 8;
            case "TEARDOWN":
                return 12;
            case "GET_PARAMETER":
                return 3;
            case "OPTIONS":
                return 4;
            case "PLAY_NOTIFY":
                return 7;
            case "PLAY":
                return 6;
            case "REDIRECT":
                return 9;
            case "SET_PARAMETER":
                return 11;
            case "PAUSE":
                return 5;
            case "SETUP":
                return 10;
            case "ANNOUNCE":
                return 1;
            case "DESCRIBE":
                return 2;
            default:
                throw new IllegalArgumentException();
        }
    }

    public static ImmutableList<Integer> i(@Nullable String str) {
        if (str == null) {
            return ImmutableList.of();
        }
        ImmutableList.a aVar = new ImmutableList.a();
        for (String str2 : p54.W0(str, ",\\s?")) {
            aVar.a(Integer.valueOf(h(str2)));
        }
        return aVar.l();
    }

    public static y j(List<String> list) {
        Matcher matcher = f9966a.matcher(list.get(0));
        mf.a(matcher.matches());
        int iH = h((String) mf.e(matcher.group(1)));
        Uri uri = Uri.parse((String) mf.e(matcher.group(2)));
        int iIndexOf = list.indexOf("");
        mf.a(iIndexOf > 0);
        return new y(uri, iH, new m.b().c(list.subList(1, iIndexOf)).e(), lq1.h(h).d(list.subList(iIndexOf + 1, list.size())));
    }

    public static z k(List<String> list) {
        Matcher matcher = f9967b.matcher(list.get(0));
        mf.a(matcher.matches());
        int i = Integer.parseInt((String) mf.e(matcher.group(1)));
        int iIndexOf = list.indexOf("");
        mf.a(iIndexOf > 0);
        return new z(i, new m.b().c(list.subList(1, iIndexOf)).e(), lq1.h(h).d(list.subList(iIndexOf + 1, list.size())));
    }

    public static b l(String str) throws ParserException {
        long j;
        Matcher matcher = d.matcher(str);
        if (!matcher.matches()) {
            throw ParserException.createForMalformedManifest(str, null);
        }
        String str2 = (String) mf.e(matcher.group(1));
        String strGroup = matcher.group(2);
        if (strGroup != null) {
            try {
                j = ((long) Integer.parseInt(strGroup)) * 1000;
            } catch (NumberFormatException e2) {
                throw ParserException.createForMalformedManifest(str, e2);
            }
        } else {
            j = 60000;
        }
        return new b(str2, j);
    }

    @Nullable
    public static a m(Uri uri) {
        String userInfo = uri.getUserInfo();
        if (userInfo == null || !userInfo.contains(Constants.COLON_SEPARATOR)) {
            return null;
        }
        String[] strArrX0 = p54.X0(userInfo, Constants.COLON_SEPARATOR);
        return new a(strArrX0[0], strArrX0[1]);
    }

    public static i n(String str) throws ParserException {
        Matcher matcher = e.matcher(str);
        if (matcher.find()) {
            return new i(2, (String) mf.e(matcher.group(1)), (String) mf.e(matcher.group(3)), com.google.common.base.j.e(matcher.group(4)));
        }
        Matcher matcher2 = f.matcher(str);
        if (matcher2.matches()) {
            return new i(1, (String) mf.e(matcher2.group(1)), "", "");
        }
        String strValueOf = String.valueOf(str);
        throw ParserException.createForMalformedManifest(strValueOf.length() != 0 ? "Invalid WWW-Authenticate header ".concat(strValueOf) : new String("Invalid WWW-Authenticate header "), null);
    }

    public static Uri o(Uri uri) {
        if (uri.getUserInfo() == null) {
            return uri;
        }
        String str = (String) mf.e(uri.getAuthority());
        mf.a(str.contains("@"));
        return uri.buildUpon().encodedAuthority(p54.W0(str, "@")[1]).build();
    }

    public static ImmutableList<String> p(y yVar) {
        mf.a(yVar.f9980c.d("CSeq") != null);
        ImmutableList.a aVar = new ImmutableList.a();
        aVar.a(p54.C("%s %s %s", s(yVar.f9979b), yVar.f9978a, "RTSP/1.0"));
        ImmutableListMultimap<String, String> immutableListMultimapB = yVar.f9980c.b();
        r34<String> it = immutableListMultimapB.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            ImmutableList<String> immutableList = immutableListMultimapB.get(next);
            for (int i = 0; i < immutableList.size(); i++) {
                aVar.a(p54.C("%s: %s", next, immutableList.get(i)));
            }
        }
        aVar.a("");
        aVar.a(yVar.d);
        return aVar.l();
    }

    public static ImmutableList<String> q(z zVar) {
        mf.a(zVar.f9982b.d("CSeq") != null);
        ImmutableList.a aVar = new ImmutableList.a();
        aVar.a(p54.C("%s %s %s", "RTSP/1.0", Integer.valueOf(zVar.f9981a), b(zVar.f9981a)));
        ImmutableListMultimap<String, String> immutableListMultimapB = zVar.f9982b.b();
        r34<String> it = immutableListMultimapB.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            ImmutableList<String> immutableList = immutableListMultimapB.get(next);
            for (int i = 0; i < immutableList.size(); i++) {
                aVar.a(p54.C("%s: %s", next, immutableList.get(i)));
            }
        }
        aVar.a("");
        aVar.a(zVar.f9983c);
        return aVar.l();
    }

    public static String[] r(String str) {
        String str2 = h;
        if (!str.contains(str2)) {
            str2 = g;
        }
        return p54.W0(str, str2);
    }

    public static String s(int i) {
        switch (i) {
            case 1:
                return "ANNOUNCE";
            case 2:
                return "DESCRIBE";
            case 3:
                return "GET_PARAMETER";
            case 4:
                return Request.Method.OPTION;
            case 5:
                return "PAUSE";
            case 6:
                return "PLAY";
            case 7:
                return "PLAY_NOTIFY";
            case 8:
                return "RECORD";
            case 9:
                return "REDIRECT";
            case 10:
                return "SETUP";
            case 11:
                return "SET_PARAMETER";
            case 12:
                return "TEARDOWN";
            default:
                throw new IllegalStateException();
        }
    }
}
