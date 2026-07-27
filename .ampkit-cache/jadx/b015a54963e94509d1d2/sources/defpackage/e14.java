package defpackage;

import android.text.Layout;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.pro.ei;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.android.agoo.common.AgooConstants;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes3.dex */
public final class e14 extends bm3 {
    private static final Pattern p = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final Pattern q = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern r = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    static final Pattern s = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    static final Pattern t = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    private static final Pattern u = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
    private static final Pattern v = Pattern.compile("^(\\d+) (\\d+)$");
    private static final b w = new b(30.0f, 1, 1);
    private static final a x = new a(32, 15);
    private final XmlPullParserFactory o;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f20350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f20351b;

        a(int i, int i2) {
            this.f20350a = i;
            this.f20351b = i2;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f20352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f20353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f20354c;

        b(float f, int i, int i2) {
            this.f20352a = f;
            this.f20353b = i;
            this.f20354c = i2;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f20355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f20356b;

        c(int i, int i2) {
            this.f20355a = i;
            this.f20356b = i2;
        }
    }

    public e14() {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.o = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    private static i14 B(@Nullable i14 i14Var) {
        return i14Var == null ? new i14() : i14Var;
    }

    private static boolean C(String str) {
        return str.equals("tt") || str.equals("head") || str.equals(AgooConstants.MESSAGE_BODY) || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals(ResIdentify.RES_TYPE_LAYOUT) || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    @Nullable
    private static Layout.Alignment D(String str) {
        String strE = lf.e(str);
        strE.hashCode();
        switch (strE) {
            case "center":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    private static a E(XmlPullParser xmlPullParser, a aVar) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return aVar;
        }
        Matcher matcher = v.matcher(attributeValue);
        if (!matcher.matches()) {
            yy1.i("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
        try {
            int i = Integer.parseInt((String) mf.e(matcher.group(1)));
            int i2 = Integer.parseInt((String) mf.e(matcher.group(2)));
            if (i != 0 && i2 != 0) {
                return new a(i, i2);
            }
            throw new SubtitleDecoderException("Invalid cell resolution " + i + " " + i2);
        } catch (NumberFormatException unused) {
            yy1.i("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
    }

    private static void F(String str, i14 i14Var) throws SubtitleDecoderException {
        Matcher matcher;
        String str2;
        String[] strArrW0 = p54.W0(str, "\\s+");
        if (strArrW0.length == 1) {
            matcher = r.matcher(str);
        } else {
            if (strArrW0.length != 2) {
                throw new SubtitleDecoderException("Invalid number of entries for fontSize: " + strArrW0.length + ".");
            }
            matcher = r.matcher(strArrW0[1]);
            yy1.i("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new SubtitleDecoderException("Invalid expression for fontSize: '" + str + "'.");
        }
        str2 = (String) mf.e(matcher.group(3));
        str2.hashCode();
        switch (str2) {
            case "%":
                i14Var.z(3);
                break;
            case "em":
                i14Var.z(2);
                break;
            case "px":
                i14Var.z(1);
                break;
            default:
                throw new SubtitleDecoderException("Invalid unit for fontSize: '" + str2 + "'.");
        }
        i14Var.y(Float.parseFloat((String) mf.e(matcher.group(1))));
    }

    private static b G(XmlPullParser xmlPullParser) throws SubtitleDecoderException {
        float f;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            if (p54.W0(attributeValue2, " ").length != 2) {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
            f = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        } else {
            f = 1.0f;
        }
        b bVar = w;
        int i2 = bVar.f20353b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i2 = Integer.parseInt(attributeValue3);
        }
        int i3 = bVar.f20354c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i3 = Integer.parseInt(attributeValue4);
        }
        return new b(i * f, i2, i3);
    }

    private static Map<String, i14> H(XmlPullParser xmlPullParser, Map<String, i14> map, a aVar, @Nullable c cVar, Map<String, g14> map2, Map<String, String> map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (ah4.f(xmlPullParser, "style")) {
                String strA = ah4.a(xmlPullParser, "style");
                i14 i14VarM = M(xmlPullParser, new i14());
                if (strA != null) {
                    for (String str : N(strA)) {
                        i14VarM.a(map.get(str));
                    }
                }
                String strG = i14VarM.g();
                if (strG != null) {
                    map.put(strG, i14VarM);
                }
            } else if (ah4.f(xmlPullParser, "region")) {
                g14 g14VarK = K(xmlPullParser, aVar, cVar);
                if (g14VarK != null) {
                    map2.put(g14VarK.f21421a, g14VarK);
                }
            } else if (ah4.f(xmlPullParser, "metadata")) {
                I(xmlPullParser, map3);
            }
        } while (!ah4.d(xmlPullParser, "head"));
        return map;
    }

    private static void I(XmlPullParser xmlPullParser, Map<String, String> map) throws XmlPullParserException, IOException {
        String strA;
        do {
            xmlPullParser.next();
            if (ah4.f(xmlPullParser, "image") && (strA = ah4.a(xmlPullParser, "id")) != null) {
                map.put(strA, xmlPullParser.nextText());
            }
        } while (!ah4.d(xmlPullParser, "metadata"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static f14 J(XmlPullParser xmlPullParser, @Nullable f14 f14Var, Map<String, g14> map, b bVar) throws SubtitleDecoderException {
        long j;
        long j2;
        String attributeValue;
        int attributeCount = xmlPullParser.getAttributeCount();
        i14 i14VarM = M(xmlPullParser, null);
        String[] strArr = null;
        String strSubstring = null;
        String str = "";
        long jO = -9223372036854775807L;
        long jO2 = -9223372036854775807L;
        long jO3 = -9223372036854775807L;
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            attributeValue = xmlPullParser.getAttributeValue(i);
            attributeName.hashCode();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    break;
                case "dur":
                    jO3 = O(attributeValue, bVar);
                    break;
                case "end":
                    jO2 = O(attributeValue, bVar);
                    break;
                case "begin":
                    jO = O(attributeValue, bVar);
                    break;
                case "style":
                    String[] strArrN = N(attributeValue);
                    if (strArrN.length > 0) {
                        strArr = strArrN;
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
        if (f14Var != null) {
            long j3 = f14Var.d;
            j = -9223372036854775807L;
            if (j3 != -9223372036854775807L) {
                if (jO != -9223372036854775807L) {
                    jO += j3;
                }
                if (jO2 != -9223372036854775807L) {
                    jO2 += j3;
                }
            }
        } else {
            j = -9223372036854775807L;
        }
        long j4 = jO;
        if (jO2 != j) {
            j2 = jO2;
        } else if (jO3 != j) {
            j2 = j4 + jO3;
        } else if (f14Var != null) {
            long j5 = f14Var.e;
            if (j5 != j) {
                j2 = j5;
            }
        }
        return f14.c(xmlPullParser.getName(), j4, j2, i14VarM, strArr, str, strSubstring, f14Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b4  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static g14 K(XmlPullParser xmlPullParser, a aVar, @Nullable c cVar) {
        float f;
        float f2;
        float f3;
        float f4;
        a aVar2;
        float f5;
        int i;
        int i2;
        String strA = ah4.a(xmlPullParser, "id");
        if (strA == null) {
            return null;
        }
        String strA2 = ah4.a(xmlPullParser, LiveConfigKey.ORIGIN);
        if (strA2 == null) {
            yy1.i("TtmlDecoder", "Ignoring region without an origin");
            return null;
        }
        Pattern pattern = t;
        Matcher matcher = pattern.matcher(strA2);
        Pattern pattern2 = u;
        Matcher matcher2 = pattern2.matcher(strA2);
        if (matcher.matches()) {
            try {
                float f6 = Float.parseFloat((String) mf.e(matcher.group(1))) / 100.0f;
                f = Float.parseFloat((String) mf.e(matcher.group(2))) / 100.0f;
                f2 = f6;
            } catch (NumberFormatException unused) {
                yy1.i("TtmlDecoder", "Ignoring region with malformed origin: " + strA2);
                return null;
            }
        } else {
            if (!matcher2.matches()) {
                yy1.i("TtmlDecoder", "Ignoring region with unsupported origin: " + strA2);
                return null;
            }
            if (cVar == null) {
                yy1.i("TtmlDecoder", "Ignoring region with missing tts:extent: " + strA2);
                return null;
            }
            try {
                int i3 = Integer.parseInt((String) mf.e(matcher2.group(1)));
                f2 = i3 / cVar.f20355a;
                f = Integer.parseInt((String) mf.e(matcher2.group(2))) / cVar.f20356b;
            } catch (NumberFormatException unused2) {
                yy1.i("TtmlDecoder", "Ignoring region with malformed origin: " + strA2);
                return null;
            }
        }
        String strA3 = ah4.a(xmlPullParser, "extent");
        if (strA3 == null) {
            yy1.i("TtmlDecoder", "Ignoring region without an extent");
            return null;
        }
        Matcher matcher3 = pattern.matcher(strA3);
        Matcher matcher4 = pattern2.matcher(strA3);
        if (matcher3.matches()) {
            try {
                f3 = Float.parseFloat((String) mf.e(matcher3.group(1))) / 100.0f;
                f4 = Float.parseFloat((String) mf.e(matcher3.group(2))) / 100.0f;
            } catch (NumberFormatException unused3) {
                yy1.i("TtmlDecoder", "Ignoring region with malformed extent: " + strA2);
                return null;
            }
        } else {
            if (!matcher4.matches()) {
                yy1.i("TtmlDecoder", "Ignoring region with unsupported extent: " + strA2);
                return null;
            }
            if (cVar == null) {
                yy1.i("TtmlDecoder", "Ignoring region with missing tts:extent: " + strA2);
                return null;
            }
            try {
                int i4 = Integer.parseInt((String) mf.e(matcher4.group(1)));
                f3 = i4 / cVar.f20355a;
                f4 = Integer.parseInt((String) mf.e(matcher4.group(2))) / cVar.f20356b;
            } catch (NumberFormatException unused4) {
                yy1.i("TtmlDecoder", "Ignoring region with malformed extent: " + strA2);
                return null;
            }
        }
        String strA4 = ah4.a(xmlPullParser, "displayAlign");
        if (strA4 != null) {
            String strE = lf.e(strA4);
            strE.hashCode();
            if (strE.equals("center")) {
                aVar2 = aVar;
                f5 = f + (f4 / 2.0f);
                i = 1;
            } else if (strE.equals("after")) {
                aVar2 = aVar;
                f5 = f + f4;
                i = 2;
            } else {
                aVar2 = aVar;
                f5 = f;
                i = 0;
            }
        }
        float f7 = 1.0f / aVar2.f20351b;
        String strA5 = ah4.a(xmlPullParser, "writingMode");
        if (strA5 != null) {
            String strE2 = lf.e(strA5);
            strE2.hashCode();
            switch (strE2) {
                case "tb":
                case "tblr":
                    i2 = 2;
                    break;
                case "tbrl":
                    i2 = 1;
                    break;
                default:
                    i2 = Integer.MIN_VALUE;
                    break;
            }
        }
        return new g14(strA, f2, f5, 0, i, f3, f4, 1, f7, i2);
    }

    private static float L(String str) {
        Matcher matcher = s.matcher(str);
        if (!matcher.matches()) {
            yy1.i("TtmlDecoder", "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) mf.e(matcher.group(1)))));
        } catch (NumberFormatException e) {
            yy1.j("TtmlDecoder", "Failed to parse shear: " + str, e);
            return Float.MAX_VALUE;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static i14 M(XmlPullParser xmlPullParser, i14 i14Var) {
        byte b2;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeValue = xmlPullParser.getAttributeValue(i);
            String attributeName = xmlPullParser.getAttributeName(i);
            attributeName.hashCode();
            switch (attributeName.hashCode()) {
                case -1550943582:
                    b2 = attributeName.equals("fontStyle") ? (byte) 0 : (byte) -1;
                    break;
                case -1224696685:
                    if (attributeName.equals("fontFamily")) {
                        b2 = 1;
                        break;
                    }
                    break;
                case -1065511464:
                    if (attributeName.equals("textAlign")) {
                        b2 = 2;
                        break;
                    }
                    break;
                case -879295043:
                    if (attributeName.equals("textDecoration")) {
                        b2 = 3;
                        break;
                    }
                    break;
                case -734428249:
                    if (attributeName.equals("fontWeight")) {
                        b2 = 4;
                        break;
                    }
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        b2 = 5;
                        break;
                    }
                    break;
                case 3511770:
                    if (attributeName.equals("ruby")) {
                        b2 = 6;
                        break;
                    }
                    break;
                case 94842723:
                    if (attributeName.equals(RemoteMessageConst.Notification.COLOR)) {
                        b2 = 7;
                        break;
                    }
                    break;
                case 109403361:
                    if (attributeName.equals("shear")) {
                        b2 = 8;
                        break;
                    }
                    break;
                case 110138194:
                    if (attributeName.equals("textCombine")) {
                        b2 = 9;
                        break;
                    }
                    break;
                case 365601008:
                    if (attributeName.equals("fontSize")) {
                        b2 = 10;
                        break;
                    }
                    break;
                case 921125321:
                    if (attributeName.equals("textEmphasis")) {
                        b2 = 11;
                        break;
                    }
                    break;
                case 1115953443:
                    if (attributeName.equals("rubyPosition")) {
                        b2 = 12;
                        break;
                    }
                    break;
                case 1287124693:
                    if (attributeName.equals("backgroundColor")) {
                        b2 = ei.k;
                        break;
                    }
                    break;
                case 1754920356:
                    if (attributeName.equals("multiRowAlign")) {
                        b2 = ei.l;
                        break;
                    }
                    break;
            }
            switch (b2) {
                case 0:
                    i14Var = B(i14Var).B("italic".equalsIgnoreCase(attributeValue));
                    break;
                case 1:
                    i14Var = B(i14Var).x(attributeValue);
                    break;
                case 2:
                    i14Var = B(i14Var).H(D(attributeValue));
                    break;
                case 3:
                    String strE = lf.e(attributeValue);
                    strE.hashCode();
                    switch (strE) {
                        case "nounderline":
                            i14Var = B(i14Var).K(false);
                            break;
                        case "underline":
                            i14Var = B(i14Var).K(true);
                            break;
                        case "nolinethrough":
                            i14Var = B(i14Var).C(false);
                            break;
                        case "linethrough":
                            i14Var = B(i14Var).C(true);
                            break;
                    }
                    break;
                case 4:
                    i14Var = B(i14Var).v("bold".equalsIgnoreCase(attributeValue));
                    break;
                case 5:
                    if ("style".equals(xmlPullParser.getName())) {
                        i14Var = B(i14Var).A(attributeValue);
                    }
                    break;
                case 6:
                    String strE2 = lf.e(attributeValue);
                    strE2.hashCode();
                    switch (strE2) {
                        case "baseContainer":
                        case "base":
                            i14Var = B(i14Var).F(2);
                            break;
                        case "container":
                            i14Var = B(i14Var).F(1);
                            break;
                        case "delimiter":
                            i14Var = B(i14Var).F(4);
                            break;
                        case "textContainer":
                        case "text":
                            i14Var = B(i14Var).F(3);
                            break;
                    }
                    break;
                case 7:
                    i14Var = B(i14Var);
                    try {
                        i14Var.w(jz.c(attributeValue));
                    } catch (IllegalArgumentException unused) {
                        yy1.i("TtmlDecoder", "Failed parsing color value: " + attributeValue);
                    }
                    break;
                case 8:
                    i14Var = B(i14Var).G(L(attributeValue));
                    break;
                case 9:
                    String strE3 = lf.e(attributeValue);
                    strE3.hashCode();
                    if (strE3.equals("all")) {
                        i14Var = B(i14Var).I(true);
                    } else if (strE3.equals("none")) {
                        i14Var = B(i14Var).I(false);
                    }
                    break;
                case 10:
                    try {
                        i14Var = B(i14Var);
                        F(attributeValue, i14Var);
                    } catch (SubtitleDecoderException unused2) {
                        yy1.i("TtmlDecoder", "Failed parsing fontSize value: " + attributeValue);
                    }
                    break;
                case 11:
                    i14Var = B(i14Var).J(wu3.a(attributeValue));
                    break;
                case 12:
                    String strE4 = lf.e(attributeValue);
                    strE4.hashCode();
                    if (strE4.equals("before")) {
                        i14Var = B(i14Var).E(1);
                    } else if (strE4.equals("after")) {
                        i14Var = B(i14Var).E(2);
                    }
                    break;
                case 13:
                    i14Var = B(i14Var);
                    try {
                        i14Var.u(jz.c(attributeValue));
                    } catch (IllegalArgumentException unused3) {
                        yy1.i("TtmlDecoder", "Failed parsing background value: " + attributeValue);
                    }
                    break;
                case 14:
                    i14Var = B(i14Var).D(D(attributeValue));
                    break;
            }
        }
        return i14Var;
    }

    private static String[] N(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : p54.W0(strTrim, "\\s+");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static long O(String str, b bVar) throws SubtitleDecoderException {
        double d;
        double d2;
        double d3;
        Matcher matcher = p.matcher(str);
        if (matcher.matches()) {
            double d4 = (Long.parseLong((String) mf.e(matcher.group(1))) * 3600) + (Long.parseLong((String) mf.e(matcher.group(2))) * 60) + Long.parseLong((String) mf.e(matcher.group(3)));
            String strGroup = matcher.group(4);
            return (long) ((d4 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d) + (matcher.group(5) != null ? Long.parseLong(r13) / bVar.f20352a : 0.0d) + (matcher.group(6) != null ? (Long.parseLong(r13) / ((double) bVar.f20353b)) / ((double) bVar.f20352a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = q.matcher(str);
        if (!matcher2.matches()) {
            throw new SubtitleDecoderException("Malformed time expression: " + str);
        }
        d = Double.parseDouble((String) mf.e(matcher2.group(1)));
        String str2 = (String) mf.e(matcher2.group(2));
        str2.hashCode();
        switch (str2) {
            case "f":
                d2 = bVar.f20352a;
                d /= d2;
                return (long) (d * 1000000.0d);
            case "h":
                d3 = 3600.0d;
                break;
            case "m":
                d3 = 60.0d;
                break;
            case "t":
                d2 = bVar.f20354c;
                d /= d2;
                return (long) (d * 1000000.0d);
            case "ms":
                d2 = 1000.0d;
                d /= d2;
                return (long) (d * 1000000.0d);
            default:
                return (long) (d * 1000000.0d);
        }
        d *= d3;
        return (long) (d * 1000000.0d);
    }

    @Nullable
    private static c P(XmlPullParser xmlPullParser) {
        String strA = ah4.a(xmlPullParser, "extent");
        if (strA == null) {
            return null;
        }
        Matcher matcher = u.matcher(strA);
        if (!matcher.matches()) {
            yy1.i("TtmlDecoder", "Ignoring non-pixel tts extent: " + strA);
            return null;
        }
        try {
            return new c(Integer.parseInt((String) mf.e(matcher.group(1))), Integer.parseInt((String) mf.e(matcher.group(2))));
        } catch (NumberFormatException unused) {
            yy1.i("TtmlDecoder", "Ignoring malformed tts extent: " + strA);
            return null;
        }
    }

    @Override // defpackage.bm3
    protected uq3 z(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        b bVar;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.o.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new g14(""));
            c cVarP = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            b bVarG = w;
            a aVarE = x;
            j14 j14Var = null;
            int i2 = 0;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                f14 f14Var = (f14) arrayDeque.peek();
                if (i2 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            bVarG = G(xmlPullParserNewPullParser);
                            aVarE = E(xmlPullParserNewPullParser, x);
                            cVarP = P(xmlPullParserNewPullParser);
                        }
                        c cVar = cVarP;
                        b bVar2 = bVarG;
                        a aVar = aVarE;
                        if (C(name)) {
                            if ("head".equals(name)) {
                                bVar = bVar2;
                                H(xmlPullParserNewPullParser, map, aVar, cVar, map2, map3);
                            } else {
                                bVar = bVar2;
                                try {
                                    f14 f14VarJ = J(xmlPullParserNewPullParser, f14Var, map2, bVar);
                                    arrayDeque.push(f14VarJ);
                                    if (f14Var != null) {
                                        f14Var.a(f14VarJ);
                                    }
                                } catch (SubtitleDecoderException e) {
                                    yy1.j("TtmlDecoder", "Suppressing parser error", e);
                                    i2++;
                                }
                            }
                            bVarG = bVar;
                        } else {
                            yy1.f("TtmlDecoder", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                            i2++;
                            bVarG = bVar2;
                        }
                        cVarP = cVar;
                        aVarE = aVar;
                    } else if (eventType == 4) {
                        ((f14) mf.e(f14Var)).a(f14.d(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            j14Var = new j14((f14) mf.e((f14) arrayDeque.peek()), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i2++;
                } else if (eventType == 3) {
                    i2--;
                }
                xmlPullParserNewPullParser.next();
            }
            if (j14Var != null) {
                return j14Var;
            }
            throw new SubtitleDecoderException("No TTML subtitles found");
        } catch (IOException e2) {
            throw new IllegalStateException("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw new SubtitleDecoderException("Unable to decode source", e3);
        }
    }
}
