package d2;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.android.exoplayer2.drm.k;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.s0;
import d2.a;
import i1.m;
import i1.p;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import okio.Segment;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import q2.f0;

/* JADX INFO: loaded from: classes.dex */
public class b implements f0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final XmlPullParserFactory f9369a;

    private static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f9370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f9371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f9372c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f9373d = new LinkedList();

        public a(a aVar, String str, String str2) {
            this.f9372c = aVar;
            this.f9370a = str;
            this.f9371b = str2;
        }

        private a e(a aVar, String str, String str2) {
            if ("QualityLevel".equals(str)) {
                return new d(aVar, str2);
            }
            if ("Protection".equals(str)) {
                return new c(aVar, str2);
            }
            if ("StreamIndex".equals(str)) {
                return new f(aVar, str2);
            }
            return null;
        }

        protected void a(Object obj) {
        }

        protected abstract Object b();

        protected final Object c(String str) {
            for (int i6 = 0; i6 < this.f9373d.size(); i6++) {
                Pair pair = (Pair) this.f9373d.get(i6);
                if (((String) pair.first).equals(str)) {
                    return pair.second;
                }
            }
            a aVar = this.f9372c;
            if (aVar == null) {
                return null;
            }
            return aVar.c(str);
        }

        protected boolean d(String str) {
            return false;
        }

        public final Object f(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            boolean z5 = false;
            int i6 = 0;
            while (true) {
                int eventType = xmlPullParser.getEventType();
                if (eventType == 1) {
                    return null;
                }
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (this.f9371b.equals(name)) {
                        n(xmlPullParser);
                        z5 = true;
                    } else if (z5) {
                        if (i6 > 0) {
                            i6++;
                        } else if (d(name)) {
                            n(xmlPullParser);
                        } else {
                            a aVarE = e(this, name, this.f9370a);
                            if (aVarE == null) {
                                i6 = 1;
                            } else {
                                a(aVarE.f(xmlPullParser));
                            }
                        }
                    }
                } else if (eventType != 3) {
                    if (eventType == 4 && z5 && i6 == 0) {
                        o(xmlPullParser);
                    }
                } else if (!z5) {
                    continue;
                } else if (i6 > 0) {
                    i6--;
                } else {
                    String name2 = xmlPullParser.getName();
                    h(xmlPullParser);
                    if (!d(name2)) {
                        return b();
                    }
                }
                xmlPullParser.next();
            }
        }

        protected final boolean g(XmlPullParser xmlPullParser, String str, boolean z5) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            return attributeValue != null ? Boolean.parseBoolean(attributeValue) : z5;
        }

        protected void h(XmlPullParser xmlPullParser) {
        }

        protected final int i(XmlPullParser xmlPullParser, String str, int i6) throws f1 {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return i6;
            }
            try {
                return Integer.parseInt(attributeValue);
            } catch (NumberFormatException e6) {
                throw new f1(e6);
            }
        }

        protected final long j(XmlPullParser xmlPullParser, String str, long j6) throws f1 {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return j6;
            }
            try {
                return Long.parseLong(attributeValue);
            } catch (NumberFormatException e6) {
                throw new f1(e6);
            }
        }

        protected final int k(XmlPullParser xmlPullParser, String str) throws f1 {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                throw new C0154b(str);
            }
            try {
                return Integer.parseInt(attributeValue);
            } catch (NumberFormatException e6) {
                throw new f1(e6);
            }
        }

        protected final long l(XmlPullParser xmlPullParser, String str) throws f1 {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                throw new C0154b(str);
            }
            try {
                return Long.parseLong(attributeValue);
            } catch (NumberFormatException e6) {
                throw new f1(e6);
            }
        }

        protected final String m(XmlPullParser xmlPullParser, String str) throws C0154b {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                return attributeValue;
            }
            throw new C0154b(str);
        }

        protected abstract void n(XmlPullParser xmlPullParser);

        protected void o(XmlPullParser xmlPullParser) {
        }

        protected final void p(String str, Object obj) {
            this.f9373d.add(Pair.create(str, obj));
        }
    }

    /* JADX INFO: renamed from: d2.b$b, reason: collision with other inner class name */
    public static class C0154b extends f1 {
        /* JADX WARN: Illegal instructions before constructor call */
        public C0154b(String str) {
            String strValueOf = String.valueOf(str);
            super(strValueOf.length() != 0 ? "Missing required field: ".concat(strValueOf) : new String("Missing required field: "));
        }
    }

    private static class c extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f9374e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private UUID f9375f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f9376g;

        public c(a aVar, String str) {
            super(aVar, str, "Protection");
        }

        private static p[] q(byte[] bArr) {
            return new p[]{new p(true, null, 8, r(bArr), 0, 0, null)};
        }

        private static byte[] r(byte[] bArr) {
            StringBuilder sb = new StringBuilder();
            for (int i6 = 0; i6 < bArr.length; i6 += 2) {
                sb.append((char) bArr[i6]);
            }
            String string = sb.toString();
            byte[] bArrDecode = Base64.decode(string.substring(string.indexOf("<KID>") + 5, string.indexOf("</KID>")), 0);
            t(bArrDecode, 0, 3);
            t(bArrDecode, 1, 2);
            t(bArrDecode, 4, 5);
            t(bArrDecode, 6, 7);
            return bArrDecode;
        }

        private static String s(String str) {
            return (str.charAt(0) == '{' && str.charAt(str.length() - 1) == '}') ? str.substring(1, str.length() - 1) : str;
        }

        private static void t(byte[] bArr, int i6, int i7) {
            byte b6 = bArr[i6];
            bArr[i6] = bArr[i7];
            bArr[i7] = b6;
        }

        @Override // d2.b.a
        public Object b() {
            UUID uuid = this.f9375f;
            return new a.C0153a(uuid, m.a(uuid, this.f9376g), q(this.f9376g));
        }

        @Override // d2.b.a
        public boolean d(String str) {
            return "ProtectionHeader".equals(str);
        }

        @Override // d2.b.a
        public void h(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f9374e = false;
            }
        }

        @Override // d2.b.a
        public void n(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f9374e = true;
                this.f9375f = UUID.fromString(s(xmlPullParser.getAttributeValue(null, "SystemID")));
            }
        }

        @Override // d2.b.a
        public void o(XmlPullParser xmlPullParser) {
            if (this.f9374e) {
                this.f9376g = Base64.decode(xmlPullParser.getText(), 0);
            }
        }
    }

    private static class d extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private s0 f9377e;

        public d(a aVar, String str) {
            super(aVar, str, "QualityLevel");
        }

        private static List q(String str) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                byte[] bArrI = com.google.android.exoplayer2.util.s0.I(str);
                byte[][] bArrH = com.google.android.exoplayer2.util.d.h(bArrI);
                if (bArrH == null) {
                    arrayList.add(bArrI);
                } else {
                    Collections.addAll(arrayList, bArrH);
                }
            }
            return arrayList;
        }

        private static String r(String str) {
            if (str.equalsIgnoreCase("H264") || str.equalsIgnoreCase("X264") || str.equalsIgnoreCase("AVC1") || str.equalsIgnoreCase("DAVC")) {
                return "video/avc";
            }
            if (str.equalsIgnoreCase("AAC") || str.equalsIgnoreCase("AACL") || str.equalsIgnoreCase("AACH") || str.equalsIgnoreCase("AACP")) {
                return "audio/mp4a-latm";
            }
            if (str.equalsIgnoreCase("TTML") || str.equalsIgnoreCase("DFXP")) {
                return "application/ttml+xml";
            }
            if (str.equalsIgnoreCase("ac-3") || str.equalsIgnoreCase("dac3")) {
                return "audio/ac3";
            }
            if (str.equalsIgnoreCase("ec-3") || str.equalsIgnoreCase("dec3")) {
                return "audio/eac3";
            }
            if (str.equalsIgnoreCase("dtsc")) {
                return "audio/vnd.dts";
            }
            if (str.equalsIgnoreCase("dtsh") || str.equalsIgnoreCase("dtsl")) {
                return "audio/vnd.dts.hd";
            }
            if (str.equalsIgnoreCase("dtse")) {
                return "audio/vnd.dts.hd;profile=lbr";
            }
            if (str.equalsIgnoreCase("opus")) {
                return "audio/opus";
            }
            return null;
        }

        @Override // d2.b.a
        public Object b() {
            return this.f9377e;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x00b0  */
        @Override // d2.b.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void n(XmlPullParser xmlPullParser) throws f1 {
            int i6;
            s0.b bVar = new s0.b();
            String strR = r(m(xmlPullParser, "FourCC"));
            int iIntValue = ((Integer) c("Type")).intValue();
            if (iIntValue == 2) {
                bVar.K("video/mp4").j0(k(xmlPullParser, "MaxWidth")).Q(k(xmlPullParser, "MaxHeight")).T(q(xmlPullParser.getAttributeValue(null, "CodecPrivateData")));
            } else if (iIntValue == 1) {
                if (strR == null) {
                    strR = "audio/mp4a-latm";
                }
                int iK = k(xmlPullParser, "Channels");
                int iK2 = k(xmlPullParser, "SamplingRate");
                List listQ = q(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
                if (listQ.isEmpty() && "audio/mp4a-latm".equals(strR)) {
                    listQ = Collections.singletonList(com.google.android.exoplayer2.audio.a.a(iK2, iK));
                }
                bVar.K("audio/mp4").H(iK).f0(iK2).T(listQ);
            } else if (iIntValue == 3) {
                String str = (String) c("Subtype");
                if (str == null) {
                    i6 = 0;
                    bVar.K("application/mp4").c0(i6);
                } else {
                    if (str.equals("CAPT")) {
                        i6 = 64;
                    } else if (str.equals("DESC")) {
                        i6 = Segment.SHARE_MINIMUM;
                    }
                    bVar.K("application/mp4").c0(i6);
                }
            } else {
                bVar.K("application/mp4");
            }
            this.f9377e = bVar.S(xmlPullParser.getAttributeValue(null, "Index")).U((String) c("Name")).e0(strR).G(k(xmlPullParser, "Bitrate")).V((String) c("Language")).E();
        }
    }

    private static class e extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f9378e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f9379f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f9380g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f9381h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f9382i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f9383j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f9384k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f9385l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private a.C0153a f9386m;

        public e(a aVar, String str) {
            super(aVar, str, "SmoothStreamingMedia");
            this.f9384k = -1;
            this.f9386m = null;
            this.f9378e = new LinkedList();
        }

        @Override // d2.b.a
        public void a(Object obj) {
            if (obj instanceof a.b) {
                this.f9378e.add((a.b) obj);
            } else if (obj instanceof a.C0153a) {
                com.google.android.exoplayer2.util.a.g(this.f9386m == null);
                this.f9386m = (a.C0153a) obj;
            }
        }

        @Override // d2.b.a
        public Object b() {
            int size = this.f9378e.size();
            a.b[] bVarArr = new a.b[size];
            this.f9378e.toArray(bVarArr);
            if (this.f9386m != null) {
                a.C0153a c0153a = this.f9386m;
                k kVar = new k(new k.b(c0153a.f9350a, "video/mp4", c0153a.f9351b));
                for (int i6 = 0; i6 < size; i6++) {
                    a.b bVar = bVarArr[i6];
                    int i7 = bVar.f9353a;
                    if (i7 == 2 || i7 == 1) {
                        s0[] s0VarArr = bVar.f9362j;
                        for (int i8 = 0; i8 < s0VarArr.length; i8++) {
                            s0VarArr[i8] = s0VarArr[i8].e().L(kVar).E();
                        }
                    }
                }
            }
            return new d2.a(this.f9379f, this.f9380g, this.f9381h, this.f9382i, this.f9383j, this.f9384k, this.f9385l, this.f9386m, bVarArr);
        }

        @Override // d2.b.a
        public void n(XmlPullParser xmlPullParser) {
            this.f9379f = k(xmlPullParser, "MajorVersion");
            this.f9380g = k(xmlPullParser, "MinorVersion");
            this.f9381h = j(xmlPullParser, "TimeScale", 10000000L);
            this.f9382i = l(xmlPullParser, "Duration");
            this.f9383j = j(xmlPullParser, "DVRWindowLength", 0L);
            this.f9384k = i(xmlPullParser, "LookaheadCount", -1);
            this.f9385l = g(xmlPullParser, "IsLive", false);
            p("TimeScale", Long.valueOf(this.f9381h));
        }
    }

    private static class f extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f9387e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List f9388f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f9389g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f9390h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f9391i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f9392j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f9393k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f9394l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f9395m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f9396n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f9397o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private String f9398p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private ArrayList f9399q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private long f9400r;

        public f(a aVar, String str) {
            super(aVar, str, "StreamIndex");
            this.f9387e = str;
            this.f9388f = new LinkedList();
        }

        private void q(XmlPullParser xmlPullParser) throws f1 {
            int iS = s(xmlPullParser);
            this.f9389g = iS;
            p("Type", Integer.valueOf(iS));
            this.f9390h = this.f9389g == 3 ? m(xmlPullParser, "Subtype") : xmlPullParser.getAttributeValue(null, "Subtype");
            p("Subtype", this.f9390h);
            this.f9392j = xmlPullParser.getAttributeValue(null, "Name");
            this.f9393k = m(xmlPullParser, "Url");
            this.f9394l = i(xmlPullParser, "MaxWidth", -1);
            this.f9395m = i(xmlPullParser, "MaxHeight", -1);
            this.f9396n = i(xmlPullParser, "DisplayWidth", -1);
            this.f9397o = i(xmlPullParser, "DisplayHeight", -1);
            String attributeValue = xmlPullParser.getAttributeValue(null, "Language");
            this.f9398p = attributeValue;
            p("Language", attributeValue);
            long jI = i(xmlPullParser, "TimeScale", -1);
            this.f9391i = jI;
            if (jI == -1) {
                this.f9391i = ((Long) c("TimeScale")).longValue();
            }
            this.f9399q = new ArrayList();
        }

        private void r(XmlPullParser xmlPullParser) throws f1 {
            int size = this.f9399q.size();
            long j6 = j(xmlPullParser, "t", -9223372036854775807L);
            int i6 = 1;
            if (j6 == -9223372036854775807L) {
                if (size == 0) {
                    j6 = 0;
                } else {
                    if (this.f9400r == -1) {
                        throw new f1("Unable to infer start time");
                    }
                    j6 = ((Long) this.f9399q.get(size - 1)).longValue() + this.f9400r;
                }
            }
            this.f9399q.add(Long.valueOf(j6));
            this.f9400r = j(xmlPullParser, "d", -9223372036854775807L);
            long j7 = j(xmlPullParser, "r", 1L);
            if (j7 > 1 && this.f9400r == -9223372036854775807L) {
                throw new f1("Repeated chunk with unspecified duration");
            }
            while (true) {
                long j8 = i6;
                if (j8 >= j7) {
                    return;
                }
                this.f9399q.add(Long.valueOf((this.f9400r * j8) + j6));
                i6++;
            }
        }

        private int s(XmlPullParser xmlPullParser) throws f1 {
            String attributeValue = xmlPullParser.getAttributeValue(null, "Type");
            if (attributeValue == null) {
                throw new C0154b("Type");
            }
            if ("audio".equalsIgnoreCase(attributeValue)) {
                return 1;
            }
            if ("video".equalsIgnoreCase(attributeValue)) {
                return 2;
            }
            if ("text".equalsIgnoreCase(attributeValue)) {
                return 3;
            }
            StringBuilder sb = new StringBuilder(attributeValue.length() + 19);
            sb.append("Invalid key value[");
            sb.append(attributeValue);
            sb.append("]");
            throw new f1(sb.toString());
        }

        @Override // d2.b.a
        public void a(Object obj) {
            if (obj instanceof s0) {
                this.f9388f.add((s0) obj);
            }
        }

        @Override // d2.b.a
        public Object b() {
            s0[] s0VarArr = new s0[this.f9388f.size()];
            this.f9388f.toArray(s0VarArr);
            return new a.b(this.f9387e, this.f9393k, this.f9389g, this.f9390h, this.f9391i, this.f9392j, this.f9394l, this.f9395m, this.f9396n, this.f9397o, this.f9398p, s0VarArr, this.f9399q, this.f9400r);
        }

        @Override // d2.b.a
        public boolean d(String str) {
            return "c".equals(str);
        }

        @Override // d2.b.a
        public void n(XmlPullParser xmlPullParser) throws f1 {
            if ("c".equals(xmlPullParser.getName())) {
                r(xmlPullParser);
            } else {
                q(xmlPullParser);
            }
        }
    }

    public b() {
        try {
            this.f9369a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e6) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e6);
        }
    }

    @Override // q2.f0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d2.a a(Uri uri, InputStream inputStream) throws f1 {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f9369a.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, null);
            return (d2.a) new e(null, uri.toString()).f(xmlPullParserNewPullParser);
        } catch (XmlPullParserException e6) {
            throw new f1(e6);
        }
    }
}
