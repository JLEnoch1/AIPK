package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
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
import java.util.UUID;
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
    */
    protected static int J(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null) {
            return -1;
        }
        String strE = lf.e(attributeValue);
        strE.hashCode();
        switch (strE) {
        }
        return -1;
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
    */
    protected int A(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int iK;
        String strR0 = r0(xmlPullParser, "schemeIdUri", null);
        strR0.hashCode();
        iK = -1;
        switch (strR0) {
            case "urn:dts:dash:audio_channel_configuration:2012":
            case "tag:dts.com,2014:dash:audio_channel_configuration:2012":
                iK = K(xmlPullParser);
                break;
            case "urn:mpeg:dash:23003:3:audio_channel_configuration:2011":
                iK = U(xmlPullParser, "value", -1);
                break;
            case "tag:dolby.com,2014:dash:audio_channel_configuration:2011":
            case "urn:dolby:dash:audio_channel_configuration:2011":
                iK = J(xmlPullParser);
                break;
            case "urn:mpeg:mpegB:cicp:ChannelConfiguration":
                iK = Z(xmlPullParser);
                break;
            case "tag:dts.com,2018:uhd:audio_channel_configuration":
                iK = L(xmlPullParser);
                break;
        }
        do {
            xmlPullParser.next();
        } while (!ah4.d(xmlPullParser, "AudioChannelConfiguration"));
        return iK;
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
    */
    protected Pair<String, DrmInitData.SchemeData> F(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String attributeValue;
        UUID uuid;
        UUID uuid2;
        ?? attributeValue2;
        ?? B;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue3 != null) {
            String strE = lf.e(attributeValue3);
            strE.hashCode();
            switch (strE) {
                case "urn:uuid:e2719d58-a985-b3c9-781a-b030af78d30e":
                    uuid = or.f24914c;
                    attributeValue = null;
                    uuid2 = null;
                    attributeValue2 = uuid2;
                    B = uuid2;
                    break;
                case "urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95":
                    uuid = or.e;
                    attributeValue = null;
                    uuid2 = null;
                    attributeValue2 = uuid2;
                    B = uuid2;
                    break;
                case "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed":
                    uuid = or.d;
                    attributeValue = null;
                    uuid2 = null;
                    attributeValue2 = uuid2;
                    B = uuid2;
                    break;
                case "urn:mpeg:dash:mp4protection:2011":
                    attributeValue = xmlPullParser.getAttributeValue(null, "value");
                    String strB = ah4.b(xmlPullParser, "default_KID");
                    if (!TextUtils.isEmpty(strB) && !"00000000-0000-0000-0000-000000000000".equals(strB)) {
                        String[] strArrSplit = strB.split("\\s+");
                        UUID[] uuidArr = new UUID[strArrSplit.length];
                        for (int i = 0; i < strArrSplit.length; i++) {
                            uuidArr[i] = UUID.fromString(strArrSplit[i]);
                        }
                        uuid = or.f24913b;
                        attributeValue2 = 0;
                        B = m23.b(uuid, uuidArr, null);
                        break;
                    } else {
                        uuid = null;
                        uuid2 = uuid;
                        attributeValue2 = uuid2;
                        B = uuid2;
                        break;
                    }
                    break;
                default:
                    attributeValue = null;
                    uuid = null;
                    uuid2 = uuid;
                    attributeValue2 = uuid2;
                    B = uuid2;
                    break;
            }
        }
        do {
            xmlPullParser.next();
            if (ah4.f(xmlPullParser, "clearkey:Laurl") && xmlPullParser.next() == 4) {
                B = B;
                attributeValue2 = xmlPullParser.getText();
            } else if (ah4.f(xmlPullParser, "ms:laurl")) {
                B = B;
                attributeValue2 = xmlPullParser.getAttributeValue(null, "licenseUrl");
            } else if (B == 0 && ah4.g(xmlPullParser, "pssh") && xmlPullParser.next() == 4) {
                byte[] bArrDecode = Base64.decode(xmlPullParser.getText(), 0);
                UUID uuidF = m23.f(bArrDecode);
                if (uuidF == null) {
                    yy1.i("MpdParser", "Skipping malformed cenc:pssh data");
                    uuid = uuidF;
                    B = 0;
                    attributeValue2 = attributeValue2;
                } else {
                    B = bArrDecode;
                    uuid = uuidF;
                    attributeValue2 = attributeValue2;
                }
            } else if (B == 0) {
                UUID uuid3 = or.e;
                if (uuid3.equals(uuid) && ah4.f(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                    B = m23.a(uuid3, Base64.decode(xmlPullParser.getText(), 0));
                    attributeValue2 = attributeValue2;
                } else {
                    w(xmlPullParser);
                    B = B;
                    attributeValue2 = attributeValue2;
                }
            }
        } while (!ah4.d(xmlPullParser, "ContentProtection"));
        return Pair.create(attributeValue, uuid != null ? new DrmInitData.SchemeData(uuid, attributeValue2, "video/mp4", B) : null);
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
    */
    protected e70 Y(XmlPullParser xmlPullParser, Uri uri) throws XmlPullParserException, IOException {
        long j;
        ArrayList arrayList;
        ArrayList arrayList2;
        long j2;
        Throwable th;
        ArrayList arrayList3;
        long j3;
        boolean z;
        long j4;
        f70 f70Var = this;
        boolean zV = f70Var.v(f70Var.b0(xmlPullParser, "profiles", new String[0]));
        long j5 = -9223372036854775807L;
        long jH = H(xmlPullParser, "availabilityStartTime", -9223372036854775807L);
        long jM = M(xmlPullParser, "mediaPresentationDuration", -9223372036854775807L);
        long jM2 = M(xmlPullParser, "minBufferTime", -9223372036854775807L);
        Throwable th2 = null;
        boolean zEquals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        long jM3 = zEquals ? M(xmlPullParser, "minimumUpdatePeriod", -9223372036854775807L) : -9223372036854775807L;
        long jM4 = zEquals ? M(xmlPullParser, "timeShiftBufferDepth", -9223372036854775807L) : -9223372036854775807L;
        long jM5 = zEquals ? M(xmlPullParser, "suggestedPresentationDelay", -9223372036854775807L) : -9223372036854775807L;
        long jH2 = H(xmlPullParser, "publishTime", -9223372036854775807L);
        long jB = zEquals ? 0L : -9223372036854775807L;
        ArrayList arrayListM = Lists.m(new kl(uri.toString(), uri.toString(), zV ? 1 : Integer.MIN_VALUE, 1));
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        long j6 = zEquals ? -9223372036854775807L : 0L;
        r13 r13VarC0 = null;
        g54 g54VarW0 = null;
        Uri uriE = null;
        sh3 sh3VarQ0 = null;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            xmlPullParser.next();
            if (ah4.f(xmlPullParser, "BaseURL")) {
                if (!z2) {
                    jB = f70Var.B(xmlPullParser, jB);
                    z2 = true;
                }
                arrayList5.addAll(f70Var.C(xmlPullParser, arrayListM, zV));
            } else if (ah4.f(xmlPullParser, "ProgramInformation")) {
                r13VarC0 = c0(xmlPullParser);
            } else if (ah4.f(xmlPullParser, "UTCTiming")) {
                g54VarW0 = w0(xmlPullParser);
            } else if (ah4.f(xmlPullParser, "Location")) {
                uriE = q44.e(uri.toString(), xmlPullParser.nextText());
            } else if (ah4.f(xmlPullParser, "ServiceDescription")) {
                sh3VarQ0 = q0(xmlPullParser);
            } else {
                if (!ah4.f(xmlPullParser, "Period") || z3) {
                    j = jB;
                    arrayList = arrayList5;
                    arrayList2 = arrayListM;
                    j2 = j5;
                    th = th2;
                    arrayList3 = arrayList4;
                    w(xmlPullParser);
                } else {
                    j = jB;
                    ArrayList arrayList6 = arrayList4;
                    arrayList = arrayList5;
                    arrayList2 = arrayListM;
                    j2 = j5;
                    th = th2;
                    Pair<ur2, Long> pairA0 = a0(xmlPullParser, !arrayList5.isEmpty() ? arrayList5 : arrayListM, j6, j, jH, jM4, zV);
                    ur2 ur2Var = (ur2) pairA0.first;
                    if (ur2Var.f26877b != j2) {
                        long jLongValue = ((Long) pairA0.second).longValue();
                        if (jLongValue == j2) {
                            arrayList3 = arrayList6;
                            j3 = j2;
                        } else {
                            j3 = ur2Var.f26877b + jLongValue;
                            arrayList3 = arrayList6;
                        }
                        arrayList3.add(ur2Var);
                        j6 = j3;
                        z = z3;
                    } else {
                        if (!zEquals) {
                            throw ParserException.createForMalformedManifest("Unable to determine start of period " + arrayList6.size(), th);
                        }
                        arrayList3 = arrayList6;
                        z = true;
                    }
                    z3 = z;
                }
                jB = j;
                if (!ah4.d(xmlPullParser, "MPD")) {
                    if (jM != j2) {
                        j4 = jM;
                    } else if (j6 != j2) {
                        j4 = j6;
                    } else {
                        if (!zEquals) {
                            throw ParserException.createForMalformedManifest("Unable to determine duration of static manifest.", th);
                        }
                        j4 = jM;
                    }
                    if (arrayList3.isEmpty()) {
                        throw ParserException.createForMalformedManifest("No periods found.", th);
                    }
                    return g(jH, j4, jM2, zEquals, jM3, jM4, jM5, jH2, r13VarC0, g54VarW0, sh3VarQ0, uriE, arrayList3);
                }
                arrayList4 = arrayList3;
                th2 = th;
                arrayList5 = arrayList;
                arrayListM = arrayList2;
                j5 = j2;
                f70Var = this;
            }
            arrayList = arrayList5;
            arrayList2 = arrayListM;
            j2 = j5;
            th = th2;
            arrayList3 = arrayList4;
            if (!ah4.d(xmlPullParser, "MPD")) {
            }
        }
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
    */
    protected a e0(XmlPullParser xmlPullParser, List<kl> list, @Nullable String str, @Nullable String str2, int i, int i2, float f, int i3, int i4, @Nullable String str3, List<rh0> list2, List<rh0> list3, List<rh0> list4, List<rh0> list5, @Nullable zd3 zd3Var, long j, long j2, long j3, long j4, long j5, boolean z) throws XmlPullParserException, IOException {
        long j6;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        int iA;
        long jB;
        ArrayList arrayList7;
        zd3 eVar;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        f70 f70Var = this;
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        int iU = U(xmlPullParser, "bandwidth", -1);
        String strR0 = r0(xmlPullParser, "mimeType", str);
        String strR02 = r0(xmlPullParser, "codecs", str2);
        int iU2 = U(xmlPullParser, MediaFormat.KEY_WIDTH, i);
        int iU3 = U(xmlPullParser, MediaFormat.KEY_HEIGHT, i2);
        float fS = S(xmlPullParser, f);
        int iU4 = U(xmlPullParser, "audioSamplingRate", i4);
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList(list4);
        ArrayList arrayList15 = new ArrayList(list5);
        int i5 = i3;
        zd3 zd3VarL0 = zd3Var;
        long jB2 = j3;
        String str4 = null;
        boolean z2 = false;
        long j7 = j4;
        ArrayList arrayList16 = new ArrayList();
        while (true) {
            xmlPullParser.next();
            if (ah4.f(xmlPullParser, "BaseURL")) {
                if (!z2) {
                    jB2 = f70Var.B(xmlPullParser, jB2);
                    z2 = true;
                }
                arrayList16.addAll(f70Var.C(xmlPullParser, list, z));
            } else if (ah4.f(xmlPullParser, "AudioChannelConfiguration")) {
                eVar = zd3VarL0;
                arrayList10 = arrayList16;
                arrayList4 = arrayList12;
                iA = A(xmlPullParser);
                arrayList5 = arrayList13;
                arrayList6 = arrayList15;
                arrayList11 = arrayList10;
                if (ah4.d(xmlPullParser, "Representation")) {
                    break;
                }
                arrayList15 = arrayList6;
                arrayList13 = arrayList5;
                arrayList12 = arrayList4;
                zd3VarL0 = eVar;
                f70Var = this;
                i5 = iA;
                arrayList16 = arrayList11;
            } else if (ah4.f(xmlPullParser, "SegmentBase")) {
                zd3VarL0 = f70Var.j0(xmlPullParser, (zd3.e) zd3VarL0);
            } else {
                if (ah4.f(xmlPullParser, "SegmentList")) {
                    jB = f70Var.B(xmlPullParser, j7);
                    j6 = jB2;
                    arrayList9 = arrayList16;
                    arrayList = arrayList15;
                    arrayList2 = arrayList13;
                    arrayList3 = arrayList14;
                    zd3VarL0 = k0(xmlPullParser, (zd3.b) zd3VarL0, j, j2, j6, jB, j5);
                    arrayList4 = arrayList12;
                } else {
                    j6 = jB2;
                    ArrayList arrayList17 = arrayList16;
                    arrayList = arrayList15;
                    arrayList2 = arrayList13;
                    arrayList3 = arrayList14;
                    if (ah4.f(xmlPullParser, "SegmentTemplate")) {
                        jB = f70Var.B(xmlPullParser, j7);
                        arrayList4 = arrayList12;
                        zd3VarL0 = l0(xmlPullParser, (zd3.c) zd3VarL0, list5, j, j2, j6, jB, j5);
                        arrayList9 = arrayList17;
                    } else {
                        arrayList4 = arrayList12;
                        if (ah4.f(xmlPullParser, "ContentProtection")) {
                            Pair<String, DrmInitData.SchemeData> pairF = F(xmlPullParser);
                            Object obj = pairF.first;
                            if (obj != null) {
                                str4 = (String) obj;
                            }
                            Object obj2 = pairF.second;
                            if (obj2 != null) {
                                arrayList4.add((DrmInitData.SchemeData) obj2);
                            }
                            iA = i5;
                            arrayList8 = arrayList17;
                            jB2 = j6;
                            arrayList6 = arrayList;
                            arrayList5 = arrayList2;
                            arrayList14 = arrayList3;
                            arrayList7 = arrayList8;
                            eVar = zd3VarL0;
                            arrayList11 = arrayList7;
                            if (ah4.d(xmlPullParser, "Representation")) {
                            }
                        } else {
                            if (ah4.f(xmlPullParser, "InbandEventStream")) {
                                arrayList5 = arrayList2;
                                arrayList5.add(I(xmlPullParser, "InbandEventStream"));
                                arrayList6 = arrayList;
                                arrayList14 = arrayList3;
                            } else {
                                arrayList5 = arrayList2;
                                if (ah4.f(xmlPullParser, "EssentialProperty")) {
                                    arrayList14 = arrayList3;
                                    arrayList14.add(I(xmlPullParser, "EssentialProperty"));
                                    arrayList6 = arrayList;
                                } else {
                                    arrayList14 = arrayList3;
                                    if (ah4.f(xmlPullParser, "SupplementalProperty")) {
                                        arrayList6 = arrayList;
                                        arrayList6.add(I(xmlPullParser, "SupplementalProperty"));
                                    } else {
                                        arrayList6 = arrayList;
                                        w(xmlPullParser);
                                    }
                                }
                            }
                            iA = i5;
                            jB2 = j6;
                            arrayList7 = arrayList17;
                            eVar = zd3VarL0;
                            arrayList11 = arrayList7;
                            if (ah4.d(xmlPullParser, "Representation")) {
                            }
                        }
                    }
                }
                iA = i5;
                j7 = jB;
                arrayList8 = arrayList9;
                jB2 = j6;
                arrayList6 = arrayList;
                arrayList5 = arrayList2;
                arrayList14 = arrayList3;
                arrayList7 = arrayList8;
                eVar = zd3VarL0;
                arrayList11 = arrayList7;
                if (ah4.d(xmlPullParser, "Representation")) {
                }
            }
            arrayList10 = arrayList16;
            arrayList4 = arrayList12;
            iA = i5;
            eVar = zd3VarL0;
            arrayList5 = arrayList13;
            arrayList6 = arrayList15;
            arrayList11 = arrayList10;
            if (ah4.d(xmlPullParser, "Representation")) {
            }
        }
        ArrayList arrayList18 = arrayList6;
        ArrayList arrayList19 = arrayList14;
        ArrayList arrayList20 = arrayList5;
        v0 v0VarF = f(attributeValue, strR0, iU2, iU3, fS, iA, iU4, iU, str3, list2, list3, strR02, arrayList19, arrayList18);
        if (eVar == null) {
            eVar = new zd3.e();
        }
        boolean zIsEmpty = arrayList11.isEmpty();
        List list6 = arrayList11;
        if (zIsEmpty) {
            list6 = list;
        }
        return new a(v0VarF, list6, eVar, str4, arrayList4, arrayList20, arrayList19, arrayList18, -1L);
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
    */
    protected d5 y(XmlPullParser xmlPullParser, List<kl> list, @Nullable zd3 zd3Var, long j, long j2, long j3, long j4, long j5, boolean z) throws XmlPullParserException, IOException {
        long j6;
        ArrayList<rh0> arrayList;
        Object obj;
        long j7;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList<DrmInitData.SchemeData> arrayList7;
        String str;
        String str2;
        ArrayList arrayList8;
        int i;
        ArrayList<rh0> arrayList9;
        long jB;
        f70 f70Var = this;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        int iU = U(xmlPullParser2, "id", -1);
        int iG = G(xmlPullParser);
        String attributeValue = xmlPullParser2.getAttributeValue(null, "mimeType");
        String attributeValue2 = xmlPullParser2.getAttributeValue(null, "codecs");
        int iU2 = U(xmlPullParser2, MediaFormat.KEY_WIDTH, -1);
        int iU3 = U(xmlPullParser2, MediaFormat.KEY_HEIGHT, -1);
        float fS = S(xmlPullParser2, -1.0f);
        int iU4 = U(xmlPullParser2, "audioSamplingRate", -1);
        String str3 = "lang";
        String attributeValue3 = xmlPullParser2.getAttributeValue(null, "lang");
        String attributeValue4 = xmlPullParser2.getAttributeValue(null, "label");
        ArrayList<DrmInitData.SchemeData> arrayList10 = new ArrayList<>();
        ArrayList<rh0> arrayList11 = new ArrayList<>();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        zd3 zd3VarL0 = zd3Var;
        int i2 = iG;
        String str4 = attributeValue3;
        String strV = attributeValue4;
        String str5 = null;
        int iA = -1;
        boolean z2 = false;
        long jB2 = j2;
        long j8 = j3;
        while (true) {
            xmlPullParser.next();
            if (ah4.f(xmlPullParser2, "BaseURL")) {
                if (!z2) {
                    jB2 = f70Var.B(xmlPullParser2, jB2);
                    z2 = true;
                }
                j6 = j8;
                arrayList = arrayList11;
                arrayList17.addAll(f70Var.C(xmlPullParser2, list, z));
            } else {
                j6 = j8;
                arrayList = arrayList11;
                if (ah4.f(xmlPullParser2, "ContentProtection")) {
                    Pair<String, DrmInitData.SchemeData> pairF = F(xmlPullParser);
                    Object obj2 = pairF.first;
                    if (obj2 != null) {
                        str5 = (String) obj2;
                    }
                    Object obj3 = pairF.second;
                    if (obj3 != null) {
                        arrayList10.add((DrmInitData.SchemeData) obj3);
                    }
                } else {
                    if (ah4.f(xmlPullParser2, "ContentComponent")) {
                        String strQ = q(str4, xmlPullParser2.getAttributeValue(null, str3));
                        int iP = p(i2, G(xmlPullParser));
                        str2 = strQ;
                        obj = null;
                        j7 = jB2;
                        arrayList2 = arrayList17;
                        arrayList8 = arrayList16;
                        arrayList3 = arrayList15;
                        arrayList4 = arrayList14;
                        arrayList5 = arrayList13;
                        arrayList6 = arrayList12;
                        arrayList7 = arrayList10;
                        str = str3;
                        i = iP;
                        arrayList9 = arrayList;
                    } else {
                        int i3 = i2;
                        String str6 = str4;
                        if (ah4.f(xmlPullParser2, "Role")) {
                            arrayList13.add(I(xmlPullParser2, "Role"));
                        } else if (ah4.f(xmlPullParser2, "AudioChannelConfiguration")) {
                            iA = A(xmlPullParser);
                        } else if (ah4.f(xmlPullParser2, "Accessibility")) {
                            arrayList12.add(I(xmlPullParser2, "Accessibility"));
                        } else if (ah4.f(xmlPullParser2, "EssentialProperty")) {
                            arrayList14.add(I(xmlPullParser2, "EssentialProperty"));
                        } else if (ah4.f(xmlPullParser2, "SupplementalProperty")) {
                            arrayList15.add(I(xmlPullParser2, "SupplementalProperty"));
                        } else if (ah4.f(xmlPullParser2, "Representation")) {
                            j7 = jB2;
                            arrayList2 = arrayList17;
                            arrayList3 = arrayList15;
                            arrayList4 = arrayList14;
                            arrayList5 = arrayList13;
                            arrayList6 = arrayList12;
                            arrayList7 = arrayList10;
                            str = str3;
                            obj = null;
                            str2 = str6;
                            a aVarE0 = e0(xmlPullParser, !arrayList17.isEmpty() ? arrayList17 : list, attributeValue, attributeValue2, iU2, iU3, fS, iA, iU4, str6, arrayList5, arrayList6, arrayList4, arrayList3, zd3VarL0, j4, j, j7, j6, j5, z);
                            int iP2 = p(i3, eb2.k(aVarE0.f20715a.l));
                            arrayList8 = arrayList16;
                            arrayList8.add(aVarE0);
                            xmlPullParser2 = xmlPullParser;
                            i = iP2;
                            arrayList9 = arrayList;
                        } else {
                            obj = null;
                            j7 = jB2;
                            arrayList2 = arrayList17;
                            arrayList3 = arrayList15;
                            arrayList4 = arrayList14;
                            arrayList5 = arrayList13;
                            arrayList6 = arrayList12;
                            arrayList7 = arrayList10;
                            str = str3;
                            str2 = str6;
                            arrayList8 = arrayList16;
                            if (ah4.f(xmlPullParser, "SegmentBase")) {
                                zd3VarL0 = j0(xmlPullParser, (zd3.e) zd3VarL0);
                                i = i3;
                                arrayList9 = arrayList;
                                j8 = j6;
                                xmlPullParser2 = xmlPullParser;
                            } else {
                                if (ah4.f(xmlPullParser, "SegmentList")) {
                                    jB = B(xmlPullParser, j6);
                                    i = i3;
                                    zd3VarL0 = k0(xmlPullParser, (zd3.b) zd3VarL0, j4, j, j7, jB, j5);
                                    xmlPullParser2 = xmlPullParser;
                                } else {
                                    j8 = j6;
                                    i = i3;
                                    if (ah4.f(xmlPullParser, "SegmentTemplate")) {
                                        jB = B(xmlPullParser, j8);
                                        xmlPullParser2 = xmlPullParser;
                                        zd3VarL0 = l0(xmlPullParser, (zd3.c) zd3VarL0, arrayList3, j4, j, j7, jB, j5);
                                    } else {
                                        xmlPullParser2 = xmlPullParser;
                                        if (ah4.f(xmlPullParser2, "InbandEventStream")) {
                                            arrayList9 = arrayList;
                                            arrayList9.add(I(xmlPullParser2, "InbandEventStream"));
                                        } else {
                                            arrayList9 = arrayList;
                                            if (ah4.f(xmlPullParser2, "Label")) {
                                                strV = V(xmlPullParser);
                                            } else if (ah4.e(xmlPullParser)) {
                                                z(xmlPullParser);
                                            }
                                        }
                                    }
                                }
                                j8 = jB;
                                arrayList9 = arrayList;
                            }
                            if (!ah4.d(xmlPullParser2, "AdaptationSet")) {
                                break;
                            }
                            arrayList11 = arrayList9;
                            arrayList16 = arrayList8;
                            arrayList17 = arrayList2;
                            arrayList15 = arrayList3;
                            jB2 = j7;
                            arrayList14 = arrayList4;
                            arrayList13 = arrayList5;
                            arrayList12 = arrayList6;
                            arrayList10 = arrayList7;
                            str3 = str;
                            i2 = i;
                            str4 = str2;
                            f70Var = this;
                        }
                        obj = null;
                        j7 = jB2;
                        arrayList2 = arrayList17;
                        arrayList3 = arrayList15;
                        arrayList4 = arrayList14;
                        arrayList5 = arrayList13;
                        arrayList6 = arrayList12;
                        arrayList7 = arrayList10;
                        str = str3;
                        i = i3;
                        str2 = str6;
                        arrayList9 = arrayList;
                        j8 = j6;
                        arrayList8 = arrayList16;
                        if (!ah4.d(xmlPullParser2, "AdaptationSet")) {
                        }
                    }
                    j8 = j6;
                    if (!ah4.d(xmlPullParser2, "AdaptationSet")) {
                    }
                }
            }
            j8 = j6;
            j7 = jB2;
            arrayList8 = arrayList16;
            arrayList4 = arrayList14;
            arrayList5 = arrayList13;
            arrayList6 = arrayList12;
            arrayList7 = arrayList10;
            str = str3;
            arrayList9 = arrayList;
            i = i2;
            str2 = str4;
            obj = null;
            arrayList2 = arrayList17;
            arrayList3 = arrayList15;
            if (!ah4.d(xmlPullParser2, "AdaptationSet")) {
            }
        }
        ArrayList arrayList18 = new ArrayList(arrayList8.size());
        for (int i4 = 0; i4 < arrayList8.size(); i4++) {
            arrayList18.add(j((a) arrayList8.get(i4), strV, str5, arrayList7, arrayList9));
        }
        return c(iU, i, arrayList18, arrayList6, arrayList4, arrayList3);
    }

    protected void z(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        w(xmlPullParser);
    }
}
