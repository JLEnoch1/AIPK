package l2;

import android.text.Layout;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.t0;
import e2.h;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e2.d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Pattern f11986p = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Pattern f11987q = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Pattern f11988r = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Pattern f11989s = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Pattern f11990t = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Pattern f11991u = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final C0190b f11992v = new C0190b(30.0f, 1, 1);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final a f11993w = new a(32, 15);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final XmlPullParserFactory f11994o;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f11995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f11996b;

        a(int i6, int i7) {
            this.f11995a = i6;
            this.f11996b = i7;
        }
    }

    /* JADX INFO: renamed from: l2.b$b, reason: collision with other inner class name */
    private static final class C0190b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f11997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f11998b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f11999c;

        C0190b(float f6, int i6, int i7) {
            this.f11997a = f6;
            this.f11998b = i6;
            this.f11999c = i7;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f12000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f12001b;

        c(int i6, int i7) {
            this.f12000a = i6;
            this.f12001b = i7;
        }
    }

    public b() {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f11994o = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e6) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e6);
        }
    }

    private static f C(f fVar) {
        return fVar == null ? new f() : fVar;
    }

    private static boolean D(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    private static a E(XmlPullParser xmlPullParser, a aVar) throws h {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return aVar;
        }
        Matcher matcher = f11991u.matcher(attributeValue);
        if (!matcher.matches()) {
            n.h("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return aVar;
        }
        try {
            int i6 = Integer.parseInt((String) com.google.android.exoplayer2.util.a.e(matcher.group(1)));
            int i7 = Integer.parseInt((String) com.google.android.exoplayer2.util.a.e(matcher.group(2)));
            if (i6 != 0 && i7 != 0) {
                return new a(i6, i7);
            }
            StringBuilder sb = new StringBuilder(47);
            sb.append("Invalid cell resolution ");
            sb.append(i6);
            sb.append(" ");
            sb.append(i7);
            throw new h(sb.toString());
        } catch (NumberFormatException unused) {
            n.h("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return aVar;
        }
    }

    private static void F(String str, f fVar) throws h {
        Matcher matcher;
        String str2;
        String[] strArrK0 = s0.K0(str, "\\s+");
        if (strArrK0.length == 1) {
            matcher = f11988r.matcher(str);
        } else {
            if (strArrK0.length != 2) {
                int length = strArrK0.length;
                StringBuilder sb = new StringBuilder(52);
                sb.append("Invalid number of entries for fontSize: ");
                sb.append(length);
                sb.append(".");
                throw new h(sb.toString());
            }
            matcher = f11988r.matcher(strArrK0[1]);
            n.h("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 36);
            sb2.append("Invalid expression for fontSize: '");
            sb2.append(str);
            sb2.append("'.");
            throw new h(sb2.toString());
        }
        str2 = (String) com.google.android.exoplayer2.util.a.e(matcher.group(3));
        str2.hashCode();
        switch (str2) {
            case "%":
                fVar.w(3);
                break;
            case "em":
                fVar.w(2);
                break;
            case "px":
                fVar.w(1);
                break;
            default:
                StringBuilder sb3 = new StringBuilder(str2.length() + 30);
                sb3.append("Invalid unit for fontSize: '");
                sb3.append(str2);
                sb3.append("'.");
                throw new h(sb3.toString());
        }
        fVar.v(Float.parseFloat((String) com.google.android.exoplayer2.util.a.e(matcher.group(1))));
    }

    private static C0190b G(XmlPullParser xmlPullParser) throws h {
        float f6;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i6 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            if (s0.K0(attributeValue2, " ").length != 2) {
                throw new h("frameRateMultiplier doesn't have 2 parts");
            }
            f6 = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        } else {
            f6 = 1.0f;
        }
        C0190b c0190b = f11992v;
        int i7 = c0190b.f11998b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i7 = Integer.parseInt(attributeValue3);
        }
        int i8 = c0190b.f11999c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i8 = Integer.parseInt(attributeValue4);
        }
        return new C0190b(i6 * f6, i7, i8);
    }

    private static Map H(XmlPullParser xmlPullParser, Map map, a aVar, c cVar, Map map2, Map map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (t0.f(xmlPullParser, "style")) {
                String strA = t0.a(xmlPullParser, "style");
                f fVarL = L(xmlPullParser, new f());
                if (strA != null) {
                    for (String str : M(strA)) {
                        fVarL.a((f) map.get(str));
                    }
                }
                String strG = fVarL.g();
                if (strG != null) {
                    map.put(strG, fVarL);
                }
            } else if (t0.f(xmlPullParser, "region")) {
                d dVarK = K(xmlPullParser, aVar, cVar);
                if (dVarK != null) {
                    map2.put(dVarK.f12015a, dVarK);
                }
            } else if (t0.f(xmlPullParser, "metadata")) {
                I(xmlPullParser, map3);
            }
        } while (!t0.d(xmlPullParser, "head"));
        return map;
    }

    private static void I(XmlPullParser xmlPullParser, Map map) throws XmlPullParserException, IOException {
        String strA;
        do {
            xmlPullParser.next();
            if (t0.f(xmlPullParser, "image") && (strA = t0.a(xmlPullParser, "id")) != null) {
                map.put(strA, xmlPullParser.nextText());
            }
        } while (!t0.d(xmlPullParser, "metadata"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static l2.c J(XmlPullParser xmlPullParser, l2.c cVar, Map map, C0190b c0190b) throws h {
        long j6;
        long j7;
        String attributeValue;
        int attributeCount = xmlPullParser.getAttributeCount();
        f fVarL = L(xmlPullParser, null);
        String[] strArr = null;
        String strSubstring = null;
        String str = HttpUrl.FRAGMENT_ENCODE_SET;
        long jN = -9223372036854775807L;
        long jN2 = -9223372036854775807L;
        long jN3 = -9223372036854775807L;
        for (int i6 = 0; i6 < attributeCount; i6++) {
            String attributeName = xmlPullParser.getAttributeName(i6);
            attributeValue = xmlPullParser.getAttributeValue(i6);
            attributeName.hashCode();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    break;
                case "dur":
                    jN3 = N(attributeValue, c0190b);
                    break;
                case "end":
                    jN2 = N(attributeValue, c0190b);
                    break;
                case "begin":
                    jN = N(attributeValue, c0190b);
                    break;
                case "style":
                    String[] strArrM = M(attributeValue);
                    if (strArrM.length > 0) {
                        strArr = strArrM;
                        break;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
        }
        if (cVar != null) {
            long j8 = cVar.f12005d;
            j6 = -9223372036854775807L;
            if (j8 != -9223372036854775807L) {
                if (jN != -9223372036854775807L) {
                    jN += j8;
                }
                if (jN2 != -9223372036854775807L) {
                    jN2 += j8;
                }
            }
        } else {
            j6 = -9223372036854775807L;
        }
        long j9 = jN;
        if (jN2 != j6) {
            j7 = jN2;
        } else if (jN3 != j6) {
            j7 = j9 + jN3;
        } else if (cVar != null) {
            long j10 = cVar.f12006e;
            if (j10 != j6) {
                j7 = j10;
            }
        }
        return l2.c.c(xmlPullParser.getName(), j9, j7, fVarL, strArr, str, strSubstring, cVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static d K(XmlPullParser xmlPullParser, a aVar, c cVar) {
        String str;
        float f6;
        float f7;
        float f8;
        float f9;
        a aVar2;
        float f10;
        int i6;
        int i7;
        String strA = t0.a(xmlPullParser, "id");
        if (strA == null) {
            return null;
        }
        String strA2 = t0.a(xmlPullParser, "origin");
        if (strA2 != null) {
            Pattern pattern = f11989s;
            Matcher matcher = pattern.matcher(strA2);
            Pattern pattern2 = f11990t;
            Matcher matcher2 = pattern2.matcher(strA2);
            if (matcher.matches()) {
                try {
                    float f11 = Float.parseFloat((String) com.google.android.exoplayer2.util.a.e(matcher.group(1))) / 100.0f;
                    f6 = Float.parseFloat((String) com.google.android.exoplayer2.util.a.e(matcher.group(2))) / 100.0f;
                    f7 = f11;
                } catch (NumberFormatException unused) {
                    n.h("TtmlDecoder", strA2.length() != 0 ? "Ignoring region with malformed origin: ".concat(strA2) : new String("Ignoring region with malformed origin: "));
                    return null;
                }
            } else {
                if (!matcher2.matches()) {
                    n.h("TtmlDecoder", strA2.length() != 0 ? "Ignoring region with unsupported origin: ".concat(strA2) : new String("Ignoring region with unsupported origin: "));
                    return null;
                }
                if (cVar == null) {
                    n.h("TtmlDecoder", strA2.length() != 0 ? "Ignoring region with missing tts:extent: ".concat(strA2) : new String("Ignoring region with missing tts:extent: "));
                    return null;
                }
                try {
                    int i8 = Integer.parseInt((String) com.google.android.exoplayer2.util.a.e(matcher2.group(1)));
                    f7 = i8 / cVar.f12000a;
                    f6 = Integer.parseInt((String) com.google.android.exoplayer2.util.a.e(matcher2.group(2))) / cVar.f12001b;
                } catch (NumberFormatException unused2) {
                    n.h("TtmlDecoder", strA2.length() != 0 ? "Ignoring region with malformed origin: ".concat(strA2) : new String("Ignoring region with malformed origin: "));
                    return null;
                }
            }
            String strA3 = t0.a(xmlPullParser, "extent");
            if (strA3 != null) {
                Matcher matcher3 = pattern.matcher(strA3);
                Matcher matcher4 = pattern2.matcher(strA3);
                if (matcher3.matches()) {
                    try {
                        f8 = Float.parseFloat((String) com.google.android.exoplayer2.util.a.e(matcher3.group(1))) / 100.0f;
                        f9 = Float.parseFloat((String) com.google.android.exoplayer2.util.a.e(matcher3.group(2))) / 100.0f;
                    } catch (NumberFormatException unused3) {
                        n.h("TtmlDecoder", strA2.length() != 0 ? "Ignoring region with malformed extent: ".concat(strA2) : new String("Ignoring region with malformed extent: "));
                        return null;
                    }
                } else {
                    if (!matcher4.matches()) {
                        n.h("TtmlDecoder", strA2.length() != 0 ? "Ignoring region with unsupported extent: ".concat(strA2) : new String("Ignoring region with unsupported extent: "));
                        return null;
                    }
                    if (cVar == null) {
                        n.h("TtmlDecoder", strA2.length() != 0 ? "Ignoring region with missing tts:extent: ".concat(strA2) : new String("Ignoring region with missing tts:extent: "));
                        return null;
                    }
                    try {
                        int i9 = Integer.parseInt((String) com.google.android.exoplayer2.util.a.e(matcher4.group(1)));
                        f8 = i9 / cVar.f12000a;
                        f9 = Integer.parseInt((String) com.google.android.exoplayer2.util.a.e(matcher4.group(2))) / cVar.f12001b;
                    } catch (NumberFormatException unused4) {
                        n.h("TtmlDecoder", strA2.length() != 0 ? "Ignoring region with malformed extent: ".concat(strA2) : new String("Ignoring region with malformed extent: "));
                        return null;
                    }
                }
                String strA4 = t0.a(xmlPullParser, "displayAlign");
                if (strA4 != null) {
                    String strS0 = s0.S0(strA4);
                    strS0.hashCode();
                    if (strS0.equals("center")) {
                        aVar2 = aVar;
                        f10 = f6 + (f9 / 2.0f);
                        i6 = 1;
                    } else if (strS0.equals("after")) {
                        aVar2 = aVar;
                        f10 = f6 + f9;
                        i6 = 2;
                    } else {
                        aVar2 = aVar;
                        f10 = f6;
                        i6 = 0;
                    }
                }
                float f12 = 1.0f / aVar2.f11996b;
                String strA5 = t0.a(xmlPullParser, "writingMode");
                if (strA5 != null) {
                    String strS02 = s0.S0(strA5);
                    strS02.hashCode();
                    switch (strS02) {
                        case "tb":
                        case "tblr":
                            i7 = 2;
                            break;
                        case "tbrl":
                            i7 = 1;
                            break;
                        default:
                            i7 = Integer.MIN_VALUE;
                            break;
                    }
                }
                return new d(strA, f7, f10, 0, i6, f8, f9, 1, f12, i7);
            }
            str = "Ignoring region without an extent";
        } else {
            str = "Ignoring region without an origin";
        }
        n.h("TtmlDecoder", str);
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:156:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011b A[PHI: r3 r6 r13
      0x011b: PHI (r3v33 java.lang.String) = (r3v1 java.lang.String), (r3v27 java.lang.String), (r3v36 java.lang.String) binds: [B:75:0x0119, B:90:0x016f, B:62:0x00cf] A[DONT_GENERATE, DONT_INLINE]
      0x011b: PHI (r6v10 java.lang.String) = (r6v1 java.lang.String), (r6v9 java.lang.String), (r6v11 java.lang.String) binds: [B:75:0x0119, B:90:0x016f, B:62:0x00cf] A[DONT_GENERATE, DONT_INLINE]
      0x011b: PHI (r13v42 l2.f) = (r13v2 l2.f), (r13v33 l2.f), (r13v45 l2.f) binds: [B:75:0x0119, B:90:0x016f, B:62:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static f L(XmlPullParser xmlPullParser, f fVar) {
        String attributeValue;
        String strValueOf;
        String str;
        String str2;
        f fVarC;
        Layout.Alignment alignment;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i6 = 0; i6 < attributeCount; i6++) {
            attributeValue = xmlPullParser.getAttributeValue(i6);
            String attributeName = xmlPullParser.getAttributeName(i6);
            attributeName.hashCode();
            switch (attributeName) {
                case "fontStyle":
                    fVar = C(fVar).y("italic".equalsIgnoreCase(attributeValue));
                    break;
                case "fontFamily":
                    fVar = C(fVar).u(attributeValue);
                    break;
                case "textAlign":
                    String strS0 = s0.S0(attributeValue);
                    strS0.hashCode();
                    switch (strS0) {
                        case "center":
                            fVarC = C(fVar);
                            alignment = Layout.Alignment.ALIGN_CENTER;
                            fVar = fVarC.C(alignment);
                            break;
                        case "end":
                        case "right":
                            fVarC = C(fVar);
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            fVar = fVarC.C(alignment);
                            break;
                        case "left":
                        case "start":
                            fVarC = C(fVar);
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            fVar = fVarC.C(alignment);
                            break;
                    }
                    break;
                case "textDecoration":
                    String strS02 = s0.S0(attributeValue);
                    strS02.hashCode();
                    switch (strS02) {
                        case "nounderline":
                            fVar = C(fVar).E(false);
                            break;
                        case "underline":
                            fVar = C(fVar).E(true);
                            break;
                        case "nolinethrough":
                            fVar = C(fVar).z(false);
                            break;
                        case "linethrough":
                            fVar = C(fVar).z(true);
                            break;
                    }
                    break;
                case "fontWeight":
                    fVar = C(fVar).s("bold".equalsIgnoreCase(attributeValue));
                    break;
                case "id":
                    if (!"style".equals(xmlPullParser.getName())) {
                        break;
                    } else {
                        fVar = C(fVar).x(attributeValue);
                        break;
                    }
                    break;
                case "ruby":
                    String strS03 = s0.S0(attributeValue);
                    strS03.hashCode();
                    switch (strS03) {
                        case "baseContainer":
                        case "base":
                            fVar = C(fVar).B(2);
                            break;
                        case "container":
                            fVar = C(fVar).B(1);
                            break;
                        case "delimiter":
                            fVar = C(fVar).B(4);
                            break;
                        case "textContainer":
                        case "text":
                            fVar = C(fVar).B(3);
                            break;
                    }
                    break;
                case "color":
                    fVar = C(fVar);
                    try {
                        fVar.t(com.google.android.exoplayer2.util.e.c(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        strValueOf = String.valueOf(attributeValue);
                        str = "Failed parsing color value: ";
                        str2 = strValueOf.length() != 0 ? str.concat(strValueOf) : new String("Failed parsing color value: ");
                        n.h("TtmlDecoder", str2);
                        break;
                    }
                    break;
                case "textCombine":
                    String strS04 = s0.S0(attributeValue);
                    strS04.hashCode();
                    if (!strS04.equals("all")) {
                        if (strS04.equals("none")) {
                            fVar = C(fVar).D(false);
                        }
                        break;
                    } else {
                        fVar = C(fVar).D(true);
                        break;
                    }
                    break;
                case "fontSize":
                    try {
                        fVar = C(fVar);
                        F(attributeValue, fVar);
                        break;
                    } catch (h unused2) {
                        strValueOf = String.valueOf(attributeValue);
                        str = "Failed parsing fontSize value: ";
                        if (strValueOf.length() == 0) {
                            str2 = new String("Failed parsing fontSize value: ");
                        }
                        n.h("TtmlDecoder", str2);
                        break;
                    }
                    break;
                case "rubyPosition":
                    String strS05 = s0.S0(attributeValue);
                    strS05.hashCode();
                    if (!strS05.equals("before")) {
                        if (strS05.equals("after")) {
                            fVar = C(fVar).A(2);
                        }
                        break;
                    } else {
                        fVar = C(fVar).A(1);
                        break;
                    }
                    break;
                case "backgroundColor":
                    fVar = C(fVar);
                    try {
                        fVar.r(com.google.android.exoplayer2.util.e.c(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused3) {
                        strValueOf = String.valueOf(attributeValue);
                        str = "Failed parsing background value: ";
                        if (strValueOf.length() == 0) {
                            str2 = new String("Failed parsing background value: ");
                        }
                        n.h("TtmlDecoder", str2);
                        break;
                    }
                    break;
            }
        }
        return fVar;
    }

    private static String[] M(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : s0.K0(strTrim, "\\s+");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static long N(String str, C0190b c0190b) throws h {
        double d6;
        double d7;
        double d8;
        Matcher matcher = f11986p.matcher(str);
        if (matcher.matches()) {
            double d9 = (Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher.group(1))) * 3600) + (Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher.group(2))) * 60) + Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher.group(3)));
            String strGroup = matcher.group(4);
            return (long) ((d9 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d) + (matcher.group(5) != null ? Long.parseLong(r13) / c0190b.f11997a : 0.0d) + (matcher.group(6) != null ? (Long.parseLong(r13) / ((double) c0190b.f11998b)) / ((double) c0190b.f11997a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f11987q.matcher(str);
        if (!matcher2.matches()) {
            String strValueOf = String.valueOf(str);
            throw new h(strValueOf.length() != 0 ? "Malformed time expression: ".concat(strValueOf) : new String("Malformed time expression: "));
        }
        d6 = Double.parseDouble((String) com.google.android.exoplayer2.util.a.e(matcher2.group(1)));
        String str2 = (String) com.google.android.exoplayer2.util.a.e(matcher2.group(2));
        str2.hashCode();
        switch (str2) {
            case "f":
                d7 = c0190b.f11997a;
                d6 /= d7;
                return (long) (d6 * 1000000.0d);
            case "h":
                d8 = 3600.0d;
                break;
            case "m":
                d8 = 60.0d;
                break;
            case "t":
                d7 = c0190b.f11999c;
                d6 /= d7;
                return (long) (d6 * 1000000.0d);
            case "ms":
                d7 = 1000.0d;
                d6 /= d7;
                return (long) (d6 * 1000000.0d);
            default:
                return (long) (d6 * 1000000.0d);
        }
        d6 *= d8;
        return (long) (d6 * 1000000.0d);
    }

    private static c O(XmlPullParser xmlPullParser) {
        String strA = t0.a(xmlPullParser, "extent");
        if (strA == null) {
            return null;
        }
        Matcher matcher = f11990t.matcher(strA);
        if (!matcher.matches()) {
            n.h("TtmlDecoder", strA.length() != 0 ? "Ignoring non-pixel tts extent: ".concat(strA) : new String("Ignoring non-pixel tts extent: "));
            return null;
        }
        try {
            return new c(Integer.parseInt((String) com.google.android.exoplayer2.util.a.e(matcher.group(1))), Integer.parseInt((String) com.google.android.exoplayer2.util.a.e(matcher.group(2))));
        } catch (NumberFormatException unused) {
            n.h("TtmlDecoder", strA.length() != 0 ? "Ignoring malformed tts extent: ".concat(strA) : new String("Ignoring malformed tts extent: "));
            return null;
        }
    }

    @Override // e2.d
    protected e2.f A(byte[] bArr, int i6, boolean z5) throws h {
        C0190b c0190b;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f11994o.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put(HttpUrl.FRAGMENT_ENCODE_SET, new d(HttpUrl.FRAGMENT_ENCODE_SET));
            c cVarO = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i6), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            C0190b c0190bG = f11992v;
            a aVarE = f11993w;
            g gVar = null;
            int i7 = 0;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                l2.c cVar = (l2.c) arrayDeque.peek();
                if (i7 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            c0190bG = G(xmlPullParserNewPullParser);
                            aVarE = E(xmlPullParserNewPullParser, f11993w);
                            cVarO = O(xmlPullParserNewPullParser);
                        }
                        c cVar2 = cVarO;
                        C0190b c0190b2 = c0190bG;
                        a aVar = aVarE;
                        if (D(name)) {
                            if ("head".equals(name)) {
                                c0190b = c0190b2;
                                H(xmlPullParserNewPullParser, map, aVar, cVar2, map2, map3);
                            } else {
                                c0190b = c0190b2;
                                try {
                                    l2.c cVarJ = J(xmlPullParserNewPullParser, cVar, map2, c0190b);
                                    arrayDeque.push(cVarJ);
                                    if (cVar != null) {
                                        cVar.a(cVarJ);
                                    }
                                } catch (h e6) {
                                    n.i("TtmlDecoder", "Suppressing parser error", e6);
                                    i7++;
                                }
                            }
                            c0190bG = c0190b;
                        } else {
                            String strValueOf = String.valueOf(xmlPullParserNewPullParser.getName());
                            n.f("TtmlDecoder", strValueOf.length() != 0 ? "Ignoring unsupported tag: ".concat(strValueOf) : new String("Ignoring unsupported tag: "));
                            i7++;
                            c0190bG = c0190b2;
                        }
                        cVarO = cVar2;
                        aVarE = aVar;
                    } else if (eventType == 4) {
                        ((l2.c) com.google.android.exoplayer2.util.a.e(cVar)).a(l2.c.d(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            gVar = new g((l2.c) com.google.android.exoplayer2.util.a.e((l2.c) arrayDeque.peek()), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i7++;
                } else if (eventType == 3) {
                    i7--;
                }
                xmlPullParserNewPullParser.next();
            }
            if (gVar != null) {
                return gVar;
            }
            throw new h("No TTML subtitles found");
        } catch (IOException e7) {
            throw new IllegalStateException("Unexpected error when reading input.", e7);
        } catch (XmlPullParserException e8) {
            throw new h("Unable to decode source", e8);
        }
    }
}
