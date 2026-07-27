package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.bykv.vk.component.ttvideo.player.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry;
import com.google.android.exoplayer2.source.hls.playlist.d;
import com.google.android.exoplayer2.source.hls.playlist.e;
import com.google.android.exoplayer2.upstream.d;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.b0;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.eb2;
import defpackage.m23;
import defpackage.mf;
import defpackage.or;
import defpackage.p54;
import defpackage.q44;
import defpackage.sd1;
import defpackage.yy1;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes3.dex */
public final class HlsPlaylistParser implements d.a<sd1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f9803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final d f9804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f9802c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    private static final Pattern d = Pattern.compile("VIDEO=\"(.+?)\"");
    private static final Pattern e = Pattern.compile("AUDIO=\"(.+?)\"");
    private static final Pattern f = Pattern.compile("SUBTITLES=\"(.+?)\"");
    private static final Pattern g = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");
    private static final Pattern h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    private static final Pattern i = Pattern.compile("CHANNELS=\"(.+?)\"");
    private static final Pattern j = Pattern.compile("CODECS=\"(.+?)\"");
    private static final Pattern k = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    private static final Pattern l = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    private static final Pattern m = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    private static final Pattern n = Pattern.compile("DURATION=([\\d\\.]+)\\b");
    private static final Pattern o = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");
    private static final Pattern p = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    private static final Pattern q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    private static final Pattern r = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");
    private static final Pattern s = c("CAN-SKIP-DATERANGES");
    private static final Pattern t = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");
    private static final Pattern u = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");
    private static final Pattern v = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");
    private static final Pattern w = c("CAN-BLOCK-RELOAD");
    private static final Pattern x = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    private static final Pattern y = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    private static final Pattern z = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    private static final Pattern A = Pattern.compile("LAST-MSN=(\\d+)\\b");
    private static final Pattern B = Pattern.compile("LAST-PART=(\\d+)\\b");
    private static final Pattern C = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    private static final Pattern D = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    private static final Pattern E = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    private static final Pattern F = Pattern.compile("BYTERANGE-START=(\\d+)\\b");
    private static final Pattern G = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");
    private static final Pattern H = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    private static final Pattern I = Pattern.compile("KEYFORMAT=\"(.+?)\"");
    private static final Pattern J = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");
    private static final Pattern K = Pattern.compile("URI=\"(.+?)\"");
    private static final Pattern L = Pattern.compile("IV=([^,.*]+)");
    private static final Pattern M = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    private static final Pattern N = Pattern.compile("TYPE=(PART|MAP)");
    private static final Pattern O = Pattern.compile("LANGUAGE=\"(.+?)\"");
    private static final Pattern P = Pattern.compile("NAME=\"(.+?)\"");
    private static final Pattern Q = Pattern.compile("GROUP-ID=\"(.+?)\"");
    private static final Pattern R = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");
    private static final Pattern S = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    private static final Pattern T = c("AUTOSELECT");
    private static final Pattern U = c("DEFAULT");
    private static final Pattern V = c("FORCED");
    private static final Pattern W = c("INDEPENDENT");
    private static final Pattern X = c("GAP");
    private static final Pattern Y = c("PRECISE");
    private static final Pattern Z = Pattern.compile("VALUE=\"(.+?)\"");
    private static final Pattern a0 = Pattern.compile("IMPORT=\"(.+?)\"");
    private static final Pattern b0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    public static final class DeltaUpdateException extends IOException {
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final BufferedReader f9805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Queue<String> f9806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private String f9807c;

        public a(Queue<String> queue, BufferedReader bufferedReader) {
            this.f9806b = queue;
            this.f9805a = bufferedReader;
        }

        @EnsuresNonNullIf(expression = {"next"}, result = true)
        public boolean a() throws IOException {
            String strTrim;
            if (this.f9807c != null) {
                return true;
            }
            if (!this.f9806b.isEmpty()) {
                this.f9807c = (String) mf.e(this.f9806b.poll());
                return true;
            }
            do {
                String line = this.f9805a.readLine();
                this.f9807c = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.f9807c = strTrim;
            } while (strTrim.isEmpty());
            return true;
        }

        public String b() throws IOException {
            if (!a()) {
                throw new NoSuchElementException();
            }
            String str = this.f9807c;
            this.f9807c = null;
            return str;
        }
    }

    public HlsPlaylistParser() {
        this(e.n, null);
    }

    private static long A(String str, Pattern pattern) throws ParserException {
        return new BigDecimal(z(str, pattern, Collections.emptyMap())).multiply(new BigDecimal(C.MICROS_PER_SECOND)).longValue();
    }

    private static String B(String str, Map<String, String> map) {
        Matcher matcher = b0.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    private static int C(BufferedReader bufferedReader, boolean z2, int i2) throws IOException {
        while (i2 != -1 && Character.isWhitespace(i2) && (z2 || !p54.x0(i2))) {
            i2 = bufferedReader.read();
        }
        return i2;
    }

    private static boolean b(BufferedReader bufferedReader) throws IOException {
        int i2 = bufferedReader.read();
        if (i2 == 239) {
            if (bufferedReader.read() != 187 || bufferedReader.read() != 191) {
                return false;
            }
            i2 = bufferedReader.read();
        }
        int iC = C(bufferedReader, true, i2);
        for (int i3 = 0; i3 < 7; i3++) {
            if (iC != "#EXTM3U".charAt(i3)) {
                return false;
            }
            iC = bufferedReader.read();
        }
        return p54.x0(C(bufferedReader, false, iC));
    }

    private static Pattern c(String str) {
        return Pattern.compile(str + "=(NO" + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + "YES)");
    }

    private static DrmInitData d(@Nullable String str, DrmInitData.SchemeData[] schemeDataArr) {
        DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
        for (int i2 = 0; i2 < schemeDataArr.length; i2++) {
            schemeDataArr2[i2] = schemeDataArr[i2].b(null);
        }
        return new DrmInitData(str, schemeDataArr2);
    }

    @Nullable
    private static String e(long j2, @Nullable String str, @Nullable String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j2);
    }

    @Nullable
    private static e.b f(ArrayList<e.b> arrayList, String str) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            e.b bVar = arrayList.get(i2);
            if (str.equals(bVar.d)) {
                return bVar;
            }
        }
        return null;
    }

    @Nullable
    private static e.b g(ArrayList<e.b> arrayList, String str) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            e.b bVar = arrayList.get(i2);
            if (str.equals(bVar.e)) {
                return bVar;
            }
        }
        return null;
    }

    @Nullable
    private static e.b h(ArrayList<e.b> arrayList, String str) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            e.b bVar = arrayList.get(i2);
            if (str.equals(bVar.f9831c)) {
                return bVar;
            }
        }
        return null;
    }

    private static double j(String str, Pattern pattern) throws ParserException {
        return Double.parseDouble(z(str, pattern, Collections.emptyMap()));
    }

    @Nullable
    private static DrmInitData.SchemeData k(String str, String str2, Map<String, String> map) throws ParserException {
        String strU = u(str, J, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String strZ = z(str, K, map);
            return new DrmInitData.SchemeData(or.d, "video/mp4", Base64.decode(strZ.substring(strZ.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            return new DrmInitData.SchemeData(or.d, LiveConfigKey.HLS, p54.n0(str));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strU)) {
            return null;
        }
        String strZ2 = z(str, K, map);
        byte[] bArrDecode = Base64.decode(strZ2.substring(strZ2.indexOf(44)), 0);
        UUID uuid = or.e;
        return new DrmInitData.SchemeData(uuid, "video/mp4", m23.a(uuid, bArrDecode));
    }

    private static String l(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    private static int m(String str, Pattern pattern) throws ParserException {
        return Integer.parseInt(z(str, pattern, Collections.emptyMap()));
    }

    private static long n(String str, Pattern pattern) throws ParserException {
        return Long.parseLong(z(str, pattern, Collections.emptyMap()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static d o(e eVar, @Nullable d dVar, a aVar, String str) throws IOException {
        ArrayList arrayList;
        ArrayList arrayList2;
        String str2;
        long j2;
        int i2;
        d.b bVar;
        int i3;
        String strV;
        long j3;
        long j4;
        Object drmInitData;
        long j5;
        long j6;
        e eVar2 = eVar;
        d dVar2 = dVar;
        boolean z2 = eVar2.f26156c;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        d.f fVar = new d.f(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap = new TreeMap();
        boolean z3 = false;
        String str3 = "";
        boolean z4 = z2;
        d.f fVarY = fVar;
        String strU = str3;
        int i4 = 0;
        String strZ = null;
        long j7 = -9223372036854775807L;
        boolean zQ = false;
        long jE0 = 0;
        boolean z5 = false;
        int i5 = 0;
        long j8 = 0;
        int iM = 1;
        long jM = -9223372036854775807L;
        long j9 = -9223372036854775807L;
        boolean z6 = false;
        DrmInitData drmInitDataD = null;
        long j10 = 0;
        Object obj = null;
        long j11 = 0;
        boolean z7 = false;
        long j12 = -1;
        String str4 = null;
        String strL = null;
        int i6 = 0;
        long j13 = 0;
        long jN = 0;
        boolean z8 = false;
        d.C0431d c0431d = null;
        long jA = 0;
        long j14 = 0;
        ArrayList arrayList7 = arrayList4;
        d.b bVar2 = null;
        while (aVar.a()) {
            String strB = aVar.b();
            if (strB.startsWith("#EXT")) {
                arrayList6.add(strB);
            }
            if (strB.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String strZ2 = z(strB, q, map);
                if ("VOD".equals(strZ2)) {
                    i4 = 1;
                } else if ("EVENT".equals(strZ2)) {
                    i4 = 2;
                }
            } else if (strB.equals("#EXT-X-I-FRAMES-ONLY")) {
                z8 = true;
            } else if (strB.startsWith("#EXT-X-START")) {
                j7 = (long) (j(strB, C) * 1000000.0d);
                zQ = q(strB, Y, z3);
            } else if (strB.startsWith("#EXT-X-SERVER-CONTROL")) {
                fVarY = y(strB);
            } else if (strB.startsWith("#EXT-X-PART-INF")) {
                j9 = (long) (j(strB, o) * 1000000.0d);
            } else if (strB.startsWith("#EXT-X-MAP")) {
                String strZ3 = z(strB, K, map);
                String strV2 = v(strB, E, map);
                if (strV2 != null) {
                    String[] strArrW0 = p54.W0(strV2, "@");
                    j12 = Long.parseLong(strArrW0[z3 ? 1 : 0]);
                    if (strArrW0.length > 1) {
                        j10 = Long.parseLong(strArrW0[1]);
                    }
                }
                if (j12 == -1) {
                    j10 = 0;
                }
                String str5 = str4;
                if (strZ != null && str5 == null) {
                    throw ParserException.createForMalformedManifest("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
                }
                c0431d = new d.C0431d(strZ3, j10, j12, strZ, str5);
                if (j12 != -1) {
                    j10 += j12;
                }
                str4 = str5;
                j12 = -1;
            } else {
                String str6 = str4;
                if (strB.startsWith("#EXT-X-TARGETDURATION")) {
                    jM = C.MICROS_PER_SECOND * ((long) m(strB, m));
                } else {
                    if (strB.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                        jN = n(strB, x);
                        str4 = str6;
                        j8 = jN;
                    } else if (strB.startsWith("#EXT-X-VERSION")) {
                        iM = m(strB, p);
                    } else {
                        if (strB.startsWith("#EXT-X-DEFINE")) {
                            String strV3 = v(strB, a0, map);
                            if (strV3 != null) {
                                String str7 = eVar2.l.get(strV3);
                                if (str7 != null) {
                                    map.put(strV3, str7);
                                }
                            } else {
                                map.put(z(strB, P, map), z(strB, Z, map));
                            }
                            arrayList = arrayList7;
                            arrayList2 = arrayList6;
                            str2 = strL;
                            j2 = jN;
                            i2 = i4;
                        } else if (strB.startsWith("#EXTINF")) {
                            jA = A(strB, y);
                            strU = u(strB, z, str3, map);
                        } else {
                            String str8 = str3;
                            if (strB.startsWith("#EXT-X-SKIP")) {
                                int iM2 = m(strB, t);
                                mf.g(dVar2 != null && arrayList3.isEmpty());
                                int i7 = (int) (j8 - ((d) p54.j(dVar)).k);
                                int i8 = iM2 + i7;
                                if (i7 < 0 || i8 > dVar2.r.size()) {
                                    throw new DeltaUpdateException();
                                }
                                str3 = str8;
                                String str9 = str6;
                                long j15 = j13;
                                while (i7 < i8) {
                                    d.C0431d c0431dC = dVar2.r.get(i7);
                                    ArrayList arrayList8 = arrayList7;
                                    ArrayList arrayList9 = arrayList6;
                                    if (j8 != dVar2.k) {
                                        c0431dC = c0431dC.c(j15, (dVar2.j - i5) + c0431dC.d);
                                    }
                                    arrayList3.add(c0431dC);
                                    j15 += c0431dC.f9822c;
                                    long j16 = c0431dC.j;
                                    if (j16 != -1) {
                                        i3 = i8;
                                        j10 = c0431dC.i + j16;
                                    } else {
                                        i3 = i8;
                                    }
                                    int i9 = c0431dC.d;
                                    d.C0431d c0431d2 = c0431dC.f9821b;
                                    DrmInitData drmInitData2 = c0431dC.f;
                                    String str10 = c0431dC.g;
                                    String str11 = c0431dC.h;
                                    if (str11 == null || !str11.equals(Long.toHexString(jN))) {
                                        str9 = c0431dC.h;
                                    }
                                    jN++;
                                    i7++;
                                    dVar2 = dVar;
                                    obj = drmInitData2;
                                    strZ = str10;
                                    j11 = j15;
                                    i8 = i3;
                                    i6 = i9;
                                    c0431d = c0431d2;
                                    arrayList7 = arrayList8;
                                    arrayList6 = arrayList9;
                                }
                                eVar2 = eVar;
                                dVar2 = dVar;
                                j13 = j15;
                                str4 = str9;
                            } else {
                                ArrayList arrayList10 = arrayList7;
                                arrayList2 = arrayList6;
                                str3 = str8;
                                if (strB.startsWith("#EXT-X-KEY")) {
                                    String strZ4 = z(strB, H, map);
                                    String strU2 = u(strB, I, "identity", map);
                                    if ("NONE".equals(strZ4)) {
                                        treeMap.clear();
                                        strV = null;
                                        strZ = null;
                                    } else {
                                        strV = v(strB, L, map);
                                        if ("identity".equals(strU2)) {
                                            if ("AES-128".equals(strZ4)) {
                                                strZ = z(strB, K, map);
                                            }
                                            eVar2 = eVar;
                                            dVar2 = dVar;
                                            str4 = strV;
                                        } else {
                                            String str12 = strL;
                                            strL = str12 == null ? l(strZ4) : str12;
                                            DrmInitData.SchemeData schemeDataK = k(strB, strU2, map);
                                            if (schemeDataK != null) {
                                                treeMap.put(strU2, schemeDataK);
                                                strZ = null;
                                            }
                                        }
                                        strZ = null;
                                        eVar2 = eVar;
                                        dVar2 = dVar;
                                        str4 = strV;
                                    }
                                    obj = strZ;
                                    eVar2 = eVar;
                                    dVar2 = dVar;
                                    str4 = strV;
                                } else {
                                    String str13 = strL;
                                    if (strB.startsWith("#EXT-X-BYTERANGE")) {
                                        String[] strArrW02 = p54.W0(z(strB, D, map), "@");
                                        j12 = Long.parseLong(strArrW02[0]);
                                        if (strArrW02.length > 1) {
                                            j10 = Long.parseLong(strArrW02[1]);
                                        }
                                    } else if (strB.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                        i5 = Integer.parseInt(strB.substring(strB.indexOf(58) + 1));
                                        eVar2 = eVar;
                                        dVar2 = dVar;
                                        strL = str13;
                                        str4 = str6;
                                        arrayList7 = arrayList10;
                                        arrayList6 = arrayList2;
                                        z3 = false;
                                        z5 = true;
                                    } else if (strB.equals("#EXT-X-DISCONTINUITY")) {
                                        i6++;
                                    } else {
                                        if (strB.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                            if (jE0 == 0) {
                                                jE0 = p54.E0(p54.L0(strB.substring(strB.indexOf(58) + 1))) - j13;
                                            } else {
                                                i2 = i4;
                                                str2 = str13;
                                            }
                                        } else if (strB.equals("#EXT-X-GAP")) {
                                            eVar2 = eVar;
                                            dVar2 = dVar;
                                            strL = str13;
                                            str4 = str6;
                                            arrayList7 = arrayList10;
                                            arrayList6 = arrayList2;
                                            z3 = false;
                                            z7 = true;
                                        } else if (strB.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                            eVar2 = eVar;
                                            dVar2 = dVar;
                                            strL = str13;
                                            str4 = str6;
                                            arrayList7 = arrayList10;
                                            arrayList6 = arrayList2;
                                            z3 = false;
                                            z4 = true;
                                        } else if (strB.equals("#EXT-X-ENDLIST")) {
                                            eVar2 = eVar;
                                            dVar2 = dVar;
                                            strL = str13;
                                            str4 = str6;
                                            arrayList7 = arrayList10;
                                            arrayList6 = arrayList2;
                                            z3 = false;
                                            z6 = true;
                                        } else if (strB.startsWith("#EXT-X-RENDITION-REPORT")) {
                                            i2 = i4;
                                            str2 = str13;
                                            arrayList5.add(new d.c(Uri.parse(q44.d(str, z(strB, K, map))), t(strB, A, -1L), s(strB, B, -1)));
                                        } else {
                                            i2 = i4;
                                            str2 = str13;
                                            if (!strB.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                j2 = jN;
                                                if (strB.startsWith("#EXT-X-PART")) {
                                                    String strE = e(j2, strZ, str6);
                                                    String strZ5 = z(strB, K, map);
                                                    long j17 = (long) (j(strB, n) * 1000000.0d);
                                                    bVar = bVar2;
                                                    boolean zQ2 = q(strB, W, false) | (z4 && arrayList10.isEmpty());
                                                    boolean zQ3 = q(strB, X, false);
                                                    String strV4 = v(strB, E, map);
                                                    if (strV4 != null) {
                                                        String[] strArrW03 = p54.W0(strV4, "@");
                                                        j6 = Long.parseLong(strArrW03[0]);
                                                        if (strArrW03.length > 1) {
                                                            j14 = Long.parseLong(strArrW03[1]);
                                                        }
                                                        j5 = -1;
                                                    } else {
                                                        j5 = -1;
                                                        j6 = -1;
                                                    }
                                                    if (j6 == j5) {
                                                        j14 = 0;
                                                    }
                                                    if (obj == null && !treeMap.isEmpty()) {
                                                        DrmInitData.SchemeData[] schemeDataArr = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                        DrmInitData drmInitData3 = new DrmInitData(str2, schemeDataArr);
                                                        if (drmInitDataD == null) {
                                                            drmInitDataD = d(str2, schemeDataArr);
                                                        }
                                                        obj = drmInitData3;
                                                    }
                                                    arrayList = arrayList10;
                                                    arrayList.add(new d.b(strZ5, c0431d, j17, i6, j11, obj, strZ, strE, j14, j6, zQ3, zQ2, false));
                                                    j11 += j17;
                                                    if (j6 != j5) {
                                                        j14 += j6;
                                                    }
                                                } else {
                                                    bVar = bVar2;
                                                    arrayList = arrayList10;
                                                    if (!strB.startsWith("#")) {
                                                        String strE2 = e(j2, strZ, str6);
                                                        long j18 = j2 + 1;
                                                        String strB2 = B(strB, map);
                                                        d.C0431d c0431d3 = (d.C0431d) map2.get(strB2);
                                                        if (j12 == -1) {
                                                            j3 = 0;
                                                        } else {
                                                            if (z8 && c0431d == null && c0431d3 == null) {
                                                                c0431d3 = new d.C0431d(strB2, 0L, j10, null, null);
                                                                map2.put(strB2, c0431d3);
                                                            }
                                                            j3 = j10;
                                                        }
                                                        if (obj != null || treeMap.isEmpty()) {
                                                            j4 = j18;
                                                            drmInitData = obj;
                                                        } else {
                                                            j4 = j18;
                                                            DrmInitData.SchemeData[] schemeDataArr2 = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                            drmInitData = new DrmInitData(str2, schemeDataArr2);
                                                            if (drmInitDataD == null) {
                                                                drmInitDataD = d(str2, schemeDataArr2);
                                                            }
                                                        }
                                                        arrayList3.add(new d.C0431d(strB2, c0431d != null ? c0431d : c0431d3, strU, jA, i6, j13, drmInitData, strZ, strE2, j3, j12, z7, arrayList));
                                                        j11 = j13 + jA;
                                                        arrayList7 = new ArrayList();
                                                        if (j12 != -1) {
                                                            j3 += j12;
                                                        }
                                                        j10 = j3;
                                                        eVar2 = eVar;
                                                        dVar2 = dVar;
                                                        str4 = str6;
                                                        obj = drmInitData;
                                                        strU = str3;
                                                        j13 = j11;
                                                        i4 = i2;
                                                        bVar2 = bVar;
                                                        arrayList6 = arrayList2;
                                                        z7 = false;
                                                        j12 = -1;
                                                        jA = 0;
                                                        strL = str2;
                                                        jN = j4;
                                                    }
                                                }
                                                eVar2 = eVar;
                                                dVar2 = dVar;
                                                str4 = str6;
                                                i4 = i2;
                                                bVar2 = bVar;
                                                jN = j2;
                                                strL = str2;
                                                arrayList7 = arrayList;
                                                arrayList6 = arrayList2;
                                            } else if (bVar2 == null && "PART".equals(z(strB, N, map))) {
                                                String strZ6 = z(strB, K, map);
                                                long jT = t(strB, F, -1L);
                                                long jT2 = t(strB, G, -1L);
                                                long j19 = jN;
                                                String strE3 = e(j19, strZ, str6);
                                                if (obj == null && !treeMap.isEmpty()) {
                                                    DrmInitData.SchemeData[] schemeDataArr3 = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                    DrmInitData drmInitData4 = new DrmInitData(str2, schemeDataArr3);
                                                    if (drmInitDataD == null) {
                                                        drmInitDataD = d(str2, schemeDataArr3);
                                                    }
                                                    obj = drmInitData4;
                                                }
                                                if (jT == -1 || jT2 != -1) {
                                                    bVar2 = new d.b(strZ6, c0431d, 0L, i6, j11, obj, strZ, strE3, jT != -1 ? jT : 0L, jT2, false, false, true);
                                                }
                                                eVar2 = eVar;
                                                dVar2 = dVar;
                                                jN = j19;
                                                str4 = str6;
                                                arrayList7 = arrayList10;
                                                i4 = i2;
                                                arrayList6 = arrayList2;
                                                strL = str2;
                                            }
                                        }
                                        arrayList = arrayList10;
                                        j2 = jN;
                                    }
                                    eVar2 = eVar;
                                    dVar2 = dVar;
                                    strL = str13;
                                    str4 = str6;
                                }
                                arrayList7 = arrayList10;
                                arrayList6 = arrayList2;
                            }
                        }
                        bVar = bVar2;
                        eVar2 = eVar;
                        dVar2 = dVar;
                        str4 = str6;
                        i4 = i2;
                        bVar2 = bVar;
                        jN = j2;
                        strL = str2;
                        arrayList7 = arrayList;
                        arrayList6 = arrayList2;
                    }
                    z3 = false;
                }
                str4 = str6;
                z3 = false;
            }
        }
        int i10 = i4;
        d.b bVar3 = bVar2;
        ArrayList arrayList11 = arrayList7;
        ArrayList arrayList12 = arrayList6;
        HashMap map3 = new HashMap();
        for (int i11 = 0; i11 < arrayList5.size(); i11++) {
            d.c cVar = (d.c) arrayList5.get(i11);
            long size = cVar.f9818b;
            if (size == -1) {
                size = (j8 + ((long) arrayList3.size())) - (arrayList11.isEmpty() ? 1L : 0L);
            }
            int size2 = cVar.f9819c;
            if (size2 == -1 && j9 != -9223372036854775807L) {
                size2 = (arrayList11.isEmpty() ? ((d.C0431d) b0.g(arrayList3)).m : arrayList11).size() - 1;
            }
            Uri uri = cVar.f9817a;
            map3.put(uri, new d.c(uri, size, size2));
        }
        if (bVar3 != null) {
            arrayList11.add(bVar3);
        }
        return new d(i10, str, arrayList12, j7, zQ, jE0, z5, i5, j8, iM, jM, j9, z4, z6, jE0 != 0, drmInitDataD, arrayList3, arrayList11, fVarY, map3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0326  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static e p(a aVar, String str) throws IOException {
        String str2;
        String strZ;
        String strZ2;
        v0.b bVarX;
        Uri uriE;
        Metadata metadata;
        v0 v0VarG;
        ArrayList arrayList;
        ArrayList arrayList2;
        String strG;
        ArrayList arrayList3;
        int i2;
        String str3;
        String strG2;
        boolean z2;
        int i3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        int i4;
        int i5;
        ArrayList arrayList9;
        ArrayList arrayList10;
        Uri uriE2;
        HashMap map;
        int i6;
        String str4 = str;
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        ArrayList arrayList18 = new ArrayList();
        boolean z3 = false;
        boolean z4 = false;
        while (true) {
            String str5 = "application/x-mpegURL";
            if (!aVar.a()) {
                HashMap map4 = map2;
                ArrayList arrayList19 = arrayList16;
                ArrayList arrayList20 = arrayList12;
                ArrayList arrayList21 = arrayList13;
                ArrayList arrayList22 = arrayList14;
                ArrayList arrayList23 = arrayList15;
                ArrayList arrayList24 = arrayList18;
                boolean z5 = z3;
                ArrayList arrayList25 = arrayList17;
                ArrayList arrayList26 = new ArrayList();
                HashSet hashSet = new HashSet();
                for (int i7 = 0; i7 < arrayList11.size(); i7++) {
                    e.b bVar = (e.b) arrayList11.get(i7);
                    if (hashSet.add(bVar.f9829a)) {
                        mf.g(bVar.f9830b.j == null);
                        arrayList26.add(bVar.a(bVar.f9830b.b().Z(new Metadata(new HlsTrackMetadataEntry(null, null, (List) mf.e((ArrayList) map4.get(bVar.f9829a))))).G()));
                    }
                }
                Uri uri = null;
                ArrayList arrayList27 = null;
                v0 v0Var = null;
                int i8 = 0;
                while (i8 < arrayList19.size()) {
                    ArrayList arrayList28 = arrayList19;
                    str2 = (String) arrayList28.get(i8);
                    strZ = z(str2, Q, map3);
                    strZ2 = z(str2, P, map3);
                    bVarX = new v0.b().U(strZ + Constants.COLON_SEPARATOR + strZ2).W(strZ2).M(str5).i0(x(str2)).e0(w(str2, map3)).X(v(str2, O, map3));
                    String strV = v(str2, K, map3);
                    uriE = strV == null ? uri : q44.e(str, strV);
                    arrayList19 = arrayList28;
                    String str6 = str5;
                    metadata = new Metadata(new HlsTrackMetadataEntry(strZ, strZ2, Collections.emptyList()));
                    String strZ3 = z(str2, M, map3);
                    strZ3.hashCode();
                    switch (strZ3) {
                        case "SUBTITLES":
                            v0VarG = v0Var;
                            arrayList = arrayList21;
                            arrayList2 = arrayList20;
                            e.b bVarG = g(arrayList11, strZ);
                            if (bVarG != null) {
                                String strL = p54.L(bVarG.f9830b.i, 3);
                                bVarX.K(strL);
                                strG = eb2.g(strL);
                            } else {
                                strG = null;
                            }
                            if (strG == null) {
                                strG = "text/vtt";
                            }
                            bVarX.g0(strG).Z(metadata);
                            if (uriE != null) {
                                e.a aVar2 = new e.a(uriE, bVarX.G(), strZ, strZ2);
                                arrayList3 = arrayList22;
                                arrayList3.add(aVar2);
                                break;
                            } else {
                                arrayList3 = arrayList22;
                                yy1.i("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                                break;
                            }
                            break;
                        case "CLOSED-CAPTIONS":
                            v0VarG = v0Var;
                            arrayList = arrayList21;
                            arrayList2 = arrayList20;
                            String strZ4 = z(str2, S, map3);
                            if (strZ4.startsWith("CC")) {
                                i2 = Integer.parseInt(strZ4.substring(2));
                                str3 = "application/cea-608";
                            } else {
                                i2 = Integer.parseInt(strZ4.substring(7));
                                str3 = "application/cea-708";
                            }
                            if (arrayList27 == null) {
                                arrayList27 = new ArrayList();
                            }
                            bVarX.g0(str3).H(i2);
                            arrayList27.add(bVarX.G());
                            arrayList3 = arrayList22;
                            break;
                        case "AUDIO":
                            arrayList2 = arrayList20;
                            e.b bVarF = f(arrayList11, strZ);
                            if (bVarF != null) {
                                v0VarG = v0Var;
                                String strL2 = p54.L(bVarF.f9830b.i, 1);
                                bVarX.K(strL2);
                                strG2 = eb2.g(strL2);
                            } else {
                                v0VarG = v0Var;
                                strG2 = null;
                            }
                            String strV2 = v(str2, i, map3);
                            if (strV2 != null) {
                                bVarX.J(Integer.parseInt(p54.X0(strV2, HXBridgeUtil.SPLIT_MARK)[0]));
                                if ("audio/eac3".equals(strG2) && strV2.endsWith("/JOC")) {
                                    bVarX.K("ec+3");
                                    strG2 = "audio/eac3-joc";
                                }
                            }
                            bVarX.g0(strG2);
                            if (uriE != null) {
                                bVarX.Z(metadata);
                                arrayList = arrayList21;
                                arrayList.add(new e.a(uriE, bVarX.G(), strZ, strZ2));
                            } else {
                                arrayList = arrayList21;
                                if (bVarF != null) {
                                    v0VarG = bVarX.G();
                                }
                            }
                            arrayList3 = arrayList22;
                            break;
                        case "VIDEO":
                            e.b bVarH = h(arrayList11, strZ);
                            if (bVarH != null) {
                                v0 v0Var2 = bVarH.f9830b;
                                String strL3 = p54.L(v0Var2.i, 2);
                                bVarX.K(strL3).g0(eb2.g(strL3)).n0(v0Var2.q).S(v0Var2.r).R(v0Var2.s);
                            }
                            if (uriE != null) {
                                bVarX.Z(metadata);
                                arrayList2 = arrayList20;
                                arrayList2.add(new e.a(uriE, bVarX.G(), strZ, strZ2));
                                v0VarG = v0Var;
                                arrayList3 = arrayList22;
                                arrayList = arrayList21;
                            }
                        default:
                            v0VarG = v0Var;
                            arrayList3 = arrayList22;
                            arrayList = arrayList21;
                            arrayList2 = arrayList20;
                            break;
                    }
                    i8++;
                    arrayList22 = arrayList3;
                    arrayList21 = arrayList;
                    arrayList20 = arrayList2;
                    str5 = str6;
                    v0Var = v0VarG;
                    uri = null;
                }
                return new e(str, arrayList24, arrayList26, arrayList20, arrayList21, arrayList22, arrayList23, v0Var, z4 ? Collections.emptyList() : arrayList27, z5, map3, arrayList25);
            }
            String strB = aVar.b();
            if (strB.startsWith("#EXT")) {
                arrayList18.add(strB);
            }
            boolean zStartsWith = strB.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            boolean z6 = z3;
            if (strB.startsWith("#EXT-X-DEFINE")) {
                map3.put(z(strB, P, map3), z(strB, Z, map3));
            } else {
                if (strB.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    map = map2;
                    arrayList10 = arrayList16;
                    arrayList9 = arrayList12;
                    arrayList8 = arrayList13;
                    arrayList7 = arrayList14;
                    arrayList5 = arrayList15;
                    arrayList6 = arrayList18;
                    arrayList4 = arrayList17;
                    z3 = true;
                } else if (strB.startsWith("#EXT-X-MEDIA")) {
                    arrayList16.add(strB);
                } else if (strB.startsWith("#EXT-X-SESSION-KEY")) {
                    DrmInitData.SchemeData schemeDataK = k(strB, u(strB, I, "identity", map3), map3);
                    if (schemeDataK != null) {
                        arrayList17.add(new DrmInitData(l(z(strB, H, map3)), schemeDataK));
                    }
                } else if (strB.startsWith("#EXT-X-STREAM-INF") || zStartsWith) {
                    boolean zContains = z4 | strB.contains("CLOSED-CAPTIONS=NONE");
                    if (zStartsWith) {
                        i3 = 16384;
                        z2 = zContains;
                    } else {
                        z2 = zContains;
                        i3 = 0;
                    }
                    int iM = m(strB, h);
                    arrayList4 = arrayList17;
                    arrayList5 = arrayList15;
                    int iS = s(strB, f9802c, -1);
                    String strV3 = v(strB, j, map3);
                    arrayList6 = arrayList18;
                    String strV4 = v(strB, k, map3);
                    if (strV4 != null) {
                        arrayList7 = arrayList14;
                        String[] strArrW0 = p54.W0(strV4, "x");
                        int i9 = Integer.parseInt(strArrW0[0]);
                        int i10 = Integer.parseInt(strArrW0[1]);
                        if (i9 <= 0 || i10 <= 0) {
                            i10 = -1;
                            i6 = -1;
                        } else {
                            i6 = i9;
                        }
                        arrayList8 = arrayList13;
                        i5 = i10;
                        i4 = i6;
                    } else {
                        arrayList7 = arrayList14;
                        arrayList8 = arrayList13;
                        i4 = -1;
                        i5 = -1;
                    }
                    String strV5 = v(strB, l, map3);
                    float f2 = strV5 != null ? Float.parseFloat(strV5) : -1.0f;
                    arrayList9 = arrayList12;
                    String strV6 = v(strB, d, map3);
                    arrayList10 = arrayList16;
                    String strV7 = v(strB, e, map3);
                    HashMap map5 = map2;
                    String strV8 = v(strB, f, map3);
                    String strV9 = v(strB, g, map3);
                    if (zStartsWith) {
                        uriE2 = q44.e(str4, z(strB, K, map3));
                    } else {
                        if (!aVar.a()) {
                            throw ParserException.createForMalformedManifest("#EXT-X-STREAM-INF must be followed by another line", null);
                        }
                        uriE2 = q44.e(str4, B(aVar.b(), map3));
                    }
                    arrayList11.add(new e.b(uriE2, new v0.b().T(arrayList11.size()).M("application/x-mpegURL").K(strV3).I(iS).b0(iM).n0(i4).S(i5).R(f2).e0(i3).G(), strV6, strV7, strV8, strV9));
                    map = map5;
                    ArrayList arrayList29 = (ArrayList) map.get(uriE2);
                    if (arrayList29 == null) {
                        arrayList29 = new ArrayList();
                        map.put(uriE2, arrayList29);
                    }
                    arrayList29.add(new HlsTrackMetadataEntry.VariantInfo(iS, iM, strV6, strV7, strV8, strV9));
                    z3 = z6;
                    z4 = z2;
                }
                map2 = map;
                arrayList17 = arrayList4;
                arrayList15 = arrayList5;
                arrayList18 = arrayList6;
                arrayList14 = arrayList7;
                arrayList13 = arrayList8;
                arrayList12 = arrayList9;
                arrayList16 = arrayList10;
                str4 = str;
            }
            map = map2;
            arrayList10 = arrayList16;
            arrayList9 = arrayList12;
            arrayList8 = arrayList13;
            arrayList7 = arrayList14;
            arrayList5 = arrayList15;
            arrayList6 = arrayList18;
            arrayList4 = arrayList17;
            z3 = z6;
            map2 = map;
            arrayList17 = arrayList4;
            arrayList15 = arrayList5;
            arrayList18 = arrayList6;
            arrayList14 = arrayList7;
            arrayList13 = arrayList8;
            arrayList12 = arrayList9;
            arrayList16 = arrayList10;
            str4 = str;
        }
    }

    private static boolean q(String str, Pattern pattern, boolean z2) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z2;
    }

    private static double r(String str, Pattern pattern, double d2) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Double.parseDouble((String) mf.e(matcher.group(1))) : d2;
    }

    private static int s(String str, Pattern pattern, int i2) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Integer.parseInt((String) mf.e(matcher.group(1))) : i2;
    }

    private static long t(String str, Pattern pattern, long j2) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Long.parseLong((String) mf.e(matcher.group(1))) : j2;
    }

    private static String u(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = (String) mf.e(matcher.group(1));
        }
        return (map.isEmpty() || str2 == null) ? str2 : B(str2, map);
    }

    @Nullable
    private static String v(String str, Pattern pattern, Map<String, String> map) {
        return u(str, pattern, null, map);
    }

    private static int w(String str, Map<String, String> map) {
        String strV = v(str, R, map);
        if (TextUtils.isEmpty(strV)) {
            return 0;
        }
        String[] strArrW0 = p54.W0(strV, Constants.ACCEPT_TIME_SEPARATOR_SP);
        int i2 = p54.s(strArrW0, "public.accessibility.describes-video") ? 512 : 0;
        if (p54.s(strArrW0, "public.accessibility.transcribes-spoken-dialog")) {
            i2 |= 4096;
        }
        if (p54.s(strArrW0, "public.accessibility.describes-music-and-sound")) {
            i2 |= 1024;
        }
        return p54.s(strArrW0, "public.easy-to-read") ? i2 | 8192 : i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    private static int x(String str) {
        boolean zQ = q(str, U, false);
        ?? r0 = zQ;
        if (q(str, V, false)) {
            r0 = (zQ ? 1 : 0) | 2;
        }
        return q(str, T, false) ? r0 | 4 : r0;
    }

    private static d.f y(String str) {
        double dR = r(str, r, -9.223372036854776E18d);
        long j2 = dR == -9.223372036854776E18d ? -9223372036854775807L : (long) (dR * 1000000.0d);
        boolean zQ = q(str, s, false);
        double dR2 = r(str, u, -9.223372036854776E18d);
        long j3 = dR2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dR2 * 1000000.0d);
        double dR3 = r(str, v, -9.223372036854776E18d);
        return new d.f(j2, zQ, j3, dR3 != -9.223372036854776E18d ? (long) (dR3 * 1000000.0d) : -9223372036854775807L, q(str, w, false));
    }

    private static String z(String str, Pattern pattern, Map<String, String> map) throws ParserException {
        String strV = v(str, pattern, map);
        if (strV != null) {
            return strV;
        }
        throw ParserException.createForMalformedManifest("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    @Override // com.google.android.exoplayer2.upstream.d.a
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public sd1 a(Uri uri, InputStream inputStream) throws IOException {
        String strTrim;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (!b(bufferedReader)) {
                throw ParserException.createForMalformedManifest("Input does not start with the #EXTM3U header.", null);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    p54.n(bufferedReader);
                    throw ParserException.createForMalformedManifest("Failed to parse the playlist, could not identify any tags.", null);
                }
                strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (!strTrim.startsWith("#EXT-X-STREAM-INF")) {
                        if (strTrim.startsWith("#EXT-X-TARGETDURATION") || strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") || strTrim.startsWith("#EXTINF") || strTrim.startsWith("#EXT-X-KEY") || strTrim.startsWith("#EXT-X-BYTERANGE") || strTrim.equals("#EXT-X-DISCONTINUITY") || strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") || strTrim.equals("#EXT-X-ENDLIST")) {
                            break;
                        }
                        arrayDeque.add(strTrim);
                    } else {
                        arrayDeque.add(strTrim);
                        return p(new a(arrayDeque, bufferedReader), uri.toString());
                    }
                }
            }
            arrayDeque.add(strTrim);
            return o(this.f9803a, this.f9804b, new a(arrayDeque, bufferedReader), uri.toString());
        } finally {
            p54.n(bufferedReader);
        }
    }

    public HlsPlaylistParser(e eVar, @Nullable d dVar) {
        this.f9803a = eVar;
        this.f9804b = dVar;
    }
}
