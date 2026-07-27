package b2;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import b2.e;
import b2.f;
import com.google.android.exoplayer2.drm.k;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.p;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.source.hls.r;
import com.google.android.exoplayer2.util.m0;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.util.s0;
import i1.m;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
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
import okhttp3.HttpUrl;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import okio.internal._BufferKt;
import q2.f0;
import w1.z0;

/* JADX INFO: loaded from: classes.dex */
public final class h implements f0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f3141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f3116b = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f3117c = Pattern.compile("VIDEO=\"(.+?)\"");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f3118d = Pattern.compile("AUDIO=\"(.+?)\"");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f3119e = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f3120f = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f3121g = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f3122h = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f3123i = Pattern.compile("CODECS=\"(.+?)\"");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f3124j = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f3125k = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Pattern f3126l = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pattern f3127m = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Pattern f3128n = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Pattern f3129o = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Pattern f3130p = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Pattern f3131q = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Pattern f3132r = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Pattern f3133s = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Pattern f3134t = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Pattern f3135u = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Pattern f3136v = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Pattern f3137w = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Pattern f3138x = Pattern.compile("URI=\"(.+?)\"");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Pattern f3139y = Pattern.compile("IV=([^,.*]+)");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Pattern f3140z = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    private static final Pattern A = Pattern.compile("LANGUAGE=\"(.+?)\"");
    private static final Pattern B = Pattern.compile("NAME=\"(.+?)\"");
    private static final Pattern C = Pattern.compile("GROUP-ID=\"(.+?)\"");
    private static final Pattern D = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");
    private static final Pattern E = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    private static final Pattern F = c("AUTOSELECT");
    private static final Pattern G = c("DEFAULT");
    private static final Pattern H = c("FORCED");
    private static final Pattern I = Pattern.compile("VALUE=\"(.+?)\"");
    private static final Pattern J = Pattern.compile("IMPORT=\"(.+?)\"");
    private static final Pattern K = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final BufferedReader f3142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Queue f3143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f3144c;

        public a(Queue queue, BufferedReader bufferedReader) {
            this.f3143b = queue;
            this.f3142a = bufferedReader;
        }

        public boolean a() throws IOException {
            String strTrim;
            if (this.f3144c != null) {
                return true;
            }
            if (!this.f3143b.isEmpty()) {
                this.f3144c = (String) com.google.android.exoplayer2.util.a.e((String) this.f3143b.poll());
                return true;
            }
            do {
                String line = this.f3142a.readLine();
                this.f3144c = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.f3144c = strTrim;
            } while (strTrim.isEmpty());
            return true;
        }

        public String b() {
            if (!a()) {
                throw new NoSuchElementException();
            }
            String str = this.f3144c;
            this.f3144c = null;
            return str;
        }
    }

    public h() {
        this(e.f3067n);
    }

    private static boolean b(BufferedReader bufferedReader) throws IOException {
        int i6 = bufferedReader.read();
        if (i6 == 239) {
            if (bufferedReader.read() != 187 || bufferedReader.read() != 191) {
                return false;
            }
            i6 = bufferedReader.read();
        }
        int iW = w(bufferedReader, true, i6);
        for (int i7 = 0; i7 < 7; i7++) {
            if (iW != "#EXTM3U".charAt(i7)) {
                return false;
            }
            iW = bufferedReader.read();
        }
        return s0.o0(w(bufferedReader, false, iW));
    }

    private static Pattern c(String str) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 9);
        sb.append(str);
        sb.append("=(");
        sb.append("NO");
        sb.append("|");
        sb.append("YES");
        sb.append(")");
        return Pattern.compile(sb.toString());
    }

    private static e.b d(ArrayList arrayList, String str) {
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            e.b bVar = (e.b) arrayList.get(i6);
            if (str.equals(bVar.f3085d)) {
                return bVar;
            }
        }
        return null;
    }

    private static e.b e(ArrayList arrayList, String str) {
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            e.b bVar = (e.b) arrayList.get(i6);
            if (str.equals(bVar.f3086e)) {
                return bVar;
            }
        }
        return null;
    }

    private static e.b f(ArrayList arrayList, String str) {
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            e.b bVar = (e.b) arrayList.get(i6);
            if (str.equals(bVar.f3084c)) {
                return bVar;
            }
        }
        return null;
    }

    private static double h(String str, Pattern pattern) {
        return Double.parseDouble(u(str, pattern, Collections.emptyMap()));
    }

    private static k.b i(String str, String str2, Map map) throws f1 {
        String strQ = q(str, f3137w, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String strU = u(str, f3138x, map);
            return new k.b(p.f4079d, "video/mp4", Base64.decode(strU.substring(strU.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            return new k.b(p.f4079d, "hls", s0.h0(str));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strQ)) {
            return null;
        }
        String strU2 = u(str, f3138x, map);
        byte[] bArrDecode = Base64.decode(strU2.substring(strU2.indexOf(44)), 0);
        UUID uuid = p.f4080e;
        return new k.b(uuid, "video/mp4", m.a(uuid, bArrDecode));
    }

    private static String j(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    private static int k(String str, Pattern pattern) {
        return Integer.parseInt(u(str, pattern, Collections.emptyMap()));
    }

    private static long l(String str, Pattern pattern) {
        return Long.parseLong(u(str, pattern, Collections.emptyMap()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0331  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static e m(a aVar, String str) throws f1 {
        Uri uri;
        String str2;
        String strU;
        String strU2;
        s0.b bVarV;
        Uri uriD;
        n1.a aVar2;
        com.google.android.exoplayer2.s0 s0VarE;
        ArrayList arrayList;
        ArrayList arrayList2;
        String strE;
        ArrayList arrayList3;
        int i6;
        String str3;
        String strE2;
        boolean z5;
        int i7;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        int i8;
        int i9;
        ArrayList arrayList9;
        ArrayList arrayList10;
        String strV;
        HashMap map;
        int i10;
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
        boolean z6 = false;
        boolean z7 = false;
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
                boolean z8 = z6;
                ArrayList arrayList25 = arrayList17;
                ArrayList arrayList26 = new ArrayList();
                HashSet hashSet = new HashSet();
                int i11 = 0;
                while (true) {
                    uri = null;
                    if (i11 >= arrayList11.size()) {
                        break;
                    }
                    e.b bVar = (e.b) arrayList11.get(i11);
                    if (hashSet.add(bVar.f3082a)) {
                        com.google.android.exoplayer2.util.a.g(bVar.f3083b.f4182l == null);
                        arrayList26.add(bVar.a(bVar.f3083b.e().X(new n1.a(new r(null, null, (List) com.google.android.exoplayer2.util.a.e((ArrayList) map4.get(bVar.f3082a))))).E()));
                    }
                    i11++;
                }
                ArrayList arrayList27 = null;
                com.google.android.exoplayer2.s0 s0Var = null;
                int i12 = 0;
                while (i12 < arrayList19.size()) {
                    ArrayList arrayList28 = arrayList19;
                    str2 = (String) arrayList28.get(i12);
                    strU = u(str2, C, map3);
                    strU2 = u(str2, B, map3);
                    s0.b bVar2 = new s0.b();
                    StringBuilder sb = new StringBuilder(String.valueOf(strU).length() + 1 + String.valueOf(strU2).length());
                    sb.append(strU);
                    sb.append(":");
                    sb.append(strU2);
                    bVarV = bVar2.S(sb.toString()).U(strU2).K(str5).g0(t(str2)).c0(s(str2, map3)).V(r(str2, A, map3));
                    String strR = r(str2, f3138x, map3);
                    uriD = strR == null ? uri : m0.d(str, strR);
                    arrayList19 = arrayList28;
                    String str6 = str5;
                    aVar2 = new n1.a(new r(strU, strU2, Collections.emptyList()));
                    String strU3 = u(str2, f3140z, map3);
                    strU3.hashCode();
                    switch (strU3) {
                        case "SUBTITLES":
                            s0VarE = s0Var;
                            arrayList = arrayList21;
                            arrayList2 = arrayList20;
                            e.b bVarE = e(arrayList11, strU);
                            if (bVarE != null) {
                                String strJ = com.google.android.exoplayer2.util.s0.J(bVarE.f3083b.f4181k, 3);
                                bVarV.I(strJ);
                                strE = q.e(strJ);
                            } else {
                                strE = null;
                            }
                            if (strE == null) {
                                strE = "text/vtt";
                            }
                            bVarV.e0(strE).X(aVar2);
                            arrayList3 = arrayList22;
                            arrayList3.add(new e.a(uriD, bVarV.E(), strU, strU2));
                            break;
                        case "CLOSED-CAPTIONS":
                            s0VarE = s0Var;
                            arrayList = arrayList21;
                            arrayList2 = arrayList20;
                            String strU4 = u(str2, E, map3);
                            if (strU4.startsWith("CC")) {
                                i6 = Integer.parseInt(strU4.substring(2));
                                str3 = "application/cea-608";
                            } else {
                                i6 = Integer.parseInt(strU4.substring(7));
                                str3 = "application/cea-708";
                            }
                            if (arrayList27 == null) {
                                arrayList27 = new ArrayList();
                            }
                            bVarV.e0(str3).F(i6);
                            arrayList27.add(bVarV.E());
                            arrayList3 = arrayList22;
                            break;
                        case "AUDIO":
                            arrayList2 = arrayList20;
                            e.b bVarD = d(arrayList11, strU);
                            if (bVarD != null) {
                                s0VarE = s0Var;
                                String strJ2 = com.google.android.exoplayer2.util.s0.J(bVarD.f3083b.f4181k, 1);
                                bVarV.I(strJ2);
                                strE2 = q.e(strJ2);
                            } else {
                                s0VarE = s0Var;
                                strE2 = null;
                            }
                            String strR2 = r(str2, f3122h, map3);
                            if (strR2 != null) {
                                bVarV.H(Integer.parseInt(com.google.android.exoplayer2.util.s0.L0(strR2, "/")[0]));
                                if ("audio/eac3".equals(strE2) && strR2.endsWith("/JOC")) {
                                    strE2 = "audio/eac3-joc";
                                }
                            }
                            bVarV.e0(strE2);
                            if (uriD != null) {
                                bVarV.X(aVar2);
                                arrayList = arrayList21;
                                arrayList.add(new e.a(uriD, bVarV.E(), strU, strU2));
                            } else {
                                arrayList = arrayList21;
                                if (bVarD != null) {
                                    s0VarE = bVarV.E();
                                }
                            }
                            arrayList3 = arrayList22;
                            break;
                        case "VIDEO":
                            e.b bVarF = f(arrayList11, strU);
                            if (bVarF != null) {
                                com.google.android.exoplayer2.s0 s0Var2 = bVarF.f3083b;
                                String strJ3 = com.google.android.exoplayer2.util.s0.J(s0Var2.f4181k, 2);
                                bVarV.I(strJ3).e0(q.e(strJ3)).j0(s0Var2.f4189s).Q(s0Var2.f4190t).P(s0Var2.f4191u);
                            }
                            if (uriD != null) {
                                bVarV.X(aVar2);
                                arrayList2 = arrayList20;
                                arrayList2.add(new e.a(uriD, bVarV.E(), strU, strU2));
                                s0VarE = s0Var;
                                arrayList3 = arrayList22;
                                arrayList = arrayList21;
                            }
                        default:
                            s0VarE = s0Var;
                            arrayList3 = arrayList22;
                            arrayList = arrayList21;
                            arrayList2 = arrayList20;
                            break;
                    }
                    i12++;
                    arrayList22 = arrayList3;
                    arrayList21 = arrayList;
                    arrayList20 = arrayList2;
                    str5 = str6;
                    s0Var = s0VarE;
                    uri = null;
                }
                return new e(str, arrayList24, arrayList26, arrayList20, arrayList21, arrayList22, arrayList23, s0Var, z7 ? Collections.emptyList() : arrayList27, z8, map3, arrayList25);
            }
            String strB = aVar.b();
            if (strB.startsWith("#EXT")) {
                arrayList18.add(strB);
            }
            boolean zStartsWith = strB.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            boolean z9 = z6;
            if (strB.startsWith("#EXT-X-DEFINE")) {
                map3.put(u(strB, B, map3), u(strB, I, map3));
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
                    z6 = true;
                } else if (strB.startsWith("#EXT-X-MEDIA")) {
                    arrayList16.add(strB);
                } else if (strB.startsWith("#EXT-X-SESSION-KEY")) {
                    k.b bVarI = i(strB, q(strB, f3136v, "identity", map3), map3);
                    if (bVarI != null) {
                        arrayList17.add(new k(j(u(strB, f3135u, map3)), bVarI));
                    }
                } else if (strB.startsWith("#EXT-X-STREAM-INF") || zStartsWith) {
                    boolean zContains = z7 | strB.contains("CLOSED-CAPTIONS=NONE");
                    if (zStartsWith) {
                        i7 = Http2.INITIAL_MAX_FRAME_SIZE;
                        z5 = zContains;
                    } else {
                        z5 = zContains;
                        i7 = 0;
                    }
                    int iK = k(strB, f3121g);
                    arrayList4 = arrayList17;
                    arrayList5 = arrayList15;
                    int iP = p(strB, f3116b, -1);
                    String strR3 = r(strB, f3123i, map3);
                    arrayList6 = arrayList18;
                    String strR4 = r(strB, f3124j, map3);
                    arrayList7 = arrayList14;
                    if (strR4 != null) {
                        String[] strArrSplit = strR4.split("x");
                        int i13 = Integer.parseInt(strArrSplit[0]);
                        int i14 = Integer.parseInt(strArrSplit[1]);
                        if (i13 <= 0 || i14 <= 0) {
                            i14 = -1;
                            i10 = -1;
                        } else {
                            i10 = i13;
                        }
                        arrayList8 = arrayList13;
                        i9 = i14;
                        i8 = i10;
                    } else {
                        arrayList8 = arrayList13;
                        i8 = -1;
                        i9 = -1;
                    }
                    String strR5 = r(strB, f3125k, map3);
                    float f6 = strR5 != null ? Float.parseFloat(strR5) : -1.0f;
                    arrayList9 = arrayList12;
                    String strR6 = r(strB, f3117c, map3);
                    arrayList10 = arrayList16;
                    String strR7 = r(strB, f3118d, map3);
                    HashMap map5 = map2;
                    String strR8 = r(strB, f3119e, map3);
                    String strR9 = r(strB, f3120f, map3);
                    if (zStartsWith) {
                        strV = u(strB, f3138x, map3);
                    } else {
                        if (!aVar.a()) {
                            throw new f1("#EXT-X-STREAM-INF must be followed by another line");
                        }
                        strV = v(aVar.b(), map3);
                    }
                    Uri uriD2 = m0.d(str4, strV);
                    arrayList11.add(new e.b(uriD2, new s0.b().R(arrayList11.size()).K("application/x-mpegURL").I(strR3).G(iP).Z(iK).j0(i8).Q(i9).P(f6).c0(i7).E(), strR6, strR7, strR8, strR9));
                    map = map5;
                    ArrayList arrayList29 = (ArrayList) map.get(uriD2);
                    if (arrayList29 == null) {
                        arrayList29 = new ArrayList();
                        map.put(uriD2, arrayList29);
                    }
                    arrayList29.add(new r.b(iP, iK, strR6, strR7, strR8, strR9));
                    z6 = z9;
                    z7 = z5;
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
            z6 = z9;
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

    private static f n(e eVar, a aVar, String str) throws f1 {
        long j6;
        long j7;
        String strU;
        long j8;
        HashMap map;
        HashMap map2;
        TreeMap treeMap;
        k kVar;
        e eVar2 = eVar;
        boolean z5 = eVar2.f3115c;
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TreeMap treeMap2 = new TreeMap();
        char c6 = 0;
        long jH = -9223372036854775807L;
        int i6 = 1;
        boolean z6 = z5;
        long jK = -9223372036854775807L;
        String strQ = HttpUrl.FRAGMENT_ENCODE_SET;
        int i7 = 0;
        String strJ = null;
        long jA = 0;
        boolean z7 = false;
        int i8 = 0;
        long j9 = 0;
        int iK = 1;
        boolean z8 = false;
        k kVar2 = null;
        long j10 = 0;
        long jL = 0;
        k kVar3 = null;
        boolean z9 = false;
        String strU2 = null;
        String str2 = null;
        long j11 = -1;
        int i9 = 0;
        long j12 = 0;
        boolean z10 = false;
        f.a aVar2 = null;
        while (true) {
            long j13 = 0;
            while (aVar.a()) {
                String strB = aVar.b();
                if (strB.startsWith("#EXT")) {
                    arrayList2.add(strB);
                }
                if (strB.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                    String strU3 = u(strB, f3128n, map3);
                    if ("VOD".equals(strU3)) {
                        i7 = 1;
                    } else if ("EVENT".equals(strU3)) {
                        i7 = 2;
                    }
                } else if (strB.equals("#EXT-X-I-FRAMES-ONLY")) {
                    z10 = true;
                } else if (strB.startsWith("#EXT-X-START")) {
                    jH = (long) (h(strB, f3132r) * 1000000.0d);
                } else if (strB.startsWith("#EXT-X-MAP")) {
                    String strU4 = u(strB, f3138x, map3);
                    String strR = r(strB, f3134t, map3);
                    if (strR != null) {
                        String[] strArrSplit = strR.split("@");
                        long j14 = Long.parseLong(strArrSplit[c6]);
                        if (strArrSplit.length > i6) {
                            j6 = Long.parseLong(strArrSplit[i6]);
                            j7 = j14;
                        } else {
                            j7 = j14;
                            j6 = j10;
                        }
                    } else {
                        j6 = j10;
                        j7 = j11;
                    }
                    if (strU2 != null && str2 == null) {
                        throw new f1("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.");
                    }
                    aVar2 = new f.a(strU4, j6, j7, strU2, str2);
                    j10 = 0;
                    j11 = -1;
                } else if (strB.startsWith("#EXT-X-TARGETDURATION")) {
                    jK = ((long) k(strB, f3126l)) * 1000000;
                } else if (strB.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                    jL = l(strB, f3129o);
                    j9 = jL;
                } else if (strB.startsWith("#EXT-X-VERSION")) {
                    iK = k(strB, f3127m);
                } else {
                    if (strB.startsWith("#EXT-X-DEFINE")) {
                        String strR2 = r(strB, J, map3);
                        if (strR2 != null) {
                            strU = (String) eVar2.f3076l.get(strR2);
                            if (strU != null) {
                            }
                        } else {
                            strR2 = u(strB, B, map3);
                            strU = u(strB, I, map3);
                        }
                        map3.put(strR2, strU);
                    } else if (strB.startsWith("#EXTINF")) {
                        long jH2 = (long) (h(strB, f3130p) * 1000000.0d);
                        strQ = q(strB, f3131q, HttpUrl.FRAGMENT_ENCODE_SET, map3);
                        j13 = jH2;
                        i6 = 1;
                    } else {
                        if (strB.startsWith("#EXT-X-KEY")) {
                            String strU5 = u(strB, f3135u, map3);
                            String strQ2 = q(strB, f3136v, "identity", map3);
                            if ("NONE".equals(strU5)) {
                                treeMap2.clear();
                                kVar3 = null;
                                strU2 = null;
                                str2 = null;
                            } else {
                                String strR3 = r(strB, f3139y, map3);
                                if (!"identity".equals(strQ2)) {
                                    if (strJ == null) {
                                        strJ = j(strU5);
                                    }
                                    k.b bVarI = i(strB, strQ2, map3);
                                    if (bVarI != null) {
                                        treeMap2.put(strQ2, bVarI);
                                        str2 = strR3;
                                        kVar3 = null;
                                    }
                                    strU2 = null;
                                } else if ("AES-128".equals(strU5)) {
                                    str2 = strR3;
                                    strU2 = u(strB, f3138x, map3);
                                }
                                str2 = strR3;
                                strU2 = null;
                            }
                        } else if (strB.startsWith("#EXT-X-BYTERANGE")) {
                            String[] strArrSplit2 = u(strB, f3133s, map3).split("@");
                            j11 = Long.parseLong(strArrSplit2[0]);
                            if (strArrSplit2.length > 1) {
                                j10 = Long.parseLong(strArrSplit2[1]);
                            }
                        } else if (strB.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                            i8 = Integer.parseInt(strB.substring(strB.indexOf(58) + 1));
                            c6 = 0;
                            i6 = 1;
                            z7 = true;
                        } else if (strB.equals("#EXT-X-DISCONTINUITY")) {
                            i9++;
                        } else if (!strB.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                            i6 = 1;
                            if (strB.equals("#EXT-X-GAP")) {
                                c6 = 0;
                                z9 = true;
                            } else if (strB.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                c6 = 0;
                                z6 = true;
                            } else if (strB.equals("#EXT-X-ENDLIST")) {
                                c6 = 0;
                                z8 = true;
                            } else if (!strB.startsWith("#")) {
                                String hexString = strU2 == null ? null : str2 != null ? str2 : Long.toHexString(jL);
                                long j15 = jL + 1;
                                String strV = v(strB, map3);
                                f.a aVar3 = (f.a) map4.get(strV);
                                if (j11 == -1) {
                                    j8 = 0;
                                } else {
                                    if (z10 && aVar2 == null && aVar3 == null) {
                                        f.a aVar4 = new f.a(strV, 0L, j10, null, null);
                                        map4.put(strV, aVar4);
                                        aVar3 = aVar4;
                                    }
                                    j8 = j10;
                                }
                                if (kVar3 != null || treeMap2.isEmpty()) {
                                    map = map3;
                                    map2 = map4;
                                    treeMap = treeMap2;
                                    kVar = kVar3;
                                } else {
                                    map = map3;
                                    k.b[] bVarArr = (k.b[]) treeMap2.values().toArray(new k.b[0]);
                                    kVar = new k(strJ, bVarArr);
                                    if (kVar2 == null) {
                                        k.b[] bVarArr2 = new k.b[bVarArr.length];
                                        map2 = map4;
                                        treeMap = treeMap2;
                                        int i10 = 0;
                                        while (i10 < bVarArr.length) {
                                            bVarArr2[i10] = bVarArr[i10].f(null);
                                            i10++;
                                            bVarArr = bVarArr;
                                        }
                                        kVar2 = new k(strJ, bVarArr2);
                                    } else {
                                        map2 = map4;
                                        treeMap = treeMap2;
                                    }
                                }
                                arrayList.add(new f.a(strV, aVar2 != null ? aVar2 : aVar3, strQ, j13, i9, j12, kVar, strU2, hexString, j8, j11, z9));
                                j12 += j13;
                                if (j11 != -1) {
                                    j8 += j11;
                                }
                                j10 = j8;
                                eVar2 = eVar;
                                kVar3 = kVar;
                                jL = j15;
                                strQ = HttpUrl.FRAGMENT_ENCODE_SET;
                                j11 = -1;
                                map3 = map;
                                map4 = map2;
                                treeMap2 = treeMap;
                                c6 = 0;
                                i6 = 1;
                                z9 = false;
                            }
                        } else if (jA == 0) {
                            i6 = 1;
                            jA = p.a(com.google.android.exoplayer2.util.s0.A0(strB.substring(strB.indexOf(58) + 1))) - j12;
                            c6 = 0;
                        }
                        c6 = 0;
                        i6 = 1;
                    }
                    eVar2 = eVar;
                    map3 = map3;
                    map4 = map4;
                    treeMap2 = treeMap2;
                    c6 = 0;
                    i6 = 1;
                }
            }
            return new f(i7, str, arrayList2, jH, jA, z7, i8, j9, iK, jK, z6, z8, jA != 0, kVar2, arrayList);
        }
    }

    private static boolean o(String str, Pattern pattern, boolean z5) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z5;
    }

    private static int p(String str, Pattern pattern, int i6) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Integer.parseInt((String) com.google.android.exoplayer2.util.a.e(matcher.group(1))) : i6;
    }

    private static String q(String str, Pattern pattern, String str2, Map map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = (String) com.google.android.exoplayer2.util.a.e(matcher.group(1));
        }
        return (map.isEmpty() || str2 == null) ? str2 : v(str2, map);
    }

    private static String r(String str, Pattern pattern, Map map) {
        return q(str, pattern, null, map);
    }

    private static int s(String str, Map map) {
        String strR = r(str, D, map);
        if (TextUtils.isEmpty(strR)) {
            return 0;
        }
        String[] strArrK0 = com.google.android.exoplayer2.util.s0.K0(strR, ",");
        int i6 = com.google.android.exoplayer2.util.s0.t(strArrK0, "public.accessibility.describes-video") ? 512 : 0;
        if (com.google.android.exoplayer2.util.s0.t(strArrK0, "public.accessibility.transcribes-spoken-dialog")) {
            i6 |= _BufferKt.SEGMENTING_THRESHOLD;
        }
        if (com.google.android.exoplayer2.util.s0.t(strArrK0, "public.accessibility.describes-music-and-sound")) {
            i6 |= Segment.SHARE_MINIMUM;
        }
        return com.google.android.exoplayer2.util.s0.t(strArrK0, "public.easy-to-read") ? i6 | Segment.SIZE : i6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    private static int t(String str) {
        boolean zO = o(str, G, false);
        ?? r02 = zO;
        if (o(str, H, false)) {
            r02 = (zO ? 1 : 0) | 2;
        }
        return o(str, F, false) ? r02 | 4 : r02;
    }

    private static String u(String str, Pattern pattern, Map map) throws f1 {
        String strR = r(str, pattern, map);
        if (strR != null) {
            return strR;
        }
        String strPattern = pattern.pattern();
        StringBuilder sb = new StringBuilder(String.valueOf(strPattern).length() + 19 + String.valueOf(str).length());
        sb.append("Couldn't match ");
        sb.append(strPattern);
        sb.append(" in ");
        sb.append(str);
        throw new f1(sb.toString());
    }

    private static String v(String str, Map map) {
        Matcher matcher = K.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    private static int w(BufferedReader bufferedReader, boolean z5, int i6) throws IOException {
        while (i6 != -1 && Character.isWhitespace(i6) && (z5 || !com.google.android.exoplayer2.util.s0.o0(i6))) {
            i6 = bufferedReader.read();
        }
        return i6;
    }

    @Override // q2.f0.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public g a(Uri uri, InputStream inputStream) throws f1 {
        String strTrim;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (!b(bufferedReader)) {
                throw new z0("Input does not start with the #EXTM3U header.", uri);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    com.google.android.exoplayer2.util.s0.n(bufferedReader);
                    throw new f1("Failed to parse the playlist, could not identify any tags.");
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
                        return m(new a(arrayDeque, bufferedReader), uri.toString());
                    }
                }
            }
            arrayDeque.add(strTrim);
            return n(this.f3141a, new a(arrayDeque, bufferedReader), uri.toString());
        } finally {
            com.google.android.exoplayer2.util.s0.n(bufferedReader);
        }
    }

    public h(e eVar) {
        this.f3141a = eVar;
    }
}
