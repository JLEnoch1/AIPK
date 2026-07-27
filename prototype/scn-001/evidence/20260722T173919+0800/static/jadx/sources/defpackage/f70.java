package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Xml;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import androidx.exifinterface.media.ExifInterface;
import com.bykv.vk.component.ttvideo.player.C;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.upstream.d;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.umeng.analytics.pro.cj;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.zd3;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes3.dex */
public class f70 extends DefaultHandler implements d.a<e70> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f20712b = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f20713c = Pattern.compile("CC([1-4])=.*");
    private static final Pattern d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");
    private static final int[] e = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final XmlPullParserFactory f20714a;

    protected static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v0 f20715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ImmutableList<kl> f20716b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final zd3 f20717c;

        @Nullable
        public final String d;
        public final ArrayList<DrmInitData.SchemeData> e;
        public final ArrayList<rh0> f;
        public final long g;
        public final List<rh0> h;
        public final List<rh0> i;

        public a(v0 v0Var, List<kl> list, zd3 zd3Var, @Nullable String str, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<rh0> arrayList2, List<rh0> list2, List<rh0> list3, long j) {
            this.f20715a = v0Var;
            this.f20716b = ImmutableList.copyOf((Collection) list);
            this.f20717c = zd3Var;
            this.d = str;
            this.e = arrayList;
            this.f = arrayList2;
            this.h = list2;
            this.i = list3;
            this.g = j;
        }
    }

    public f70() {
        try {
            this.f20714a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e2) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e2);
        }
    }

    protected static int D(List<rh0> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            rh0 rh0Var = list.get(i);
            if ("urn:scte:dash:cc:cea-608:2015".equals(rh0Var.f25914a) && (str = rh0Var.f25915b) != null) {
                Matcher matcher = f20713c.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                yy1.i("MpdParser", "Unable to parse CEA-608 channel number from: " + rh0Var.f25915b);
            }
        }
        return -1;
    }

    protected static int E(List<rh0> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            rh0 rh0Var = list.get(i);
            if ("urn:scte:dash:cc:cea-708:2015".equals(rh0Var.f25914a) && (str = rh0Var.f25915b) != null) {
                Matcher matcher = d.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                yy1.i("MpdParser", "Unable to parse CEA-708 service block number from: " + rh0Var.f25915b);
            }
        }
        return -1;
    }

    protected static long H(XmlPullParser xmlPullParser, String str, long j) throws ParserException {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : p54.L0(attributeValue);
    }

    protected static rh0 I(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strR0 = r0(xmlPullParser, "schemeIdUri", "");
        String strR02 = r0(xmlPullParser, "value", null);
        String strR03 = r0(xmlPullParser, "id", null);
        do {
            xmlPullParser.next();
        } while (!ah4.d(xmlPullParser, str));
        return new rh0(strR0, strR02, strR03);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected static int J(org.xmlpull.v1.XmlPullParser r4) {
        /*
            r0 = 0
            java.lang.String r1 = "value"
            java.lang.String r4 = r4.getAttributeValue(r0, r1)
            r0 = -1
            if (r4 != 0) goto Lb
            return r0
        Lb:
            java.lang.String r4 = defpackage.lf.e(r4)
            r4.hashCode()
            int r1 = r4.hashCode()
            r2 = 2
            r3 = 1
            switch(r1) {
                case 1596796: goto L3e;
                case 2937391: goto L33;
                case 3094035: goto L28;
                case 3133436: goto L1d;
                default: goto L1b;
            }
        L1b:
            r4 = -1
            goto L48
        L1d:
            java.lang.String r1 = "fa01"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L26
            goto L1b
        L26:
            r4 = 3
            goto L48
        L28:
            java.lang.String r1 = "f801"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L31
            goto L1b
        L31:
            r4 = 2
            goto L48
        L33:
            java.lang.String r1 = "a000"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L3c
            goto L1b
        L3c:
            r4 = 1
            goto L48
        L3e:
            java.lang.String r1 = "4000"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L47
            goto L1b
        L47:
            r4 = 0
        L48:
            switch(r4) {
                case 0: goto L52;
                case 1: goto L51;
                case 2: goto L4f;
                case 3: goto L4c;
                default: goto L4b;
            }
        L4b:
            return r0
        L4c:
            r4 = 8
            return r4
        L4f:
            r4 = 6
            return r4
        L51:
            return r2
        L52:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f70.J(org.xmlpull.v1.XmlPullParser):int");
    }

    protected static int K(XmlPullParser xmlPullParser) {
        int iU = U(xmlPullParser, "value", -1);
        if (iU <= 0 || iU >= 33) {
            return -1;
        }
        return iU;
    }

    protected static int L(XmlPullParser xmlPullParser) {
        int iBitCount;
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null || (iBitCount = Integer.bitCount(Integer.parseInt(attributeValue, 16))) == 0) {
            return -1;
        }
        return iBitCount;
    }

    protected static long M(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : p54.M0(attributeValue);
    }

    protected static String N(List<rh0> list) {
        for (int i = 0; i < list.size(); i++) {
            rh0 rh0Var = list.get(i);
            String str = rh0Var.f25914a;
            if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str) && "JOC".equals(rh0Var.f25915b)) {
                return "audio/eac3-joc";
            }
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str) && "ec+3".equals(rh0Var.f25915b)) {
                return "audio/eac3-joc";
            }
        }
        return "audio/eac3";
    }

    protected static float R(XmlPullParser xmlPullParser, String str, float f) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? f : Float.parseFloat(attributeValue);
    }

    protected static float S(XmlPullParser xmlPullParser, float f) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue == null) {
            return f;
        }
        Matcher matcher = f20712b.matcher(attributeValue);
        if (!matcher.matches()) {
            return f;
        }
        int i = Integer.parseInt(matcher.group(1));
        return !TextUtils.isEmpty(matcher.group(2)) ? i / Integer.parseInt(r2) : i;
    }

    protected static int U(XmlPullParser xmlPullParser, String str, int i) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i : Integer.parseInt(attributeValue);
    }

    protected static long W(List<rh0> list) {
        for (int i = 0; i < list.size(); i++) {
            rh0 rh0Var = list.get(i);
            if (lf.a("http://dashif.org/guidelines/last-segment-number", rh0Var.f25914a)) {
                return Long.parseLong(rh0Var.f25915b);
            }
        }
        return -1L;
    }

    protected static long X(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : Long.parseLong(attributeValue);
    }

    protected static int Z(XmlPullParser xmlPullParser) {
        int iU = U(xmlPullParser, "value", -1);
        if (iU < 0) {
            return -1;
        }
        int[] iArr = e;
        if (iU < iArr.length) {
            return iArr[iU];
        }
        return -1;
    }

    private long b(List<zd3.d> list, long j, long j2, int i, long j3) {
        int iM = i >= 0 ? i + 1 : (int) p54.m(j3 - j, j2);
        for (int i2 = 0; i2 < iM; i2++) {
            list.add(m(j, j2));
            j += j2;
        }
        return j;
    }

    private static int p(int i, int i2) {
        if (i == -1) {
            return i2;
        }
        if (i2 == -1) {
            return i;
        }
        mf.g(i == i2);
        return i;
    }

    @Nullable
    private static String q(@Nullable String str, @Nullable String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        mf.g(str.equals(str2));
        return str;
    }

    private static void r(ArrayList<DrmInitData.SchemeData> arrayList) {
        String str;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                str = null;
                break;
            }
            DrmInitData.SchemeData schemeData = arrayList.get(i);
            if (or.f24914c.equals(schemeData.f9385b) && (str = schemeData.f9386c) != null) {
                arrayList.remove(i);
                break;
            }
            i++;
        }
        if (str == null) {
            return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            DrmInitData.SchemeData schemeData2 = arrayList.get(i2);
            if (or.f24913b.equals(schemeData2.f9385b) && schemeData2.f9386c == null) {
                arrayList.set(i2, new DrmInitData.SchemeData(or.f24914c, str, schemeData2.d, schemeData2.e));
            }
        }
    }

    protected static String r0(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    private static void s(ArrayList<DrmInitData.SchemeData> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            DrmInitData.SchemeData schemeData = arrayList.get(size);
            if (!schemeData.c()) {
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (arrayList.get(i).a(schemeData)) {
                        arrayList.remove(size);
                        break;
                    }
                    i++;
                }
            }
        }
    }

    protected static String s0(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String text = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                text = xmlPullParser.getText();
            } else {
                w(xmlPullParser);
            }
        } while (!ah4.d(xmlPullParser, str));
        return text;
    }

    private static long t(long j, long j2) {
        if (j2 != -9223372036854775807L) {
            j = j2;
        }
        if (j == LocationRequestCompat.PASSIVE_INTERVAL) {
            return -9223372036854775807L;
        }
        return j;
    }

    @Nullable
    private static String u(@Nullable String str, @Nullable String str2) {
        if (eb2.o(str)) {
            return eb2.c(str2);
        }
        if (eb2.s(str)) {
            return eb2.n(str2);
        }
        if (eb2.r(str) || eb2.p(str)) {
            return str;
        }
        if (!"application/mp4".equals(str)) {
            return null;
        }
        String strG = eb2.g(str2);
        return "text/vtt".equals(strG) ? "application/x-mp4-vtt" : strG;
    }

    private boolean v(String[] strArr) {
        for (String str : strArr) {
            if (str.startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                return true;
            }
        }
        return false;
    }

    public static void w(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (ah4.e(xmlPullParser)) {
            int i = 1;
            while (i != 0) {
                xmlPullParser.next();
                if (ah4.e(xmlPullParser)) {
                    i++;
                } else if (ah4.c(xmlPullParser)) {
                    i--;
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected int A(org.xmlpull.v1.XmlPullParser r4) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            r3 = this;
            java.lang.String r0 = "schemeIdUri"
            r1 = 0
            java.lang.String r0 = r0(r4, r0, r1)
            r0.hashCode()
            int r1 = r0.hashCode()
            r2 = -1
            switch(r1) {
                case -2128649360: goto L56;
                case -1352850286: goto L4b;
                case -1138141449: goto L40;
                case -986633423: goto L35;
                case -79006963: goto L2a;
                case 312179081: goto L1f;
                case 2036691300: goto L14;
                default: goto L12;
            }
        L12:
            r0 = -1
            goto L60
        L14:
            java.lang.String r1 = "urn:dolby:dash:audio_channel_configuration:2011"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1d
            goto L12
        L1d:
            r0 = 6
            goto L60
        L1f:
            java.lang.String r1 = "tag:dts.com,2018:uhd:audio_channel_configuration"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L28
            goto L12
        L28:
            r0 = 5
            goto L60
        L2a:
            java.lang.String r1 = "tag:dts.com,2014:dash:audio_channel_configuration:2012"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L33
            goto L12
        L33:
            r0 = 4
            goto L60
        L35:
            java.lang.String r1 = "urn:mpeg:mpegB:cicp:ChannelConfiguration"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3e
            goto L12
        L3e:
            r0 = 3
            goto L60
        L40:
            java.lang.String r1 = "tag:dolby.com,2014:dash:audio_channel_configuration:2011"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L49
            goto L12
        L49:
            r0 = 2
            goto L60
        L4b:
            java.lang.String r1 = "urn:mpeg:dash:23003:3:audio_channel_configuration:2011"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L54
            goto L12
        L54:
            r0 = 1
            goto L60
        L56:
            java.lang.String r1 = "urn:dts:dash:audio_channel_configuration:2012"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5f
            goto L12
        L5f:
            r0 = 0
        L60:
            switch(r0) {
                case 0: goto L7a;
                case 1: goto L73;
                case 2: goto L6e;
                case 3: goto L69;
                case 4: goto L7a;
                case 5: goto L64;
                case 6: goto L6e;
                default: goto L63;
            }
        L63:
            goto L7e
        L64:
            int r2 = L(r4)
            goto L7e
        L69:
            int r2 = Z(r4)
            goto L7e
        L6e:
            int r2 = J(r4)
            goto L7e
        L73:
            java.lang.String r0 = "value"
            int r2 = U(r4, r0, r2)
            goto L7e
        L7a:
            int r2 = K(r4)
        L7e:
            r4.next()
            java.lang.String r0 = "AudioChannelConfiguration"
            boolean r0 = defpackage.ah4.d(r4, r0)
            if (r0 == 0) goto L7e
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f70.A(org.xmlpull.v1.XmlPullParser):int");
    }

    protected long B(XmlPullParser xmlPullParser, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        return attributeValue == null ? j : "INF".equals(attributeValue) ? LocationRequestCompat.PASSIVE_INTERVAL : (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    protected List<kl> C(XmlPullParser xmlPullParser, List<kl> list, boolean z) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        int i = attributeValue != null ? Integer.parseInt(attributeValue) : z ? 1 : Integer.MIN_VALUE;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int i2 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String strS0 = s0(xmlPullParser, "BaseURL");
        if (q44.b(strS0)) {
            if (attributeValue3 == null) {
                attributeValue3 = strS0;
            }
            return Lists.m(new kl(strS0, attributeValue3, i, i2));
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            kl klVar = list.get(i3);
            String strD = q44.d(klVar.f23392a, strS0);
            String str = attributeValue3 == null ? strD : attributeValue3;
            if (z) {
                i = klVar.f23394c;
                i2 = klVar.d;
                str = klVar.f23393b;
            }
            arrayList.add(new kl(strD, str, i, i2));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010c  */
    /* JADX WARN: Type inference failed for: r4v10, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected android.util.Pair<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData.SchemeData> F(org.xmlpull.v1.XmlPullParser r11) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f70.F(org.xmlpull.v1.XmlPullParser):android.util.Pair");
    }

    protected int G(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if (MediaFormat.KEY_AUDIO.equals(attributeValue)) {
            return 1;
        }
        if ("video".equals(attributeValue)) {
            return 2;
        }
        if ("text".equals(attributeValue)) {
            return 3;
        }
        return "image".equals(attributeValue) ? 4 : -1;
    }

    protected Pair<Long, EventMessage> O(XmlPullParser xmlPullParser, String str, String str2, long j, long j2, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        long jX = X(xmlPullParser, "id", 0L);
        long jX2 = X(xmlPullParser, "duration", -9223372036854775807L);
        long jX3 = X(xmlPullParser, "presentationTime", 0L);
        long jR0 = p54.R0(jX2, 1000L, j);
        long jR02 = p54.R0(jX3 - j2, C.MICROS_PER_SECOND, j);
        String strR0 = r0(xmlPullParser, "messageData", null);
        byte[] bArrP = P(xmlPullParser, byteArrayOutputStream);
        Long lValueOf = Long.valueOf(jR02);
        if (strR0 != null) {
            bArrP = p54.n0(strR0);
        }
        return Pair.create(lValueOf, d(str, str2, jX, jR0, bArrP));
    }

    protected byte[] P(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        byteArrayOutputStream.reset();
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        xmlSerializerNewSerializer.setOutput(byteArrayOutputStream, iw.f22876c.name());
        xmlPullParser.nextToken();
        while (!ah4.d(xmlPullParser, "Event")) {
            switch (xmlPullParser.getEventType()) {
                case 0:
                    xmlSerializerNewSerializer.startDocument(null, Boolean.FALSE);
                    break;
                case 1:
                    xmlSerializerNewSerializer.endDocument();
                    break;
                case 2:
                    xmlSerializerNewSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
                        xmlSerializerNewSerializer.attribute(xmlPullParser.getAttributeNamespace(i), xmlPullParser.getAttributeName(i), xmlPullParser.getAttributeValue(i));
                    }
                    break;
                case 3:
                    xmlSerializerNewSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    break;
                case 4:
                    xmlSerializerNewSerializer.text(xmlPullParser.getText());
                    break;
                case 5:
                    xmlSerializerNewSerializer.cdsect(xmlPullParser.getText());
                    break;
                case 6:
                    xmlSerializerNewSerializer.entityRef(xmlPullParser.getText());
                    break;
                case 7:
                    xmlSerializerNewSerializer.ignorableWhitespace(xmlPullParser.getText());
                    break;
                case 8:
                    xmlSerializerNewSerializer.processingInstruction(xmlPullParser.getText());
                    break;
                case 9:
                    xmlSerializerNewSerializer.comment(xmlPullParser.getText());
                    break;
                case 10:
                    xmlSerializerNewSerializer.docdecl(xmlPullParser.getText());
                    break;
            }
            xmlPullParser.nextToken();
        }
        xmlSerializerNewSerializer.flush();
        return byteArrayOutputStream.toByteArray();
    }

    protected fq0 Q(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        long j;
        ArrayList arrayList;
        String strR0 = r0(xmlPullParser, "schemeIdUri", "");
        String strR02 = r0(xmlPullParser, "value", "");
        long jX = X(xmlPullParser, "timescale", 1L);
        long jX2 = X(xmlPullParser, "presentationTimeOffset", 0L);
        ArrayList arrayList2 = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(512);
        while (true) {
            xmlPullParser.next();
            if (ah4.f(xmlPullParser, "Event")) {
                byteArrayOutputStream = byteArrayOutputStream2;
                long j2 = jX2;
                j = jX2;
                arrayList = arrayList2;
                arrayList.add(O(xmlPullParser, strR0, strR02, jX, j2, byteArrayOutputStream));
            } else {
                byteArrayOutputStream = byteArrayOutputStream2;
                j = jX2;
                arrayList = arrayList2;
                w(xmlPullParser);
            }
            if (ah4.d(xmlPullParser, "EventStream")) {
                break;
            }
            arrayList2 = arrayList;
            byteArrayOutputStream2 = byteArrayOutputStream;
            jX2 = j;
        }
        long[] jArr = new long[arrayList.size()];
        EventMessage[] eventMessageArr = new EventMessage[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            Pair pair = (Pair) arrayList.get(i);
            jArr[i] = ((Long) pair.first).longValue();
            eventMessageArr[i] = (EventMessage) pair.second;
        }
        return e(strR0, strR02, jX, jArr, eventMessageArr);
    }

    protected w33 T(XmlPullParser xmlPullParser) {
        return d0(xmlPullParser, "sourceURL", "range");
    }

    protected String V(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return s0(xmlPullParser, "Label");
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x01e6 A[LOOP:0: B:25:0x00a4->B:82:0x01e6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected defpackage.e70 Y(org.xmlpull.v1.XmlPullParser r47, android.net.Uri r48) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f70.Y(org.xmlpull.v1.XmlPullParser, android.net.Uri):e70");
    }

    protected Pair<ur2, Long> a0(XmlPullParser xmlPullParser, List<kl> list, long j, long j2, long j3, long j4, boolean z) throws XmlPullParserException, IOException {
        long j5;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Object obj;
        long j6;
        zd3 zd3VarL0;
        f70 f70Var = this;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        Object obj2 = null;
        String attributeValue = xmlPullParser2.getAttributeValue(null, "id");
        long jM = M(xmlPullParser2, cj.r, j);
        long j7 = -9223372036854775807L;
        long j8 = j3 != -9223372036854775807L ? j3 + jM : -9223372036854775807L;
        long jM2 = M(xmlPullParser2, "duration", -9223372036854775807L);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        long jB = j2;
        long j9 = -9223372036854775807L;
        zd3 zd3VarJ0 = null;
        rh0 rh0VarI = null;
        boolean z2 = false;
        while (true) {
            xmlPullParser.next();
            if (ah4.f(xmlPullParser2, "BaseURL")) {
                if (!z2) {
                    jB = f70Var.B(xmlPullParser2, jB);
                    z2 = true;
                }
                arrayList6.addAll(f70Var.C(xmlPullParser2, list, z));
                arrayList3 = arrayList5;
                arrayList = arrayList6;
                j6 = j7;
                obj = obj2;
                arrayList2 = arrayList4;
            } else {
                if (ah4.f(xmlPullParser2, "AdaptationSet")) {
                    j5 = jB;
                    arrayList = arrayList6;
                    arrayList2 = arrayList4;
                    arrayList2.add(y(xmlPullParser, !arrayList6.isEmpty() ? arrayList6 : list, zd3VarJ0, jM2, jB, j9, j8, j4, z));
                    xmlPullParser2 = xmlPullParser;
                    arrayList3 = arrayList5;
                } else {
                    j5 = jB;
                    ArrayList arrayList7 = arrayList5;
                    arrayList = arrayList6;
                    arrayList2 = arrayList4;
                    xmlPullParser2 = xmlPullParser;
                    if (ah4.f(xmlPullParser2, "EventStream")) {
                        arrayList7.add(Q(xmlPullParser));
                        arrayList3 = arrayList7;
                    } else if (ah4.f(xmlPullParser2, "SegmentBase")) {
                        arrayList3 = arrayList7;
                        zd3VarJ0 = j0(xmlPullParser2, null);
                        obj = null;
                        jB = j5;
                        j6 = -9223372036854775807L;
                    } else {
                        arrayList3 = arrayList7;
                        if (ah4.f(xmlPullParser2, "SegmentList")) {
                            long jB2 = B(xmlPullParser2, -9223372036854775807L);
                            obj = null;
                            zd3VarL0 = k0(xmlPullParser, null, j8, jM2, j5, jB2, j4);
                            j9 = jB2;
                            jB = j5;
                            j6 = -9223372036854775807L;
                        } else {
                            obj = null;
                            if (ah4.f(xmlPullParser2, "SegmentTemplate")) {
                                long jB3 = B(xmlPullParser2, -9223372036854775807L);
                                j6 = -9223372036854775807L;
                                zd3VarL0 = l0(xmlPullParser, null, ImmutableList.of(), j8, jM2, j5, jB3, j4);
                                j9 = jB3;
                                jB = j5;
                            } else {
                                j6 = -9223372036854775807L;
                                if (ah4.f(xmlPullParser2, "AssetIdentifier")) {
                                    rh0VarI = I(xmlPullParser2, "AssetIdentifier");
                                } else {
                                    w(xmlPullParser);
                                }
                                jB = j5;
                            }
                        }
                        zd3VarJ0 = zd3VarL0;
                    }
                }
                obj = null;
                j6 = -9223372036854775807L;
                jB = j5;
            }
            if (ah4.d(xmlPullParser2, "Period")) {
                return Pair.create(h(attributeValue, jM, arrayList2, arrayList3, rh0VarI), Long.valueOf(jM2));
            }
            arrayList4 = arrayList2;
            arrayList6 = arrayList;
            obj2 = obj;
            arrayList5 = arrayList3;
            j7 = j6;
            f70Var = this;
        }
    }

    protected String[] b0(XmlPullParser xmlPullParser, String str, String[] strArr) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? strArr : attributeValue.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
    }

    protected d5 c(int i, int i2, List<l63> list, List<rh0> list2, List<rh0> list3, List<rh0> list4) {
        return new d5(i, i2, list, list2, list3, list4);
    }

    protected r13 c0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strNextText = null;
        String strR0 = r0(xmlPullParser, "moreInformationURL", null);
        String strR02 = r0(xmlPullParser, "lang", null);
        String strNextText2 = null;
        String strNextText3 = null;
        while (true) {
            xmlPullParser.next();
            if (ah4.f(xmlPullParser, "Title")) {
                strNextText = xmlPullParser.nextText();
            } else if (ah4.f(xmlPullParser, "Source")) {
                strNextText2 = xmlPullParser.nextText();
            } else if (ah4.f(xmlPullParser, ExifInterface.TAG_COPYRIGHT)) {
                strNextText3 = xmlPullParser.nextText();
            } else {
                w(xmlPullParser);
            }
            String str = strNextText3;
            if (ah4.d(xmlPullParser, "ProgramInformation")) {
                return new r13(strNextText, strNextText2, str, strR0, strR02);
            }
            strNextText3 = str;
        }
    }

    protected EventMessage d(String str, String str2, long j, long j2, byte[] bArr) {
        return new EventMessage(str, str2, j2, j, bArr);
    }

    protected w33 d0(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        long j2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] strArrSplit = attributeValue2.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            j = Long.parseLong(strArrSplit[0]);
            if (strArrSplit.length == 2) {
                j2 = (Long.parseLong(strArrSplit[1]) - j) + 1;
            }
            return i(attributeValue, j, j2);
        }
        j = 0;
        j2 = -1;
        return i(attributeValue, j, j2);
    }

    protected fq0 e(String str, String str2, long j, long[] jArr, EventMessage[] eventMessageArr) {
        return new fq0(str, str2, j, jArr, eventMessageArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x01ee A[LOOP:0: B:3:0x006a->B:57:0x01ee, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0198 A[EDGE_INSN: B:58:0x0198->B:47:0x0198 BREAK  A[LOOP:0: B:3:0x006a->B:57:0x01ee], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected f70.a e0(org.xmlpull.v1.XmlPullParser r36, java.util.List<defpackage.kl> r37, @androidx.annotation.Nullable java.lang.String r38, @androidx.annotation.Nullable java.lang.String r39, int r40, int r41, float r42, int r43, int r44, @androidx.annotation.Nullable java.lang.String r45, java.util.List<defpackage.rh0> r46, java.util.List<defpackage.rh0> r47, java.util.List<defpackage.rh0> r48, java.util.List<defpackage.rh0> r49, @androidx.annotation.Nullable defpackage.zd3 r50, long r51, long r53, long r55, long r57, long r59, boolean r61) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f70.e0(org.xmlpull.v1.XmlPullParser, java.util.List, java.lang.String, java.lang.String, int, int, float, int, int, java.lang.String, java.util.List, java.util.List, java.util.List, java.util.List, zd3, long, long, long, long, long, boolean):f70$a");
    }

    protected v0 f(@Nullable String str, @Nullable String str2, int i, int i2, float f, int i3, int i4, int i5, @Nullable String str3, List<rh0> list, List<rh0> list2, @Nullable String str4, List<rh0> list3, List<rh0> list4) {
        String str5 = str4;
        String strU = u(str2, str5);
        if ("audio/eac3".equals(strU)) {
            strU = N(list4);
            if ("audio/eac3-joc".equals(strU)) {
                str5 = "ec+3";
            }
        }
        int iP0 = p0(list);
        int iI0 = i0(list) | f0(list2) | h0(list3) | h0(list4);
        Pair<Integer, Integer> pairT0 = t0(list3);
        v0.b bVarX = new v0.b().U(str).M(str2).g0(strU).K(str5).b0(i5).i0(iP0).e0(iI0).X(str3);
        int iE = -1;
        v0.b bVarM0 = bVarX.l0(pairT0 != null ? ((Integer) pairT0.first).intValue() : -1).m0(pairT0 != null ? ((Integer) pairT0.second).intValue() : -1);
        if (eb2.s(strU)) {
            bVarM0.n0(i).S(i2).R(f);
        } else if (eb2.o(strU)) {
            bVarM0.J(i3).h0(i4);
        } else if (eb2.r(strU)) {
            if ("application/cea-608".equals(strU)) {
                iE = D(list2);
            } else if ("application/cea-708".equals(strU)) {
                iE = E(list2);
            }
            bVarM0.H(iE);
        } else if (eb2.p(strU)) {
            bVarM0.n0(i).S(i2);
        }
        return bVarM0.G();
    }

    protected int f0(List<rh0> list) {
        int iU0;
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            rh0 rh0Var = list.get(i2);
            if (lf.a("urn:mpeg:dash:role:2011", rh0Var.f25914a)) {
                iU0 = g0(rh0Var.f25915b);
            } else if (lf.a("urn:tva:metadata:cs:AudioPurposeCS:2007", rh0Var.f25914a)) {
                iU0 = u0(rh0Var.f25915b);
            }
            i |= iU0;
        }
        return i;
    }

    protected e70 g(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, @Nullable r13 r13Var, @Nullable g54 g54Var, @Nullable sh3 sh3Var, @Nullable Uri uri, List<ur2> list) {
        return new e70(j, j2, j3, z, j4, j5, j6, j7, r13Var, g54Var, sh3Var, uri, list);
    }

    protected int g0(@Nullable String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
        }
        return 0;
    }

    protected ur2 h(@Nullable String str, long j, List<d5> list, List<fq0> list2, @Nullable rh0 rh0Var) {
        return new ur2(str, j, list, list2, rh0Var);
    }

    protected int h0(List<rh0> list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (lf.a("http://dashif.org/guidelines/trickmode", list.get(i2).f25914a)) {
                i |= 16384;
            }
        }
        return i;
    }

    protected w33 i(String str, long j, long j2) {
        return new w33(str, j, j2);
    }

    protected int i0(List<rh0> list) {
        int iG0 = 0;
        for (int i = 0; i < list.size(); i++) {
            rh0 rh0Var = list.get(i);
            if (lf.a("urn:mpeg:dash:role:2011", rh0Var.f25914a)) {
                iG0 |= g0(rh0Var.f25915b);
            }
        }
        return iG0;
    }

    protected l63 j(a aVar, @Nullable String str, @Nullable String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<rh0> arrayList2) {
        v0.b bVarB = aVar.f20715a.b();
        if (str != null) {
            bVarB.W(str);
        }
        String str3 = aVar.d;
        if (str3 != null) {
            str2 = str3;
        }
        ArrayList<DrmInitData.SchemeData> arrayList3 = aVar.e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            r(arrayList3);
            s(arrayList3);
            bVarB.O(new DrmInitData(str2, arrayList3));
        }
        ArrayList<rh0> arrayList4 = aVar.f;
        arrayList4.addAll(arrayList2);
        return l63.o(aVar.g, bVarB.G(), aVar.f20716b, aVar.f20717c, arrayList4, aVar.h, aVar.i, null);
    }

    protected zd3.e j0(XmlPullParser xmlPullParser, @Nullable zd3.e eVar) throws XmlPullParserException, IOException {
        long j;
        long j2;
        long jX = X(xmlPullParser, "timescale", eVar != null ? eVar.f28671b : 1L);
        long jX2 = X(xmlPullParser, "presentationTimeOffset", eVar != null ? eVar.f28672c : 0L);
        long j3 = eVar != null ? eVar.d : 0L;
        long j4 = eVar != null ? eVar.e : 0L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] strArrSplit = attributeValue.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            j2 = Long.parseLong(strArrSplit[0]);
            j = (Long.parseLong(strArrSplit[1]) - j2) + 1;
        } else {
            j = j4;
            j2 = j3;
        }
        w33 w33VarT = eVar != null ? eVar.f28670a : null;
        do {
            xmlPullParser.next();
            if (ah4.f(xmlPullParser, "Initialization")) {
                w33VarT = T(xmlPullParser);
            } else {
                w(xmlPullParser);
            }
        } while (!ah4.d(xmlPullParser, "SegmentBase"));
        return n(w33VarT, jX, jX2, j2, j);
    }

    protected zd3.b k(w33 w33Var, long j, long j2, long j3, long j4, @Nullable List<zd3.d> list, long j5, @Nullable List<w33> list2, long j6, long j7) {
        return new zd3.b(w33Var, j, j2, j3, j4, list, j5, list2, p54.E0(j6), p54.E0(j7));
    }

    protected zd3.b k0(XmlPullParser xmlPullParser, @Nullable zd3.b bVar, long j, long j2, long j3, long j4, long j5) throws XmlPullParserException, IOException {
        long jX = X(xmlPullParser, "timescale", bVar != null ? bVar.f28671b : 1L);
        long jX2 = X(xmlPullParser, "presentationTimeOffset", bVar != null ? bVar.f28672c : 0L);
        long jX3 = X(xmlPullParser, "duration", bVar != null ? bVar.e : -9223372036854775807L);
        long jX4 = X(xmlPullParser, "startNumber", bVar != null ? bVar.d : 1L);
        long jT = t(j3, j4);
        List<zd3.d> listM0 = null;
        List<w33> arrayList = null;
        w33 w33VarT = null;
        do {
            xmlPullParser.next();
            if (ah4.f(xmlPullParser, "Initialization")) {
                w33VarT = T(xmlPullParser);
            } else if (ah4.f(xmlPullParser, "SegmentTimeline")) {
                listM0 = m0(xmlPullParser, jX, j2);
            } else if (ah4.f(xmlPullParser, "SegmentURL")) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(n0(xmlPullParser));
            } else {
                w(xmlPullParser);
            }
        } while (!ah4.d(xmlPullParser, "SegmentList"));
        if (bVar != null) {
            if (w33VarT == null) {
                w33VarT = bVar.f28670a;
            }
            if (listM0 == null) {
                listM0 = bVar.f;
            }
            if (arrayList == null) {
                arrayList = bVar.j;
            }
        }
        return k(w33VarT, jX, jX2, jX4, jX3, listM0, jT, arrayList, j5, j);
    }

    protected zd3.c l(w33 w33Var, long j, long j2, long j3, long j4, long j5, List<zd3.d> list, long j6, @Nullable u44 u44Var, @Nullable u44 u44Var2, long j7, long j8) {
        return new zd3.c(w33Var, j, j2, j3, j4, j5, list, j6, u44Var, u44Var2, p54.E0(j7), p54.E0(j8));
    }

    protected zd3.c l0(XmlPullParser xmlPullParser, @Nullable zd3.c cVar, List<rh0> list, long j, long j2, long j3, long j4, long j5) throws XmlPullParserException, IOException {
        long jX = X(xmlPullParser, "timescale", cVar != null ? cVar.f28671b : 1L);
        long jX2 = X(xmlPullParser, "presentationTimeOffset", cVar != null ? cVar.f28672c : 0L);
        long jX3 = X(xmlPullParser, "duration", cVar != null ? cVar.e : -9223372036854775807L);
        long jX4 = X(xmlPullParser, "startNumber", cVar != null ? cVar.d : 1L);
        long jW = W(list);
        long jT = t(j3, j4);
        List<zd3.d> listM0 = null;
        u44 u44VarV0 = v0(xmlPullParser, "media", cVar != null ? cVar.k : null);
        u44 u44VarV02 = v0(xmlPullParser, "initialization", cVar != null ? cVar.j : null);
        w33 w33VarT = null;
        do {
            xmlPullParser.next();
            if (ah4.f(xmlPullParser, "Initialization")) {
                w33VarT = T(xmlPullParser);
            } else if (ah4.f(xmlPullParser, "SegmentTimeline")) {
                listM0 = m0(xmlPullParser, jX, j2);
            } else {
                w(xmlPullParser);
            }
        } while (!ah4.d(xmlPullParser, "SegmentTemplate"));
        if (cVar != null) {
            if (w33VarT == null) {
                w33VarT = cVar.f28670a;
            }
            if (listM0 == null) {
                listM0 = cVar.f;
            }
        }
        return l(w33VarT, jX, jX2, jX4, jW, jX3, listM0, jT, u44VarV02, u44VarV0, j5, j);
    }

    protected zd3.d m(long j, long j2) {
        return new zd3.d(j, j2);
    }

    protected List<zd3.d> m0(XmlPullParser xmlPullParser, long j, long j2) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        long jB = 0;
        long jX = -9223372036854775807L;
        boolean z = false;
        int iU = 0;
        do {
            xmlPullParser.next();
            if (ah4.f(xmlPullParser, ExifInterface.LATITUDE_SOUTH)) {
                long jX2 = X(xmlPullParser, "t", -9223372036854775807L);
                if (z) {
                    jB = b(arrayList, jB, jX, iU, jX2);
                }
                if (jX2 == -9223372036854775807L) {
                    jX2 = jB;
                }
                jX = X(xmlPullParser, "d", -9223372036854775807L);
                iU = U(xmlPullParser, "r", 0);
                jB = jX2;
                z = true;
            } else {
                w(xmlPullParser);
            }
        } while (!ah4.d(xmlPullParser, "SegmentTimeline"));
        if (z) {
            b(arrayList, jB, jX, iU, p54.R0(j2, j, 1000L));
        }
        return arrayList;
    }

    protected zd3.e n(w33 w33Var, long j, long j2, long j3, long j4) {
        return new zd3.e(w33Var, j, j2, j3, j4);
    }

    protected w33 n0(XmlPullParser xmlPullParser) {
        return d0(xmlPullParser, "media", "mediaRange");
    }

    protected g54 o(String str, String str2) {
        return new g54(str, str2);
    }

    protected int o0(@Nullable String str) {
        if (str == null) {
            return 0;
        }
        return (str.equals("forced_subtitle") || str.equals("forced-subtitle")) ? 2 : 0;
    }

    protected int p0(List<rh0> list) {
        int iO0 = 0;
        for (int i = 0; i < list.size(); i++) {
            rh0 rh0Var = list.get(i);
            if (lf.a("urn:mpeg:dash:role:2011", rh0Var.f25914a)) {
                iO0 |= o0(rh0Var.f25915b);
            }
        }
        return iO0;
    }

    protected sh3 q0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        long jX = -9223372036854775807L;
        long jX2 = -9223372036854775807L;
        long jX3 = -9223372036854775807L;
        float fR = -3.4028235E38f;
        float fR2 = -3.4028235E38f;
        while (true) {
            xmlPullParser.next();
            if (ah4.f(xmlPullParser, "Latency")) {
                jX = X(xmlPullParser, "target", -9223372036854775807L);
                jX2 = X(xmlPullParser, "min", -9223372036854775807L);
                jX3 = X(xmlPullParser, "max", -9223372036854775807L);
            } else if (ah4.f(xmlPullParser, "PlaybackRate")) {
                fR = R(xmlPullParser, "min", -3.4028235E38f);
                fR2 = R(xmlPullParser, "max", -3.4028235E38f);
            }
            long j = jX;
            long j2 = jX2;
            long j3 = jX3;
            float f = fR;
            float f2 = fR2;
            if (ah4.d(xmlPullParser, "ServiceDescription")) {
                return new sh3(j, j2, j3, f, f2);
            }
            jX = j;
            jX2 = j2;
            jX3 = j3;
            fR = f;
            fR2 = f2;
        }
    }

    @Nullable
    protected Pair<Integer, Integer> t0(List<rh0> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            rh0 rh0Var = list.get(i);
            if ((lf.a("http://dashif.org/thumbnail_tile", rh0Var.f25914a) || lf.a("http://dashif.org/guidelines/thumbnail_tile", rh0Var.f25914a)) && (str = rh0Var.f25915b) != null) {
                String[] strArrW0 = p54.W0(str, "x");
                if (strArrW0.length != 2) {
                    continue;
                } else {
                    try {
                        return Pair.create(Integer.valueOf(Integer.parseInt(strArrW0[0])), Integer.valueOf(Integer.parseInt(strArrW0[1])));
                    } catch (NumberFormatException unused) {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    protected int u0(@Nullable String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
        }
        return 0;
    }

    @Nullable
    protected u44 v0(XmlPullParser xmlPullParser, String str, @Nullable u44 u44Var) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? u44.b(attributeValue) : u44Var;
    }

    protected g54 w0(XmlPullParser xmlPullParser) {
        return o(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    @Override // com.google.android.exoplayer2.upstream.d.a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public e70 a(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f20714a.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, null);
            if (xmlPullParserNewPullParser.next() == 2 && "MPD".equals(xmlPullParserNewPullParser.getName())) {
                return Y(xmlPullParserNewPullParser, uri);
            }
            throw ParserException.createForMalformedManifest("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e2) {
            throw ParserException.createForMalformedManifest(null, e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x030d A[LOOP:0: B:3:0x007c->B:71:0x030d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02ce A[EDGE_INSN: B:72:0x02ce->B:65:0x02ce BREAK  A[LOOP:0: B:3:0x007c->B:71:0x030d], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected defpackage.d5 y(org.xmlpull.v1.XmlPullParser r55, java.util.List<defpackage.kl> r56, @androidx.annotation.Nullable defpackage.zd3 r57, long r58, long r60, long r62, long r64, long r66, boolean r68) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 809
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f70.y(org.xmlpull.v1.XmlPullParser, java.util.List, zd3, long, long, long, long, long, boolean):d5");
    }

    protected void z(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        w(xmlPullParser);
    }
}
